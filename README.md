
---

# SRS: HỆ THỐNG QUẢN LÝ TIỀN ĐIỆN (ELECTRICITY BILLING SYSTEM)

## 1. TỔNG QUAN HỆ THỐNG
Hệ thống cho phép quản lý các định mức giá điện bậc thang, ghi nhận số điện tiêu thụ của người dùng và tự động tính toán hóa đơn dựa trên biểu giá cấu hình. Hệ thống có phân quyền giữa Người dùng (User) và Thợ điện (Electrician).

## 2. CÁC TÁC NHÂN (ACTORS)
1.  **Admin (Quản trị viên):** Quản lý cấu hình giá bậc thang (Level 1).
2.  **Thợ điện (Electrician):** Nhập số điện cho khách hàng (Level 2).
3.  **Người dùng (Consumer):** Xem lịch sử tiêu thụ và hóa đơn của chính mình (Level 2).

---

## 3. YÊU CẦU CHỨC NĂNG (FUNCTIONAL REQUIREMENTS)

### GIAI ĐOẠN 1: LEVEL 1 - KHỞI ĐỘNG (Tuần 1 & Tuần 2)
**3.1. Quản lý cấu hình giá bậc thang (Pricing Configuration)**
*   API cho phép thêm/sửa/xóa các bậc giá.
*   Một bậc giá bao gồm: Tên bậc, Chỉ số từ (kWh), Chỉ số đến (kWh), Đơn giá (VNĐ/kWh).
    *   *Ví dụ:* Bậc 1: 0-50kWh giá 1.678đ, Bậc 2: 51-100kWh giá 1.734đ...
*   **Ràng buộc:** Các khoảng kWh không được chồng lấn nhau.

**3.2. Tính toán và Lưu trữ lịch sử (Billing & History)**
*   API nhận vào: ID khách hàng, Ngày ghi điện, Chỉ số điện cũ, Chỉ số điện mới.
*   Hệ thống tự động tính `Số kWh tiêu thụ = Chỉ số mới - Chỉ số cũ`.
*   Hệ thống áp dụng công thức bậc thang để tính `Tổng tiền`.
*   Lưu vào bảng Lịch sử (Usage History).

### GIAI ĐOẠN 2: LEVEL 2 - MỞ RỘNG & BẢO MẬT (Tuần 3 & Tuần 4)
**3.3. Quản lý người dùng (User Management)**
*   Đăng ký/Đăng nhập tài khoản.
*   Phân quyền Role: `ROLE_USER`, `ROLE_ELECTRICIAN`, `ROLE_ADMIN`.

**3.4. Nghiệp vụ theo Role**
*   **Thợ điện:** Có quyền gọi API nhập số điện cho bất kỳ khách hàng nào.
*   **Người dùng:** Chỉ có quyền gọi API xem danh sách hóa đơn của chính mình (Dựa trên JWT Token). Không được xem của người khác.

---

## 4. THIẾT KẾ CƠ SỞ DỮ LIỆU (DATABASE SCHEMA)

Bạn nên thiết kế các bảng sau (MySQL):

1.  **users**: `id`, `username`, `password`, `full_name`, `role` (ADMIN, ELECTRICIAN, USER).
2.  **electricity_tiers**: `id`, `tier_name`, `from_kwh`, `to_kwh` (null nếu là bậc cuối), `price`.
3.  **usage_history**: `id`, `user_id` (FK), `reading_date`, `old_index`, `new_index`, `total_kwh`, `total_amount`, `created_at`.

---

## 5. DANH SÁCH API (RESTFUL ENDPOINTS)

| Method | Endpoint | Description | Role (Level 2) |
| :--- | :--- | :--- | :--- |
| **AUTH** | | | |
| POST | `/api/auth/login` | Đăng nhập nhận JWT | Public |
| **TIERS** | | | |
| GET | `/api/tiers` | Xem danh sách bậc giá | All |
| POST | `/api/tiers` | Thêm mới bậc giá | ADMIN |
| **USAGE** | | | |
| POST | `/api/usage` | Nhập số điện & tính tiền | ELECTRICIAN |
| GET | `/api/usage/me` | Xem lịch sử của tôi | USER |
| GET | `/api/usage/all` | Xem toàn bộ lịch sử | ADMIN, ELECTRICIAN |

---

## 6. QUY TẮC LOGIC (BUSINESS RULES) - PHẦN QUAN TRỌNG NHẤT
Để tính tiền điện bậc thang, bạn phải xử lý logic vòng lặp hoặc điều kiện.
*   **Ví dụ:** Khách dùng 75kWh. Giá: Bậc 1 (0-50) là 1000đ, Bậc 2 (51-100) là 2000đ.
*   **Cách tính:** `(50 * 1000) + (25 * 2000) = 100.000đ`.
*   **Yêu cầu code:** Viết logic này trong `Service layer`, không viết trong `Controller`.

---

## 7. LỘ TRÌNH THỰC HIỆN (MAPPING TO TRAINING PLAN)

### Tuần 1: Setup & Cơ bản
*   Khởi tạo dự án Spring Boot, cấu hình `application.properties`.
*   Tạo class `ElectricityTier` trong package `entity`.
*   Viết API GET/POST đơn giản cho `ElectricityTier` (trả về dữ liệu giả - Mock data).

### Tuần 2: Database & CRUD (Hoàn thành Level 1)
*   Kết nối MySQL.
*   Viết Repository cho `ElectricityTier` và `UsageHistory`.
*   Triển khai logic tính tiền điện bậc thang trong `BillingService`.
*   Dùng Postman để test flow: Cấu hình giá -> Nhập số điện -> Kiểm tra DB xem tiền tính đúng không.

### Tuần 3: Security (Hoàn thành Level 2)
*   Cài đặt Spring Security & JWT.
*   Tạo bảng `User`.
*   Phân quyền: Chặn khách hàng không cho gọi API `/api/usage` (chỉ Thợ điện được gọi).

### Tuần 4: Refactor & Advanced
*   Xử lý Exception: Nếu chỉ số mới < chỉ số cũ thì báo lỗi "Invalid Index".
*   Logging: Log lại mỗi khi có hóa đơn mới được tạo.
*   (Optional): Viết 1 task `@Scheduled` hàng tháng tự động tổng hợp báo cáo.

---

## 8. TIÊU CHÍ ĐÁNH GIÁ (DEFINITION OF DONE)
1.  Code không có lỗi Compile.
2.  API trả về đúng định dạng JSON.
3.  Logic tính tiền điện chính xác tuyệt đối theo từng bậc.
4.  User A không thể xem hóa đơn của User B qua API.
5.  Code tuân thủ quy tắc đặt tên (CamelCase cho biến, PascalCase cho Class).

**Lời khuyên:** Bạn hãy bắt đầu ngay với **Tuần 1: Tạo project và thiết kế bảng Tiers**. Khi nào xong hoặc gặp lỗi ở bước nào, hãy gửi code/log lỗi lên đây tôi sẽ review trực tiếp cho bạn!