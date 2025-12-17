
class SinhVien {
    private String maSV, hoTen;
    private double gpa;

    public SinhVien(String maSV, String hoTen, double gpa) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.gpa = gpa;
    }

    public void updateGPA(double gpa) {
        this.gpa = gpa;
    }

    public String xepLoai() {
        if (gpa >= 8) return "Gioi";
        if (gpa >= 6.5) return "Kha";
        if (gpa >= 5) return "Trung binh";
        return "Yeu";
    }

    public void inThongTin() {
        System.out.println(maSV + " - " + hoTen + " - GPA: " + gpa + " - " + xepLoai());
    }

    public static void main(String[] args) {
        SinhVien sv = new SinhVien("SV01", "Nguyen Van A", 7.8);
        sv.inThongTin();
    }
}
