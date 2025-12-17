USE master;
GO

IF EXISTS (SELECT * FROM sys.databases WHERE name = 'FastFoodDB')
BEGIN
    ALTER DATABASE FastFoodDB SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE FastFoodDB;
END
GO

CREATE DATABASE FastFoodDB;
GO

USE FastFoodDB;
GO

CREATE TABLE DanhMuc (
    MaDM INT PRIMARY KEY IDENTITY(1,1),
    TenDM NVARCHAR(100) NOT NULL
);

CREATE TABLE MonAn (
    MaMon INT PRIMARY KEY IDENTITY(1,1),
    TenMon NVARCHAR(200) NOT NULL,
    Gia DECIMAL(18, 2) NOT NULL,
    MaDM INT,
    TrangThai NVARCHAR(50) DEFAULT 'Còn hàng',
    FOREIGN KEY (MaDM) REFERENCES DanhMuc(MaDM)
);

CREATE TABLE KhachHang (
    MaKH INT PRIMARY KEY IDENTITY(1,1),
    TenKH NVARCHAR(100) NOT NULL,
    SDT NVARCHAR(20) UNIQUE, 
    DiaChi NVARCHAR(255),
    Email NVARCHAR(100),
    NgaySinh DATE
);

CREATE TABLE DonHang (
    MaDH INT PRIMARY KEY IDENTITY(1,1),
    NgayLap DATETIME DEFAULT GETDATE(),
    TongTien DECIMAL(18, 2) NOT NULL,
    TrangThaiThanhToan NVARCHAR(50) DEFAULT 'Chưa thanh toán', 
    MaKH INT,
    FOREIGN KEY (MaKH) REFERENCES KhachHang(MaKH)
);

CREATE TABLE ChiTietDonHang (
    MaCTDH INT PRIMARY KEY IDENTITY(1,1),
    MaDH INT NOT NULL,
    MaMon INT NOT NULL,
    SoLuong INT NOT NULL,
    DonGia DECIMAL(18, 2) NOT NULL,
    FOREIGN KEY (MaDH) REFERENCES DonHang(MaDH),
    FOREIGN KEY (MaMon) REFERENCES MonAn(MaMon)
);

CREATE TABLE TaiKhoan (
    MaTK INT PRIMARY KEY IDENTITY(1,1),
    TenTK NVARCHAR(100) NOT NULL,
    TenDangNhap VARCHAR(50) NOT NULL UNIQUE,
    MatKhau VARCHAR(50) NOT NULL
);
GO

INSERT INTO TaiKhoan (TenTK, TenDangNhap, MatKhau)
VALUES 
    ('Administrator', 'admin', 'admin123'); 
GO

SELECT * FROM TaiKhoan;

INSERT INTO DanhMuc (TenDM) VALUES
    ('Burger'),
    ('Gà Rán'),
    ('Pizza'),
    ('Mì Ý'),
    ('Đồ uống'),
    ('Tráng miệng'),
    ('Salad'),
    ('Ăn sáng'),
    ('Combo');

INSERT INTO MonAn (TenMon, Gia, MaDM, TrangThai) VALUES
    ('Burger Bò Phô Mai', 55000, 1, 'Còn hàng'),
    ('Burger Gà Giòn', 50000, 1, 'Còn hàng'),
    ('Burger Cá Ngừ', 52000, 1, 'Còn hàng'),
    ('Gà Rán Giòn Cay (1 miếng)', 35000, 2, 'Còn hàng'),
    ('Gà Rán Không Xương (6 miếng)', 70000, 2, 'Còn hàng'),
    ('Cánh Gà Nướng Mật Ong (3 cái)', 45000, 2, 'Còn hàng'),
    ('Pizza Hải Sản (cỡ vừa)', 180000, 3, 'Còn hàng'),
    ('Pizza Thịt Nguội & Nấm (cỡ vừa)', 165000, 3, 'Còn hàng'),
    ('Mì Ý Sốt Bò Băm', 85000, 4, 'Còn hàng'),
    ('Mì Ý Carbonara', 90000, 4, 'Còn hàng'),
    ('Coca Cola (lon)', 20000, 5, 'Còn hàng'),
    ('Pepsi (lon)', 20000, 5, 'Còn hàng'),
    ('Sprite (lon)', 20000, 5, 'Còn hàng'),
    ('Trà Đào Cam Sả', 28000, 5, 'Còn hàng'),
    ('Kem Vani', 25000, 6, 'Còn hàng'),
    ('Bánh Socola Lava', 35000, 6, 'Còn hàng'),
    ('Salad Caesar', 60000, 7, 'Còn hàng'),
    ('Salad Gà Nướng', 65000, 7, 'Còn hàng'),
    ('Combo Gà & Burger (1 Gà, 1 Burger Bò, 1 Pepsi)', 99000, 8, 'Còn hàng'),
    ('Combo Gia Đình (4 Gà, 2 Mì Ý, 4 Pepsi)', 300000, 8, 'Còn hàng'),
    ('Khoai Tây Chiên (cỡ vừa)', 30000, 1, 'Còn hàng'),
    (N'Gà Rán Tẩm Bột (1 miếng)', 35000, 2, 'Hết hàng');

