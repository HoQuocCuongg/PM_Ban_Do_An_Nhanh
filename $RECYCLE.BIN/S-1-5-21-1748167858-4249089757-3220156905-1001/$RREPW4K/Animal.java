// Lớp cha Animal
public class Animal {
    // Thuộc tính
    protected String ten;
    protected int tuoi;
    protected double canNang;
    protected String giongLoai;
    protected String mauSac;

    // Constructor
    public Animal(String ten, int tuoi, double canNang, String giongLoai, String mauSac) {
        this.ten = ten;
        this.tuoi = tuoi;
        this.canNang = canNang;
        this.giongLoai = giongLoai;
        this.mauSac = mauSac;
    }

    // Phương thức sound – sẽ được override ở lớp con
    public void sound() {
        System.out.println(ten + " phát ra âm thanh chung của động vật.");
    }

    // Phương thức an
    public void an() {
        System.out.println(ten + " đang ăn.");
    }

    // Phương thức ngu
    public void ngu() {
        System.out.println(ten + " đang ngủ.");
    }

    // In thông tin
    public void inThongTin() {
        System.out.println("Tên: " + ten);
        System.out.println("Tuổi: " + tuoi);
        System.out.println("Cân nặng: " + canNang + " kg");
        System.out.println("Giống loài: " + giongLoai);
        System.out.println("Màu sắc: " + mauSac);
    }
}

// Lớp con Dog
class Dog extends Animal {

    public Dog(String ten, int tuoi, double canNang, String mauSac) {
        super(ten, tuoi, canNang, "Chó", mauSac); // giongLoai mặc định là Chó
    }

    @Override
    public void sound() {
        System.out.println(ten + " sủa: Gâu gâu!");
    }
}

// Lớp con Cat
class Cat extends Animal {

    public Cat(String ten, int tuoi, double canNang, String mauSac) {
        super(ten, tuoi, canNang, "Mèo", mauSac);
    }

    @Override
    public void sound() {
        System.out.println(ten + " kêu: Meo meo!");
    }
}

// Ví dụ sử dụng
class Main {
    public static void main(String[] args) {
        Animal a1 = new Dog("Lucky", 3, 10.5, "Nâu");
        Animal a2 = new Cat("Mimi", 2, 4.2, "Trắng");

        a1.inThongTin();
        a1.an();
        a1.ngu();
        a1.sound(); // gọi phương thức overridden

        System.out.println();

        a2.inThongTin();
        a2.an();
        a2.ngu();
        a2.sound(); // gọi phương thức overridden
    }
}
