[Home](Home.md) · [Tiếng Việt](vi-VN-Mechanics.md)

# Pages and pickup

## Where items go
Each survival page uses the three inventory rows above the hotbar. Two buttons leave 25 storage slots by default. The hotbar stays shared when you switch pages. Click a button to move one page. Shift-click to enter a page number. In Creative, double-click the button to open the prompt.

```text
 0  1  2  3  4  5  6  7  8
 9 10 11 12 13 14 15 16 17
 ◀ 19 20 21 22 23 24 25  ▶
```
The arrows occupy positions 18 and 26. To move the next button, empty position 17 and use `/setpageslot nextpage 17`. Use `/setpageslot reset` to restore the defaults.

## Jump directly
`inventory-settings.page-jump` accepts `auto`, `dialog`, `chat` or `disabled`. Auto uses a supported dialog or falls back to chat. Enter a number starting at 1 within 60 seconds. A nonnumeric chat message cancels the prompt and continues to normal chat. `/pagejump` handles a pending request.

## Pickup and death
Enable `advanced-pick-up-settings.enabled` to use additional page space for pickup. Test with a full active inventory and space on another page. The action bar accepts `%amount%`, `%itemName%`, `%page%` and `%slotNumber%`. Toggle sound and action bar independently.

`keep-inventory` and `keep-level` default to true under `inventory-settings`. With item retention off, grant `inventorypagesplus.keep.unopened`, `inventorypagesplus.keep.hotbar` or `inventorypagesplus.keep.all` to retain unopened pages, the hotbar or everything respectively.

---

[Configuration and page limits](Configuration.md) → · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)
