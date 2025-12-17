
public class Bai06_SanPham {
    private String ma, ten;
    private double gia;
    private int tonKho;

    public Bai06_SanPham(String ma, String ten, double gia, int tonKho){
        this.ma = ma; this.ten = ten; this.gia = gia; this.tonKho = tonKho;
    }

    public void giamGia(double phanTram){
        if(phanTram > 0 && phanTram <= 100) gia = gia * (1 - phanTram/100.0);
    }

    public void capNhatTonKho(int thayDoi){
        tonKho += thayDoi;
    }

    @Override
    public String toString(){
        return ma + " - " + ten + " - " + gia + " - Ton: " + tonKho;
    }

    public static void main(String[] args){
        Bai06_SanPham sp = new Bai06_SanPham("SP01","Ban Phim",450000,10);
        System.out.println(sp);
        sp.giamGia(10);
        sp.capNhatTonKho(-2);
        System.out.println(sp);
    }
}
