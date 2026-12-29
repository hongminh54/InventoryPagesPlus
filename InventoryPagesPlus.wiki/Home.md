[Home](Home.md) · [Tiếng Việt](vi-VN-Home.md)

# Installation and first run

1. [Pages and pickup](Mechanics.md)
2. [Configuration and page limits](Configuration.md)
3. [Commands and permissions](Commands-and-Permissions.md)
4. [PIN protection and invsee](Protection-and-Invsee.md)
5. [History, copying and restore](History.md)
6. [Storage, backups and recovery](Storage.md)
7. [AutoFix item rules](AutoFix.md)
8. [Menus, messages and placeholders](GUI-Customization.md)
9. [Build and developer API](Developer-API.md)

## Install or upgrade
1. Stop the server. For an upgrade, copy the plugin folder, world player data and any external database together. Keep the old JAR for rollback.
2. Place one copy of `inventorypagesplus-plugin-2.0.jar` in `plugins/`. Remove the previous JAR from that folder. Start the server and check the console for storage errors.
3. Open `plugins/InventoryPagesPlus/config.yml`. Set `locale: en` for English or `locale: vi` for Vietnamese (default). Run `/ipp reload` for message changes. Restart after changing storage or Creative inventory settings.

## Verify with a regular account
Use a non-OP player without `inventorypagesplus.admin`. Put a renamed item on page 1, open page 2, then return. Check its name, count and slot. Leave on page 2, reconnect and restart. With defaults you should return to page 2 and find the original stack on page 1.

## Compatibility
The plugin targets Java 16 bytecode. Use the Java version required by your server. Earlier compatibility checks covered Paper 1.16.5 on Java 16, Paper 26.3 and 26.4.1 on Java 25, and a two-region inventory transfer on Folia 26.3. These checks used the 1.3 build before the version bump. For 2.0, verify your exact server build and plugin combination on a copy first.

---

[Pages and pickup](Mechanics.md) → · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)
