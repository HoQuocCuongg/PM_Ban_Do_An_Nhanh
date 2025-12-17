package Lab06_QuocCuong;

public class Cau15_PhanSo {
    private int tu;
    private int mau;

    public Cau15_PhanSo(int tu, int mau) {
        if(mau == 0) throw new IllegalArgumentException("Mẫu phải khác 0");
        this.tu = tu; this.mau = mau;
    }

    private int timUCLN(int a, int b) {
        if(b==0) return a;
        return timUCLN(b, a % b);
    }

    public void rutGon(){
        int g = timUCLN(Math.abs(tu), Math.abs(mau));
        tu /= g; mau /= g;
        if(mau < 0){ mau = -mau; tu = -tu; }
    }

    public Cau15_PhanSo cong(Cau15_PhanSo p){
        int t = this.tu * p.mau + p.tu * this.mau;
        int m = this.mau * p.mau;
        Cau15_PhanSo r = new Cau15_PhanSo(t,m);
        r.rutGon();
        return r;
    }

    public Cau15_PhanSo tru(Cau15_PhanSo p){
        int t = this.tu * p.mau - p.tu * this.mau;
        int m = this.mau * p.mau;
        Cau15_PhanSo r = new Cau15_PhanSo(t,m);
        r.rutGon();
        return r;
    }

    public Cau15_PhanSo nhan(Cau15_PhanSo p){
        Cau15_PhanSo r = new Cau15_PhanSo(this.tu * p.tu, this.mau * p.mau);
        r.rutGon();
        return r;
    }

    @Override
    public String toString() { return tu + "/" + mau; }

    public static void main(String[] args) {
        Cau15_PhanSo a = new Cau15_PhanSo(2,3);
        Cau15_PhanSo b = new Cau15_PhanSo(3,4);
        System.out.println("a+b = " + a.cong(b));
        System.out.println("a*b = " + a.nhan(b));
    }
}
