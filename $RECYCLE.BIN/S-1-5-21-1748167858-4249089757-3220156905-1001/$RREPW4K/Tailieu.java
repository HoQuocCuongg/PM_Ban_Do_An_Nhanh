// Lớp cha
class Document {
    protected int id;
    protected String title;
    protected String publisher;
    protected int year;

    public Document(int id, String title, String publisher, int year) {
        this.id = id;
        this.title = title;
        this.publisher = publisher;
        this.year = year;
    }

    public int getYear() {
        return year;
    }

    public void display() {
        System.out.println(this.toString());
    }

    public boolean searchByTitle(String keyword) {
        return title.toLowerCase().contains(keyword.toLowerCase());
    }

    @Override
    public String toString() {
        return "Document{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", publisher='" + publisher + '\'' +
                ", year=" + year +
                '}';
    }
}

// Lớp con TaiLieu
public class TaiLieu extends Document {
    private String loai;

    public TaiLieu(int id, String title, String publisher, int year, String loai) {
        super(id, title, publisher, year);
        this.loai = loai;
    }

    @Override
    public String toString() {
        return "TaiLieu{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", publisher='" +
