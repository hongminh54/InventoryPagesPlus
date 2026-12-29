package me.cortezromeo.inventorypagesplus.task;

import me.cortezromeo.inventorypagesplus.support.ServerTasks;
import me.cortezromeo.inventorypagesplus.InventoryPagesPlus;
import me.cortezromeo.inventorypagesplus.manager.DebugManager;
import me.cortezromeo.inventorypagesplus.storage.PlayerInventory;
import me.cortezromeo.inventorypagesplus.storage.PlayerInventoryDataStorage;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;

public class AutoSaveTask implements Runnable {

    private final BukkitTask task;

    public AutoSaveTask(int time) {
        this.task = ServerTasks.repeat(this, 20L * time, 20L * time);
    }

    public BukkitTask getBukkitTask() {
        return task;
    }

    public int getTaskID() {
        return task.getTaskId();
    }

    @Override
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            ServerTasks.dispatch(player, () -> {
                var data = InventoryPagesPlus.getDatabaseManager().getPlayerInventoryDatabase(player.getUniqueId());
                if (data instanceof PlayerInventory inventory && player.isOnline()) {
                    inventory.saveCurrentPage();
                    PlayerInventoryDataStorage.queueAutosave(inventory.detachedCopy());
                }
            }, () -> {});
        }
    }

    public void cancel() {
        task.cancel();
    }

}
