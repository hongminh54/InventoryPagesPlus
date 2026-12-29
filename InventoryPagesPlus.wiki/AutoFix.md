[Home](Home.md) · [Tiếng Việt](vi-VN-AutoFix.md)

# AutoFix item rules

## Replace an old item with an updated one
If you have updated an item for your server's players and want to apply those changes to copies they already own, prepare one copy of the old item and one updated copy to use as its replacement. Back up inventories before applying a rule. Saving changes can trigger an online scan.

1. Run `/ipp autofix` with `inventorypagesplus.admin`. Open the add menu, put the old and new templates into their paired slots, then confirm.
2. Edit the rule and enable lore matching if the description distinguishes the reward. Inspect the preview. With `autofix.allow-vanilla-rules: true`, check ordinary items of the same material as well.
3. Test `/ipp autofix force <player>` on a regular account. Inspect the inventory, ender chest and stored pages. Admins and players with `inventorypagesplus.autofix.bypass` skip scans, including forced scans.

## Enchantments and operations
With `autofix.toggle-enchant` enabled, choose how to resolve conflicting levels. `KEEP_HIGHER` keeps the higher level, `PLAYER_WINS` favors the player's item and `TEMPLATE_WINS` favors the replacement. Test an item with different levels on both templates.

- `/ipp autofix reload` reloads settings and rules from `autofix-data.yml` by default. `/ipp autofix toggle` changes the enabled setting.
- `/ipp autofix force` scans online players, one per tick by default. `/ipp autofix bypass [player]` toggles a temporary exemption. Disabling a rule stops future replacements. Use a backup to undo past replacements.

---

[Menus, messages and placeholders](GUI-Customization.md) → · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)
