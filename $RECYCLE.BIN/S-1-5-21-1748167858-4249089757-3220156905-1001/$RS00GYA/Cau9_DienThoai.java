package Lab06_QuocCuong;

public class Cau9_DienThoai {
    private String maDT;
    private String tenDT;
    private double giaBan;
    private String hangSX;

    public Cau9_DienThoai(String maDT, String tenDT, double giaBan, String hangSX) {
        this.maDT = maDT;
        this.tenDT = tenDT;
        this.giaBan = Math.max(0, giaBan);
        this.hangSX = hangSX;
    }

    public void inThongTin() {
        System.out.printf("Mã ĐT: %s | Tên: %s | Giá: %.2f | Hãng: %s%n",
                maDT, tenDT, giaBan, hangSX);
    }

    public static void main(String[] args) {
        Cau9_DienThoai dt = new Cau9_DienThoai("DT01","Samsung A54",8500000,"Samsung");
        dt.inThongTin();
    }
}
