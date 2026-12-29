package me.cortezromeo.support.version.cross;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.bukkit.*;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.profile.PlayerTextures;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Locale;
import java.util.UUID;

final class ModernHeads {
    static ItemStack named(String name) {
        return createHead(Bukkit.createPlayerProfile(name));
    }

    static ItemStack textured(String value) throws MalformedURLException {
        return createHead(textureProfileOf(value));
    }

    private static ItemStack createHead(PlayerProfile profile) {
        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        ItemMeta itemMeta = head.getItemMeta();
        if (!(itemMeta instanceof SkullMeta skullMeta))
            return head;

        skullMeta.setOwnerProfile(profile);
        head.setItemMeta(skullMeta);
        return head;
    }

    /**
     * The base64 value copied from minecraft-heads.com only wraps the texture url, and the profile
     * API is given that url instead of a raw property, which keeps heads free of reflection.
     */
    private static PlayerProfile textureProfileOf(String headValue) throws MalformedURLException {
        JsonObject skin = JsonParser.parseString(new String(Base64.getDecoder().decode(headValue), StandardCharsets.UTF_8))
                .getAsJsonObject()
                .getAsJsonObject("textures")
                .getAsJsonObject("SKIN");

        // A texture only head is identified by a stable id built from its own value.
        PlayerProfile profile = Bukkit.createPlayerProfile(UUID.nameUUIDFromBytes(headValue.getBytes(StandardCharsets.UTF_8)));
        PlayerTextures textures = profile.getTextures();
        URL skinUrl = URI.create(skin.get("url").getAsString()).toURL();
        String skinModel = skin.has("model") ? skin.get("model").getAsString() : null;
        if ("slim".equalsIgnoreCase(skinModel))
            textures.setSkin(skinUrl, PlayerTextures.SkinModel.SLIM);
        else
            textures.setSkin(skinUrl);

        return profile;
    }

}
