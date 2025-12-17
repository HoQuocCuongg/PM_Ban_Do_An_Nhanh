public class HocSinh {
    private String ten;
    private double toan, van, anh;
    private double dtb;

    public HocSinh(String ten, double toan, double van, double anh) {
        this.ten = ten;
        this.toan = toan;
        this.van = van;
        this.anh = anh;
        tinhDTB();
    }

    public void tinhDTB() {
        dtb = (toan + van + anh) / 3;
    }

    public String xepLoai() {
        if (dtb >= 9) return "Xuất sắc";
        else if (dtb >= 8) return "Giỏi";
        else if (dtb >= 6.5) return "Khá";
        else if (dtb >= 5) return "Trung bình";
        else return "Yếu";
    }

    public void updateDiem(double toan, double van, double anh) {
        this.toan = toan;
        this.van = van;
        this.anh = anh;
        tinhDTB();
    }

    public void inThongTin() {
        System.out.println("Tên: " + ten);
        System.out.println("Toán: " + toan + ", Văn: " + van + ", Anh: " + anh);
        System.out.println("Điểm TB: " + dtb);
        System.out.println("Xếp loại: " + xepLoai());
    }
}
