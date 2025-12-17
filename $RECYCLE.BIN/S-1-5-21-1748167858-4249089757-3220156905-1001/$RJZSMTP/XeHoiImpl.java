package HoQuocCuong_Interface;
public class XeHoiImpl implements XeHoi {
    // Thuộc tính
    private String hangXe;        // Hãng xe
    private String mauXe;         // Mẫu xe
    private int namSanXuat;       // Năm sản xuất
    private String loaiNhienLieu; // Loại nhiên liệu
    private double soKmDaDi;      // Số km đã đi
    
    private boolean dongCoChay;   // Trạng thái động cơ
    private double tocDo;         // Tốc độ hiện tại
    
    // Constructor mặc định
    public XeHoiImpl() {
        this.hangXe = "Chua xac dinh";
        this.mauXe = "Chua xac dinh";
        this.namSanXuat = 0;
        this.loaiNhienLieu = "Chua xac dinh";
        this.soKmDaDi = 0.0;
        this.dongCoChay = false;
        this.tocDo = 0.0;
    }
    
    // Constructor có tham số
    public XeHoiImpl(String hangXe, String mauXe, int namSanXuat, 
                     String loaiNhienLieu, double soKmDaDi) {
        this.hangXe = hangXe;
        this.mauXe = mauXe;
        this.namSanXuat = namSanXuat;
        this.loaiNhienLieu = loaiNhienLieu;
        this.soKmDaDi = soKmDaDi;
        this.dongCoChay = false;
        this.tocDo = 0.0;
    }
    
    // Getter và Setter
    public String getHangXe() {
        return hangXe;
    }
    
    public void setHangXe(String hangXe) {
        this.hangXe = hangXe;
    }
    
    public String getMauXe() {
        return mauXe;
    }
    
    public void setMauXe(String mauXe) {
        this.mauXe = mauXe;
    }
    
    public int getNamSanXuat() {
        return namSanXuat;
    }
    
    public void setNamSanXuat(int namSanXuat) {
        this.namSanXuat = namSanXuat;
    }
    
    public String getLoaiNhienLieu() {
        return loaiNhienLieu;
    }
    
    public void setLoaiNhienLieu(String loaiNhienLieu) {
        this.loaiNhienLieu = loaiNhienLieu;
    }
    
    public double getSoKmDaDi() {
        return soKmDaDi;
    }
    
    public void setSoKmDaDi(double soKmDaDi) {
        this.soKmDaDi = soKmDaDi;
    }
    
    public boolean isDongCoChay() {
        return dongCoChay;
    }
    
    public double getTocDo() {
        return tocDo;
    }
    
    // Implement phương thức từ interface XeHoi
    @Override
    public void hienThiThongTin() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              THONG TIN CHI TIET XE HOI                     ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ Hang xe               : " + String.format("%-32s", hangXe) + "║");
        System.out.println("║ Mau xe                : " + String.format("%-32s", mauXe) + "║");
        System.out.println("║ Nam san xuat          : " + String.format("%-32s", namSanXuat) + "║");
        System.out.println("║ Loai nhien lieu       : " + String.format("%-32s", loaiNhienLieu) + "║");
        System.out.println("║ So km da di           : " + String.format("%-32s", String.format("%.2f km", soKmDaDi)) + "║");
        System.out.println("║ Trang thai dong co    : " + String.format("%-32s", dongCoChay ? "Dang chay" : "Dang tat") + "║");
        System.out.println("║ Toc do hien tai       : " + String.format("%-32s", String.format("%.2f km/h", tocDo)) + "║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
    
    @Override
    public void batDongCo() {
        if (dongCoChay) {
            System.out.println("⚠ Dong co " + hangXe + " " + mauXe + " dang chay roi!");
        } else {
            dongCoChay = true;
            System.out.println("✓ Dong co " + hangXe + " " + mauXe + " da duoc BAT!");
            System.out.println("  Vroom vroom... 🚗");
        }
    }
    
    @Override
    public void phanh() {
        if (!dongCoChay) {
            System.out.println("⚠ Xe dang tat, khong can phanh!");
        } else if (tocDo == 0) {
            System.out.println("⚠ Xe dang dung yen, khong can phanh!");
        } else {
            double tocDoCu = tocDo;
            tocDo = Math.max(0, tocDo - 20); // Giảm tốc độ 20 km/h
            System.out.println("🛑 PHANH! Toc do giam tu " + String.format("%.2f", tocDoCu) + 
                             " km/h xuong " + String.format("%.2f", tocDo) + " km/h");
            
            if (tocDo == 0) {
                System.out.println("✓ Xe da dung hoan toan!");
            }
        }
    }
    
    // Phương thức bổ sung
    public void tangToc(double tangThem) {
        if (!dongCoChay) {
            System.out.println("⚠ Hay bat dong co truoc khi tang toc!");
        } else {
            tocDo += tangThem;
            System.out.println("🏎 Tang toc! Toc do hien tai: " + String.format("%.2f", tocDo) + " km/h");
        }
    }
    
    public void tatDongCo() {
        if (!dongCoChay) {
            System.out.println("⚠ Dong co da tat roi!");
        } else if (tocDo > 0) {
            System.out.println("⚠ Hay giam toc do xuong 0 truoc khi tat dong co!");
        } else {
            dongCoChay = false;
            System.out.println("✓ Dong co " + hangXe + " " + mauXe + " da duoc TAT!");
        }
    }
    
    public void laiXe(double khoangCach) {
        if (!dongCoChay) {
            System.out.println("⚠ Hay bat dong co truoc khi lai xe!");
        } else {
            soKmDaDi += khoangCach;
            System.out.println("🚗 Da lai xe " + khoangCach + " km. Tong so km: " + 
                             String.format("%.2f", soKmDaDi) + " km");
        }
    }
    
    @Override
    public String toString() {
        return hangXe + " " + mauXe + " (" + namSanXuat + ")";
    }
}