package me.cortezromeo.inventorypagesplus.storage;

import me.cortezromeo.inventorypagesplus.InventoryPagesPlus;
import me.cortezromeo.inventorypagesplus.Settings;
import me.cortezromeo.inventorypagesplus.enums.DatabaseType;
import me.cortezromeo.inventorypagesplus.manager.DebugManager;
import me.cortezromeo.inventorypagesplus.support.ServerTasks;

import java.io.File;

public class PlayerInventoryDataStorage {

    public static String mySQLDatabaseName;
    public static String mySQLTableName;
    public static String mySQLUserName;
    public static String mySQLUserPassword;
    private static PlayerInventoryStorage STORAGE;
    private static final java.util.Map<String, PlayerInventory> pending = new java.util.LinkedHashMap<>();

    private static final java.util.Map<String, PlayerInventory> preloaded = new java.util.LinkedHashMap<>();

    public static synchronized void preload(String name, String uuid) {
        var loaded = (PlayerInventory) loadOfflinePlayerInventory(name, uuid);
        if (preloaded.size() >= 128) preloaded.remove(preloaded.keySet().iterator().next());
        preloaded.put(uuid, loaded);
    }

    private static File recoveryFile(String uuid) {
        return new File(InventoryPagesPlus.plugin.getDataFolder(), "recovery/" + java.util.UUID.fromString(uuid) + ".yml");
    }

    private static boolean draining;

    public static void queueAutosave(PlayerInventory snapshot) {
        synchronized (pending) {
            pending.put(snapshot.getPlayerUUID(), snapshot);
            if (draining) return;
            draining = true;
        }
        ServerTasks.async(PlayerInventoryDataStorage::flushAutosaves);
    }

    public static void flushAutosaves() {
        while (flushNextAutosave()) {
            // Let a quit supersede queued work between writes.
        }
    }

    private static synchronized boolean flushNextAutosave() {
        PlayerInventory snapshot;
        synchronized (pending) {
            if (pending.isEmpty()) {
                draining = false;
                return false;
            }
            snapshot = pending.remove(pending.keySet().iterator().next());
        }
        try {
            persist(snapshot);
        } catch (RuntimeException failure) {
            InventoryPagesPlus.plugin.getLogger().log(java.util.logging.Level.SEVERE,
                    "Autosave failed for " + snapshot.getPlayerUUID(), failure);
        }
        return true;
    }

    public static synchronized boolean persistBeforeClear(PlayerInventoryDatabase data) {
        data.saveCurrentPage();
        if (savePlayerInventoryDataChecked(data)) return true;
        File recovery = recoveryFile(data.getPlayerUUID());
        boolean saved = new PlayerInventoryDataYAMLStorage().writeFile(data, recovery);
        InventoryPagesPlus.plugin.getLogger().severe((saved ? "Inventory stored for recovery at " : "Unable to persist inventory at ") + recovery);
        return saved;
    }

    public static void init(DatabaseType databaseType) {
        File file = new File(InventoryPagesPlus.plugin.getDataFolder() + "/database/");
        if (!file.exists()) {
            file.mkdirs();
        }

        if (databaseType == DatabaseType.YAML) {
            STORAGE = new PlayerInventoryDataYAMLStorage();
        } else if (databaseType == DatabaseType.H2) {
            STORAGE = new PlayerInventoryDataH2Storage(Settings.DATABASE_SETTINGS_H2_FILE_NAME, Settings.DATABASE_SETTINGS_H2_TABLE);
        } else if (databaseType == DatabaseType.MYSQL) {
            String host = Settings.DATABASE_SETTINGS_MYSQL_HOST;
            String port = Settings.DATABASE_SETTINGS_MYSQL_PORT;
            mySQLDatabaseName = Settings.DATABASE_SETTINGS_MYSQL_NAME;
            mySQLTableName = Settings.DATABASE_SETTINGS_MYSQL_TABLE;
            mySQLUserName = Settings.DATABASE_SETTINGS_MYSQL_USER;
            mySQLUserPassword = Settings.DATABASE_SETTINGS_MYSQL_PASSWORD;
            try {
                STORAGE = new PlayerInventoryDataMySQLStorage(host, port, mySQLDatabaseName, mySQLTableName, mySQLUserName, mySQLUserPassword);
            } catch (Exception exception) {
                throw new IllegalStateException("Cannot initialize configured MySQL storage", exception);
            }
        }
        DebugManager.debug("LOADING DATABASE", "Loaded " + InventoryPagesPlus.databaseType + " database.");
    }

