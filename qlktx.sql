

CREATE DATABASE QuanLyKyTucXa;
GO

USE QuanLyKyTucXa;
GO

-- 1. TẠO CÁC BẢNG

-- Bảng tham số hệ thống
CREATE TABLE THAMSO (
    TenThamSo NVARCHAR(50) PRIMARY KEY,
    GiaTri DECIMAL(18,0) NOT NULL,
    GhiChu NVARCHAR(255)
);
GO

-- Bảng dãy nhà
CREATE TABLE DAYNHA (
    tenDay NVARCHAR(20) PRIMARY KEY,
    moTa NVARCHAR(100)
);
GO

-- Bảng phòng
CREATE TABLE PHONG (
    maPhong NVARCHAR(10) PRIMARY KEY,
    tenDay NVARCHAR(20) NOT NULL,
    sucChua INT NOT NULL DEFAULT 4 CHECK (sucChua > 0),
    soSVHienTai INT NOT NULL DEFAULT 0 CHECK (soSVHienTai >= 0),
    tinhTrang NVARCHAR(50) NOT NULL DEFAULT N'Trống',
    giaPhongThang DECIMAL(18,0) NOT NULL CHECK (giaPhongThang > 0),
    FOREIGN KEY (tenDay) REFERENCES DAYNHA(tenDay) ON UPDATE CASCADE ON DELETE CASCADE
);
GO

-- Bảng sinh viên 
CREATE TABLE SINHVIEN (
    maSV NVARCHAR(20) PRIMARY KEY,
    hoTen NVARCHAR(100) NOT NULL,
    gioiTinh NVARCHAR(10) NOT NULL CHECK (gioiTinh IN (N'Nam', N'Nữ')),
    email NVARCHAR(100) NOT NULL UNIQUE,
    ngaySinh DATE NOT NULL,
    queQuan NVARCHAR(200),
    maPhong NVARCHAR(10) NULL,
    ngayDangKy DATE NULL,
    ngayHetHan DATE NULL,
    daRoi BIT NOT NULL DEFAULT 0,   
    FOREIGN KEY (maPhong) REFERENCES PHONG(maPhong) ON UPDATE CASCADE ON DELETE SET NULL
);
GO

-- Bảng tài khoản
CREATE TABLE TAIKHOAN (
    username NVARCHAR(50) PRIMARY KEY,
    password NVARCHAR(255) NOT NULL,
    role NVARCHAR(20) NOT NULL CHECK (role IN ('SINHVIEN', 'NHANVIEN')),
    maSV NVARCHAR(20) NULL,
    FOREIGN KEY (maSV) REFERENCES SINHVIEN(maSV) ON UPDATE CASCADE ON DELETE CASCADE
);
GO

-- Unique index cho maSV (chỉ áp dụng khi maSV NOT NULL)
CREATE UNIQUE NONCLUSTERED INDEX UQ_TAIKHOAN_maSV ON TAIKHOAN(maSV) WHERE maSV IS NOT NULL;
GO

-- Bảng nhân viên
CREATE TABLE NHANVIEN (
    maNV NVARCHAR(20) PRIMARY KEY,
    hoTen NVARCHAR(100) NOT NULL,
    username NVARCHAR(50) NOT NULL UNIQUE,
    FOREIGN KEY (username) REFERENCES TAIKHOAN(username) ON UPDATE CASCADE ON DELETE CASCADE
);
GO

-- Bảng cơ sở vật chất
CREATE TABLE CSVC (
    id INT IDENTITY(1,1) PRIMARY KEY,
    maPhong NVARCHAR(10) NOT NULL,
    tenVatTu NVARCHAR(100) NOT NULL,
    ngayThem DATE NOT NULL DEFAULT GETDATE(),
    tinhTrang NVARCHAR(50) NOT NULL DEFAULT N'Tốt',
    FOREIGN KEY (maPhong) REFERENCES PHONG(maPhong) ON UPDATE CASCADE ON DELETE CASCADE
);
GO

