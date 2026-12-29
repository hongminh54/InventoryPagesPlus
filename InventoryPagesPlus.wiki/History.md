[Home](Home.md) · [Tiếng Việt](vi-VN-History.md)

# History, copying and restore

## Investigate a missing item
1. Run `/invhistory save <player name>` while the player is online. Wait for the success message. This records the current state before intervention.
2. Open `/invhistory <player name> 29-12-2026 2` for page 2 on that date. Use `/invhistory <player name> 2` to start on page 2 without a date filter. Dates use `dd-MM-yyyy` and `Asia/Ho_Chi_Minh` by default.
3. Use the day controls to find the date, change controls to move between snapshots and page controls to inspect the selected record. Compare the original item with the live inventory before giving anything back.

## Copy items or restore pages
**Copying items** is enabled by default. With `inventorypagesplus.history.restore`, clicking an item in a snapshot copies it to your inventory. The source record remains available, so a second click can create another copy.

**Restore** defaults to off. Enable `history.restore.enabled` and reload. Ask the online player to unlock and stop moving items. Choose the restore control. The plugin saves a safety snapshot first and checks for edits. Restore replaces stored pages and selects the saved page. Creative contents apply when present. Armor, offhand and hotbar are available for inspection and copying only.

## Retention
- `history.snapshot.interval-seconds: 3600` schedules hourly captures, one player per tick. Set 0 to disable periodic capture. Join, quit, disable and before-clear triggers have separate switches.
- `history.retention.months` accepts 1–3 calendar months. Default `ZIP` verifies archives under `history-archives/` before removing records. `DELETE` removes them directly. The GUI shows active records only. Archives expire after 12 months by default. A value of 0 keeps archives indefinitely.
- The worker accepts 64 pending tasks and records up to 8 MB by default. Check console warnings for rejected saves. Restart after changing queue capacity.

---

[Storage, backups and recovery](Storage.md) → · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)
