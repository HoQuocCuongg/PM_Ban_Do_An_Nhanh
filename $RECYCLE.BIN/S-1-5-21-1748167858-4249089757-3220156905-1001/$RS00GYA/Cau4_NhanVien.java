package Lab06_QuocCuong;

public class Cau4_NhanVien {
    private String maNV;
    private String hoTen;
    private double luongCB;
    private String chucVu;
    private String phongBan;

    public Cau4_NhanVien(String maNV, String hoTen, double luongCB, String chucVu, String phongBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luongCB = luongCB;
        this.chucVu = chucVu;
        this.phongBan = phongBan;
    }

    public double tinhLuong() { return luongCB * 1.2; }

    public void inThongTin() {
        System.out.printf("%s - %s | LCB: %.2f | Chức vụ: %s | PB: %s | Lương: %.2f%n",
                maNV, hoTen, luongCB, chucVu, phongBan, tinhLuong());
    }

    public static void main(String[] args) {
        Cau4_NhanVien nv = new Cau4_NhanVien("220656","HUYNH VAN TAI",5000000,"Kỹ sư","IT");
        nv.inThongTin();
    }
}

