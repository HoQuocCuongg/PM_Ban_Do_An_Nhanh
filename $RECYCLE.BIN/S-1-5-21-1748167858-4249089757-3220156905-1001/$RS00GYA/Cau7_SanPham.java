package Lab06_QuocCuong;

public class Cau7_SanPham {
    private String maSP;
    private String tenSP;
    private double donGia;
    private int soLuong;

    public Cau7_SanPham(String maSP, String tenSP, double donGia, int soLuong) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.donGia = Math.max(0, donGia);
        this.soLuong = Math.max(0, soLuong);
    }

    public double tinhThanhTien() {
        return donGia * soLuong;
    }

    public void inThongTin() {
        System.out.printf("Mã SP: %s | Tên SP: %s | Đơn giá: %.2f | SL: %d | Thành tiền: %.2f%n",
                maSP, tenSP, donGia, soLuong, tinhThanhTien());
    }

    public static void main(String[] args) {
        Cau7_SanPham sp = new Cau7_SanPham("SP01","Cà phê sữa",25000,3);
        sp.inThongTin();
    }
}
