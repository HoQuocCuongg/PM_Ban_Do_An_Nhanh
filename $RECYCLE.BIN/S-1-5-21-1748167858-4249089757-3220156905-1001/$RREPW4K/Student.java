public class Student {
    // Thuộc tính private
    private String name;
    private int age;
    private String major;
    private String email;
    private double gpa;

    // Constructor
    public Student(String name, int age, String major, String email, double gpa) {
        this.name = name;
        setAge(age); // sử dụng setter để đảm bảo age >= 18
        this.major = major;
        this.email = email;
        this.gpa = gpa;
    }

    // Setter cho age (tuổi >= 18)
    public void setAge(int age) {
        if (age >= 18) {
            this.age = age;
        } else {
            System.out.println("Tuổi phải >= 18. Không cập nhật.");
        }
    }

    // Getter nếu cần
    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }

    public String getEmail() {
        return email;
    }

    public double getGpa() {
        return gpa;
    }

    // Phương thức tính học lực
    public String tinhHocLuc() {
        if (gpa >= 9.0) {
            return "Xuất sắc";
        } else if (gpa >= 8.0) {
            return "Giỏi";
        } else if (gpa >= 6.5) {
            return "Khá";
        } else if (gpa >= 5.0) {
            return "Trung bình";
        } else {
            return "Yếu";
        }
    }

    // Cập nhật email
    public void updateEmail(String newEmail) {
        if (newEmail != null && newEmail.contains("@")) {
            this.email = newEmail;
        } else {
            System.out.println("Email không hợp lệ!");
        }
    }

    // In thông tin sinh viên
    public void inThongTin() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Major: " + major);
        System.out.println("Email: " + email);
        System.out.println("GPA: " + gpa);
        System.out.println("Học lực: " + tinhHocLuc());
    }
}
