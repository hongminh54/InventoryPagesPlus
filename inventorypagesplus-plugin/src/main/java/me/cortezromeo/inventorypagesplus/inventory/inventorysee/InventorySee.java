package me.cortezromeo.inventorypagesplus.inventory.inventorysee;

import me.cortezromeo.inventorypagesplus.InventoryPagesPlus;
import me.cortezromeo.inventorypagesplus.Settings;
import me.cortezromeo.inventorypagesplus.inventory.CustomInventoryBase;
import me.cortezromeo.inventorypagesplus.inventory.PlayerPageInventory;
import me.cortezromeo.inventorypagesplus.manager.PageLimitManager;
import me.cortezromeo.inventorypagesplus.storage.PlayerInventoryDatabase;
import me.cortezromeo.inventorypagesplus.support.ServerTasks;
import me.cortezromeo.inventorypagesplus.storage.PlayerInventory;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public abstract class InventorySee extends CustomInventoryBase {

    protected String targetName;
    protected String targetUUID;
    protected volatile int page;

    public InventorySee(Player owner) {
        super(owner);
    }

    protected boolean online;
    protected ItemStack[] hotbar = new ItemStack[9], equipment = new ItemStack[6], ender = new ItemStack[27];
    private PlayerInventoryDatabase displayed;
    private int refresh;

    protected abstract void addTargetItems();

    @Override
    public void open() {
        int request = ++refresh;
        Inventory previous = owner.getOpenInventory().getTopInventory();
        Player target = Bukkit.getPlayer(UUID.fromString(targetUUID));
        ServerTasks.dispatch(target, () -> {
            var current = InventoryPagesPlus.getDatabaseManager().getPlayerInventoryDatabase(UUID.fromString(targetUUID));
            if (!(current instanceof PlayerInventory data)) return;
            if (target != null && data.getPlayer() != target) return;
            if (target != null) data.saveCurrentPage();
            var snapshot = data.detachedCopy();
            ItemStack[] bar = new ItemStack[9], worn = new ItemStack[6], chest = new ItemStack[27];
            if (target != null) {
                var contents = target.getInventory();
                for (int slot = 0; slot < bar.length; slot++) bar[slot] = copy(contents.getItem(slot));
                worn = new ItemStack[]{copy(contents.getHelmet()), copy(contents.getChestplate()), copy(contents.getLeggings()),
                        copy(contents.getBoots()), copy(contents.getItemInMainHand()), copy(contents.getItemInOffHand())};
                for (int slot = 0; slot < chest.length; slot++) chest[slot] = copy(target.getEnderChest().getItem(slot));
            }
            ItemStack[] armor = worn;
            ServerTasks.dispatch(owner, () -> {
                if (refresh != request || !owner.isOnline() || owner.getOpenInventory().getTopInventory() != previous) return;
                displayed = snapshot;
                online = target != null;
                hotbar = bar;
                equipment = armor;
                ender = chest;
                if (inventory == null) super.open();
                else setMenuItems();
                addTargetItems();
                ServerTasks.later(owner, () -> {
                    if (refresh == request && owner.getOpenInventory().getTopInventory() == inventory) open();
                }, 20L);
            }, () -> {});
        }, () -> {});
    }

    private static ItemStack copy(ItemStack item) {
        return item == null ? null : item.clone();
    }

    /**
     * Edit intervention for viewers with the take/give permissions: clicking an editable
     * slot pulls the whole stack into the viewer's inventory, a click while holding a
     * cursor item places or swaps it into the target, and shift-clicking one's own item
     * pushes that stack into the target's storage. Returns true when the click was used.
     */
    protected boolean handleIntervention(InventoryClickEvent event, Player viewer) {
        Player target = Bukkit.getPlayer(UUID.fromString(targetUUID));
        if (target != null && !ServerTasks.owns(target))
            return handleRemoteIntervention(event, viewer, target);
        boolean editable = target != null && !liveData().isProtectionLocked();

        if (event.getClickedInventory() == viewer.getInventory()) {
            // A vanilla shift-click would drop the stack into the mirror, which the next
            // refresh wipes, so this branch always consumes the click itself.
            if (!event.isShiftClick())
                return false;
            event.setCancelled(true);
            ItemStack moving = InventoryPagesPlus.nms.getItemStack(event.getCurrentItem());
            if (!editable || moving == null || !canIntervene(viewer, false, true)
                    || InventoryPagesPlus.nms.getCustomData(moving).equals(PlayerPageInventory.itemCustomData))
                return true;
            Inventory storage = interventionStorage(target);
            if (storage != null)
                event.setCurrentItem(mergeLeftover(storage.addItem(moving).values()));
            return true;
        }

        if (!editable || event.getClickedInventory() != getInventory())
            return false;

        int viewSlot = event.getSlot();
        if (!isEditableSlot(target, viewSlot))
            return false;

        ItemStack slotItem = InventoryPagesPlus.nms.getItemStack(getTargetSlotItem(target, viewSlot));
        InventoryAction action = event.getAction();

        if (event.isShiftClick() || action == InventoryAction.PICKUP_ALL || action == InventoryAction.PICKUP_HALF
                || action == InventoryAction.PICKUP_ONE) {
            if (slotItem == null || !canIntervene(viewer, true, false))
                return false;
            Map<Integer, ItemStack> leftover = viewer.getInventory().addItem(slotItem);
            ItemStack remaining = mergeLeftover(leftover.values());
            setTargetSlotItem(target, viewSlot, remaining);
            inventory.setItem(viewSlot, InventoryPagesPlus.nms.getItemStack(remaining));
            return true;
        }

        // Only a filled cursor on a plain click edits, so number-key and drop actions stay inert.
        ItemStack cursor = event.getCursor();
        boolean placeClick = cursor != null && cursor.getType() != Material.AIR
                && (action == InventoryAction.SWAP_WITH_CURSOR || action == InventoryAction.PLACE_ALL
                || action == InventoryAction.PLACE_SOME || action == InventoryAction.PLACE_ONE);
        if (!placeClick || !canIntervene(viewer, slotItem != null, true))
            return false;

        setTargetSlotItem(target, viewSlot, InventoryPagesPlus.nms.getItemStack(cursor));
        inventory.setItem(viewSlot, cursor);
        event.setCursor(slotItem);
        viewer.updateInventory();
        return true;
    }

    protected boolean showsEditableSlot(int slot) { return false; }

    private boolean handleRemoteIntervention(InventoryClickEvent event, Player viewer, Player target) {
        boolean push = event.getClickedInventory() == viewer.getInventory() && event.isShiftClick();
        int slot = event.getSlot();
        if (!push && (event.getClickedInventory() != inventory || !showsEditableSlot(slot))) return false;
        event.setCancelled(true);
        boolean take = !push && (event.isShiftClick() || event.getAction() == InventoryAction.PICKUP_ALL
                || event.getAction() == InventoryAction.PICKUP_HALF || event.getAction() == InventoryAction.PICKUP_ONE);
        boolean place = !push && (event.getAction() == InventoryAction.SWAP_WITH_CURSOR
                || event.getAction() == InventoryAction.PLACE_ALL || event.getAction() == InventoryAction.PLACE_ONE
                || event.getAction() == InventoryAction.PLACE_SOME);
        if (!push && !take && !place) return true;
        ItemStack expected = push ? null : copy(inventory.getItem(slot));
        ItemStack offered = push ? copy(event.getCurrentItem()) : place ? copy(event.getCursor()) : null;
        if ((!take && (offered == null || offered.getType().isAir())) || (take && expected == null)
                || !canIntervene(viewer, expected != null, offered != null)) return true;
        if (offered != null && PlayerPageInventory.itemCustomData.equals(InventoryPagesPlus.nms.getCustomData(offered))) return true;
        UUID viewerId = viewer.getUniqueId();
        InvseeDelivery.deliver(viewer);
        if (!InvseeDelivery.begin(viewerId, offered)) return true;
        if (push) event.setCurrentItem(null);
        else if (place) event.setCursor(null);
        int requestedPage = page, observedCurrentPage = displayed.getCurrentPage();
        Runnable complete = () -> {
            InvseeDelivery.release(viewerId);
            ServerTasks.dispatch(viewer, () -> InvseeDelivery.deliver(viewer), () -> {});
        };
        ServerTasks.dispatch(target, () -> {
            try {
                PlayerInventoryDatabase live = liveData();
                if (!target.isOnline() || live == null || live.getPlayer() != target || live.isProtectionLocked()
                        || requestedPage != page || observedCurrentPage != live.getCurrentPage()) return;
                if (push) {
                    Inventory storage = interventionStorage(target);
                    if (storage == null) return;
                    ItemStack[] before = java.util.Arrays.stream(storage.getStorageContents())
                            .map(InventorySee::copy).toArray(ItemStack[]::new);
                    ItemStack remainder = mergeLeftover(storage.addItem(copy(offered)).values());
                    if (!InvseeDelivery.replace(viewerId, remainder)) storage.setStorageContents(before);
                } else if (isEditableSlot(target, slot) && java.util.Objects.equals(expected, getTargetSlotItem(target, slot))) {
                    if (InvseeDelivery.replace(viewerId, expected))
                        setTargetSlotItem(target, slot, copy(offered));
                }
            } finally {
                complete.run();
            }
        }, complete);
        return true;
    }

    protected Inventory interventionStorage(Player target) {
        return null;
    }

    private boolean canIntervene(Player viewer, boolean takesOut, boolean putsIn) {
        if (viewer.hasPermission(Settings.INVSEE_PERMISSION_ADMIN))
            return true;
        if (takesOut && !viewer.hasPermission(Settings.INVSEE_PERMISSION_TAKE))
            return false;
        return !putsIn || viewer.hasPermission(Settings.INVSEE_PERMISSION_GIVE);
    }

    private ItemStack mergeLeftover(Iterable<ItemStack> leftover) {
        ItemStack merged = null;
        for (ItemStack stack : leftover) {
            if (merged == null)
                merged = stack;
            else
                merged.setAmount(merged.getAmount() + stack.getAmount());
        }
        return merged;
    }

    protected boolean isEditableSlot(Player target, int viewSlot) {
        return false;
    }

    protected ItemStack getTargetSlotItem(Player target, int viewSlot) {
        return null;
    }

    protected void setTargetSlotItem(Player target, int viewSlot, ItemStack item) {
    }

    public PlayerInventoryDatabase getTargetInventoryDatabase() { return displayed; }

    protected PlayerInventoryDatabase liveData() {
        return InventoryPagesPlus.getDatabaseManager().getPlayerInventoryDatabase(UUID.fromString(targetUUID));
    }

    public String getTargetName() {
        return targetName;
    }

    public String getTargetUUID() {
        return targetUUID;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void addPage(int page) {
        this.page = this.page + 1;
    }

    public void removePage(int page) {
        this.page = this.page - 1;
    }

    @Override
    public void handleMenu(InventoryClickEvent event) {
        if (handleIntervention(event, (Player) event.getWhoClicked()))
            return;

        ItemStack clickedItem = event.getCurrentItem();
        if (clickedItem == null || clickedItem.getType() == Material.AIR)
            return;

        String customData = InventoryPagesPlus.nms.getCustomData(clickedItem);
        if (customData.equals("close")) {
            getOwner().closeInventory();
        } else if (customData.equals("otherItemsInventory")) {
            new InventorySeeOtherItems(getOwner(), getTargetName(), getTargetUUID(), getPage()).open();
        } else if (customData.equals("invseeMainInventory")) {
            new InventorySeeMain(getOwner(), getTargetName(), getTargetUUID(), getPage()).open();
        } else if (customData.equals("creativeInventory")) {
            new InventorySeeCreative(getOwner(), getTargetName(), getTargetUUID(), getPage()).open();
        } else if (customData.equals("enderChestInventory")) {
            new InventorySeeEnderChest(getOwner(), getTargetName(), getTargetUUID(), getPage()).open();
        }
    }

    public @NotNull ItemStack addPlaceholders(ItemStack itemStack) {
        ItemStack modItem = new ItemStack(itemStack);
        ItemMeta itemMeta = modItem.getItemMeta();
        itemMeta.setDisplayName(modItem.getItemMeta().getDisplayName().replace("%player%", getTargetInventoryDatabase().getPlayerName()));

        List<String> itemLores = modItem.getItemMeta().getLore();
        for (int itemLore = 0; itemLore < itemLores.size(); itemLore++) {
            String lore = itemLores.get(itemLore).replace("%player%", getTargetInventoryDatabase().getPlayerName());
            lore = lore.replace("%totalpages%", PageLimitManager.formatMaxPage(getTargetInventoryDatabase().getEffectiveMaxPage()))
                    .replace("%currentviewingpage%", String.valueOf(getTargetInventoryDatabase().getCurrentPage()))
                    .replace("%creativeusedslots%", String.valueOf(getTargetInventoryDatabase().getUsedSlotCreative()))
                    .replace("%enderchestusedslots%", String.valueOf(getUsedSlotEnderChest()))
                    .replace("%nextpageslotnumber%", String.valueOf(getTargetInventoryDatabase().getNextItemPos()))
                    .replace("%previouspageslotnumber%", String.valueOf(getTargetInventoryDatabase().getPrevItemPos()));
            itemLores.set(itemLore, lore);
        }
        itemMeta.setLore(itemLores);
        modItem.setItemMeta(itemMeta);
        return modItem;
    }

    private int getUsedSlotEnderChest() {
        int used = 0;
        for (ItemStack item : ender) if (item != null) used++;
        return used;
    }
}
