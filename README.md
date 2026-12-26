# HeThongDiemDanh_Java

Sản phẩm kết thúc môn **Lập trình Java** — **Nhóm 8**.  
Đề tài: **Hệ thống Quản lý Điểm danh Sinh viên** (chuyển đổi & triển khai từ mô hình C# WinForms + SQL Server sang **Java Swing + MySQL** trên **Apache NetBeans**).

---

## 1. Công nghệ sử dụng

- **Ngôn ngữ & Giao diện:** Java (JDK 17+ / 21+), Java Swing (`JFrame`, `JPanel`, `JTabbedPane`, `JTable`, `JDialog`)
- **IDE:** Apache NetBeans (khuyến nghị tạo project dạng **Java with Maven**)
- **Cơ sở dữ liệu:** MySQL 8.0+ (quản lý bằng MySQL Workbench)
- **Kết nối CSDL:** JDBC (`mysql-connector-j`) với `PreparedStatement`
- **Bảo mật mật khẩu:** SHA-256 (`java.security.MessageDigest`)
- **Xuất báo cáo (TV4):** Apache POI (`.xlsx`) hoặc CSV UTF-8
- **Quản lý mã nguồn:** Git & GitHub (nhóm 4 người, repo Private)

---

## 2. Phân công công việc nhóm (4 thành viên)

| STT | Vai trò / Phụ trách | Thành viên | Công việc chính |
|---|---|---|---|
| 1 | **Nền tảng, CSDL, Auth & Admin** | Nguyễn Duy Tân | Thiết kế CSDL MySQL và FrmAdmin|
| 2 | **Giảng viên (Mở phiên)** | Nguyễn Bá Thắng | Thiết kế FrmGiangVien |
| 3 | **Sinh viên (Điểm danh)** | La Minh Vũ | Thiết kế FrmSinhVien |
| 4 | **Lịch sử & Tổng kết** | Nguyễn Phạm Dân | Xây dựng hệ thống tính điểm, xem và xuất báo cáo  |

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

## 4. Kiến trúc thư mục & Package dự kiến

Tách `FrmAdmin` thành 4 `JPanel` riêng để dễ dùng **NetBeans Design View** và hạn chế conflict khi merge Git:

```text
HeThongDiemDanh_Java/
├── database/                         # Script MySQL (TV1 quản lý)
│   ├── 01_Schema.sql                 # Tạo CSDL qlydiemdanh + 12 bảng + ràng buộc
│   ├── 02_SampleData.sql             # Dữ liệu mẫu chạy thử (Admin, GV, SV, môn, lớp HP)
│   ├── 03_Procedures.sql             # sp_GhiNhanDiemDanh, sp_DongBuoiHoc, sp_TongKetChuyenCan
│   └── 04_ResetDB.sql                # Xóa sạch CSDL để tạo lại từ đầu khi test
├── db.properties.example             # Mẫu cấu hình kết nối MySQL (copy thành db.properties)
├── pom.xml                           # Quản lý thư viện Maven
└── src/main/java/com/utt/diemdanh/
    ├── config/
    │   ├── DatabaseConnection.java   # Đọc db.properties, tạo JDBC Connection
    │   └── AppConfig.java            # Hằng số chung (ngưỡng cấm thi, đếm ngược, test IP)
    ├── util/
    │   ├── UserSession.java          # Lưu thông tin người dùng đang đăng nhập (static)
    │   └── PasswordHelper.java       # Băm mật khẩu SHA-256
    ├── model/                        # POJO: Khoa, LopHanhChinh, MonHoc, TaiKhoan, SinhVien...
    ├── dao/                          # Truy xuất CSDL bằng PreparedStatement
    │   ├── KhoaDAO.java
    │   ├── LopHanhChinhDAO.java
    │   ├── MonHocDAO.java
    │   ├── TaiKhoanDAO.java
    │   ├── LopHocPhanDAO.java
    │   └── ChiTietLopHPDAO.java
    ├── service/
    │   └── TaiKhoanService.java      # Giao dịch (Transaction) ghi 2 bảng cùng lúc
    └── ui/
        ├── auth/                     # FrmLogin, FrmDangKy, FrmQuenMK
        ├── admin/                    # FrmAdmin + PnlDanhMuc, PnlTaiKhoan, PnlLopHocPhan, PnlPhanLop, FrmThemSuaTaiKhoan
        ├── giangvien/                # Giao diện phân hệ Giảng viên (TV2 & TV4)
        └── sinhvien/                 # Giao diện phân hệ Sinh viên (TV3 & TV4)
```

---

## 5. Thiết kế CSDL MySQL (`qlydiemdanh` — 12 bảng)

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

## 
## 6. Quy ước Git & Code chung

- Nhánh `main` luôn giữ bản build và chạy được; mỗi thành viên làm trên nhánh riêng (ví dụ: `feature/tv1-admin`, `feature/tv2-mo-phien`, `feature/tv3-diem-danh`, `feature/tv4-bao-cao`) và gộp vào `main` qua **Pull Request**.
- **Không push** mật khẩu thật (`db.properties`), file build (`target/`, `build/`, `dist/`), hay cấu hình cá nhân (`nbproject/private/`).
- Mọi truy vấn SQL phải dùng **`PreparedStatement`** (không nối chuỗi) để chống SQL Injection và đảm bảo tiếng Việt.
- Mọi so sánh thời gian điểm danh dùng giờ của **MySQL Server (`NOW()`)**, không dùng giờ máy client.
- Giữ mô hình phân lớp: `UI` → `Service` (nếu cần transaction) → `DAO` → `DatabaseConnection` → `MySQL`.
- Tài khoản mật khẩu mặc định trong dữ liệu mẫu dùng SHA-256 của `"123456"`.
