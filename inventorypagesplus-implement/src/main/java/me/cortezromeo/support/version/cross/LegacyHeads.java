package me.cortezromeo.support.version.cross;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/** CraftMetaSkull stores an authlib GameProfile on servers predating Bukkit PlayerProfile. */
final class LegacyHeads {
    static ItemStack textured(String value) throws ReflectiveOperationException {
        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) head.getItemMeta();
        Field field = meta.getClass().getDeclaredField("profile");
        field.setAccessible(true);
        Class<?> profileType = field.getType();
        Object profile = profileType.getConstructor(UUID.class, String.class)
                .newInstance(UUID.nameUUIDFromBytes(value.getBytes(StandardCharsets.UTF_8)), "InventoryPages");
        Class<?> property = Class.forName("com.mojang.authlib.properties.Property");
        Object texture = property.getConstructor(String.class, String.class).newInstance("textures", value);
        Object properties = profileType.getMethod("getProperties").invoke(profile);
        Class.forName("com.google.common.collect.Multimap").getMethod("put", Object.class, Object.class)
                .invoke(properties, "textures", texture);
        field.set(meta, profile);
        head.setItemMeta(meta);
        return head;
    }
}
