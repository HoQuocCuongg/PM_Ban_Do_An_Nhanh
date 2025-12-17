package Lab06_QuocCuong;

public class Cau6_NhanVien {
    private String maNV;
    private String hoTen;
    private double luongCoBan;
    private double phuCap;

    public Cau6_NhanVien(String maNV, String hoTen, double luongCoBan, double phuCap) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luongCoBan = Math.max(0, luongCoBan);
        this.phuCap = Math.max(0, phuCap);
    }

    public double tinhLuong() {
        return luongCoBan + phuCap;
    }

    public void inThongTin() {
        System.out.printf("Mã NV: %s | Họ tên: %s | Lương: %.2f%n",
                maNV, hoTen, tinhLuong());
    }

    public static void main(String[] args) {
        Cau6_NhanVien nv = new Cau6_NhanVien("220656","HUYNH VAN TAI",7000000,1500000);
        nv.inThongTin();
    }
}
