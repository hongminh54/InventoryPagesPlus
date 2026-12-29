package me.cortezromeo.inventorypagesplus.storage;

import me.cortezromeo.inventorypagesplus.InventoryPagesPlus;
import me.cortezromeo.inventorypagesplus.MockBukkitTestBase;
import me.cortezromeo.inventorypagesplus.Settings;
import me.cortezromeo.inventorypagesplus.enums.DatabaseType;
import me.cortezromeo.inventorypagesplus.manager.AutoSaveManager;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class InventoryPersistenceTest extends MockBukkitTestBase {
    @Test
    void quitSupersedesQueuedAutosaveAndRecoversFailedWrite() {
        resetCrashedState();
        var player = server.addPlayer();
        var data = (PlayerInventory) InventoryPagesPlus.getDatabaseManager().getPlayerInventoryDatabase(player.getUniqueId());
        var item = new ItemStack(Material.DIAMOND, 7);
        var meta = item.getItemMeta();
        meta.setDisplayName("recovery test");
        item.setItemMeta(meta);
        player.getInventory().setItem(9, item);
        data.saveCurrentPage();
        PlayerInventoryDataStorage.queueAutosave(data.detachedCopy());
        item.setAmount(13);
        player.getInventory().setItem(9, item);

        PlayerInventoryDataStorage.disable();
        assertTrue(PlayerInventoryDataStorage.persistBeforeClear(data));
        data.clearDisplayedPage();
        File journal = new File(plugin.getDataFolder(), "recovery/" + player.getUniqueId() + ".yml");
        assertTrue(journal.isFile());
        PlayerInventoryDataStorage.init(DatabaseType.H2);
        var recovered = PlayerInventoryDataStorage.getPlayerInventoryData(player.getName());
        assertEquals(item, recovered.getItems(0).get(0));
        assertTrue(PlayerInventoryDataStorage.savePlayerInventoryDataChecked(recovered));
        assertFalse(journal.exists());
        PlayerInventoryDataStorage.flushAutosaves();
        assertEquals(item, PlayerInventoryDataStorage.getPlayerInventoryData(player.getName()).getItems(0).get(0));
    }

    @Test
    void reloadHonorsAutosaveSwitch() {
        Settings.AUTO_SAVE_ENABLED = false;
        AutoSaveManager.reloadTimeAutoSave();
        assertFalse(AutoSaveManager.isAutoSaveEnabled());
        AutoSaveManager.startAutoSave(60);
        assertFalse(AutoSaveManager.isAutoSaveEnabled());
        Settings.AUTO_SAVE_ENABLED = true;
        AutoSaveManager.reloadTimeAutoSave();
        assertTrue(AutoSaveManager.isAutoSaveEnabled());
    }
}