-- Chèn dữ liệu mẫu cho KhachHang
INSERT INTO KhachHang (TenKH, SDT, DiaChi, Email, NgaySinh) VALUES
    ('Nguyễn Thị C', '0901234567', '123 Đường ABC, Quận Ninh Kiều', 'ntc@example.com', '1990-05-15'),
    (N'Lê Văn D', '0908765432', '456 Đường XYZ, Quận Bình Thủy', 'lvd@example.com', '1988-11-20'),
    (N'Trần Kim E', '0912345678', '789 Đường Hoa, Quận Cái Răng', 'tke@example.com', '1995-02-28'),
    (N'Phạm Quang F', '0918765432', '101 Đường Trần Hưng Đạo, Quận Ninh Kiều', 'pqf@example.com', '2000-07-01'),
    (N'Hoàng Thị G', '0932109876', '22 Đường Nguyễn Trãi, Quận Bình Thủy', 'htg@example.com', '1985-09-10'),
    (N'Vũ Minh H', '0934567890', '33 Đường Lê Lợi, Quận Ô Môn', 'vmh@example.com', NULL),
    (N'Đào Thị K', '0945678901', '44 Đường 3/2, Quận Ninh Kiều', NULL, '1992-04-22'),
    (N'Ngô Đức L', '0967890123', '55 Đường Hoàng Quốc Việt, Quận Cái Răng', 'ndl@example.com', '1998-12-05');

-- Chèn dữ liệu mẫu cho Đơn hàng và Chi tiết đơn hàng
DECLARE @MaDH1 INT;
INSERT INTO DonHang (NgayLap, TongTien, TrangThaiThanhToan, MaKH) VALUES
    ('2025-06-14 10:30:00', 125000, 'Đã thanh toán', (SELECT MaKH FROM KhachHang WHERE SDT = '0901234567'));
SET @MaDH1 = SCOPE_IDENTITY();
INSERT INTO ChiTietDonHang (MaDH, MaMon, SoLuong, DonGia) VALUES
    (@MaDH1, (SELECT MaMon FROM MonAn WHERE TenMon = 'Burger Bò Phô Mai'), 1, 55000),
    (@MaDH1, (SELECT MaMon FROM MonAn WHERE TenMon = 'Gà Rán Giòn Cay (1 miếng)'), 1, 35000),
    (@MaDH1, (SELECT MaMon FROM MonAn WHERE TenMon = 'Coca Cola (lon)'), 1, 20000),
    (@MaDH1, (SELECT MaMon FROM MonAn WHERE TenMon = 'Kem Vani'), 1, 15000);

DECLARE @MaDH2 INT;
INSERT INTO DonHang (NgayLap, TongTien, TrangThaiThanhToan, MaKH) VALUES
    ('2025-06-14 14:00:00', 210000, 'Đã thanh toán', (SELECT MaKH FROM KhachHang WHERE SDT = '0908765432'));
SET @MaDH2 = SCOPE_IDENTITY();
INSERT INTO ChiTietDonHang (MaDH, MaMon, SoLuong, DonGia) VALUES
    (@MaDH2, (SELECT MaMon FROM MonAn WHERE TenMon = 'Pizza Hải Sản (cỡ vừa)'), 1, 180000),
    (@MaDH2, (SELECT MaMon FROM MonAn WHERE TenMon = 'Pepsi (lon)'), 2, 20000);

DECLARE @MaDH3 INT;
INSERT INTO DonHang (NgayLap, TongTien, TrangThaiThanhToan, MaKH) VALUES
    ('2025-06-15 11:45:00', 100000, 'Đã thanh toán', NULL);
