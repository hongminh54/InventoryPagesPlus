[Trang chủ](vi-VN-Home.md) · [English](Configuration.md)

# Cấu hình và giới hạn trang

## Cấp số trang cho VIP
Sửa mục hiện có trong `config.yml`. Ví dụ sau dùng hạng VIP có sẵn và thêm một hạng có độ ưu tiên cao hơn.
```yaml
page-permissions:
  default-max-page: 3
  unlimited-label: '&#55ff00∞'
  ranks:
    vip:
      max-page: 5
      priority: 1
    builder:
      max-page: 8
      priority: 10
```
Chạy `/ipp reload`. Nếu dùng LuckPerms, chạy `/lp group vip permission set inventorypagesplus.slotpage.vip true`. Kiểm tra bằng thành viên nhóm. Để cấp trực tiếp bằng số, dùng `/lp user <tên người chơi> permission set inventorypagesplus.slotpage.6 true`.

## Cách chọn giới hạn
1. Người chơi có OP hoặc có `inventorypagesplus.admin` sẽ mặc định là có số trang túi đồ vô hạn. Trang sẽ được được tạo khi cần.
2. Hạng có độ ưu tiên cao nhất được xét trước quyền số. Có VIP và `slotpage.6` thì giới hạn theo quyền là **5**. Có VIP và builder thì là **8**.
3. Nếu không có hạng, lấy quyền số lớn nhất được cấp. Nếu thiếu cả hai, mặc định là 3.
4. Plugin lấy mức lớn hơn giữa dữ liệu đã lưu và quyền. Hạng tính tổng số trang từ 1. Database lưu chỉ số trang cuối từ 0. `/ipp setmaxpage <tên người chơi> 4` lưu quyền truy cập đến trang **5**. Quyền cao hơn vẫn có thể mở thêm trang.

## Thiết lập kho
- `max-page-default: 1` khởi tạo hai trang cho hồ sơ mới trước khi xét quyền. Đổi giá trị này chỉ tác động đến hồ sơ mới.
- `skip-slots: [-1]` tắt việc bỏ qua ô. Dùng `[0, 8]` để dành hai ô cho plugin khác. Di chuyển đồ trước và đặt cả hai nút chuyển trang ngoài các ô này.
- `focus-using-default-item-position: true` cố định vị trí nút theo server. `use-saved-current-page: true` mở lại trang gần nhất. `use-creative-inventory: true` tách kho Creative sau khi khởi động lại.

---

[Lệnh và phân quyền](vi-VN-Commands-and-Permissions.md) → · [Báo lỗi và góp ý](https://github.com/hongminh54/InventoryPagesPlus/issues)
