[Trang chủ](vi-VN-Home.md) · [English](Home.md)

# Cài đặt và chạy lần đầu

1. [Trang kho và nhặt đồ](vi-VN-Mechanics.md)
2. [Cấu hình và giới hạn trang](vi-VN-Configuration.md)
3. [Lệnh và phân quyền](vi-VN-Commands-and-Permissions.md)
4. [Bảo vệ bằng PIN và invsee](vi-VN-Protection-and-Invsee.md)
5. [Lịch sử, sao chép và khôi phục](vi-VN-History.md)
6. [Lưu trữ, sao lưu và phục hồi](vi-VN-Storage.md)
7. [Quy tắc thay đồ AutoFix](vi-VN-AutoFix.md)
8. [Menu, thông báo và biến hiển thị](vi-VN-GUI-Customization.md)
9. [Biên dịch và API cho lập trình viên](vi-VN-Developer-API.md)

## Cài đặt hoặc nâng cấp
1. Dừng server. Nếu nâng cấp, sao lưu cùng lúc thư mục plugin, dữ liệu người chơi trong world và database ngoài. Giữ JAR cũ để có thể quay lại.
2. Đặt một bản `inventorypagesplus-plugin-2.0.jar` vào `plugins/`. Chuyển JAR cũ ra ngoài thư mục đó. Khởi động và xem console có lỗi lưu trữ hay không.
3. Mở `plugins/InventoryPagesPlus/config.yml`. Chọn `locale: vi` cho tiếng Việt (mặc định) hoặc `locale: en` cho tiếng Anh. Dùng `/ipp reload` sau khi sửa thông báo. Khởi động lại sau khi đổi nơi lưu dữ liệu hoặc kho Creative.

## Kiểm tra bằng tài khoản thường
Dùng tài khoản không có OP hoặc quyền `inventorypagesplus.admin`. Đặt một vật phẩm đã đổi tên ở trang 1, chuyển sang trang 2 rồi quay lại. Kiểm tra tên, số lượng và vị trí. Thoát ở trang 2, đăng nhập lại rồi thử khởi động lại server. Với cấu hình mặc định, bạn sẽ trở lại trang 2 và thấy vật phẩm cũ ở trang 1.

## Tương thích
Plugin dùng bytecode Java 16. Hãy dùng phiên bản Java mà server yêu cầu. Đã kiểm tra khởi động Paper 1.16.5 với Java 16, Paper 26.3 và 26.4.1 với Java 25, cùng thao tác chuyển đồ giữa hai region trên Folia 26.3. Các lần kiểm tra này dùng bản 1.3 trước khi đổi version. Với 2.0, nên thử đúng bản server và bộ plugin của bạn trên bản sao trước.

---

[Trang kho và nhặt đồ](vi-VN-Mechanics.md) → · [Báo lỗi và góp ý](https://github.com/hongminh54/InventoryPagesPlus/issues)
