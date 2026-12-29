[Trang chủ](vi-VN-Home.md) · [English](Commands-and-Permissions.md)

# Lệnh và phân quyền

Dùng `/ipp` thay cho `/inventorypagesplus`. Thêm tiền tố `inventorypagesplus.` vào từng quyền bên dưới. Ví dụ, `clear.others` là `inventorypagesplus.clear.others`. Ngoặc nhọn chỉ tham số bắt buộc và ngoặc vuông chỉ tham số tùy chọn.

Lệnh | Quyền | Tác dụng
---|---|---
`/ipp reload` | `admin` | Nạp lại cấu hình, thông báo, menu và kho người đang online.
`/ipp backup` | `admin` | Yêu cầu xuất dữ liệu. Cần kiểm tra tệp kết quả.
`/ipp setmaxpage <player> <index>` | `admin` | Đặt chỉ số trang cuối cho người đang online.
`/ipp addmaxpage <player> <n>` | `admin` | Tăng giới hạn đã lưu.
`/ipp removemaxpage <player> <n>` | `admin` | Giảm giới hạn đã lưu.
`/setpageslot nextpage <slot>` | `setpageslot` | Chuyển nút trang sau đến ô trống (0–26).
`/setpageslot prevpage <slot>` | `setpageslot` | Chuyển nút trang trước.
`/setpageslot reset` | `setpageslot` | Đặt lại vị trí hai nút.
`/clear [player]` | `clear` / `clear.others` | Xóa trang hiện tại. Người online còn mất đồ trên thanh truy cập nhanh, giáp và tay phụ.
`/clearall [player]` | `clearall` / `clearall.others` | Xóa mọi trang sinh tồn hoặc kho Creative riêng khi ở chế độ Creative.
`/invsee <player>` | `admin` + `invsee` | Xem kho người khác. Cần thêm `invsee.offline` khi mục tiêu offline.
`/pageprotect` | `protect` | Menu PIN hoặc trợ giúp. Tên khác là `/baove`.
`/invhistory <player> [date] [page]` | `history` | Xem lịch sử. Tên khác là `/pagehistory`.
`/invhistory save [player]` | `history` + `history.save` | Bỏ tên để lưu tất cả người đang online.
`/ipp autofix` | `admin` | Quản lý quy tắc thay thế vật phẩm.

`admin` cũng cho phép xóa đồ và di chuyển nút. Với lịch sử, thêm `history.others` để xem hoặc lưu người khác, kể cả lưu hàng loạt. Chỉ cấp `history.restore` cho người được phép sao chép hoặc khôi phục đồ.

**Trước khi xóa**, xác nhận người chơi và lưu bản chụp. Nếu lệnh `/clear` bị trùng, dùng `/inventorypagesplus:clear`. Lệnh xóa mọi trang là `/clearall`. Trong `/clear all`, plugin hiểu `all` là tên người chơi.

---

[Bảo vệ bằng PIN và invsee](vi-VN-Protection-and-Invsee.md) → · [Báo lỗi và góp ý](https://github.com/hongminh54/InventoryPagesPlus/issues)
