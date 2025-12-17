package Lab06_QuocCuong;

public class Cau1_SinhVien {
    private String maSV;
    private String hoTen;
    private int tuoi;
    private double gpa;
    private String lop;

    // Constructor
    public Cau1_SinhVien(String maSV, String hoTen, int tuoi, double gpa, String lop) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.gpa = gpa;
        this.lop = lop;
    }

    // Getters/Setters
    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public int getTuoi() { return tuoi; }
    public void setTuoi(int tuoi) { this.tuoi = tuoi; }
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public String getLop() { return lop; }
    public void setLop(String lop) { this.lop = lop; }

    public String tinhXepLoai() {
        if (gpa >= 3.6) return "Giỏi";
        if (gpa >= 3.2) return "Khá";
        if (gpa >= 2.0) return "Trung bình";
        return "Yếu";
    }

    public void updateGPA(double delta) {
        this.gpa = Math.max(0, Math.min(4.0, this.gpa + delta));
    }

    public void inThongTin() {
        System.out.println("SV: " + maSV + " - " + hoTen + " | Tuổi: " + tuoi + " | Lớp: " + lop +
                " | GPA: " + gpa + " | Xếp loại: " + tinhXepLoai());
    }

    public static void main(String[] args) {
        Cau1_SinhVien sv = new Cau1_SinhVien("220656","HUYNH VAN TAI",20,3.5,"DH22TIN04");
        sv.inThongTin();
        sv.updateGPA(0.2);
        sv.inThongTin();
    }
}

