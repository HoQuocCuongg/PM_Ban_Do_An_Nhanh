public class NhanVien {
    private String maNV;
    private String hoTen;
    private double luongCB;
    private String chucVu;
    private String phongBan;

    public NhanVien(String maNV, String hoTen, double luongCB,
                    String chucVu, String phongBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luongCB = luongCB;
        this.chucVu = chucVu;
        this.phongBan = phongBan;
    }

    public double tinhLuong() {
        switch (chucVu.toLowerCase()) {
            case "truong phong":
                return luongCB * 1.5;
            case "giam doc":
                return luongCB * 2.0;
            default:
                return luongCB;
        }
    }

    public void setLuongCB(double luongCB) {
        if (luongCB > 0) {
            this.luongCB = luongCB;
        }
    }

    public void tangLuong() {
        this.luongCB *= 1.10;
    }

    public void inThongTin() {
        System.out.println("=== THÔNG TIN NHÂN VIÊN ===");
        System.out.println("Mã NV: " + maNV);
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Chức vụ: " + chucVu);
        System.out.println("Phòng ban: " + phongBan);
        System.out.println("Lương cơ bản: " + luongCB);
        System.out.println("Lương thực nhận: " + tinhLuong());
    }

    public static void main(String[] args) {
        NhanVien nv = new NhanVien(
                "NV01",
                "Nguyen Van B",
                8_000_000,
                "Truong Phong",
                "Ke Toan"
        );

        nv.inThongTin();

        System.out.println("\nSau khi tăng lương:");
        nv.tangLuong();
        nv.inThongTin();
    }
}
