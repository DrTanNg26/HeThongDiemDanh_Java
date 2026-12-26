-- =============================================
-- Script 01: Tạo CSDL và 12 bảng (MySQL 8.0+)
-- =============================================
CREATE DATABASE IF NOT EXISTS QlyDiemDanh
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE QlyDiemDanh;

-- =============================================
-- TẦNG 1: Bảng không phụ thuộc ai
-- =============================================
CREATE TABLE Khoa (
    MaKhoa   VARCHAR(10)  NOT NULL,
    TenKhoa  VARCHAR(100) NOT NULL,
    CONSTRAINT PK_Khoa PRIMARY KEY (MaKhoa)
) ENGINE=InnoDB;

CREATE TABLE LopHanhChinh (
    MaLop   VARCHAR(10) NOT NULL,
    TenLop  VARCHAR(50) NOT NULL,
    MaKhoa  VARCHAR(10) NOT NULL,
    CONSTRAINT PK_LopHanhChinh PRIMARY KEY (MaLop),
    CONSTRAINT FK_LopHC_Khoa   FOREIGN KEY (MaKhoa) REFERENCES Khoa(MaKhoa)
) ENGINE=InnoDB;

CREATE TABLE MonHoc (
    MaMon     VARCHAR(20)  NOT NULL,
    TenMon    VARCHAR(100) NOT NULL,
    SoTinChi  INT          NOT NULL DEFAULT 3,
    CONSTRAINT PK_MonHoc PRIMARY KEY (MaMon),
    CONSTRAINT CK_TC     CHECK (SoTinChi BETWEEN 1 AND 10)
) ENGINE=InnoDB;

-- =============================================
-- TẦNG 2: TaiKhoan — bảng cha của Admin/GV/SV
-- =============================================
CREATE TABLE TaiKhoan (
    TenDangNhap  VARCHAR(10)  NOT NULL,
    MatKhau      VARCHAR(255) NOT NULL,
    VaiTro       VARCHAR(15)  NOT NULL,
    TrangThai    VARCHAR(20)  NOT NULL DEFAULT 'Hoạt động',
    CONSTRAINT PK_TaiKhoan     PRIMARY KEY (TenDangNhap),
    CONSTRAINT CK_TK_VaiTro    CHECK (VaiTro    IN ('Admin', 'GiangVien', 'SinhVien')),
    CONSTRAINT CK_TK_TrangThai CHECK (TrangThai IN ('Hoạt động', 'Bị khóa', 'Chờ'))
) ENGINE=InnoDB;

-- =============================================
-- TẦNG 3: Admin, GiangVien, SinhVien
--          (đều FK vào TaiKhoan — phải tạo sau)
-- =============================================
CREATE TABLE Admin (
    MaAD   VARCHAR(10)  NOT NULL,
    HoTen  VARCHAR(50)  NOT NULL,
    Email  VARCHAR(100) NULL,
    CONSTRAINT PK_Admin    PRIMARY KEY (MaAD),
    CONSTRAINT FK_Admin_TK FOREIGN KEY (MaAD) REFERENCES TaiKhoan(TenDangNhap)
) ENGINE=InnoDB;

CREATE TABLE GiangVien (
    MaGV        VARCHAR(10)  NOT NULL,
    HoTen       VARCHAR(50)  NOT NULL,
    Email       VARCHAR(100) NULL,
    HocHamHocVi VARCHAR(30)  NULL,
    MaKhoa      VARCHAR(10)  NOT NULL,
    CONSTRAINT PK_GiangVien PRIMARY KEY (MaGV),
    CONSTRAINT FK_GV_TK     FOREIGN KEY (MaGV)   REFERENCES TaiKhoan(TenDangNhap),
    CONSTRAINT FK_GV_Khoa   FOREIGN KEY (MaKhoa) REFERENCES Khoa(MaKhoa)
) ENGINE=InnoDB;

CREATE TABLE SinhVien (
    MaSV     VARCHAR(10)  NOT NULL,
    HoTen    VARCHAR(50)  NOT NULL,
    Email    VARCHAR(100) NULL,
    NgaySinh DATE         NOT NULL,
    SoCCCD   VARCHAR(12)  NOT NULL,
    MaLop    VARCHAR(10)  NOT NULL,
    MaKhoa   VARCHAR(10)  NOT NULL,
    CONSTRAINT PK_SinhVien PRIMARY KEY (MaSV),
    CONSTRAINT FK_SV_TK    FOREIGN KEY (MaSV)   REFERENCES TaiKhoan(TenDangNhap),
    CONSTRAINT FK_SV_Lop   FOREIGN KEY (MaLop)  REFERENCES LopHanhChinh(MaLop),
    CONSTRAINT FK_SV_Khoa  FOREIGN KEY (MaKhoa) REFERENCES Khoa(MaKhoa)
) ENGINE=InnoDB;

-- =============================================
-- TẦNG 4: LopHocPhan (FK vào MonHoc và GiangVien)
-- =============================================
CREATE TABLE LopHocPhan (
    MaLopHP    VARCHAR(20)  NOT NULL,
    TenLopHP   VARCHAR(100) NOT NULL,
    MaMon      VARCHAR(20)  NOT NULL,
    MaGV       VARCHAR(10)  NOT NULL,
    PhongHoc   VARCHAR(20)  NULL,
    NamHoc     VARCHAR(20)  NOT NULL,
    TongSoBuoi INT          NOT NULL DEFAULT 0,
    CONSTRAINT PK_LopHocPhan PRIMARY KEY (MaLopHP),
    CONSTRAINT FK_LHP_Mon    FOREIGN KEY (MaMon) REFERENCES MonHoc(MaMon),
    CONSTRAINT FK_LHP_GV     FOREIGN KEY (MaGV)  REFERENCES GiangVien(MaGV)
) ENGINE=InnoDB;