    public static boolean hasData(String playerName) {
        return PlayerInventoryDataStorage.STORAGE.hasDataPlayerName(playerName);
    }

    public static String getPlayerUUIDFromData(String playerName, boolean naturalCheck) {
        return PlayerInventoryDataStorage.STORAGE.getUUIDFromData(playerName, naturalCheck);
    }

    public static synchronized PlayerInventoryDatabase getPlayerInventoryData(String playerName) {
        String uuid = getPlayerUUIDFromData(playerName, true);
        PlayerInventory prepared = preloaded.remove(uuid);
        var player = org.bukkit.Bukkit.getPlayerExact(playerName);
        if (prepared != null && player != null) {
            prepared.attach(player);
            return prepared;
        }
        if (uuid != null && recoveryFile(uuid).isFile())
            return new PlayerInventoryDataYAMLStorage().fromFile(recoveryFile(uuid), playerName, uuid);
        return STORAGE.getData(playerName);
    }

    public static void savePlayerInventoryData(PlayerInventoryDatabase data) {
        savePlayerInventoryDataChecked(data);
    }

    public static synchronized boolean savePlayerInventoryDataChecked(PlayerInventoryDatabase data) {
        synchronized (pending) {
            pending.remove(data.getPlayerUUID());
        }
        return persist(data);
    }

    private static boolean persist(PlayerInventoryDatabase data) {
        preloaded.remove(data.getPlayerUUID());
        File recovery = recoveryFile(data.getPlayerUUID());
        if (recovery.exists() && !new PlayerInventoryDataYAMLStorage().writeFile(data, recovery))
            return false;
        if (!writePrimary(data)) return false;
        if (recovery.exists() && !recovery.delete())
            InventoryPagesPlus.plugin.getLogger().warning("Could not remove committed recovery file " + recovery);
        return true;
    }

    private static boolean writePrimary(PlayerInventoryDatabase data) {
        PlayerInventoryStorage storage = STORAGE;
        if (storage instanceof PlayerInventoryDataH2Storage)
            return ((PlayerInventoryDataH2Storage) storage).saveDataChecked(data);
        if (storage instanceof PlayerInventoryDataMySQLStorage)
            return ((PlayerInventoryDataMySQLStorage) storage).saveDataChecked(data);
        if (storage instanceof PlayerInventoryDataYAMLStorage)
            return ((PlayerInventoryDataYAMLStorage) storage).saveDataChecked(data);
        InventoryPagesPlus.plugin.getLogger().warning("Cannot save inventory: unsupported storage backend.");
        return false;
    }

    public static PlayerInventoryDatabase loadOfflinePlayerInventory(String name, String uuid) {
        File recovery = recoveryFile(uuid);
        if (recovery.isFile())
            return new PlayerInventoryDataYAMLStorage().fromFile(recovery, name, uuid, null);
        PlayerInventoryStorage storage = STORAGE;
        if (storage instanceof PlayerInventoryDataH2Storage)
            return ((PlayerInventoryDataH2Storage) storage).fromH2(name, uuid, null);
        if (storage instanceof PlayerInventoryDataMySQLStorage)
            return ((PlayerInventoryDataMySQLStorage) storage).fromMySQL(name, uuid, null);
        if (storage instanceof PlayerInventoryDataYAMLStorage)
            return ((PlayerInventoryDataYAMLStorage) storage).loadOffline(name, uuid);
        InventoryPagesPlus.plugin.getLogger().warning("Cannot load offline inventory: unsupported storage backend.");
        return null;
    }

    public static synchronized void disable() {
        preloaded.clear();
        synchronized (pending) {
            pending.clear();
            draining = false;
        }
        if (STORAGE != null) {
            STORAGE.disable();
            STORAGE = null;
        }
    }

}
