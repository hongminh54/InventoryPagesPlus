[Trang chủ](vi-VN-Home.md) · [English](Mechanics.md)

# Trang kho và nhặt đồ

## Vị trí vật phẩm
Mỗi trang túi đồ sử dụng ba hàng phía trên thanh truy cập nhanh. Hai nút chuyển trang để lại 25 ô chứa đồ theo mặc định. Thanh truy cập nhanh dùng chung giữa các trang. Nhấn nút để chuyển một trang, Shift + nhấn để nhập số trang. Trong Creative, nhấn đúp nút để mở hộp nhập.

```text
 0  1  2  3  4  5  6  7  8
 9 10 11 12 13 14 15 16 17
 ◀ 19 20 21 22 23 24 25  ▶
```
Hai nút ở vị trí 18 và 26. Để di chuyển nút trang sau, dọn trống ô 17 rồi dùng `/setpageslot nextpage 17`. Dùng `/setpageslot reset` để khôi phục vị trí mặc định.

## Nhảy đến trang
`inventory-settings.page-jump` nhận `auto`, `dialog`, `chat` hoặc `disabled`. Chế độ tự động ưu tiên hộp thoại và chuyển sang chat khi cần. Nhập số trang từ 1 trong 60 giây. Tin nhắn không phải số sẽ hủy yêu cầu và vẫn gửi ra chat. `/pagejump` xử lý yêu cầu đang chờ.

## Nhặt đồ và khi chết
Bật `advanced-pick-up-settings.enabled` để dùng chỗ trống ở trang khác khi nhặt đồ. Thử khi kho hiện tại đầy và trang khác còn chỗ. Thanh thông báo hỗ trợ `%amount%`, `%itemName%`, `%page%` và `%slotNumber%`. Có thể bật riêng âm thanh và thanh thông báo.

Trong `inventory-settings`, `keep-inventory` và `keep-level` mặc định bật. Khi tắt giữ đồ, cấp `inventorypagesplus.keep.unopened`, `inventorypagesplus.keep.hotbar` hoặc `inventorypagesplus.keep.all` để lần lượt giữ các trang chưa mở, thanh truy cập nhanh hoặc toàn bộ đồ.

---

[Cấu hình và giới hạn trang](vi-VN-Configuration.md) → · [Báo lỗi và góp ý](https://github.com/hongminh54/InventoryPagesPlus/issues)
