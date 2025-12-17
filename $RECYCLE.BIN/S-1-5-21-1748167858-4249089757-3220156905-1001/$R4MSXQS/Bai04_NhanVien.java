
public class Bai04_NhanVien {
    private String id, name;
    private double heSoLuong, luongCoBan = 1500000;

    public Bai04_NhanVien(String id, String name, double heSoLuong) {
        this.id = id; this.name = name; this.heSoLuong = heSoLuong;
    }

    public double tinhLuong() {
        return heSoLuong * luongCoBan;
    }

    public void tangLuong(double phanTram) {
        heSoLuong += heSoLuong * phanTram/100.0;
    }

    public void inThongTin() {
        System.out.println(id + " - " + name + " - HeSo: " + heSoLuong + " - Luong: " + tinhLuong());
    }

    public static void main(String[] args) {
        Bai04_NhanVien nv = new Bai04_NhanVien("NV01", "Tran Van B", 2.5);
        nv.inThongTin();
        nv.tangLuong(10);
        nv.inThongTin();
    }
}
