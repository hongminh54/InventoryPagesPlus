[Home](Home.md) · [Tiếng Việt](vi-VN-Storage.md)

# Storage, backups and recovery

## Choose a backend
- **H2** is the default for one server. The file is `database/h2Database.mv.db`. The default tables are `inventorydata` and `inventoryhistory`.
- **YAML** stores inventory files under `database/<name-length>/<uuid>.yml`. Offline name lookups may scan many files. Test lookup time with a realistic player count.
- **MYSQL** requires an existing database, a compatible JDBC driver and an account able to create, alter and use the tables. Set a distinct `history.server-id` on each server sharing history. Coordinate player transfers so two servers do not write the same inventory concurrently.

Merge these keys into the existing sections. Replace the sample credentials locally.
```yaml
database:
  type: MYSQL
  settings:
    mysql:
      database:
        host: localhost
        port: 3306
        name: inventorypagesplus
        user: ipp_server
        password: 'REPLACE_ME'
        table: inventorydata
        history-table: inventoryhistory
history:
  server-id: survival-1
```
**Changing `database.type` selects a different data source.** Migrate and validate records separately before switching. Restart the server. If initialization fails, fix the connection or schema error before allowing players to join.

## Backup and rollback
1. Autosave runs every 900 seconds by default. It updates the current records. History keeps earlier states. `/ipp backup` requests an export. Check the console, file size and archive contents. The exporter uses Windows-style paths in several places. Verify the output location on Linux.
2. For a complete backup, stop writes, stop the server and copy the plugin directory and world player data together. For MySQL, also take a database dump. Test the copy on a separate server with its own storage.
3. If a final write fails, check `recovery/<uuid>.yml`. Preserve a copy. After fixing the backend, reconnect on the same server, verify the contents and quit normally. A successful write removes the recovery file. If both writes failed, preserve player data and logs before attempting a rollback.

---

[AutoFix item rules](AutoFix.md) → · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)
