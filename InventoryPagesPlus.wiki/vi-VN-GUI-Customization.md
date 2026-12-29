[Trang chủ](vi-VN-Home.md) · [English](GUI-Customization.md)

# Menu, thông báo và biến hiển thị

## Các tệp trong `plugins/InventoryPagesPlus/`
- `languages/messages_en.yml` và `languages/messages_vi.yml` chứa phản hồi lệnh. Giữ tên khóa và các biến như `%player%`. Đổi `locale` trong `config.yml` để chọn ngôn ngữ.
- Trong `inventories/`, sửa `playerinventory.yml` cho nút trang và `historyinventory.yml` cho lịch sử. Bốn tệp `invsee*.yml` quản lý màn hình chính, trang bị khác, Creative và rương Ender. Ba tệp `autofix*.yml` quản lý danh sách, thêm và sửa.

## Thay nút trang trước
Sửa `items.prev` trong `playerinventory.yml`. Giữ các khóa còn lại. Vị trí nút lấy từ `config.yml`. Đặt mã màu trong dấu nháy để YAML đọc đúng.
```yaml
items:
  prev:
    type: material
    value: ARROW
    data: 0
    customModelData: 0
    name: '&#55ff00Trang trước (%previousPageNumber%)'
    lore:
      - '&fTrang %currentPage%/%maxPage%'
```
Dùng `material` với tên vật liệu, `playerhead` với tên người chơi hoặc `customhead` với chuỗi texture Base64. Sau `/ipp reload`, kiểm tra trang đầu, giữa và cuối. Thử vật liệu trên phiên bản server cũ nhất bạn hỗ trợ.

## Phạm vi biến
Biến phụ thuộc vào trường hiển thị. Dùng `%currentPage%` và `%maxPage%` cho nút trang, `%nextPageNumber%` cho nút trang sau và `%usedSlots%` trong mô tả nút. Giữ đúng chữ hoa, chữ thường.

PlaceholderAPI là tùy chọn. Trong mã nguồn hiện tại, expansion trả về `null` cho `%inventorypagesplus_page%` và `%inventorypagesplus_maxpage%`. Dùng các biến nội bộ phía trên để hiển thị số trang trong menu.

---

[Biên dịch và API cho lập trình viên](vi-VN-Developer-API.md) → · [Báo lỗi và góp ý](https://github.com/hongminh54/InventoryPagesPlus/issues)
