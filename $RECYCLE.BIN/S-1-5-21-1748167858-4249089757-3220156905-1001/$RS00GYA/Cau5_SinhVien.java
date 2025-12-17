package Lab06_QuocCuong;

public class Cau5_SinhVien {
    private String maSV;
    private String hoTen;
    private double diemTB;

    public Cau5_SinhVien(String maSV, String hoTen, double diemTB) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.diemTB = Math.max(0, Math.min(diemTB, 10));
    }

    public String xepLoai() {
        if (diemTB >= 8) return "Giỏi";
        if (diemTB >= 6.5) return "Khá";
        if (diemTB >= 5) return "Trung bình";
        return "Yếu";
    }

    public void inThongTin() {
        System.out.printf("Mã SV: %s | Họ tên: %s | Điểm TB: %.2f | Xếp loại: %s%n",
                maSV, hoTen, diemTB, xepLoai());
    }

    public static void main(String[] args) {
        Cau5_SinhVien sv = new Cau5_SinhVien("SV01", "Huỳnh Văn Tài", 8.2);
        sv.inThongTin();
    }
}
