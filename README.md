# InventoryPagesPlus 2.0

InventoryPagesPlus adds pages to the standard Minecraft player inventory. Players can switch between sets of items in the three rows above the hotbar while keeping their tools and weapons within reach.

[English wiki](InventoryPagesPlus.wiki/Home.md) · [Vietnamese wiki](InventoryPagesPlus.wiki/vi-VN-Home.md) · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)

## Features

- **Inventory pages** — Click the arrows to browse pages or Shift-click to jump to a page by number. Regular players start with three pages of 25 storage slots each.
- **Page limits** — Grant extra pages by rank or permission. For example, `inventorypagesplus.slotpage.5` grants five pages in total.
- **Inventory protection** — Players can lock their pages with a PIN. Staff can inspect inventories and manage access with separate permissions.
- **History and recovery** — Browse snapshots by date, copy individual items or restore a player's pages. Full-page restoration is disabled by default.
- **Item updates** — Use AutoFix rules to replace outdated items and choose how to handle conflicting enchantments.

## Requirements

InventoryPagesPlus targets the Spigot 1.16.5 API and includes scheduler support for Paper and Folia. The plugin requires **Java 16 or newer**. Use the Java version required by your server if it is higher.

H2 is bundled and enabled by default. MySQL and YAML are also available.

## Installation

1. Stop the server. If upgrading, back up the plugin directory, player data and any external database.
2. Place `inventorypagesplus-plugin-2.0.jar` in `plugins/` and remove any older copy of the plugin.
3. Start the server to generate `plugins/InventoryPagesPlus/config.yml`.
4. For English messages, change `locale: vi` to `locale: en` and run `/ipp reload`. Restart the server after changing the storage backend.

To verify the installation, join with a non-operator account, place an item on the first page and switch to the second. Return to the first page and check that the item is in its original slot.

## Documentation

| Topic | Guides |
| --- | --- |
| Gameplay | [Page navigation and item pickup](InventoryPagesPlus.wiki/Mechanics.md) |
| Administration | [Commands and permissions](InventoryPagesPlus.wiki/Commands-and-Permissions.md) · [Configuration and page limits](InventoryPagesPlus.wiki/Configuration.md) |
| Player support | [PIN protection and inventory inspection](InventoryPagesPlus.wiki/Protection-and-Invsee.md) · [History and restoration](InventoryPagesPlus.wiki/History.md) |
| Data management | [Storage, backups and recovery](InventoryPagesPlus.wiki/Storage.md) |
| Customization | [Menus and messages](InventoryPagesPlus.wiki/GUI-Customization.md) · [AutoFix rules](InventoryPagesPlus.wiki/AutoFix.md) |
| Development | [Build instructions and API examples](InventoryPagesPlus.wiki/Developer-API.md) |

## Building from source

Use **JDK 25** and **Maven** for the default MockBukkit test profile. Run the following command from the repository root.

```sh
mvn clean package
```

The deployable JAR includes the plugin's bundled dependencies.

```text
inventorypagesplus-plugin/target/inventorypagesplus-plugin-2.0.jar
```

## Support

Use [GitHub Issues](https://github.com/hongminh54/InventoryPagesPlus/issues) to report bugs or suggest features. For bug reports, include the plugin version, server software and build, Java version, storage backend and steps to reproduce. Remove passwords, PINs and private connection details from logs before sharing them.

## Credits and license

Originally created by [**CortezRomeo**](https://github.com/CortezRomeo/InventoryPagesPlus) and maintained by **hongminh54**. Released under the [MIT License](LICENSE).

Thanks to [JetBrains](https://www.jetbrains.com/opensource/) for supporting the project through its open source licensing program.