-- Bảng hóa đơn thanh toán
CREATE TABLE HOADON (
    maHD INT IDENTITY(1,1) PRIMARY KEY,
    maSV NVARCHAR(20) NOT NULL,
    thang INT NOT NULL CHECK (thang BETWEEN 1 AND 12),
    nam INT NOT NULL CHECK (nam >= 2000),
    tienPhong DECIMAL(18,0) NOT NULL CHECK (tienPhong >= 0),
    tienDichVu DECIMAL(18,0) NOT NULL DEFAULT 0,
    tongTien DECIMAL(18,0) NOT NULL,
    daThanhToan BIT NOT NULL DEFAULT 0,
    ngayThanhToan DATE NULL,
    FOREIGN KEY (maSV) REFERENCES SINHVIEN(maSV) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT UQ_HOADON_SV_ThangNam UNIQUE (maSV, thang, nam)
);
GO

-- Bảng lịch sử đăng ký phòng
CREATE TABLE DANGKY_PHONG (
    id INT IDENTITY(1,1) PRIMARY KEY,
    maSV NVARCHAR(20) NOT NULL,
    maPhong NVARCHAR(10) NOT NULL,
    ngayDangKy DATE NOT NULL DEFAULT GETDATE(),
    thoiGianThue INT NOT NULL CHECK (thoiGianThue IN (3,6,9,12)),
    ngayHetHan AS DATEADD(MONTH, thoiGianThue, ngayDangKy) PERSISTED,
    FOREIGN KEY (maSV) REFERENCES SINHVIEN(maSV) ON DELETE CASCADE,
    FOREIGN KEY (maPhong) REFERENCES PHONG(maPhong)
);
GO

-- 2. TRIGGER CẬP NHẬT SỐ SINH VIÊN TRONG PHÒNG (có xét daRoi)

-- Khi thêm hoặc cập nhật mã phòng, cần xét daRoi = 0 (sinh viên đang ở)
CREATE TRIGGER TRG_SINHVIEN_InsertUpdate
ON SINHVIEN
AFTER INSERT, UPDATE
AS
BEGIN
    SET NOCOUNT ON;
    IF UPDATE(maPhong)
    BEGIN
        -- Giảm ở phòng cũ: chỉ nếu sinh viên đó chưa bị xóa mềm (daRoi=0)
        UPDATE p
        SET soSVHienTai = soSVHienTai - 1
        FROM PHONG p
        INNER JOIN deleted d ON p.maPhong = d.maPhong
        WHERE d.maPhong IS NOT NULL AND d.daRoi = 0;

        -- Tăng ở phòng mới: chỉ nếu sinh viên mới chưa bị xóa mềm (daRoi=0)
        UPDATE p
        SET soSVHienTai = soSVHienTai + 1
        FROM PHONG p
        INNER JOIN inserted i ON p.maPhong = i.maPhong
        WHERE i.maPhong IS NOT NULL AND i.daRoi = 0;
    END
END;
GO

-- Khi xóa mềm (cập nhật daRoi từ 0 thành 1) hoặc xóa cứng
CREATE TRIGGER TRG_SINHVIEN_DeleteSoft
ON SINHVIEN
AFTER UPDATE, DELETE
AS
BEGIN
    SET NOCOUNT ON;
    -- Xử lý khi cập nhật daRoi từ 0 -> 1 (xóa mềm)
    IF UPDATE(daRoi)
    BEGIN
        UPDATE p
        SET soSVHienTai = soSVHienTai - 1
        FROM PHONG p
        INNER JOIN inserted i ON p.maPhong = i.maPhong
        WHERE i.maPhong IS NOT NULL AND i.daRoi = 1;
    END

    -- Xử lý khi xóa cứng (DELETE từ bảng)
    IF EXISTS (SELECT * FROM deleted)
    BEGIN
        UPDATE p
        SET soSVHienTai = soSVHienTai - 1
        FROM PHONG p
        INNER JOIN deleted d ON p.maPhong = d.maPhong
        WHERE d.maPhong IS NOT NULL;
    END
END;
GO

-- 3. STORED PROCEDURE TẠO HÓA ĐƠN HÀNG THÁNG (chỉ cho daRoi=0)
CREATE PROCEDURE SP_TaoHoaDonChoThang
    @thang INT,
    @nam INT
