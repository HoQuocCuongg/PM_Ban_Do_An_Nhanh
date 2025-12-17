// Lớp cha PhuongTien
class PhuongTien {
    protected String hang;
    protected double tocDo;
    protected String mauSac;
    protected int soBanh;
    protected double gia;

    // Constructor
    public PhuongTien(String hang, double tocDo, String mauSac, int soBanh, double gia) {
        this.hang = hang;
        this.tocDo = tocDo;
        this.mauSac = mauSac;
        this.soBanh = soBanh;
        this.gia = gia;
    }

    // Phương thức di chuyển (có thể override)
    public void diChuyen() {
        System.out.println("Phương tiện đang di chuyển.");
    }

    // In thông tin
    public void inThongTin() {
        System.out.println("Hãng: " + hang);
        System.out.println("Tốc độ: " + tocDo + " km/h");
        System.out.println("Màu sắc: " + mauSac);
        System.out.println("Số bánh: " + soBanh);
        System.out.println("Giá: " + gia + " triệu VNĐ");
    }
}

// Lớp con Xe kế thừa PhuongTien
public class Xe extends PhuongTien {

    // Constructor
    public Xe(String hang, double tocDo, String mauSac, int soBanh, double gia) {
        super(hang, tocDo, mauSac, soBanh, gia);
    }

    // Override phương thức diChuyen
    @Override
    public void diChuyen() {
        System.out.println("Xe " + hang + " đang di chuyển với tốc độ " + tocDo + " km/h.");
    }

    // Tăng tốc
    public void tangToc(double tangThem) {
        if (tangThem > 0) {
            tocDo += tangThem;
            System.out.println("Tốc độ hiện tại: " + tocDo + " km/h");
        } else {
            System.out.println("Giá trị tăng tốc không hợp lệ.");
        }
    }

    // Giảm tốc
    public void giamToc(double giamBot) {
        if (giamBot > 0 && tocDo - giamBot >= 0) {
            tocDo -= giamBot;
            System.out.println("Tốc độ hiện tại: " + tocDo + " km/h");
        } else {
            System.out.println("Giá trị giảm tốc không hợp lệ.");
        }
    }

    // Override inThongTin nếu muốn bổ sung
    @Override
    public void inThongTin() {
        System.out.println("=== Thông tin Xe ===");
        super.inThongTin();
    }
}

// Ví dụ sử dụng
class Main {
    public static void main(String[] args) {
        Xe xe1 = new Xe("Toyota", 80, "Đỏ", 4, 700);
        xe1.inThongTin();
        xe1.diChuyen();
        xe1.tangToc(20);
        xe1.giamToc(50);
    }
}
