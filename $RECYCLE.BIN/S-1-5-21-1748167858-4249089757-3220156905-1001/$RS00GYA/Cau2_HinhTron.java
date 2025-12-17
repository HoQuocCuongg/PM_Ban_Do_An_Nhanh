package Lab06_HuynhTai;

public class Cau2_HinhTron {
    private double banKinh;
    private String mauSac;
    private double duongKinh;
    private double dienTich;
    private double chuVi;

    public Cau2_HinhTron(double banKinh, String mauSac) {
        this.banKinh = banKinh;
        this.mauSac = mauSac;
        this.duongKinh = 2 * banKinh;
        this.dienTich = tinhDienTich();
        this.chuVi = tinhChuVi();
    }

    public double getBanKinh() { return banKinh; }
    public void setBanKinh(double banKinh) {
        this.banKinh = banKinh;
        this.duongKinh = 2 * banKinh;
        this.dienTich = tinhDienTich();
        this.chuVi = tinhChuVi();
    }

    public String getMauSac() { return mauSac; }
    public void setMauSac(String mauSac) { this.mauSac = mauSac; }

    public double tinhDienTich() { return Math.PI * banKinh * banKinh; }
    public double tinhChuVi() { return 2 * Math.PI * banKinh; }

    public void inThongTin() {
        System.out.printf("HinhTron{r=%.2f, d=%.2f, S=%.2f, P=%.2f, color=%s}%n",
                banKinh, duongKinh, dienTich, chuVi, mauSac);
    }

    public static void main(String[] args) {
        Cau2_HinhTron h = new Cau2_HinhTron(3.0,"Xanh");
        h.inThongTin();
        h.setBanKinh(4.0);
        h.inThongTin();
    }
}
