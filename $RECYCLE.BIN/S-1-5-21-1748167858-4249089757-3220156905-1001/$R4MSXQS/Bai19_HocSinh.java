
public class Bai19_HocSinh {
    private String id, name;
    private double toan, ly, hoa;

    public Bai19_HocSinh(String id,String name,double toan,double ly,double hoa){
        this.id=id;this.name=name;this.toan=toan;this.ly=ly;this.hoa=hoa;
    }

    public double diemTrungBinh(){ return (toan+ly+hoa)/3.0; }
    public String xepLoai(){
        double dtb = diemTrungBinh();
        if(dtb >= 8) return "Gioi";
        if(dtb >= 6.5) return "Kha";
        if(dtb >= 5) return "Trung binh";
        return "Yeu";
    }

    public void capNhatDiem(double toan,double ly,double hoa){ this.toan=toan; this.ly=ly; this.hoa=hoa; }

    @Override public String toString(){ return id + " - " + name + " - DTB:" + String.format("%.2f",diemTrungBinh()) + " - " + xepLoai(); }

    public static void main(String[] args){
        Bai19_HocSinh hs = new Bai19_HocSinh("HS01","Nguyen",9,8,7);
        System.out.println(hs);
        hs.capNhatDiem(5,5,5);
        System.out.println(hs);
    }
}
