package me.cortezromeo.inventorypagesplus.listener;

import me.cortezromeo.inventorypagesplus.support.ServerTasks;
import me.cortezromeo.inventorypagesplus.InventoryPagesPlus;
import me.cortezromeo.inventorypagesplus.Settings;
import me.cortezromeo.inventorypagesplus.history.SnapshotReason;
import me.cortezromeo.inventorypagesplus.manager.DebugManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinListener implements Listener {
    public PlayerJoinListener() {
        Bukkit.getPluginManager().registerEvents(this, InventoryPagesPlus.plugin);
        DebugManager.debug("LOADING EVENT", "Loaded PlayerJoinEvent.");
    }

    @EventHandler(priority = org.bukkit.event.EventPriority.HIGHEST)
    public void prepare(org.bukkit.event.player.AsyncPlayerPreLoginEvent event) {
        if (event.getLoginResult() != org.bukkit.event.player.AsyncPlayerPreLoginEvent.Result.ALLOWED) return;
        try {
            me.cortezromeo.inventorypagesplus.storage.PlayerInventoryDataStorage.preload(event.getName(), event.getUniqueId().toString());
        } catch (RuntimeException failure) {
            InventoryPagesPlus.plugin.getLogger().log(java.util.logging.Level.SEVERE, "Cannot read inventory for " + event.getUniqueId(), failure);
            event.disallow(org.bukkit.event.player.AsyncPlayerPreLoginEvent.Result.KICK_OTHER, "Your inventory could not be loaded. Please reconnect.");
        }
    }

    @EventHandler
    public void playerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        try {
            InventoryPagesPlus.getDatabaseManager().loadPlayerInventory(player.getName());
        } catch (RuntimeException failure) {
            InventoryPagesPlus.plugin.getLogger().log(java.util.logging.Level.SEVERE, "Cannot apply inventory for " + player.getUniqueId(), failure);
            player.kickPlayer("Your inventory could not be loaded. Please reconnect.");
            return;
        }
        me.cortezromeo.inventorypagesplus.inventory.inventorysee.InvseeDelivery.deliver(player);
        if (Settings.HISTORY_ENABLED && Settings.HISTORY_SNAPSHOT_ON_JOIN) {
            ServerTasks.later(player, () -> {
                if (player.isOnline() && Settings.HISTORY_SNAPSHOT_ON_JOIN
                        && InventoryPagesPlus.getHistoryManager() != null)
                    InventoryPagesPlus.getHistoryManager().capture(player, SnapshotReason.JOIN, false);
            }, 20L);
        }
    }
}
