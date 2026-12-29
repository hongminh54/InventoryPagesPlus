[Trang chủ](vi-VN-Home.md) · [English](Protection-and-Invsee.md)

# Bảo vệ bằng PIN và invsee

## Tạo và kiểm tra PIN
Dùng tài khoản thường có `inventorypagesplus.protect` (mặc định được cấp). OP thường có `inventorypagesplus.protect.bypass`. Nếu server có hộp thoại, thử `/pageprotect set`. Có thể dùng trực tiếp các lệnh sau.
```text
/pageprotect set <pin> <confirm>
/pageprotect lock
/pageprotect status
/pageprotect <pin>
/pageprotect change <old> <new> <confirm>
/pageprotect remove <pin>
```
Theo mặc định PIN gồm 4–6 chữ số. Người chơi phải mở khóa lại sau khi đăng nhập. Nhập sai 5 lần sẽ bị khóa 300 giây. Đặt `protection.ban-seconds` thành 0 để tắt thời gian cấm. `protection.command-blacklist` nhận tên lệnh gốc. Thêm riêng từng bí danh. Tránh chia sẻ nhật ký lệnh có chứa PIN.

## Hỗ trợ người chơi
Dùng tài khoản trong game có `inventorypagesplus.protect.admin`. Lệnh `ban` buộc khóa kho, `unban` gỡ khóa quản trị và giữ PIN của người chơi. Dùng `set` để thay PIN. Lệnh `reset` xóa bảo vệ, kể cả PIN cũ.
```text
/pageprotect admin ban <tên người chơi> [reason]
/pageprotect admin unban <tên người chơi> [reason]
/pageprotect admin set <tên người chơi> <pin>
/pageprotect admin reset <tên người chơi>
```

## Xem và chỉnh sửa
Mở `/invsee <tên người chơi>`. Màn hình chính hiển thị trang và thanh truy cập nhanh. Menu đồ khác dẫn đến giáp, hai tay, dữ liệu Creative và rương Ender của người online. Chế độ offline dùng để xem. Muốn chỉnh sửa, mục tiêu phải online và đã mở khóa.

- `inventorypagesplus.invsee.take` cho phép lấy đồ trong túi đồ của người chơi khác. `inventorypagesplus.invsee.give` cho phép đặt đồ trong túi đồ của người chơi khác. `inventorypagesplus.invsee.admin` bao gồm cả hai thao tác.
- Trên Folia, mục tiêu có thể di chuyển hoặc đổi trang trước khi lệnh được xử lý. Kiểm tra lại menu sau khi cập nhật rồi mới thử lại. Chừa một ô trống để nhận đồ trả về. Giao dịch chờ nhận nằm trong `invsee-delivery/`.

---

[Lịch sử, sao chép và khôi phục](vi-VN-History.md) → · [Báo lỗi và góp ý](https://github.com/hongminh54/InventoryPagesPlus/issues)
