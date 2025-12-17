// Lớp cha (có thể là sản phẩm chung)
class SanPham {
    protected String maSP;
    protected String tenSP;
    protected double gia;

    public SanPham(String maSP, String tenSP, double gia) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.gia = gia;
    }

    public double getGia() {
        return gia;
    }

    public void inThongTin() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "SanPham{" +
                "maSP='" + maSP + '\'' +
                ", tenSP='" + tenSP + '\'' +
                ", gia=" + gia +
                '}';
    }
}

// Lớp con Sach kế thừa SanPham
public class Sach extends SanPham {
    private String tacGia;
    private String theLoai;

    // Constructor
    public Sach(String maSach, String tenSach, String tacGia, String theLoai, double gia) {
        super(maSach, tenSach, gia); // gọi constructor lớp cha
        this.tacGia = tacGia;
        this.theLoai = theLoai;
    }

    // Giảm giá
    public void giamGia(double phanTram) {
        if (phanTram > 0 && phanTram <= 100) {
            this.gia = this.gia * (1 - phanTram / 100);
        } else {
            System.out.println("Phần trăm giảm giá không hợp lệ!");
        }
    }

    // Override getGia() nếu muốn
    @Override
    public double getGia() {
        return this.gia;
    }

    // In thông tin
    @Override
    public void inThongTin() {
        System.out.println(this.toString());
    }

    // toString() được Eclipse tạo sẵn
    @Override
    public String toString() {
        return "Sach{" +
                "maSach='" + maSP + '\'' +
                ", tenSach='" + tenSP + '\'' +
                ", tacGia='" + tacGia + '\'' +
                ", theLoai='" + theLoai + '\'' +
                ", gia=" + gia +
                '}';
    }

    // Getter và Setter nếu cần
    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }
}
