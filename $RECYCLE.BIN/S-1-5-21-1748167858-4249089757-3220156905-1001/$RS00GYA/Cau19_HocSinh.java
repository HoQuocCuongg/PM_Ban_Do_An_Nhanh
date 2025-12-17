package Lab06_QuocCuong;

public class Cau19_HocSinh {
    private String ten;
    private double toan, van, anh, dtb;
    private String xepLoai;

    public Cau19_HocSinh(String ten, double toan, double van, double anh) {
        this.ten = ten; this.toan = toan; this.van = van; this.anh = anh;
        this.dtb = tinhDTB();
        this.xepLoai = xepLoai();
    }

    public double tinhDTB(){ dtb = (toan + van + anh)/3.0; return dtb; }
    public String xepLoai(){
        if(dtb >= 8.0) return "Giỏi";
        if(dtb >= 6.5) return "Khá";
        if(dtb >= 5.0) return "Trung bình";
        return "Yếu";
    }

    public void updateDiem(String mon, double diem){
        switch(mon.toLowerCase()){
            case "toan": toan=diem; break;
            case "van": van=diem; break;
            case "anh": anh=diem; break;
        }
        tinhDTB(); xepLoai = xepLoai();
    }

    public void inThongTin(){
        System.out.printf("%s | Toán: %.1f | Văn: %.1f | Anh: %.1f | DTB: %.2f | Xếp loại: %s%n",
            ten, toan, van, anh, dtb, xepLoai);
    }

    public static void main(String[] args){
        Cau19_HocSinh hs = new Cau19_HocSinh("Lan",8,7.5,9);
        hs.inThongTin();
        hs.updateDiem("toan",9.0);
        hs.inThongTin();
    }
}
