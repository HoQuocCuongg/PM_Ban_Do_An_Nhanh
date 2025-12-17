package Lab06_QuocCuong;

public class Cau8_HinhTron {
    private double banKinh;

    public Cau8_HinhTron(double banKinh) {
        this.banKinh = Math.max(0, banKinh);
    }

    public double tinhChuVi() {
        return 2 * Math.PI * banKinh;
    }

    public double tinhDienTich() {
        return Math.PI * banKinh * banKinh;
    }

    public void inThongTin() {
        System.out.printf("Bán kính: %.2f | Chu vi: %.2f | Diện tích: %.2f%n",
                banKinh, tinhChuVi(), tinhDienTich());
    }

    public static void main(String[] args) {
        Cau8_HinhTron ht = new Cau8_HinhTron(5);
        ht.inThongTin();
    }
}