AS
BEGIN
    SET NOCOUNT ON;
    INSERT INTO HOADON (maSV, thang, nam, tienPhong, tienDichVu, tongTien, daThanhToan, ngayThanhToan)
    SELECT 
        sv.maSV,
        @thang,
        @nam,
        p.giaPhongThang,
        (SELECT GiaTri FROM THAMSO WHERE TenThamSo = 'TIEN_DIEN_NUOC'),
        p.giaPhongThang + (SELECT GiaTri FROM THAMSO WHERE TenThamSo = 'TIEN_DIEN_NUOC'),
        0,
        NULL
    FROM SINHVIEN sv
    INNER JOIN PHONG p ON sv.maPhong = p.maPhong
    WHERE sv.maPhong IS NOT NULL
      AND sv.daRoi = 0   -- chỉ sinh viên chưa rời
      AND NOT EXISTS (
          SELECT 1 FROM HOADON hd 
          WHERE hd.maSV = sv.maSV AND hd.thang = @thang AND hd.nam = @nam
      );
END;
GO

-- 4. THÊM DỮ LIỆU MẪU (có cột daRoi)

-- Xóa dữ liệu cũ
DELETE FROM DANGKY_PHONG;
DELETE FROM HOADON;
DELETE FROM CSVC;
DELETE FROM NHANVIEN;
DELETE FROM TAIKHOAN;
DELETE FROM SINHVIEN;
DELETE FROM PHONG;
DELETE FROM DAYNHA;
DELETE FROM THAMSO;
GO

-- Tham số
INSERT INTO THAMSO (TenThamSo, GiaTri, GhiChu) VALUES
('TIEN_DIEN_NUOC', 100000, N'Tiền điện nước cố định mỗi sinh viên mỗi tháng');
GO

-- Dãy nhà
INSERT INTO DAYNHA (tenDay, moTa) VALUES
(N'A', N'Dãy A - 4 tầng'),
(N'B', N'Dãy B - 2 tầng'),
(N'C', N'Dãy C - 2 tầng');
GO

-- Phòng (8 phòng)
INSERT INTO PHONG (maPhong, tenDay, sucChua, giaPhongThang, tinhTrang) VALUES
('A101', N'A', 4, 1200000, N'Trống'),
('A102', N'A', 4, 1200000, N'Trống'),
('A103', N'A', 4, 1250000, N'Trống'),
('A104', N'A', 4, 1250000, N'Có sinh viên'),
('B201', N'B', 4, 1100000, N'Trống'),
('B202', N'B', 4, 1100000, N'Có sinh viên'),
('C301', N'C', 4, 1300000, N'Trống'),
('C302', N'C', 4, 1300000, N'Có sinh viên');
GO

-- Sinh viên (có thêm daRoi = 0)
INSERT INTO SINHVIEN (maSV, hoTen, gioiTinh, email, ngaySinh, queQuan, maPhong, ngayDangKy, ngayHetHan, daRoi) VALUES
('SV001', N'Nguyễn Văn Huy', N'Nam', 'nguyenvanhuySV001@gmail.com', '2006-05-12', N'Hà Nội', 'A104', '2025-09-01', '2026-09-01', 0),
('SV002', N'Trần Thị Lan', N'Nữ', 'tranthilanSV002@gmail.com', '2007-08-20', N'Hải Phòng', 'B202', '2025-09-01', '2026-09-01', 0),
('SV003', N'Lê Minh Tuấn', N'Nam', 'leminhtuanSV003@gmail.com', '2008-02-10', N'Đà Nẵng', 'C302', '2025-09-01', '2026-09-01', 0),
('SV004', N'Phạm Thị Hoa', N'Nữ', 'phamthihoaSV004@gmail.com', '2009-11-03', N'Hồ Chí Minh', 'A104', '2025-09-01', '2026-09-01', 0),
('SV005', N'Hoàng Văn Nam', N'Nam', 'hoangvannamSV005@gmail.com', '2010-07-19', N'Cần Thơ', NULL, NULL, NULL, 0),
('SV006', N'Vũ Thị Hương', N'Nữ', 'vuthihuongSV006@gmail.com', '2006-01-25', N'Nghệ An', NULL, NULL, NULL, 0),
('SV007', N'Đỗ Văn Thành', N'Nam', 'dovanthanhSV007@gmail.com', '2007-09-14', N'Huế', NULL, NULL, NULL, 0),
('SV008', N'Nguyễn Thị Mai', N'Nữ', 'nguyenthimaiSV008@gmail.com', '2008-12-30', N'Hà Nam', 'B202', '2025-09-01', '2026-09-01', 0);
GO

