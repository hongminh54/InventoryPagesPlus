[Home](Home.md) · [Tiếng Việt](vi-VN-Configuration.md)

# Configuration and page limits

## Give VIP five pages
Edit the existing section in `config.yml`. The following example uses the built-in VIP rank and adds a higher priority rank.
```yaml
page-permissions:
  default-max-page: 3
  unlimited-label: '&#55ff00∞'
  ranks:
    vip:
      max-page: 5
      priority: 1
    builder:
      max-page: 8
      priority: 10
```
Run `/ipp reload`. With LuckPerms you can use `/lp group vip permission set inventorypagesplus.slotpage.vip true`. Test with a member of that group. For an individual numeric grant use `/lp user <player name> permission set inventorypagesplus.slotpage.6 true`.

## How a limit is chosen
1. OP and `inventorypagesplus.admin` get unlimited pages, allocated on demand.
2. The highest-priority matching rank wins over numeric grants. With VIP and `slotpage.6`, the permission limit is **5**. With VIP and builder it is **8**.
3. Without a rank, the highest positive numeric grant wins. Without either, the default is 3.
4. The larger of the stored and permission limits applies. Rank values count pages from 1. The stored maximum is a zero-based index. `/ipp setmaxpage <player name> 4` stores access through page **5**. A higher permission can still grant more.

## Inventory settings
- `max-page-default: 1` initializes new records with two pages before permissions. Changing it does not rewrite existing players.
- `skip-slots: [-1]` disables exclusions. Use `[0, 8]` to reserve two positions for another plugin. Move existing items first and keep both page buttons outside the excluded slots.
- `focus-using-default-item-position: true` enforces server button positions. `use-saved-current-page: true` resumes the last page. `use-creative-inventory: true` separates Creative storage after restart.

---

[Commands and permissions](Commands-and-Permissions.md) → · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)
