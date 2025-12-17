
public class Bai11_Book {
    private String isbn, title;
    private double price;

    public Bai11_Book(String isbn, String title){
        this(isbn,title,0);
    }

    public Bai11_Book(String isbn, String title, double price){
        this.isbn = isbn; this.title = title; this.price = price;
    }

    public Bai11_Book(){ this("000","Unknown",0); }

    public void giamGia(double pt){
        if(pt>0 && pt<=100) price *= (1-pt/100.0);
    }

    @Override
    public String toString(){ return isbn + " - " + title + " - " + price; }

    public static void main(String[] args){
        Bai11_Book b1 = new Bai11_Book("111","Java Core",350000);
        Bai11_Book b2 = new Bai11_Book("222","DSA");
        System.out.println(b1);
        System.out.println(b2);
    }
}
