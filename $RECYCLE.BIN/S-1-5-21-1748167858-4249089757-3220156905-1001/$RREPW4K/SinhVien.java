public class SinhVien {
    private String maSV;
    private String hoTen;
    private int tuoi;
    private double gpa;
    private String lop;

    public SinhVien(String maSV, String hoTen, int tuoi, double gpa, String lop) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.gpa = gpa;
        this.lop = lop;
    }

    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public int getTuoi() { return tuoi; }
    public void setTuoi(int tuoi) { this.tuoi = tuoi; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public void inThongTin() {
        System.out.println("Ma SV: " + maSV);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("GPA: " + gpa);
        System.out.println("Lop: " + lop);
    }

    public static void main(String[] args) {
        SinhVien sv = new SinhVien("SV01", "Nguyen Van A", 20, 3.5, "CTK43");
        sv.inThongTin();
    }
}
