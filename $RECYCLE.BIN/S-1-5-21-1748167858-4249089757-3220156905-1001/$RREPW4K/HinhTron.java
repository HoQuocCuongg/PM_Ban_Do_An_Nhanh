public class HinhTron {
    private double banKinh;
    private String mauSac;
    private double duongKinh;
    private double dienTich;
    private double chuVi;

    public HinhTron(double banKinh, String mauSac) {
        this.banKinh = banKinh;
        this.mauSac = mauSac;
        this.duongKinh = banKinh * 2;
        this.dienTich = tinhDienTich();
        this.chuVi = tinhChuVi();
    }

    public void setBanKinh(double banKinh) {
        this.banKinh = banKinh;
        this.duongKinh = banKinh * 2;
        this.dienTich = tinhDienTich();
        this.chuVi = tinhChuVi();
    }

    public double tinhDienTich() {
        return Math.PI * banKinh * banKinh;
    }

    public double tinhChuVi() {
        return 2 * Math.PI * banKinh;
    }

    public void inThongTin() {
        System.out.println("=== Thông tin hình tròn ===");
        System.out.println("Màu sắc: " + mauSac);
        System.out.println("Bán kính: " + banKinh);
        System.out.println("Đường kính: " + duongKinh);
        System.out.println("Diện tích: " + String.format("%.2f", dienTich));
        System.out.println("Chu vi: " + String.format("%.2f", chuVi));
    }

    public static void main(String[] args) {
        HinhTron ht = new HinhTron(5, "Đỏ");
        ht.inThongTin();

        System.out.println("\nSau khi đổi bán kính:");
        ht.setBanKinh(8);
        ht.inThongTin();
    }
}
