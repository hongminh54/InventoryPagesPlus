package me.cortezromeo.inventorypagesplus.manager;

import me.cortezromeo.inventorypagesplus.support.ServerTasks;
import me.cortezromeo.inventorypagesplus.InventoryPagesPlus;
import me.cortezromeo.inventorypagesplus.inventory.inventorysee.InventorySeeMain;
import me.cortezromeo.inventorypagesplus.language.Messages;
import me.cortezromeo.inventorypagesplus.storage.PlayerInventoryDataStorage;
import me.cortezromeo.inventorypagesplus.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;

public class InvseeManager {

    private static final java.util.concurrent.ConcurrentMap<java.util.UUID, Object> requests =
            new java.util.concurrent.ConcurrentHashMap<>();

    public static void openInventorySee(Player player, String targetName, boolean editMode) {
        Object request = new Object();
        java.util.UUID viewer = player.getUniqueId();
        requests.put(viewer, request);
        Player target = Bukkit.getPlayer(targetName);
        if (target != null) {
            requests.remove(viewer, request);
            new InventorySeeMain(player, targetName, target.getUniqueId().toString(), 0).open();
            return;
        }
        if (!player.hasPermission("inventorypagesplus.invsee.offline") || !player.hasPermission("inventorypagesplus.admin")) {
            requests.remove(viewer, request);
            MessageUtil.sendMessage(player, Messages.COMMAND_INVSEE_NO_OFFLINE_INVSEE_PERMISSION);
            return;
        }
        MessageUtil.sendMessage(player, Messages.GET_PLAYER_DATA.replace("%player%", targetName));
        ServerTasks.async(() -> {
            try {
                String uuid = PlayerInventoryDataStorage.getPlayerUUIDFromData(targetName, false);
                var detached = uuid == null ? null : PlayerInventoryDataStorage.loadOfflinePlayerInventory(targetName, uuid);
                ServerTasks.dispatch(player, () -> {
                    if (!requests.remove(viewer, request) || !player.isOnline()) return;
                    if (!player.hasPermission("inventorypagesplus.invsee.offline") || !player.hasPermission("inventorypagesplus.admin")) return;
                    if (detached == null) {
                        MessageUtil.sendMessage(player, Messages.TARGETS_DATABASE_DOESNT_EXIST.replace("%player%", targetName));
                        return;
                    }
                    InventoryPagesPlus.getDatabaseManager().getPlayerInventoryDatabase().putIfAbsent(uuid, detached);
                    new InventorySeeMain(player, targetName, uuid, 0).open();
                }, () -> requests.remove(viewer, request));
            } catch (RuntimeException failure) {
                requests.remove(viewer, request);
                InventoryPagesPlus.plugin.getLogger().log(java.util.logging.Level.WARNING, "Unable to open offline inventory", failure);
            }
        });
    }
}
