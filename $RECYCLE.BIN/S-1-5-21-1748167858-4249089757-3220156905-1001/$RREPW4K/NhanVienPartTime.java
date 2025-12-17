public class NhanVienPartTime extends NhanVien {
    private int gioLam;
    private double luongTheoGio;
    private String soDienThoai;

    public NhanVienPartTime(String maNV, String hoTen, String soDienThoai,
                            int gioLam, double luongTheoGio) {
        super(maNV, hoTen, 0, "Part-time", "Khong co");
        this.soDienThoai = soDienThoai;
        this.gioLam = gioLam;
        this.luongTheoGio = luongTheoGio;
    }

    @Override
    public double tinhLuong() {
        return gioLam * luongTheoGio;
    }

    public void setGioLam(int gioLam) {
        if (gioLam > 0) {
            this.gioLam = gioLam;
        }
    }

    public double tinhThuNhapThang() {
        return tinhLuong();
    }

    @Override
    public void inThongTin() {
        System.out.println("=== NHAN VIEN PART-TIME ===");
        System.out.println("Ma NV: " + maNV);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("So dien thoai: " + soDienThoai);
        System.out.println("Gio lam: " + gioLam);
        System.out.println("Luong/gio: " + luongTheoGio);
        System.out.println("Thu nhap thang: " + tinhThuNhapThang());
    }

    public static void main(String[] args) {
        NhanVienPartTime nv = new NhanVienPartTime(
                "PT01",
                "Nguyen Van C",
                "0901234567",
                80,
                50_000
        );

        nv.inThongTin();

        System.out.println("\nSau khi cap nhat gio lam:");
        nv.setGioLam(100);
        nv.inThongTin();
    }
}
