[Home](Home.md) · [Tiếng Việt](vi-VN-Protection-and-Invsee.md)

# PIN protection and invsee

## Set and test a PIN
Use a regular player account with `inventorypagesplus.protect` (granted by default). OPs normally have `inventorypagesplus.protect.bypass`. On servers with dialogs, try `/pageprotect set`. The command forms below also work.
```text
/pageprotect set <pin> <confirm>
/pageprotect lock
/pageprotect status
/pageprotect <pin>
/pageprotect change <old> <new> <confirm>
/pageprotect remove <pin>
```
Use 4–6 digits by default. The player must unlock again after reconnecting. Five wrong attempts trigger a 300-second lockout. Set `protection.ban-seconds` to 0 to disable the timed ban. `protection.command-blacklist` accepts root command names. List aliases separately. Avoid sharing command logs containing PINs.

## Help a player
Use an in-game account with `inventorypagesplus.protect.admin`. Use `ban` to force a lock and `unban` to remove the admin lock while preserving the player's PIN. Use `set` to replace the PIN. `reset` clears protection, including the original PIN.
```text
/pageprotect admin ban <player name> [reason]
/pageprotect admin unban <player name> [reason]
/pageprotect admin set <player name> <pin>
/pageprotect admin reset <player name>
```

## Inspect and edit
Open `/invsee <player name>`. The main view shows pages and hotbar. The other-items menu leads to armor, both hands, Creative data and the online player's ender chest. Offline access is for inspection. Editing requires an online target who has unlocked their inventory.

- `inventorypagesplus.invsee.take` allows taking items from another player's inventory. `inventorypagesplus.invsee.give` allows placing items into it. `inventorypagesplus.invsee.admin` covers both actions.
- On Folia, the target may move or change pages before a click arrives. Check the refreshed view before retrying. Keep one free slot for returned items. Pending deliveries are stored in `invsee-delivery/`.

---

[History, copying and restore](History.md) → · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)
