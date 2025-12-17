public class TaiKhoanNganHang {
    private String soTK;
    private String tenChuTK;
    private double soDu;
    private String nganHang;
    private boolean trangThai;

    public TaiKhoanNganHang(String soTK, String tenChuTK, double soDu, String nganHang) {
        this.soTK = soTK;
        this.tenChuTK = tenChuTK;
        this.soDu = soDu;
        this.nganHang = nganHang;
        this.trangThai = true;
    }

    public void napTien(double soTien) {
        if (!trangThai) {
            System.out.println("Tài khoản đang bị khóa!");
            return;
        }
        if (soTien <= 0) {
            System.out.println("Số tiền nạp không hợp lệ!");
            return;
        }
        soDu += soTien;
        System.out.println("Nạp tiền thành công: +" + soTien);
    }

    public void rutTien(double soTien) {
        if (!trangThai) {
            System.out.println("Tài khoản đang bị khóa!");
            return;
        }
        if (soTien <= 0) {
            System.out.println("Số tiền rút không hợp lệ!");
            return;
        }
        if (soTien > soDu) {
            System.out.println("Số dư không đủ!");
            return;
        }
        soDu -= soTien;
        System.out.println("Rút tiền thành công: -" + soTien);
    }

    public double kiemTraSoDu() {
        return soDu;
    }

    public void inThongTin() {
        System.out.println("=== THÔNG TIN TÀI KHOẢN ===");
        System.out.println("Số TK: " + soTK);
        System.out.println("Chủ TK: " + tenChuTK);
        System.out.println("Ngân hàng: " + nganHang);
        System.out.println("Số dư: " + soDu);
        System.out.println("Trạng thái: " + (trangThai ? "Hoạt động" : "Bị khóa"));
    }

    public static void main(String[] args) {
        TaiKhoanNganHang tk = new TaiKhoanNganHang(
                "0123456789",
                "Nguyen Van A",
                5_000_000,
                "Vietcombank"
        );

        tk.inThongTin();

        tk.napTien(2_000_000);
        tk.rutTien(1_500_000);

        System.out.println("Số dư hiện tại: " + tk.kiemTraSoDu());
    }
}