-- Tài khoản nhân viên
INSERT INTO TAIKHOAN (username, password, role, maSV) VALUES
('admin1', '123', 'NHANVIEN', NULL),
('admin2', '123', 'NHANVIEN', NULL),
('admin3', '123', 'NHANVIEN', NULL),
('admin4', '123', 'NHANVIEN', NULL),
('admin5', '123', 'NHANVIEN', NULL);
GO

-- Nhân viên
INSERT INTO NHANVIEN (maNV, hoTen, username) VALUES
('NV001', N'Nguyễn Quản Trị 1', 'admin1'),
('NV002', N'Trần Quản Trị 2', 'admin2'),
('NV003', N'Lê Quản Trị 3', 'admin3'),
('NV004', N'Phạm Quản Trị 4', 'admin4'),
('NV005', N'Hoàng Quản Trị 5', 'admin5');
GO

-- Tài khoản sinh viên
INSERT INTO TAIKHOAN (username, password, role, maSV) VALUES
('sv001', '123', 'SINHVIEN', 'SV001'),
('sv002', '123', 'SINHVIEN', 'SV002'),
('sv003', '123', 'SINHVIEN', 'SV003'),
('sv004', '123', 'SINHVIEN', 'SV004'),
('sv005', '123', 'SINHVIEN', 'SV005'),
('sv006', '123', 'SINHVIEN', 'SV006'),
('sv007', '123', 'SINHVIEN', 'SV007'),
('sv008', '123', 'SINHVIEN', 'SV008');
GO

-- Cơ sở vật chất
INSERT INTO CSVC (maPhong, tenVatTu, ngayThem, tinhTrang) VALUES
('A101', N'Giường tầng', '2024-01-10', N'Tốt'),
('A101', N'Bàn học', '2024-01-10', N'Tốt'),
('A102', N'Tủ quần áo', '2024-02-15', N'Hỏng'),
('A103', N'Điều hòa', '2024-03-20', N'Tốt'),
('A104', N'Quạt trần', '2024-04-01', N'Tốt'),
('B201', N'Giường tầng', '2024-05-05', N'Cần sửa'),
('B202', N'Bàn ghế', '2024-06-10', N'Tốt'),
('C301', N'Nước nóng năng lượng', '2024-07-12', N'Tốt'),
('C302', N'Tủ lạnh', '2024-08-18', N'Hỏng'),
('A102', N'Đèn học', '2024-09-22', N'Tốt');
GO

-- Cập nhật số sinh viên hiện tại (chỉ tính daRoi=0)
UPDATE PHONG SET soSVHienTai = (
    SELECT COUNT(*) FROM SINHVIEN WHERE SINHVIEN.maPhong = PHONG.maPhong AND SINHVIEN.daRoi = 0
);
GO

-- Tạo hóa đơn tháng 4/2026
EXEC SP_TaoHoaDonChoThang 4, 2026;
GO

-- 5. KIỂM TRA KẾT QUẢ
PRINT '=== DANH SÁCH PHÒNG ===';
SELECT * FROM PHONG;

PRINT '=== DANH SÁCH SINH VIÊN (chưa rời) ===';
SELECT maSV, hoTen, email, ngaySinh, maPhong, daRoi FROM SINHVIEN WHERE daRoi = 0;

PRINT '=== TÀI KHOẢN NHÂN VIÊN ===';
SELECT username, role FROM TAIKHOAN WHERE role = 'NHANVIEN';

PRINT '=== CƠ SỞ VẬT CHẤT ===';
SELECT * FROM CSVC;

PRINT '=== HÓA ĐƠN THÁNG 4/2026 ===';
SELECT * FROM HOADON WHERE thang = 4 AND nam = 2026;
GO