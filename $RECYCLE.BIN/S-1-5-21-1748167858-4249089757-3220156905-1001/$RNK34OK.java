
class Sach {
    protected String ma, ten;
    protected double gia;

    public Sach(String ma, String ten, double gia){
        this.ma = ma; this.ten = ten; this.gia = gia;
    }

    public void giamGia(double pt){
        if(pt>0 && pt<=100) gia *= (1-pt/100.0);
    }

    public String toString(){ return ma + " - " + ten + " - " + gia; }
}

public class Bai08_Sach extends Sach{
    private String loai; // SGK, ThamKhao,...
    public Bai08_Sach(String ma, String ten, double gia, String loai){
        super(ma,ten,gia); this.loai = loai;
    }

    @Override
    public String toString(){
        return super.toString() + " - Loai: " + loai;
    }

    public static void main(String[] args){
        Bai08_Sach s = new Bai08_Sach("SK01","Toan 12",120000,"SGK");
        System.out.println(s);
        s.giamGia(20);
        System.out.println(s);
    }
}
