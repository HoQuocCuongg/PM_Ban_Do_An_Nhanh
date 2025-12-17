package Lab06_QuocCuong;

public class Cau11_Book {
    private String title;
    private String author;
    private double price;
    private int year;
    private String publisher;

    // Constructor không tham số
    public Cau11_Book() {
        this("Unknown", "Unknown", 0.0, 0, "Unknown");
    }

    // Constructor với title
    public Cau11_Book(String title) {
        this(title, "Unknown", 0.0, 0, "Unknown");
    }

    // Constructor đầy đủ
    public Cau11_Book(String title, String author, double price, int year, String publisher) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.year = year;
        this.publisher = publisher;
    }

    // Giảm giá
    public void giamGia(double percent) {
        if (percent > 0 && percent <= 100) {
            price = price * (1 - percent / 100);
        }
    }

    // Cập nhật giá mới
    public void updatePrice(double newPrice) {
        if (newPrice >= 0)
            price = newPrice;
    }

    // toString
    @Override
    public String toString() {
        return String.format("%s - %s | %.2f | %d | %s",
                title, author, price, year, publisher);
    }

    // In thông tin
    public void inThongTin() {
        System.out.println(toString());
    }

    // MAIN TEST
    public static void main(String[] args) {
        Cau11_Book b1 = new Cau11_Book();
        Cau11_Book b2 = new Cau11_Book("Java Cơ Bản");
        Cau11_Book b3 = new Cau11_Book("OO Design", "Ng A", 150000, 2024, "NXB ABC");

        b3.inThongTin();
        b3.giamGia(10);
        b3.inThongTin();
    }
}
