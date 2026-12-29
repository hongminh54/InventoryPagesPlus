package me.cortezromeo.inventorypagesplus;

import me.cortezromeo.inventorypagesplus.manager.AutoFixManager;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AutoFixTest extends MockBukkitTestBase {

    private static ItemStack item(Material material, String name, List<String> lore) {
        ItemStack stack = new ItemStack(material);
        ItemMeta meta = stack.getItemMeta();
        if (name != null)
            meta.setDisplayName(name);
        meta.setLore(lore);
        stack.setItemMeta(meta);
        return stack;
    }

    private static ItemStack enchanted(Material material, String name, Enchantment enchantment, int level) {
        ItemStack stack = item(material, name, List.of());
        ItemMeta meta = stack.getItemMeta();
        meta.addEnchant(enchantment, level, true);
        stack.setItemMeta(meta);
        return stack;
    }

    @Test
    void vanillaRuleMatchesByMaterialAndLore() {
        ItemStack oldItem = item(Material.DIAMOND_SWORD, null, List.of("&aOld Lore"));
        ItemStack newItem = item(Material.DIAMOND_SWORD, null, List.of("New Lore"));
        AutoFixManager.addFix(oldItem, newItem, true, AutoFixManager.EnchantMode.TEMPLATE_WINS);

        assertTrue(AutoFixManager.isItemFix(item(Material.DIAMOND_SWORD, null, List.of("Old Lore"))),
                "nameless item with the template lore (color codes ignored) must match");
        assertFalse(AutoFixManager.isItemFix(item(Material.DIAMOND_SWORD, null, List.of("Other Lore"))),
                "a different lore must not match a match-lore vanilla rule");
        assertFalse(AutoFixManager.isItemFix(item(Material.DIAMOND_SWORD, "&#ff0000Special Sword", List.of("Old Lore"))),
                "a vanilla rule must never touch renamed items");
        assertFalse(AutoFixManager.isItemFix(item(Material.GOLDEN_SWORD, null, List.of("Old Lore"))),
                "a different material must not match");

        ItemStack fixed = AutoFixManager.fix(item(Material.DIAMOND_SWORD, null, List.of("Old Lore")));
        assertNotNull(fixed);
        assertEquals(List.of("New Lore"), fixed.getItemMeta().getLore());
    }

    @Test
    void matchLoreRulesOfSameMaterialKeepDistinctKeys() {
        String keyA = AutoFixManager.addFix(item(Material.DIAMOND, null, List.of("Lore A")),
                item(Material.GOLD_INGOT, null, List.of()), true, AutoFixManager.EnchantMode.TEMPLATE_WINS);
        String keyB = AutoFixManager.addFix(item(Material.DIAMOND, null, List.of("Lore B")),
                item(Material.NETHERITE_INGOT, null, List.of()), true, AutoFixManager.EnchantMode.TEMPLATE_WINS);
        assertFalse(keyA.equals(keyB), "lore-based vanilla keys must not collide");

        assertTrue(AutoFixManager.isItemFix(item(Material.DIAMOND, null, List.of("Lore A"))));
        assertTrue(AutoFixManager.isItemFix(item(Material.DIAMOND, null, List.of("Lore B"))));
    }

    @Test
    void namedRuleStillMatchesWithContainsSemantics() {
        AutoFixManager.addFix(item(Material.NETHERITE_SWORD, "Legendary Blade", List.of()),
                item(Material.NETHERITE_SWORD, "Fixed Blade", List.of()),
                false, AutoFixManager.EnchantMode.TEMPLATE_WINS);

        assertTrue(AutoFixManager.isItemFix(item(Material.NETHERITE_SWORD, "Legendary Blade [+3]", List.of())),
                "enhanced name variants must keep matching the base rule");
        assertFalse(AutoFixManager.isItemFix(item(Material.NETHERITE_SWORD, null, List.of())),
                "nameless items must not match a named rule");
    }

    @Test
    void enchantModesResolveConflictsPerRule() {
        Enchantment sharpness = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("sharpness"));
        Assumptions.assumeTrue(sharpness != null, "sharpness is not registered on this mock server");

        ItemStack playerItem = enchanted(Material.DIAMOND_SWORD, "Loot", sharpness, 1);
        ItemStack template = enchanted(Material.DIAMOND_SWORD, "Loot", sharpness, 3);

        ItemStack playerWins = AutoFixManager.buildFixedItem(playerItem, template, AutoFixManager.EnchantMode.PLAYER_WINS);
        assertEquals(1, (int) playerWins.getItemMeta().getEnchants().get(sharpness));

        ItemStack templateWins = AutoFixManager.buildFixedItem(playerItem, template, AutoFixManager.EnchantMode.TEMPLATE_WINS);
        assertEquals(3, (int) templateWins.getItemMeta().getEnchants().get(sharpness));

        ItemStack keepHigher = AutoFixManager.buildFixedItem(playerItem, template, AutoFixManager.EnchantMode.KEEP_HIGHER);
        assertEquals(3, (int) keepHigher.getItemMeta().getEnchants().get(sharpness));

        ItemStack playerHigher = enchanted(Material.DIAMOND_SWORD, "Loot", sharpness, 5);
        ItemStack keepHigherKeepsPlayer = AutoFixManager.buildFixedItem(playerHigher, template, AutoFixManager.EnchantMode.KEEP_HIGHER);
        assertEquals(5, (int) keepHigherKeepsPlayer.getItemMeta().getEnchants().get(sharpness));
    }

    @Test
    void storedOptionsSurviveReload() {
        AutoFixManager.addFix(item(Material.BOW, null, List.of("Lore X")),
                item(Material.BOW, null, List.of("Lore Y")), true, AutoFixManager.EnchantMode.KEEP_HIGHER);
        AutoFixManager.reloadRules();
        String key = AutoFixManager.keyOf(item(Material.BOW, null, List.of("Lore X")), true);
        AutoFixManager.RuleOptions options = AutoFixManager.getOptions(key);
        assertTrue(options.matchLore);
        assertEquals(AutoFixManager.EnchantMode.KEEP_HIGHER, options.enchantMode);
    }

    @Test
    void noMatchReturnsNullFix() {
        assertNull(AutoFixManager.fix(new ItemStack(Material.STONE)));
    }
}
