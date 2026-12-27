# HeThongDiemDanh_Java

Sản phẩm kết thúc môn **Lập trình Java** — **Nhóm 8**.  
Đề tài: **Hệ thống Quản lý Điểm danh Sinh viên** (chuyển đổi & triển khai từ mô hình C# WinForms + SQL Server sang **Java Swing + MySQL** trên **Apache NetBeans**).

---

## 1. Công nghệ sử dụng

- **Ngôn ngữ & Giao diện:** Java (JDK 25), Java Swing (`JFrame`, `JPanel`, `JTabbedPane`, `JTable`, `JDialog`)
- **IDE:** Apache NetBeans (**Java with Maven**)
- **Cơ sở dữ liệu:** MySQL 8.0+ (quản lý bằng MySQL Workbench)
- **Kết nối CSDL:** JDBC (`mysql-connector-j:9.1.0`) với `PreparedStatement`
- **Bảo mật mật khẩu:** SHA-256 (`java.security.MessageDigest`)
- **Xuất báo cáo (TV4):** Apache POI (`.xlsx`) hoặc CSV UTF-8
- **Quản lý mã nguồn:** Git & GitHub (nhóm 4 người, repo Private)

---

## 2. Phân công công việc nhóm (4 thành viên)

| STT | Vai trò / Phụ trách | Thành viên | Công việc chính |
|---|---|---|---|
| 1 | **Nền tảng, CSDL, Auth & Admin** | Nguyễn Duy Tân | Thiết kế CSDL MySQL, `FrmLogin` và `FrmAdmin` (4 tab) |
| 2 | **Giảng viên (Mở phiên)** | Nguyễn Bá Thắng | Thiết kế `FrmGiangVien` |
| 3 | **Sinh viên (Điểm danh)** | La Minh Vũ | Thiết kế `FrmSinhVien` |
| 4 | **Lịch sử & Tổng kết** | Nguyễn Phạm Dân | Xây dựng hệ thống tính điểm, xem và xuất báo cáo |

---

## 3. Vấn đề giải quyết & Luồng hoạt động chính

- **Quản trị dữ liệu tập trung:** Admin quản lý Khoa, Lớp hành chính, Môn học, Tài khoản người dùng (kèm duyệt tài khoản trạng thái `'Chờ'`), Lớp học phần và Phân lớp từ một giao diện duy nhất.
- **Chống điểm danh hộ:** Kết hợp 3 lớp kiểm tra khi sinh viên điểm danh:
  1. Xác thực thông tin cá nhân bước 2 (ngày sinh / 4 số cuối CCCD).
  2. Mã OTP ngẫu nhiên thay đổi theo từng buổi học.
  3. Địa chỉ IP thiết bị sinh viên cùng dải mạng Wi-Fi/LAN với máy giảng viên.
- **Tự động hóa chuyên cần:** Phân loại tự động *Có mặt* (trong thời gian đếm ngược), *Đi muộn* (sau đếm ngược nhưng buổi chưa đóng), *Vắng* (khi giảng viên đóng buổi). Cuối kỳ tính tỷ lệ chuyên cần:
  `TyLeChuyenCan (%) = (SoCoMat + SoDiMuon * 0.5) / (TongSoBuoi - SoNghiPhep) * 100`
  Quy đổi thang 10: `>=90% → 10`, `>=80% → 9`, `>=70% → 8`, `>=50% → 6`, `<50% → 0` (cảnh báo / cấm thi).

---

## 4. Cấu trúc thư mục & Package thực tế

Tách `FrmAdmin` thành 4 `JPanel` riêng để dễ dùng **NetBeans Design View** và hạn chế conflict khi merge Git:

```text
HeThongDiemDanh_Java/
├── database/
│   └── script SQL/
│       ├── Qly_Du_Lieu.sql           # Tạo CSDL QlyDiemDanh + 12 bảng + ràng buộc
│       └── Du_Lieu_Mau.sql           # Dữ liệu mẫu (Admin, GV, SV, môn, lớp HP, phân lớp)
└── Admin/HeThongDiemDanh/            # Project Maven mở bằng Apache NetBeans
    ├── db.properties                 # Cấu hình kết nối MySQL cục bộ (đang ignore trên Git)
    ├── pom.xml                       # Khai báo mysql-connector-j:9.1.0, JDK 25
    └── src/main/java/com/utt/diemdanh/
        ├── HeThongDiemDanh.java      # Điểm khởi chạy (mở FrmLogin)
        ├── config/
        │   └── DatabaseConnection.java   # Đọc db.properties, tạo JDBC Connection
        ├── util/
        │   ├── UserSession.java          # Lưu phiên đăng nhập hiện tại (static)
        │   └── PasswordHelper.java       # Băm mật khẩu SHA-256
        ├── model/
        │   ├── Khoa.java
        │   ├── LopHanhChinh.java
        │   ├── MonHoc.java
        │   ├── TaiKhoan.java
        │   └── LopHocPhan.java
        ├── dao/
        │   ├── KhoaDAO.java
        │   ├── LopHanhChinhDAO.java
        │   ├── MonHocDAO.java
        │   ├── TaiKhoanDAO.java
        │   ├── LopHocPhanDAO.java
        │   └── ChiTietLopHPDAO.java
        ├── service/
        │   └── TaiKhoanService.java      # Giao dịch (Transaction) ghi 2 bảng cùng lúc
        └── ui/
            ├── auth/
            │   └── FrmLogin.java         # Đăng nhập (căn giữa GridBagLayout, phân luồng vai trò)
            └── admin/
                ├── FrmAdmin.java         # Khung 4 tab (BorderLayout)
                ├── PnlDanhMuc.java       # Tab 1: Khoa / Lớp hành chính / Môn học
                ├── PnlTaiKhoan.java      # Tab 2: Danh sách, lọc, khóa/mở, reset MK
                ├── FrmThemSuaTaiKhoan.java # Hộp thoại Thêm / Sửa / Duyệt tài khoản
                ├── PnlLopHocPhan.java    # Tab 3: Quản lý lớp học phần
                └── PnlPhanLop.java       # Tab 4: Gán / gỡ sinh viên vào lớp học phần
```

> Phần `ui/giangvien/` và `ui/sinhvien/` sẽ do TV2, TV3, TV4 bổ sung trên nhánh riêng.

---

## 5. Thiết kế CSDL MySQL (`QlyDiemDanh` — 12 bảng)

| Tầng | Tên bảng | Khóa chính (PK) | Khóa ngoại (FK) & Ràng buộc chính |
|---|---|---|---|
| 1 | `Khoa` | `MaKhoa` | Danh mục các Khoa |
| 1 | `LopHanhChinh` | `MaLop` | `MaKhoa → Khoa` |
| 1 | `MonHoc` | `MaMon` | `CHECK (SoTinChi BETWEEN 1 AND 10)` |
| 2 | `TaiKhoan` | `TenDangNhap` | `VaiTro IN ('Admin','GiangVien','SinhVien')`, `TrangThai IN ('Hoạt động','Bị khóa','Chờ')` |
| 3 | `Admin` | `MaAD` | `MaAD → TaiKhoan` |
| 3 | `GiangVien` | `MaGV` | `MaGV → TaiKhoan`, `MaKhoa → Khoa` |
| 3 | `SinhVien` | `MaSV` | `MaSV → TaiKhoan`, `MaLop → LopHanhChinh`, `MaKhoa → Khoa` |
| 4 | `LopHocPhan` | `MaLopHP` | `MaMon → MonHoc`, `MaGV → GiangVien` |
| 5 | `ChiTietLopHP` | `(MaLopHP, MaSV)` | `MaLopHP → LopHocPhan`, `MaSV → SinhVien` |
| 6 | `BuoiHoc` | `MaBuoiHoc` (`AUTO_INCREMENT`) | `MaLopHP → LopHocPhan`, `TrangThai IN ('Mo','DaDong')` |
| 7 | `DiemDanh` | `MaDiemDanh` (`AUTO_INCREMENT`) | `UNIQUE (MaBuoiHoc, MaSV)`, `TrangThai IN ('Có mặt','Đi muộn','Vắng','Nghỉ có phép')` |
| 8 | `KetQuaChuyenCan` | `(MaLopHP, MaSV)` | `MaLopHP → LopHocPhan`, `MaSV → SinhVien` |

**Lưu ý khi chuyển từ SQL Server sang MySQL:**
- Database dùng `CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci` để lưu tiếng Việt đầy đủ (thay `NVARCHAR`).
- `IDENTITY(1,1)` → `AUTO_INCREMENT` | `BIT` → `TINYINT(1)` | `GETDATE()` → `NOW()`.
- `MERGE INTO` → `INSERT ... ON DUPLICATE KEY UPDATE ...`.
- Stored Procedure dùng `DELIMITER $$ ... END $$` (không dùng `GO`).

---

## 6. Chạy thử nhanh (dành cho thành viên nhóm)

1. Mở **MySQL Workbench**, chạy lần lượt: `database/script SQL/Qly_Du_Lieu.sql` → `database/script SQL/Du_Lieu_Mau.sql`.
2. Nhận file `db.properties` (chép vào `Admin/HeThongDiemDanh/`) và chỉnh đúng `db.user` / `db.password` MySQL trên máy bạn.
3. Mở **Apache NetBeans** → *File → Open Project...* → chọn thư mục **`Admin/HeThongDiemDanh`** → bấm **Run (F6)** (tài khoản Admin mẫu: `AD01` hoặc `AD02`, mật khẩu `123456`).

---

## 7. Quy ước Git & Code chung

- Nhánh `main` luôn giữ bản build và chạy được; mỗi thành viên làm trên nhánh riêng (ví dụ: `feature/admin`, `feature/giangvien`, `feature/sinhvien`, `feature/baocao`) và gộp vào `main` qua **Pull Request**.
- **Không push** mật khẩu thật (`db.properties`), file build (`target/`, `build/`, `dist/`), hay cấu hình cá nhân (`nbproject/private/`).
- Mọi truy vấn SQL phải dùng **`PreparedStatement`** (không nối chuỗi) để chống SQL Injection và đảm bảo tiếng Việt.
- Mọi so sánh thời gian điểm danh dùng giờ của **MySQL Server (`NOW()`)**, không dùng giờ máy client.
- Giữ mô hình phân lớp: `UI` → `Service` (nếu cần transaction) → `DAO` → `DatabaseConnection` → `MySQL`.
- Khi thêm Stored Procedure hoặc dữ liệu test mới, tạo **file `.sql` riêng** trong `database/script SQL/` để tránh conflict.
