[Home](Home.md) · [Tiếng Việt](vi-VN-GUI-Customization.md)

# Menus, messages and placeholders

## Files under `plugins/InventoryPagesPlus/`
- `languages/messages_en.yml` and `languages/messages_vi.yml` contain command replies. Preserve the key names and tokens such as `%player%`. Change `locale` in `config.yml` to select a language.
- In `inventories/`, edit `playerinventory.yml` for page buttons and `historyinventory.yml` for history controls. The four `invsee*.yml` files cover the main view, other equipment, Creative and ender chest. The three `autofix*.yml` files control list, add and edit menus.

## Replace the previous button
Edit `items.prev` in `playerinventory.yml`. Keep the other keys. The button position comes from `config.yml`. Use quotes around color codes so YAML preserves the text.
```yaml
items:
  prev:
    type: material
    value: ARROW
    data: 0
    customModelData: 0
    name: '&#55ff00Previous page (%previousPageNumber%)'
    lore:
      - '&fPage %currentPage%/%maxPage%'
```
Use `material` with a Bukkit material name, `playerhead` with a player name or `customhead` with a Base64 texture value. After `/ipp reload`, check the first, middle and last pages. Test materials on the oldest server you support.

## Placeholder scope
Menu tokens depend on the field. Use `%currentPage%` and `%maxPage%` on page buttons, `%nextPageNumber%` on the next button and `%usedSlots%` in navigation lore. Keep the exact capitalization.

PlaceholderAPI is optional. In this source version the expansion returns `null` for `%inventorypagesplus_page%` and `%inventorypagesplus_maxpage%`. Use the built-in menu tokens above for page counts.

---

[Build and developer API](Developer-API.md) → · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)
