// Lớp cha Shape
public abstract class Shape {
    protected String tenHinh;
    protected double chieuDai;
    protected double chieuRong;
    protected double banKinh;
    protected double dienTich;

    // Constructor
    public Shape(String tenHinh) {
        this.tenHinh = tenHinh;
    }

    // Phương thức abstract để tính diện tích, sẽ override ở lớp con
    public abstract void tinhDienTich();

    // Tính chu vi (mỗi hình có thể override nếu cần)
    public abstract double tinhChuVi();

    // Set kích thước (chiều dài, chiều rộng hoặc bán kính)
    public void setKichThuoc(double chieuDai, double chieuRong, double banKinh) {
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
        this.banKinh = banKinh;
    }

    // In thông tin hình
    public void inThongTin() {
        System.out.println("Tên hình: " + tenHinh);
        System.out.println("Chiều dài: " + chieuDai);
        System.out.println("Chiều rộng: " + chieuRong);
        System.out.println("Bán kính: " + banKinh);
        System.out.println("Diện tích: " + dienTich);
        System.out.println("Chu vi: " + tinhChuVi());
    }
}

// Lớp con Rectangle
class Rectangle extends Shape {

    public Rectangle(double chieuDai, double chieuRong) {
        super("Hình chữ nhật");
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    @Override
    public void tinhDienTich() {
        this.dienTich = chieuDai * chieuRong;
    }

    @Override
    public double tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }
}

// Lớp con Circle
class Circle extends Shape {

    public Circle(double banKinh) {
        super("Hình tròn");
        this.banKinh = banKinh;
    }

    @Override
    public void tinhDienTich() {
        this.dienTich = Math.PI * banKinh * banKinh;
    }

    @Override
    public double tinhChuVi() {
        return 2 * Math.PI * banKinh;
    }
}

// Ví dụ sử dụng
class Main {
    public static void main(String[] args) {
        Shape hinhChuNhat = new Rectangle(5, 3);
        hinhChuNhat.tinhDienTich();
        hinhChuNhat.inThongTin();

        System.out.println();

        Shape hinhTron = new Circle(4);
        hinhTron.tinhDienTich();
        hinhTron.inThongTin();
    }
}
