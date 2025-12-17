package Lab06_QuocCuong;

public class Cau16_TaiLieu {
    private String id;
    private String title;
    private String publisher;
    private int year;
    private String loai;

    public Cau16_TaiLieu(String id, String title, String publisher, int year, String loai) {
        this.id = id; this.title = title; this.publisher = publisher; this.year = year; this.loai = loai;
    }

    public void display(){
        System.out.printf("%s - %s | %s | %d | Loại: %s%n", id, title, publisher, year, loai);
    }

    public boolean searchByTitle(String kw){
        return title != null && title.toLowerCase().contains(kw.toLowerCase());
    }

    public int getYear(){ return year; }

    @Override
    public String toString(){ return title + " (" + year + ")"; }

    public static void main(String[] args) {
        Cau16_TaiLieu t = new Cau16_TaiLieu("T001","Lập trình Java","NXB A",2023,"Sach");
        t.display();
        System.out.println("Tìm 'java'? " + t.searchByTitle("java"));
    }
}
