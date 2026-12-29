[Home](Home.md) · [Tiếng Việt](vi-VN-Developer-API.md)

# Build and developer API

## Build from the root
Use JDK 25 and Maven for the default MockBukkit 26.3 profile. Confirm the Java version printed by `mvn -v`. Run the following in the directory containing the parent `pom.xml`.
```shell
mvn -v
mvn clean install
```
The reactor builds `inventorypagesplus-api`, `inventorypagesplus-implement` and `inventorypagesplus-plugin`. Deploy the shaded JAR in `inventorypagesplus-plugin/target/`. The `original-` file lacks bundled dependencies. For a version change, keep the root version and all three parent references in sync. Each child inherits its artifact version.

## Read a player's page
After the local install, add these dependencies in your plugin's Maven project and `depend: [InventoryPagesPlus]` in its `plugin.yml`. The static entry point belongs to the plugin module. Keep both artifacts in provided scope.
```xml
<dependencies>
  <dependency>
    <groupId>me.cortezromeo</groupId>
    <artifactId>inventorypagesplus-plugin</artifactId>
    <version>2.0</version>
    <scope>provided</scope>
  </dependency>
  <dependency>
    <groupId>me.cortezromeo</groupId>
    <artifactId>inventorypagesplus-api</artifactId>
    <version>2.0</version>
    <scope>provided</scope>
  </dependency>
</dependencies>
```
Use this method inside a class that imports `me.cortezromeo.inventorypagesplus.InventoryPagesPlus` and `org.bukkit.entity.Player`. Call it after the inventory has loaded, on the player's owning thread.
```java
public static String pageLabel(Player player) {
    var data = InventoryPagesPlus.getDatabaseManager()
            .getPlayerInventoryDatabase(player.getUniqueId());
    if (data == null) return "—";
    int last = data.getEffectiveMaxPage();
    String total = last == Integer.MAX_VALUE ? "∞" : Integer.toString(last + 1);
    return (data.getCurrentPage() + 1) + "/" + total;
}
```
`getMaxPage()` returns the stored index. `getEffectiveMaxPage()` includes permissions. Check the unlimited sentinel before adding one. On Folia, run player operations on the entity scheduler. Copy any data needed by background tasks before leaving that thread.

---

[Installation and first run](Home.md) → · [Report an issue](https://github.com/hongminh54/InventoryPagesPlus/issues)
