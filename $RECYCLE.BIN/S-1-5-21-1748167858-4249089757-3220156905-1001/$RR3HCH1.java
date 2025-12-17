
public class Bai05_NhanVienPartTime extends Bai04_NhanVien {
    private int gioLam;
    private double luongTheoGio;

    public Bai05_NhanVienPartTime(String id, String name, double heSoLuong, int gioLam, double luongTheoGio) {
        super(id, name, heSoLuong);
        this.gioLam = gioLam;
        this.luongTheoGio = luongTheoGio;
    }

    public double tinhThuNhapThang() {
        return gioLam * luongTheoGio;
    }

    @Override
    public void inThongTin() {
        super.inThongTin();
        System.out.println("Thu nhap part-time: " + tinhThuNhapThang());
    }

    public static void main(String[] args) {
        Bai05_NhanVienPartTime p = new Bai05_NhanVienPartTime("PT01","Le Thi C",1.0,80,20000);
        p.inThongTin();
    }
}
