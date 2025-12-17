package Lab06_QuocCuong;

import java.util.*;

public class Cau13_NhanVien {
    private String maNV;
    private String hoTen;
    private String chucVu;
    private String phongBan;
    private double luongCB;

    public Cau13_NhanVien(String maNV, String hoTen, double luongCB, String chucVu, String phongBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luongCB = luongCB;
        this.chucVu = chucVu;
        this.phongBan = phongBan;
    }

    public String getMaNV() { return maNV; }
    public String getHoTen() { return hoTen; }

    public void inThongTin() {
        System.out.printf("%s - %s | %.0f | %s | %s%n", maNV, hoTen, luongCB, chucVu, phongBan);
    }

    // ===================== DEMO =====================
    public static void main(String[] args) {
        List<Cau13_NhanVien> list = new ArrayList<>();

        // Thêm nhân viên
        list.add(new Cau13_NhanVien("NV01","Nguyen Van A",5000000,"DEV","IT"));
        list.add(new Cau13_NhanVien("NV02","Tran Thi B",4000000,"HR","HR"));
        list.add(new Cau13_NhanVien("NV03","Le Van C",6000000,"TEST","IT"));

        System.out.println("Danh sách nhân viên:");
        list.forEach(Cau13_NhanVien::inThongTin);

        // Xóa theo mã
        list.removeIf(nv -> nv.getMaNV().equals("NV02"));

        System.out.println("\nSau khi xóa NV02:");
        list.forEach(Cau13_NhanVien::inThongTin);

        // Tìm kiếm theo tên
        String timTen = "Le Van C";
        System.out.println("\nTìm nhân viên theo tên: " + timTen);
        list.stream()
            .filter(nv -> nv.getHoTen().equalsIgnoreCase(timTen))
            .forEach(Cau13_NhanVien::inThongTin);
    }
}
