package me.cortezromeo.inventorypagesplus.support;

import me.cortezromeo.inventorypagesplus.InventoryPagesPlus;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/** Uses public Folia APIs when present on a regionized server. Legacy Spigot loads only the Bukkit branch. */
public final class ServerTasks {
    private static final Folia FOLIA = Folia.detect();

    private ServerTasks() {}

    public static boolean regionized() { return FOLIA != null; }

    public static boolean owns(Player player) {
        if (FOLIA == null) return Bukkit.isPrimaryThread();
        return player == null ? (boolean) call(FOLIA.isGlobal, null) : (boolean) call(FOLIA.owns, null, player);
    }

    public static void async(Runnable action) {
        Plugin plugin = InventoryPagesPlus.plugin;
        if (FOLIA == null) Bukkit.getScheduler().runTaskAsynchronously(plugin, action);
        else call(FOLIA.asyncNow, FOLIA.async, plugin, (Consumer<Object>) task -> action.run());
    }

    public static void next(Player owner, Runnable action) { later(owner, action, 1); }

    public static void later(Player owner, Runnable action, long delay) {
        Plugin plugin = InventoryPagesPlus.plugin;
        if (FOLIA == null) Bukkit.getScheduler().runTaskLater(plugin, action, delay);
        else if (owner == null) call(FOLIA.globalLater, FOLIA.global, plugin, (Consumer<Object>) task -> action.run(), delay);
        else call(FOLIA.entityExecute, call(FOLIA.entityScheduler, owner), plugin, action, null, delay);
    }

    public static <T> Consumer<T> callback(Player owner, Consumer<T> action) {
        return value -> dispatch(owner, () -> action.accept(value), () -> {});
    }

    public static void dispatch(Player owner, Runnable action, Runnable retired) {
        if (owns(owner)) { action.run(); return; }
        if (FOLIA == null || owner == null) { next(owner, action); return; }
        if (!(boolean) call(FOLIA.entityExecute, call(FOLIA.entityScheduler, owner), InventoryPagesPlus.plugin, action, retired, 1L))
            retired.run();
    }

    public static BukkitTask repeat(Runnable action, long delay, long period) {
        Plugin plugin = InventoryPagesPlus.plugin;
        if (FOLIA == null) return Bukkit.getScheduler().runTaskTimer(plugin, action, delay, period);
        Object scheduled = call(FOLIA.globalRepeat, FOLIA.global, plugin, (Consumer<Object>) task -> action.run(), delay, period);
        return new BukkitTask() {
            public int getTaskId() { return System.identityHashCode(scheduled); }
            public Plugin getOwner() { return plugin; }
            public boolean isSync() { return true; }
            public boolean isCancelled() { return (boolean) call(FOLIA.isCancelled, scheduled); }
            public void cancel() { call(FOLIA.cancel, scheduled); }
        };
    }

    private static Object call(Method method, Object receiver, Object... args) {
        try {
            return method.invoke(receiver, args);
        } catch (InvocationTargetException exception) {
            if (exception.getCause() instanceof RuntimeException cause) throw cause;
            throw new IllegalStateException(method.toString(), exception.getCause());
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException(method.toString(), exception);
        }
    }

    private static final class Folia {
        final Object global, async;
        final Method owns, isGlobal, globalLater, globalRepeat, asyncNow, entityExecute, entityScheduler, cancel, isCancelled;

        static Folia detect() {
            try {
                Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
            } catch (ClassNotFoundException legacy) { return null; }
            try { return new Folia(); }
            catch (ReflectiveOperationException failure) { throw new IllegalStateException("Unsupported Folia scheduler API", failure); }
        }

        Folia() throws ReflectiveOperationException {
            Method globalScheduler = Bukkit.class.getMethod("getGlobalRegionScheduler");
            Method asyncScheduler = Bukkit.class.getMethod("getAsyncScheduler");
            entityScheduler = Entity.class.getMethod("getScheduler");
            global = globalScheduler.invoke(null);
            async = asyncScheduler.invoke(null);
            owns = Bukkit.class.getMethod("isOwnedByCurrentRegion", Entity.class);
            isGlobal = Bukkit.class.getMethod("isGlobalTickThread");
            globalLater = globalScheduler.getReturnType().getMethod("runDelayed", Plugin.class, Consumer.class, long.class);
            globalRepeat = globalScheduler.getReturnType().getMethod("runAtFixedRate", Plugin.class, Consumer.class, long.class, long.class);
            asyncNow = asyncScheduler.getReturnType().getMethod("runNow", Plugin.class, Consumer.class);
            entityExecute = entityScheduler.getReturnType().getMethod("execute", Plugin.class, Runnable.class, Runnable.class, long.class);
            cancel = globalRepeat.getReturnType().getMethod("cancel");
            isCancelled = globalRepeat.getReturnType().getMethod("isCancelled");
        }
    }
}
