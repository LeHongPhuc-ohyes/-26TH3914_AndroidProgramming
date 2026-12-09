BÀI TH2_2 – HOÀN THIỆN ỨNG DỤNG TÍNH TỔNG 2 SỐ

Các tệp:
1. app/src/main/java/com/example/baitth2/MainActivity.java
   - Lấy dữ liệu từ hai EditText.
   - Kiểm tra dữ liệu rỗng.
   - Tính tổng và hiển thị kết quả.
   - Xử lý sự kiện bằng các hàm được gọi từ thuộc tính android:onClick.

2. app/src/main/res/layout/activity_main.xml
   - Giao diện gồm hai EditText, hai Button và một TextView.
   - Nút TÍNH TỔNG gọi hàm tinhTong.
   - Nút LÀM MỚI gọi hàm lamMoi.

CÁCH SỬ DỤNG:
- Chép MainActivity.java vào đúng thư mục package của dự án.
- Chép activity_main.xml vào app/src/main/res/layout/.
- Nếu package dự án của bạn khác com.example.baitth2, hãy sửa dòng package ở đầu MainActivity.java cho khớp.
- Đảm bảo Activity đang sử dụng layout activity_main.

LƯU Ý:
Ảnh đề bài được cung cấp mới thể hiện tên bài và yêu cầu tổng quát (thực hành điều khiển cơ bản,
dùng thuộc tính onClick của Button); chưa có giao diện mẫu hoặc tiêu chí chi tiết hơn.
Vì vậy bộ file này dùng giao diện tối giản phù hợp chức năng tính tổng hai số.
