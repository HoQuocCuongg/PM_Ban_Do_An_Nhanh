package Lab06_QuocCuong;

// Lớp cha Shape
public class Cau10_Shape {
    protected String tenHinh;
    protected double chieuDai;
    protected double chieuRong;
    protected double banKinh;

    public Cau10_Shape(String tenHinh, double chieuDai, double chieuRong, double banKinh) {
        this.tenHinh = tenHinh;
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
        this.banKinh = banKinh;
    }

    public double tinhDienTich() { 
        return 0; 
    }

    public double tinhChuVi() { 
        return 0; 
    }

    public void setKichThuoc(double dai, double rong, double bk) {
        this.chieuDai = dai;
        this.chieuRong = rong;
        this.banKinh = bk;
    }

    public void inThongTin() {
        System.out.printf("%s | Diện tích: %.2f | Chu vi: %.2f%n",
                tenHinh, tinhDienTich(), tinhChuVi());
    }
}

// ----------------- LỚP CON -----------------

class HinhChuNhat extends Cau10_Shape {
    public HinhChuNhat(double dai, double rong) {
        super("Hình chữ nhật", dai, rong, 0);
    }

    @Override
    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    @Override
    public double tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }
}

class HinhVuong extends Cau10_Shape {
    public HinhVuong(double canh) {
        super("Hình vuông", canh, canh, 0);
    }

    @Override
    public double tinhDienTich() {
        return chieuDai * chieuDai;
    }

    @Override
    public double tinhChuVi() {
        return 4 * chieuDai;
    }
}

class HinhTron extends Cau10_Shape {
    public HinhTron(double r) {
        super("Hình tròn", 0, 0, r);
    }

    @Override
    public double tinhDienTich() {
        return Math.PI * banKinh * banKinh;
    }

    @Override
    public double tinhChuVi() {
        return 2 * Math.PI * banKinh;
    }
}

// ----------------- DEMO -----------------

class Cau10_ShapeDemo {
    public static void main(String[] args) {
        Cau10_Shape[] danhSach = {
                new HinhChuNhat(4, 2),
                new HinhVuong(3),
                new HinhTron(2)
        };

        for (Cau10_Shape h : danhSach) {
            h.inThongTin();
        }
    }
}
