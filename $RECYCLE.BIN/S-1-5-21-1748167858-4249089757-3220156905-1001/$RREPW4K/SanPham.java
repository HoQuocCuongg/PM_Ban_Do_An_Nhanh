public class SanPham {
    // Thuộc tính
    private String maSP;
    private String tenSP;
    private double gia;
    private String loai;
    private int tonKho;

    // Constructor
    public SanPham(String maSP, String tenSP, double gia, String loai, int tonKho) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.gia = gia;
        this.loai = loai;
        this.tonKho = tonKho;
    }

    // Phương thức giảm giá
    public void giamGia(double phanTram) {
        if (phanTram > 0 && phanTram <= 100) {
            this.gia = this.gia * (1 - phanTram / 100);
        } else {
            System.out.println("Phần trăm giảm giá không hợp lệ!");
        }
    }

    // Phương thức cập nhật tồn kho
    public void capNhatTonKho(int soLuong) {
        if (tonKho + soLuong >= 0) {
            this.tonKho += soLuong;
        } else {
            System.out.println("Không đủ tồn kho để giảm!");
        }
    }

    // Override phương thức toString()
    @Override
    public String toString() {
        return "SanPham{" +
                "maSP='" + maSP + '\'' +
                ", tenSP='" + tenSP + '\'' +
                ", gia=" + gia +
                ", loai='" + loai + '\'' +
                ", tonKho=" + tonKho +
                '}';
    }

    // Phương thức in thông tin
    public void inThongTin() {
        System.out.println(this.toString());
    }

    // Getter và Setter nếu cần
    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }

    public int getTonKho() {
        return tonKho;
    }

    public void setTonKho(int tonKho) {
        this.tonKho = tonKho;
    }
}
