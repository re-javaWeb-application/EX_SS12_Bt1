# Báo cáo bài 1
----------------------------
Phần 1 - Phân tích: Tại sao spring-boot-starter-web được gọi là một "Starter"? Nó giúp chúng ta không phải khai báo những thư viện nhỏ lẻ nào?

- Nó được gọi là 1 starter vì nó là 1 kho gồm các thư viện để hỗ trợ cho lập trình viên đỡ phải đi tìm từng thư viện nhỏ lẻ dễ bug
- Các thư viện nhỏ lẻ:
  - Spring MVC: Thư viện lõi để xây dựng ứng dụng web.
  - Tomcat (mặc định): Được tích hợp sẵn làm Web Server nhúng, giúp chạy ứng dụng ngay lập tức mà không cần cài đặt server riêng.
  - Jackson: Thư viện để xử lý, chuyển đổi dữ liệu JSON.
  - Spring Web: Cung cấp các tính năng web cốt lõi.
  - Spring Boot Starter: Các thư viện nền tảng khác để cấu hình tự động (auto-configuration).
