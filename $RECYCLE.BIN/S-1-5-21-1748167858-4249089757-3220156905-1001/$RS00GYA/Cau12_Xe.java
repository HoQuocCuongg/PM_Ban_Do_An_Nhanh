package Lab06_QuocCuong;

public class Cau12_Xe {
    protected String hang;
    protected double tocDo;
    protected String mauSac;
    protected int soBanh;
    protected double gia;

    public Cau12_Xe(String hang, double tocDo, String mauSac, int soBanh, double gia) {
        this.hang = hang;
        this.tocDo = tocDo;
        this.mauSac = mauSac;
        this.soBanh = soBanh;
        this.gia = gia;
    }

    // Di chuyển mặc định
    public void diChuyen() {
        System.out.println(hang + " đang di chuyển với tốc độ " + tocDo + " km/h");
    }

    public void tangToc(double delta) {
        tocDo += delta;
    }

    public void giamToc(double delta) {
        tocDo = Math.max(0, tocDo - delta);
    }

    public void inThongTin() {
        System.out.printf("%s | %s | %d bánh | %.1f km/h | Giá: %.0f%n",
                hang, mauSac, soBanh, tocDo, gia);
    }
}

// ===================== LỚP CON =====================

class XeMay extends Cau12_Xe {
    public XeMay(String hang, double tocDo, String mauSac, double gia) {
        super(hang, tocDo, mauSac, 2, gia);
    }

    @Override
    public void diChuyen() {
        System.out.println("Xe máy đang chạy bon bon trên đường!");
    }
}

class XeHoi extends Cau12_Xe {
    public XeHoi(String hang, double tocDo, String mauSac, double gia) {
        super(hang, tocDo, mauSac, 4, gia);
    }

    @Override
    public void diChuyen() {
        System.out.println("Xe hơi đang chạy êm ái với tốc độ " + tocDo + " km/h");
    }
}

// ===================== DEMO =====================

class Cau12_XeDemo {
    public static void main(String[] args) {
        XeMay xm = new XeMay("Honda", 40, "Đỏ", 30000000);
        XeHoi xh = new XeHoi("Toyota", 60, "Trắng", 800000000);

        xm.diChuyen();
        xm.tangToc(10);
        xm.inThongTin();

        xh.diChuyen();
        xh.giamToc(20);
        xh.inThongTin();
    }
}
