public class PhanSo {
    private int tu;      // Tử số
    private int mau;     // Mẫu số
    private double ketQua; // Kết quả (dạng thập phân)
    
    // Constructor
    public PhanSo(int tu, int mau) {
        if (mau == 0) {
            throw new IllegalArgumentException("Mẫu số không được bằng 0.");
        }
        this.tu = tu;
        this.mau = mau;
        this.ketQua = (double) tu / mau;
    }

    // Tìm ước chung lớn nhất (UCLN)
    private int ucln(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    // Tìm bội chung nhỏ nhất (BCNN)
    private int bcnn(int a, int b) {
        return (a * b) / ucln(a, b);
    }

    // Rút gọn phân số
    public void rutGon() {
        int u = ucln(Math.abs(tu), Math.abs(mau));
        tu /= u;
        mau /= u;
        ketQua = (double) tu / mau;
    }

    // Cộng 2 phân số
    public PhanSo cong(PhanSo ps) {
        int mauChung = bcnn(this.mau, ps.mau);
        int tuMoi = this.tu * (mauChung / this.mau) + ps.tu * (mauChung / ps.mau);
        PhanSo ketQuaPS = new PhanSo(tuMoi, mauChung);
        ketQuaPS.rutGon();
        return ketQuaPS;
    }

    // Trừ 2 phân số
    public PhanSo tru(PhanSo ps) {
        int mauChung = bcnn(this.mau, ps.mau);
        int tuMoi = this.tu * (mauChung / this.mau) - ps.tu * (mauChung / ps.mau);
        PhanSo ketQuaPS = new PhanSo(tuMoi, mauChung);
        ketQuaPS.rutGon();
        return ketQuaPS;
    }

    // Nhân 2 phân số
    public PhanSo nhan(PhanSo ps) {
        int tuMoi = this.tu * ps.tu;
        int mauMoi = this.mau * ps.mau;
        PhanSo ketQuaPS = new PhanSo(tuMoi, mauMoi);
        ketQuaPS.rutGon();
        return ketQuaPS;
    }

    // In phân số
    public void inPhanSo() {
        System.out.println(tu + "/" + mau + " = " + ketQua);
    }

    // Getter
    public int getTu() {
        return tu;
    }

    public int getMau() {
        return mau;
    }

    public double getKetQua() {
        return ketQua;
    }
}

// Ví dụ sử dụng
class Main {
    public static void main(String[] args) {
        PhanSo ps1 = new PhanSo(2, 4);
        PhanSo ps2 = new PhanSo(3, 6);

        ps1.rutGon();
        ps2.rutGon();

        System.out.print("ps1: "); ps1.inPhanSo();
        System.out.print("ps2: "); ps2.inPhanSo();

        PhanSo tong = ps1.cong(ps2);
        System.out.print("Tổng: "); tong.inPhanSo();

        PhanSo hieu = ps1.tru(ps2);
        System.out.print("Hiệu: "); hieu.inPhanSo();

        PhanSo tich = ps1.nhan(ps2);
        System.out.print("Tích: "); tich.inPhanSo();
    }
}
