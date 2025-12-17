package SinhVienOOP;

public class SinhVien {
    private String hoTen;

    public SinhVien(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    @Override
    public String toString() {
        return hoTen;
    }
}