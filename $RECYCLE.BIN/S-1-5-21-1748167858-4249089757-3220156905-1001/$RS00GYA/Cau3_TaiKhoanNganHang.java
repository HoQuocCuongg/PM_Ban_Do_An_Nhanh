package Lab06_QuocCuong;

public class Cau3_TaiKhoanNganHang {
    private String soTK;
    private String tenChuTK;
    private double soDu;
    private String nganHang;
    private boolean trangThai;

    public Cau3_TaiKhoanNganHang(String soTK, String tenChuTK, double soDu, String nganHang, boolean trangThai) {
        this.soTK = soTK;
        this.tenChuTK = tenChuTK;
        this.soDu = Math.max(0, soDu);
        this.nganHang = nganHang;
        this.trangThai = trangThai;
    }

    public void napTien(double amount) {
        if (amount > 0 && trangThai) this.soDu += amount;
    }

    public boolean rutTien(double amount) {
        if (!trangThai || amount <= 0) return false;
        if (amount <= soDu) { soDu -= amount; return true; }
        return false;
    }

    public void inThongTin() {
        System.out.printf("TK %s - %s | Số dư: %.2f | Ngân hàng: %s | Active: %b%n",
                soTK, tenChuTK, soDu, nganHang, trangThai);
    }

    public static void main(String[] args) {
        Cau3_TaiKhoanNganHang tk = new Cau3_TaiKhoanNganHang("0942901122","HUYNH VAN TAI",1000,"VietBank", true);
        tk.napTien(500);
        if (tk.rutTien(200)) System.out.println("Rút thành công");
        tk.inThongTin();
    }
}
