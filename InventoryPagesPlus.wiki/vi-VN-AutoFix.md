[Trang chủ](vi-VN-Home.md) · [English](AutoFix.md)

# Quy tắc AutoFix

## Thay phần item cũ sang item mới
Ví dụ trong máy chủ, bạn đã sửa lại một vật phẩm cho phù cho các người chơi của mình và muốn áp dụng các thay đổi này lên vật phẩm cũ mà người chơi đang sở hữu. Chuẩn bị một bản vật phẩm cần thay, một bản đã được sửa đổi sẽ là vật phẩm đó sau khi thay. Sao lưu kho trước khi áp dụng quy tắc. Lưu thay đổi có thể kích hoạt quét người đang online.

1. Dùng `/ipp autofix` với quyền `inventorypagesplus.admin`. Mở menu thêm, đặt mẫu cũ và mới vào hai ô tương ứng rồi xác nhận.
2. Chỉnh quy tắc và bật đối chiếu mô tả nếu đó là dấu hiệu nhận biết phần thưởng. Kiểm tra bản xem trước. Với `autofix.allow-vanilla-rules: true`, thử cả vật phẩm thường cùng loại.
3. Thử `/ipp autofix force <người chơi>` trên tài khoản thường. Kiểm tra kho, rương Ender và các trang đã lưu. Quản trị viên và người có `inventorypagesplus.autofix.bypass` được bỏ qua cả khi quét thủ công.

## Phù phép và vận hành
Khi bật `autofix.toggle-enchant`, chọn cách xử lý cấp phù phép trùng nhau. `KEEP_HIGHER` giữ cấp cao hơn, `PLAYER_WINS` ưu tiên đồ người chơi và `TEMPLATE_WINS` ưu tiên mẫu mới. Thử vật phẩm có cấp phù phép khác nhau trên hai mẫu.

- `/ipp autofix reload` nạp lại cấu hình và quy tắc, mặc định từ `autofix-data.yml`. `/ipp autofix toggle` bật hoặc tắt tính năng.
- `/ipp autofix force` quét người đang online, mặc định một người mỗi tick. `/ipp autofix bypass [player]` bật hoặc tắt miễn quét tạm thời. Tắt quy tắc sẽ dừng các lần thay tiếp theo. Dùng bản sao lưu để hoàn tác các thay đổi trước đó.

---

[Menu, thông báo và biến hiển thị](vi-VN-GUI-Customization.md) → · [Báo lỗi và góp ý](https://github.com/hongminh54/InventoryPagesPlus/issues)
