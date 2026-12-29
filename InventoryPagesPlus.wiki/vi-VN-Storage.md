[Trang chủ](vi-VN-Home.md) · [English](Storage.md)

# Lưu trữ, sao lưu và phục hồi

## Chọn nơi lưu
- **H2** mặc định cho một server. Tệp dữ liệu là `database/h2Database.mv.db`. Hai bảng mặc định là `inventorydata` và `inventoryhistory`.
- **YAML** lưu kho tại `database/<độ-dài-tên>/<uuid>.yml`. Tra cứu người offline có thể phải đọc nhiều tệp. Hãy đo thời gian với lượng người chơi thực tế.
- **MYSQL** cần database đã tạo, driver JDBC tương thích và tài khoản có quyền tạo, sửa và sử dụng bảng. Đặt `history.server-id` riêng cho mỗi server dùng chung lịch sử. Điều phối việc chuyển server để tránh hai nơi ghi cùng một kho đồng thời.

Ghép các khóa sau vào mục hiện có. Thay thông tin kết nối mẫu trên máy chủ.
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
**Đổi `database.type` sẽ chọn nguồn dữ liệu khác.** Cần di chuyển và kiểm tra bản ghi riêng trước khi chuyển. Khởi động lại server. Nếu khởi tạo lỗi, xử lý kết nối hoặc cấu trúc bảng trước khi cho người chơi vào.

## Sao lưu và quay lại bản cũ
1. Mặc định cứ 900 giây plugin tự ghi bản hiện tại. Lịch sử lưu các trạng thái trước đó. `/ipp backup` yêu cầu xuất dữ liệu. Kiểm tra console, kích thước và nội dung tệp. Một số đường dẫn xuất dùng dấu phân cách Windows nên cần kiểm tra vị trí tệp trên Linux.
2. Để sao lưu đầy đủ, dừng ghi, tắt server rồi sao chép cùng lúc thư mục plugin và dữ liệu người chơi của world. Với MySQL, xuất thêm bản sao database. Thử phục hồi trên server riêng dùng nơi lưu riêng.
3. Nếu lần ghi cuối thất bại, kiểm tra `recovery/<uuid>.yml` và giữ một bản sao. Sau khi sửa backend, vào lại đúng server, kiểm tra kho và thoát bình thường. Khi ghi thành công, plugin xóa tệp phục hồi. Nếu cả hai lần ghi đều lỗi, giữ dữ liệu người chơi và log trước khi quay lại bản cũ.

---

[Quy tắc thay đồ AutoFix](vi-VN-AutoFix.md) → · [Báo lỗi và góp ý](https://github.com/hongminh54/InventoryPagesPlus/issues)
