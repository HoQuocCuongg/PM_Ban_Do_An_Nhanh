
public class Bai15_PhanSo {
    private long tu, mau;
    public Bai15_PhanSo(long tu, long mau){
        if(mau == 0) throw new IllegalArgumentException("Mau khong duoc la 0");
        this.tu=tu; this.mau=mau; rutGon();
    }
    private long ucln(long a,long b){ a=Math.abs(a); b=Math.abs(b); while(b!=0){ long t=a%b; a=b; b=t; } return a; }
    private void rutGon(){
        long g = ucln(tu,mau);
        tu/=g; mau/=g;
        if(mau<0){ mau=-mau; tu=-tu; }
    }
    public Bai15_PhanSo cong(Bai15_PhanSo other){
        return new Bai15_PhanSo(this.tu*other.mau + other.tu*this.mau, this.mau*other.mau);
    }
    public Bai15_PhanSo tru(Bai15_PhanSo other){
        return new Bai15_PhanSo(this.tu*other.mau - other.tu*this.mau, this.mau*other.mau);
    }
    public Bai15_PhanSo nhan(Bai15_PhanSo other){
        return new Bai15_PhanSo(this.tu*other.tu, this.mau*other.mau);
    }
    @Override public String toString(){ return tu + "/" + mau; }
    public static void main(String[] args){
        Bai15_PhanSo a = new Bai15_PhanSo(2,3);
        Bai15_PhanSo b = new Bai15_PhanSo(3,4);
        System.out.println("a+b=" + a.cong(b));
        System.out.println("a-b=" + a.tru(b));
        System.out.println("a*b=" + a.nhan(b));
    }
}
