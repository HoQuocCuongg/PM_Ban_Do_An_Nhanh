public class Book {
    // Thuộc tính
    private String title;
    private String author;
    private double price;
    private int year;
    private String publisher;

    // Constructor 1: đầy đủ thông tin
    public Book(String title, String author, double price, int year, String publisher) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.year = year;
        this.publisher = publisher;
    }

    // Constructor 2: chỉ title và author
    public Book(String title, String author) {
        this(title, author, 0.0, 0, "Unknown");
    }

    // Constructor 3: title, author, price
    public Book(String title, String author, double price) {
        this(title, author, price, 0, "Unknown");
    }

    // Giảm giá theo %
    public void giamGia(double phanTram) {
        if (phanTram > 0 && phanTram <= 100) {
            this.price = this.price * (1 - phanTram / 100);
        } else {
            System.out.println("Phần trăm giảm giá không hợp lệ!");
        }
    }

    // Cập nhật giá mới
    public void updatePrice(double newPrice) {
        if (newPrice >= 0) {
            this.price = newPrice;
        } else {
            System.out.println("Giá không hợp lệ!");
        }
    }

    // In thông tin
    public void inThongTin() {
        System.out.println(this.toString());
    }

    // toString() override
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                ", year=" + year +
                ", publisher='" + publisher + '\'' +
                '}';
    }

    // Getter và Setter nếu cần
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    public String getPublisher() {
        return publisher;
    }
}