SET @MaDH3 = SCOPE_IDENTITY();
INSERT INTO ChiTietDonHang (MaDH, MaMon, SoLuong, DonGia) VALUES
    (@MaDH3, (SELECT MaMon FROM MonAn WHERE TenMon = 'Burger Gà Giòn'), 2, 50000);

DECLARE @MaDH4 INT;
INSERT INTO DonHang (NgayLap, TongTien, TrangThaiThanhToan, MaKH) VALUES
    ('2025-06-15 19:10:00', 90000, 'Đã thanh toán', (SELECT MaKH FROM KhachHang WHERE SDT = '0912345678'));
SET @MaDH4 = SCOPE_IDENTITY();
INSERT INTO ChiTietDonHang (MaDH, MaMon, SoLuong, DonGia) VALUES
    (@MaDH4, (SELECT MaMon FROM MonAn WHERE TenMon = 'Mì Ý Carbonara'), 1, 90000);

DECLARE @MaDH5 INT;
INSERT INTO DonHang (NgayLap, TongTien, TrangThaiThanhToan, MaKH) VALUES
    ('2025-06-16 09:00:00', 289000, 'Đã thanh toán', (SELECT MaKH FROM KhachHang WHERE SDT = '0918765432'));
SET @MaDH5 = SCOPE_IDENTITY();
INSERT INTO ChiTietDonHang (MaDH, MaMon, SoLuong, DonGia) VALUES
    (@MaDH5, (SELECT MaMon FROM MonAn WHERE TenMon = 'Combo Gà & Burger (1 Gà, 1 Burger Bò, 1 Pepsi)'), 1, 99000),
    (@MaDH5, (SELECT MaMon FROM MonAn WHERE TenMon = 'Salad Caesar'), 1, 60000),
    (@MaDH5, (SELECT MaMon FROM MonAn WHERE TenMon = 'Burger Bò Phô Mai'), 1, 55000),
    (@MaDH5, (SELECT MaMon FROM MonAn WHERE TenMon = 'Trà Đào Cam Sả'), 2, 28000),
    (@MaDH5, (SELECT MaMon FROM MonAn WHERE TenMon = 'Bánh Socola Lava'), 1, 35000);

DECLARE @MaDH6 INT;
INSERT INTO DonHang (NgayLap, TongTien, TrangThaiThanhToan, MaKH) VALUES
    ('2025-06-16 14:30:00', 160000, N'Đã thanh toán', NULL);
SET @MaDH6 = SCOPE_IDENTITY();
INSERT INTO ChiTietDonHang (MaDH, MaMon, SoLuong, DonGia) VALUES
    (@MaDH6, (SELECT MaMon FROM MonAn WHERE TenMon = 'Khoai Tây Chiên (cỡ vừa)'), 2, 30000),
    (@MaDH6, (SELECT MaMon FROM MonAn WHERE TenMon = 'Gà Rán Giòn Cay (1 miếng)'), 2, 35000),
    (@MaDH6, (SELECT MaMon FROM MonAn WHERE TenMon = 'Coca Cola (lon)'), 2, 20000);

DECLARE @MaDH7 INT;
INSERT INTO DonHang (NgayLap, TongTien, TrangThaiThanhToan, MaKH) VALUES
    ('2025-06-16 21:00:00', 78000, 'Đã thanh toán', NULL);
SET @MaDH7 = SCOPE_IDENTITY();
INSERT INTO ChiTietDonHang (MaDH, MaMon, SoLuong, DonGia) VALUES
    (@MaDH7, (SELECT MaMon FROM MonAn WHERE TenMon = 'Burger Gà Giòn'), 1, 50000),
    (@MaDH7, (SELECT MaMon FROM MonAn WHERE TenMon = 'Trà Đào Cam Sả'), 1, 28000);

DECLARE @MaDH8 INT;
INSERT INTO DonHang (NgayLap, TongTien, TrangThaiThanhToan, MaKH) VALUES
    ('2025-06-16 21:15:00', 95000, 'Đã thanh toán', (SELECT MaKH FROM KhachHang WHERE SDT = '0967890123'));
SET @MaDH8 = SCOPE_IDENTITY();
INSERT INTO ChiTietDonHang (MaDH, MaMon, SoLuong, DonGia) VALUES
    (@MaDH8, (SELECT MaMon FROM MonAn WHERE TenMon = 'Mì Ý Sốt Bò Băm'), 1, 85000),
    (@MaDH8, (SELECT MaMon FROM MonAn WHERE TenMon = 'Kem Vani'), 1, 10000);