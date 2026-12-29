[Trang chủ](vi-VN-Home.md) · [English](Developer-API.md)

# Biên dịch và API cho lập trình viên

## Build từ thư mục gốc
Dùng JDK 25 và Maven cho profile MockBukkit 26.3 mặc định. Kiểm tra phiên bản Java do `mvn -v` in ra. Chạy các lệnh sau ở thư mục chứa `pom.xml` gốc.
```shell
mvn -v
mvn clean install
```
Maven lần lượt build `inventorypagesplus-api`, `inventorypagesplus-implement` và `inventorypagesplus-plugin`. Dùng JAR đã đóng gói thư viện trong `inventorypagesplus-plugin/target/`. Tệp bắt đầu bằng `original-` thiếu các thư viện đi kèm. Khi đổi phiên bản, đồng bộ version gốc và phần parent của ba module. Mỗi module kế thừa version của parent.

## Đọc trang của người chơi
Sau khi cài vào Maven local, thêm hai dependency này vào project của bạn và `depend: [InventoryPagesPlus]` trong `plugin.yml`. Điểm truy cập tĩnh nằm ở module plugin. Đặt cả hai artifact ở scope provided.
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
Đặt phương thức sau trong lớp đã import `me.cortezromeo.inventorypagesplus.InventoryPagesPlus` và `org.bukkit.entity.Player`. Gọi sau khi kho tải xong, trên luồng sở hữu người chơi.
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
`getMaxPage()` trả chỉ số đã lưu. `getEffectiveMaxPage()` tính cả quyền. Kiểm tra giá trị không giới hạn trước khi cộng một. Trên Folia, dùng entity scheduler của người chơi. Sao chép dữ liệu cần cho tác vụ nền trước khi rời luồng này.

---

[Cài đặt và chạy lần đầu](vi-VN-Home.md) → · [Báo lỗi và góp ý](https://github.com/hongminh54/InventoryPagesPlus/issues)
