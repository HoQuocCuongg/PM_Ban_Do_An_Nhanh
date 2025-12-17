
class TaiLieu {
    protected String ma, tieuDe;
    protected int namXuatBan;
    public TaiLieu(String ma, String tieuDe, int nam){ this.ma=ma; this.tieuDe=tieuDe; this.namXuatBan=nam; }
    public boolean containsTitle(String q){ return tieuDe.toLowerCase().contains(q.toLowerCase()); }
    @Override public String toString(){ return ma + " - " + tieuDe + " - " + namXuatBan; }
}

class Bao extends TaiLieu {
    private String ngayPhatHanh;
    public Bao(String ma,String tieuDe,int nam,String ngay){ super(ma,tieuDe,nam); this.ngayPhatHanh=ngay; }
    @Override public String toString(){ return super.toString() + " - Bao: " + ngayPhatHanh; }
}

public class Bai16_TaiLieu {
    public static void main(String[] args){
        TaiLieu t = new TaiLieu("TL01","Tin Tuc",2024);
        Bao b = new Bao("TL02","Thoi Su",2025,"27-11-2025");
        System.out.println(t);
        System.out.println(b);
        System.out.println("Search 'Tin': " + t.containsTitle("Tin"));
    }
}
