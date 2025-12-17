package HoQuocCuong_Interface;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class HoaDonImpl implements HoaDon {
    // Thuộc tính
    private String maHoaDon;          // billId
    private String tenKhachHang;      // customerName
    private double tongTien;          // totalAmount
    private Date ngayHetHan;          // dueDate
    private boolean daThanhToan;      // isPaid
    private double phiTreHan;         // lateFee
    private Date ngayThanhToan;       // paymentDate
    
    // Định dạng số tiền và ngày tháng
    private static final NumberFormat currencyFormat = 
        NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
    private static final SimpleDateFormat dateFormat = 
        new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    
    // Constructor mặc định
    public HoaDonImpl() {
        this.maHoaDon = "";
        this.tenKhachHang = "";
        this.tongTien = 0.0;
        this.ngayHetHan = new Date();
        this.daThanhToan = false;
        this.phiTreHan = 0.0;
        this.ngayThanhToan = null;
    }
    
    // Constructor có tham số
    public HoaDonImpl(String maHoaDon, String tenKhachHang, 
                      double tongTien, Date ngayHetHan) {
        this.maHoaDon = maHoaDon;
        this.tenKhachHang = tenKhachHang;
        this.tongTien = tongTien;
        this.ngayHetHan = ngayHetHan;
        this.daThanhToan = false;
        this.phiTreHan = 0.0;
        this.ngayThanhToan = null;
    }
    
    // Getter và Setter
    public String getMaHoaDon() {
        return maHoaDon;
    }
    
    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }
    
    public String getTenKhachHang() {
        return tenKhachHang;
    }
    
    public void setTenKhachHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }
    
    public double getTongTien() {
        return tongTien;
    }
    
    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }
    
    public Date getNgayHetHan() {
        return ngayHetHan;
    }
    
    public void setNgayHetHan(Date ngayHetHan) {
        this.ngayHetHan = ngayHetHan;
    }
    
    public boolean isDaThanhToan() {
        return daThanhToan;
    }
    
    public double getPhiTreHan() {
        return phiTreHan;
    }
    
    public Date getNgayThanhToan() {
        return ngayThanhToan;
    }
    
    // Implement các phương thức từ interface HoaDon
    @Override
    public void hienThiThongTin() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                   THONG TIN HOA DON                        ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ Ma hoa don        : " + String.format("%-37s", maHoaDon) + "║");
        System.out.println("║ Ten khach hang    : " + String.format("%-37s", tenKhachHang) + "║");
        System.out.println("║ Tong tien         : " + String.format("%-37s", currencyFormat.format(tongTien)) + "║");
        System.out.println("║ Ngay het han      : " + String.format("%-37s", dateFormat.format(ngayHetHan)) + "║");
        System.out.println("║ Trang thai        : " + String.format("%-37s", daThanhToan ? "✓ Da thanh toan" : "✗ Chua thanh toan") + "║");
        
        if (phiTreHan > 0) {
            System.out.println("║ Phi tre han       : " + String.format("%-37s", currencyFormat.format(phiTreHan)) + "║");
        }
        
        if (daThanhToan && ngayThanhToan != null) {
            System.out.println("║ Ngay thanh toan   : " + String.format("%-37s", dateFormat.format(ngayThanhToan)) + "║");
        }
        
        double tongThanhToan = tongTien + phiTreHan;
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ TONG THANH TOAN   : " + String.format("%-37s", currencyFormat.format(tongThanhToan)) + "║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
    
    @Override
    public void tinhPhiTreHan() {
        if (daThanhToan) {
            System.out.println("⚠ Hoa don " + maHoaDon + " da duoc thanh toan. Khong tinh phi tre han!");
            return;
        }
        
        Date ngayHienTai = new Date();
        
        // Kiểm tra xem đã quá hạn chưa
        if (ngayHienTai.after(ngayHetHan)) {
            // Tính số ngày trễ
            long diffInMillies = ngayHienTai.getTime() - ngayHetHan.getTime();
            long soNgayTre = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
            
            // Tính phí trễ hạn: 2% trên tổng tiền cho mỗi ngày trễ (tối đa 30 ngày)
            double tyLePhi = 0.02; // 2% mỗi ngày
            soNgayTre = Math.min(soNgayTre, 30); // Tối đa 30 ngày
            
            double phiTreHanMoi = tongTien * tyLePhi * soNgayTre;
            
            if (phiTreHanMoi > phiTreHan) {
                phiTreHan = phiTreHanMoi;
                System.out.println("⚠ HOA DON QUA HAN!");
                System.out.println("  - Ma hoa don: " + maHoaDon);
                System.out.println("  - So ngay tre: " + soNgayTre + " ngay");
                System.out.println("  - Phi tre han: " + currencyFormat.format(phiTreHan));
                System.out.println("  - Tong phai tra: " + currencyFormat.format(tongTien + phiTreHan));
            }
        } else {
            long diffInMillies = ngayHetHan.getTime() - ngayHienTai.getTime();
            long soNgayConLai = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
            System.out.println("✓ Hoa don " + maHoaDon + " chua het han. Con " + soNgayConLai + " ngay.");
        }
    }
    
    @Override
    public void danhDauDaThanhToan() {
        if (daThanhToan) {
            System.out.println("⚠ Hoa don " + maHoaDon + " da duoc thanh toan truoc do!");
            System.out.println("  - Ngay thanh toan: " + dateFormat.format(ngayThanhToan));
            return;
        }
        
        // Tính phí trễ hạn trước khi thanh toán
        tinhPhiTreHan();
        
        daThanhToan = true;
        ngayThanhToan = new Date();
        
        System.out.println("\n════════════════════════════════════════════════════════════");
        System.out.println("✓ DA THANH TOAN HOA DON: " + maHoaDon);
        System.out.println("════════════════════════════════════════════════════════════");
        System.out.println("Khach hang      : " + tenKhachHang);
        System.out.println("Tien hoa don    : " + currencyFormat.format(tongTien));
        if (phiTreHan > 0) {
            System.out.println("Phi tre han     : " + currencyFormat.format(phiTreHan));
        }
        System.out.println("Tong da tra     : " + currencyFormat.format(tongTien + phiTreHan));
        System.out.println("Ngay thanh toan : " + dateFormat.format(ngayThanhToan));
        System.out.println("════════════════════════════════════════════════════════════\n");
    }
    
    // Phương thức bổ sung
    public boolean kiemTraQuaHan() {
        Date ngayHienTai = new Date();
        return ngayHienTai.after(ngayHetHan) && !daThanhToan;
    }
    
    public long soNgayConLai() {
        if (daThanhToan) {
            return -1; // Đã thanh toán
        }
        
        Date ngayHienTai = new Date();
        long diffInMillies = ngayHetHan.getTime() - ngayHienTai.getTime();
        return TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public String toString() {
        return "HoaDon[" + maHoaDon + "] - " + tenKhachHang + 
               " - " + currencyFormat.format(tongTien) + 
               " - " + (daThanhToan ? "Da thanh toan" : "Chua thanh toan");
    }
}