-- =============================================
-- TẦNG 5: ChiTietLopHP (FK vào LopHocPhan và SinhVien)
-- =============================================
CREATE TABLE ChiTietLopHP (
    MaLopHP  VARCHAR(20) NOT NULL,
    MaSV     VARCHAR(10) NOT NULL,
    CONSTRAINT PK_ChiTietLopHP PRIMARY KEY (MaLopHP, MaSV),
    CONSTRAINT FK_CT_LopHP     FOREIGN KEY (MaLopHP) REFERENCES LopHocPhan(MaLopHP),
    CONSTRAINT FK_CT_SV        FOREIGN KEY (MaSV)    REFERENCES SinhVien(MaSV)
) ENGINE=InnoDB;

-- =============================================
-- TẦNG 6: BuoiHoc (FK vào LopHocPhan)
-- =============================================
CREATE TABLE BuoiHoc (
    MaBuoiHoc        INT         NOT NULL AUTO_INCREMENT,
    MaLopHP          VARCHAR(20) NOT NULL,
    TenBuoiHoc       VARCHAR(50) NOT NULL,
    NgayHoc          DATE        NOT NULL DEFAULT (CURRENT_DATE),
    MaOTP            VARCHAR(10) NOT NULL,
    IP_GV            VARCHAR(50) NOT NULL,
    SubnetMask_GV    VARCHAR(50) NULL,
    ThoiGianBatDau   DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ThoiGianDemNguoc INT         NOT NULL DEFAULT 10,
    TrangThai        VARCHAR(15) NOT NULL DEFAULT 'Mo',
    CONSTRAINT PK_BuoiHoc      PRIMARY KEY (MaBuoiHoc),
    CONSTRAINT FK_BH_LopHP     FOREIGN KEY (MaLopHP) REFERENCES LopHocPhan(MaLopHP),
    CONSTRAINT CK_BH_TrangThai CHECK (TrangThai IN ('Mo', 'DaDong'))
) ENGINE=InnoDB;

-- =============================================
-- TẦNG 7: DiemDanh (FK vào BuoiHoc và SinhVien)
-- =============================================
CREATE TABLE DiemDanh (
    MaDiemDanh   BIGINT       NOT NULL AUTO_INCREMENT,
    MaBuoiHoc    INT          NOT NULL,
    MaSV         VARCHAR(10)  NOT NULL,
    ThoiGianQuet DATETIME     NULL,
    IP_SV        VARCHAR(50)  NULL,
    TrangThai    VARCHAR(20)  NOT NULL,
    GhiChu       VARCHAR(255) NULL,
    NguoiSua     VARCHAR(10)  NULL,
    ThoiGianSua  DATETIME     NULL,
    CONSTRAINT PK_DiemDanh      PRIMARY KEY (MaDiemDanh),
    CONSTRAINT FK_DD_BuoiHoc    FOREIGN KEY (MaBuoiHoc) REFERENCES BuoiHoc(MaBuoiHoc),
    CONSTRAINT FK_DD_SV         FOREIGN KEY (MaSV)      REFERENCES SinhVien(MaSV),
    CONSTRAINT UQ_DD_BuoiHoc_SV UNIQUE (MaBuoiHoc, MaSV),
    CONSTRAINT CK_DD_TrangThai  CHECK (TrangThai IN ('Có mặt', 'Đi muộn', 'Vắng', 'Nghỉ có phép'))
) ENGINE=InnoDB;

-- =============================================
-- TẦNG 8: KetQuaChuyenCan
-- =============================================
CREATE TABLE KetQuaChuyenCan (
    MaLopHP        VARCHAR(20) NOT NULL,
    MaSV           VARCHAR(10) NOT NULL,
    TongSoBuoi     INT         NOT NULL DEFAULT 0,
    SoBuoiCoMat    INT         NOT NULL DEFAULT 0,
    SoBuoiDiMuon   INT         NOT NULL DEFAULT 0,
    SoBuoiVang     INT         NOT NULL DEFAULT 0,
    SoBuoiNghiPhep INT         NOT NULL DEFAULT 0,
    TyLeChuyenCan  DOUBLE      NOT NULL DEFAULT 0,
    DiemChuyenCan  DOUBLE      NOT NULL DEFAULT 0,
    BiCamThi       TINYINT(1)  NOT NULL DEFAULT 0,
    NgayTongKet    DATETIME    NULL,
    CONSTRAINT PK_KetQua   PRIMARY KEY (MaLopHP, MaSV),
    CONSTRAINT FK_KQ_LopHP FOREIGN KEY (MaLopHP) REFERENCES LopHocPhan(MaLopHP),
    CONSTRAINT FK_KQ_SV    FOREIGN KEY (MaSV)    REFERENCES SinhVien(MaSV)
) ENGINE=InnoDB;

SELECT 'Tạo tất cả bảng thành công!' AS ThongBao;
