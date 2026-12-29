package me.cortezromeo.inventorypagesplus.inventory.inventorysee;

import me.cortezromeo.inventorypagesplus.InventoryPagesPlus;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/** Holds a cross-region cursor or refund until its owner can receive it, including after a disconnect. */
public final class InvseeDelivery {
    private static final Set<UUID> active = ConcurrentHashMap.newKeySet();

    private static Path file(UUID viewer) {
        return InventoryPagesPlus.plugin.getDataFolder().toPath().resolve("invsee-delivery").resolve(viewer + ".yml");
    }

    static boolean begin(UUID viewer, ItemStack offered) {
        if (!active.add(viewer)) return false;
        if (Files.exists(file(viewer)) || !replace(viewer, offered)) {
            active.remove(viewer);
            return false;
        }
        return true;
    }

    static boolean replace(UUID viewer, ItemStack due) {
        Path target = file(viewer);
        Path temp = null;
        try {
            Files.createDirectories(target.getParent());
            temp = Files.createTempFile(target.getParent(), "transfer-", ".tmp");
            YamlConfiguration record = new YamlConfiguration();
            record.set("item", due);
            record.save(temp.toFile());
            Files.move(temp, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException ex) {
            InventoryPagesPlus.plugin.getLogger().log(java.util.logging.Level.SEVERE, "Cannot journal invsee exchange for " + viewer, ex);
            return false;
        } finally {
            if (temp != null) try { Files.deleteIfExists(temp); } catch (IOException ignored) {}
        }
    }

    static void release(UUID viewer) { active.remove(viewer); }

    public static void deliver(Player player) {
        UUID id = player.getUniqueId();
        Path target = file(id);
        if (!Files.isRegularFile(target) || !active.add(id)) return;
        try {
            YamlConfiguration record = new YamlConfiguration();
            record.load(target.toFile());
            ItemStack item = record.getItemStack("item");
            if (item != null) {
                if (player.getInventory().firstEmpty() < 0) {
                    player.sendMessage("InventoryPagesPlus: free one inventory slot to collect your invsee item.");
                    return;
                }
                player.getInventory().setItem(player.getInventory().firstEmpty(), item);
            }
            Files.delete(target);
        } catch (Exception failure) {
            InventoryPagesPlus.plugin.getLogger().log(java.util.logging.Level.SEVERE, "Cannot deliver invsee exchange for " + id, failure);
        } finally {
            active.remove(id);
        }
    }
}
