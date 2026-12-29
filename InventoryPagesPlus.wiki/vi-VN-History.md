[Trang chủ](vi-VN-Home.md) · [English](History.md)

# Lịch sử, sao chép và khôi phục

## Tìm vật phẩm bị mất
1. Chạy `/invhistory save <tên người chơi>` khi người chơi cần save online. Chờ thông báo thành công để có bản chụp hiện tại trước khi can thiệp.
2. Mở `/invhistory <tên người chơi> 29-12-2026 2` để xem trang 2 của ngày đó. Dùng `/invhistory <tên người chơi> 2` để mở trang 2 mà không lọc ngày. Mặc định dùng `dd-MM-yyyy` và múi giờ `Asia/Ho_Chi_Minh`.
3. Dùng nút ngày để chọn ngày, nút thay đổi để duyệt các bản chụp và nút trang để xem từng trang trong bản ghi. Đối chiếu với kho hiện tại trước khi trả đồ.

## Sao chép hoặc khôi phục trang
**Sao chép** mặc định bật. Khi có `inventorypagesplus.history.restore`, nhấn vào vật phẩm cần lấy trong trong bản chụp để sao chép vào kho của mình. Bản ghi vẫn còn nên nhấn lại có thể tạo thêm bản sao. 

**Khôi phục** mặc định tắt. Bật `history.restore.enabled` rồi nạp lại. Yêu cầu người chơi online mở khóa và tạm ngừng di chuyển đồ. Chọn nút khôi phục. Plugin lưu bản dự phòng trước và kiểm tra thay đổi. Thao tác thay toàn bộ trang đã lưu và chọn lại trang cũ. Kho Creative được áp dụng khi có dữ liệu. Giáp, tay phụ và thanh truy cập nhanh chỉ hỗ trợ xem và sao chép.

## Thời gian lưu
- `history.snapshot.interval-seconds: 3600` chụp mỗi giờ, mỗi tick một người. Đặt 0 để tắt chụp định kỳ. Có công tắc riêng khi vào, thoát, tắt plugin và trước khi xóa.
- `history.retention.months` nhận 1–3 tháng theo lịch. Mặc định `ZIP` kiểm tra tệp nén trong `history-archives/` trước khi xóa bản ghi. `DELETE` xóa trực tiếp. GUI chỉ hiển thị bản ghi còn hoạt động. Tệp nén mặc định được giữ 12 tháng. Đặt 0 để giữ vô thời hạn.
- Theo mặc định, hàng đợi cho phép 64 tác vụ chờ và mỗi bản ghi tối đa 8 MB. Xem cảnh báo trong console nếu bản ghi bị từ chối. Khởi động lại sau khi đổi dung lượng hàng đợi.

---

[Lưu trữ, sao lưu và phục hồi](vi-VN-Storage.md) → · [Báo lỗi và góp ý](https://github.com/hongminh54/InventoryPagesPlus/issues)
