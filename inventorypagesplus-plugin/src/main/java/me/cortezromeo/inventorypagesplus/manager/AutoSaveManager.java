package me.cortezromeo.inventorypagesplus.manager;

import me.cortezromeo.inventorypagesplus.Settings;
import me.cortezromeo.inventorypagesplus.task.AutoSaveTask;

public class AutoSaveManager {

    public static boolean autoSaveEnabled = false;
    private static AutoSaveTask autoSaveTask;

    public static void startAutoSave(int time) {
        if (!Settings.AUTO_SAVE_ENABLED || autoSaveTask != null)
            return;

        autoSaveTask = new AutoSaveTask(Math.max(1, time));
        autoSaveEnabled = true;
    }

    public static void stopAutoSave() {
        if (autoSaveTask == null)
            return;

        autoSaveTask.cancel();
        autoSaveTask = null;
        autoSaveEnabled = false;
    }

    public static void reloadTimeAutoSave() {
        stopAutoSave();
        startAutoSave(Settings.AUTO_SAVE_SECONDS);
    }

    public static boolean isAutoSaveEnabled() {
        return autoSaveEnabled;
    }

    public static void setAutoSaveEnabled(boolean b) {
        autoSaveEnabled = b;
    }

}
