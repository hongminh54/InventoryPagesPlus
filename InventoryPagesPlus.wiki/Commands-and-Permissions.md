[Home](Home.md) · [Tiếng Việt](vi-VN-Commands-and-Permissions.md)

# Commands and permissions

Use `/ipp` as shorthand for `/inventorypagesplus`. Each permission suffix below starts with `inventorypagesplus.`. For example, `clear.others` means `inventorypagesplus.clear.others`. Angle brackets indicate required arguments and square brackets indicate optional ones.

Command | Permission | Effect
---|---|---
`/ipp reload` | `admin` | Reload settings, messages and menus. Rebuild online inventories.
`/ipp backup` | `admin` | Request a backend export. Verify the output.
`/ipp setmaxpage <player> <index>` | `admin` | Set the stored last page index for an online player.
`/ipp addmaxpage <player> <n>` | `admin` | Add to the stored limit.
`/ipp removemaxpage <player> <n>` | `admin` | Reduce the stored limit.
`/setpageslot nextpage <slot>` | `setpageslot` | Move the next button to an empty slot (0–26).
`/setpageslot prevpage <slot>` | `setpageslot` | Move the previous button.
`/setpageslot reset` | `setpageslot` | Restore both button positions.
`/clear [player]` | `clear` / `clear.others` | Clear the current page. Online players also lose hotbar, armor and offhand items.
`/clearall [player]` | `clearall` / `clearall.others` | Clear all survival pages or the separate Creative inventory in Creative mode.
`/invsee <player>` | `admin` + `invsee` | Inspect another inventory. Add `invsee.offline` for offline targets.
`/pageprotect` | `protect` | PIN menu or help. Alias `/baove`.
`/invhistory <player> [date] [page]` | `history` | Browse snapshots. Alias `/pagehistory`.
`/invhistory save [player]` | `history` + `history.save` | Omit the player to save everyone online.
`/ipp autofix` | `admin` | Manage item replacement rules.

`admin` also allows clearing and moving buttons. For history, add `history.others` to view or save other players, including bulk saves. Grant `history.restore` only to staff authorized to copy or restore items.

**Before clearing**, verify the target and save a snapshot. If another plugin owns `/clear`, use `/inventorypagesplus:clear`. The all-pages command is `/clearall`. In `/clear all`, `all` is interpreted as a player name.

---

[PIN protection and invsee](Protection-and-Invsee.md) → · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)
