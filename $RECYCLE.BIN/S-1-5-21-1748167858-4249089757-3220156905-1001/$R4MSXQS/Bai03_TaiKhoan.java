
class TaiKhoan {
    private String soTK;
    private double soDu;

    public TaiKhoan(String soTK, double soDu) {
        this.soTK = soTK;
        this.soDu = soDu;
    }

    public void nap(double tien) { soDu += tien; }
    public void rut(double tien) {
        if (tien <= soDu) soDu -= tien;
    }

    public static void main(String[] args) {
        TaiKhoan tk = new TaiKhoan("123", 1000);
        tk.rut(200);
        System.out.println(tk.soDu);
    }
}
