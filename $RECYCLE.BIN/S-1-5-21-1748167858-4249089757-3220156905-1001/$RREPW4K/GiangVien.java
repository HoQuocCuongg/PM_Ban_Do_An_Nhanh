public class GiangVien {
    // Thuộc tính
    private String maGV;
    private String hoTen;
    private String hocVi;      // ví dụ: Thạc sĩ, Tiến sĩ
    private double heSoLuong;
    private String khoa;

    // Constructor
    public GiangVien(String maGV, String hoTen, String hocVi, double heSoLuong, String khoa) {
        this.maGV = maGV;
        this.hoTen = hoTen;
        this.hocVi = hocVi;
        this.heSoLuong = heSoLuong;
        this.khoa = khoa;
    }

    // Setter cho hocVi
    public void setHocVi(String hocVi) {
        this.hocVi = hocVi;
    }

    // Tăng hệ số lương
    public void tangHeSoLuong(double tangThem) {
        if (tangThem > 0) {
            this.heSoLuong += tangThem;
        } else {
            System.out.println("Giá trị tăng hệ số lương không hợp lệ.");
        }
    }

    // Tính lương (giả sử lương cơ bản = 1.5 triệu)
    public double tinhLuong() {
        double luongCoBan = 1_500_000;
        return luongCoBan * heSoLuong;
    }

    // In thông tin giảng viên
    public void inThongTin() {
        System.out.println("Mã GV: " + maGV);
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Học vị: " + hocVi);
        System.out.println("Hệ số lương: " + heSoLuong);
        System.out.println("Khoa: " + khoa);
        System.out.println("Lương: " + tinhLuong() + " VNĐ");
    }

    // Getter nếu cần
    public String getMaGV() {
        return maGV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getHocVi() {
        return hocVi;
    }

    public double getHeSoLuong() {
        return heSoLuong;
    }

    public String getKhoa() {
        return khoa;
    }
}
