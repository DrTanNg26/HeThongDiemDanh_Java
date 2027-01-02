-- =============================================
-- Script 02: Dữ liệu mẫu (MySQL 8.0+)
-- Mật khẩu mẫu đều là "123456"
-- (chuỗi SHA-256: 8d969eef6ecad3c29a3a629280e686cf
--                 0c3f5d5a86aff3ca12020c923adc6c92)
-- Trong Java sẽ băm SHA-256 trước khi lưu thật,
-- ở đây dùng chuỗi plaintext để test nhanh.
-- =============================================
USE QlyDiemDanh;

-- Khoa
INSERT INTO Khoa VALUES ('KHCN',  'Khoa Công nghệ thông tin');
INSERT INTO Khoa VALUES ('KHKT',  'Khoa Kỹ thuật');
INSERT INTO Khoa VALUES ('KHKT2', 'Khoa Kinh tế - Vận tải');

-- Lớp hành chính
INSERT INTO LopHanhChinh VALUES ('CNTT14A', 'CNTT14A', 'KHCN');
INSERT INTO LopHanhChinh VALUES ('CNTT14B', 'CNTT14B', 'KHCN');

-- Môn học
INSERT INTO MonHoc VALUES ('LTPQ', 'Lập trình trực quan', 3);
INSERT INTO MonHoc VALUES ('CSDL', 'Cơ sở dữ liệu',       3);
INSERT INTO MonHoc VALUES ('MANG', 'Mạng máy tính',        2);

-- Tài khoản (mật khẩu mẫu đều là "123456", đã băm SHA-256)
INSERT INTO TaiKhoan VALUES ('AD01',  SHA2('123456', 256), 'Admin',     'Hoạt động');
INSERT INTO TaiKhoan VALUES ('AD02',  SHA2('123456', 256), 'Admin',     'Hoạt động');
INSERT INTO TaiKhoan VALUES ('GV01',  SHA2('123456', 256), 'GiangVien', 'Hoạt động');
INSERT INTO TaiKhoan VALUES ('GV02',  SHA2('123456', 256), 'GiangVien', 'Hoạt động');
INSERT INTO TaiKhoan VALUES ('SV001', SHA2('123456', 256), 'SinhVien',  'Hoạt động');
INSERT INTO TaiKhoan VALUES ('SV002', SHA2('123456', 256), 'SinhVien',  'Hoạt động');
INSERT INTO TaiKhoan VALUES ('SV003', SHA2('123456', 256), 'SinhVien',  'Hoạt động');
INSERT INTO TaiKhoan VALUES ('SV004', SHA2('123456', 256), 'SinhVien',  'Hoạt động');
INSERT INTO TaiKhoan VALUES ('SV005', SHA2('123456', 256), 'SinhVien',  'Hoạt động');

-- Admin
INSERT INTO Admin VALUES ('AD01', 'Nguyễn Quản Trị', 'admin@utt.edu.vn');
INSERT INTO Admin VALUES ('AD02', 'Nguyễn Duy Tân',  'tanadmin@utt.edu.vn');

-- Giảng viên
INSERT INTO GiangVien VALUES ('GV01', 'Trần Văn An', 'gv01@utt.edu.vn', 'Thạc sĩ', 'KHCN');
INSERT INTO GiangVien VALUES ('GV02', 'Lê Thị Bình', 'gv02@utt.edu.vn', 'Tiến sĩ', 'KHCN');

-- Sinh viên (NgaySinh và SoCCCD dùng cho xác thực bước 2)
INSERT INTO SinhVien VALUES ('SV001', 'Nguyễn Văn An', 'sv001@utt.edu.vn', '2004-05-10', '001234567890', 'CNTT14A', 'KHCN');
INSERT INTO SinhVien VALUES ('SV002', 'Trần Thị Bảo',  'sv002@utt.edu.vn', '2004-08-22', '002345678901', 'CNTT14A', 'KHCN');
INSERT INTO SinhVien VALUES ('SV003', 'Lê Minh Châu',  'sv003@utt.edu.vn', '2004-11-05', '003456789012', 'CNTT14A', 'KHCN');
INSERT INTO SinhVien VALUES ('SV004', 'Phạm Thị Dung', 'sv004@utt.edu.vn', '2004-03-18', '004567890123', 'CNTT14B', 'KHCN');
INSERT INTO SinhVien VALUES ('SV005', 'Hoàng Văn Em',  'sv005@utt.edu.vn', '2004-07-30', '005678901234', 'CNTT14B', 'KHCN');

-- Lớp học phần
INSERT INTO LopHocPhan VALUES ('LTPQ_N01', 'Lập trình trực quan - Nhóm 01', 'LTPQ', 'GV01', 'P502-H3', '2025-2026_HK1', 0);
INSERT INTO LopHocPhan VALUES ('CSDL_N01', 'Cơ sở dữ liệu - Nhóm 01',       'CSDL', 'GV02', 'P301-H2', '2025-2026_HK1', 0);

-- Phân lớp học phần
INSERT INTO ChiTietLopHP VALUES ('LTPQ_N01', 'SV001');
INSERT INTO ChiTietLopHP VALUES ('LTPQ_N01', 'SV002');
INSERT INTO ChiTietLopHP VALUES ('LTPQ_N01', 'SV003');
INSERT INTO ChiTietLopHP VALUES ('LTPQ_N01', 'SV004');
INSERT INTO ChiTietLopHP VALUES ('LTPQ_N01', 'SV005');
INSERT INTO ChiTietLopHP VALUES ('CSDL_N01', 'SV001');
INSERT INTO ChiTietLopHP VALUES ('CSDL_N01', 'SV004');

SELECT 'Dữ liệu mẫu đã được thêm.' AS ThongBao;