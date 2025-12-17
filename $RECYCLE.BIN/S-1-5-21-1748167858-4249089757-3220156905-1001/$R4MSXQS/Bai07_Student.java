
public class Bai07_Student {
    private String id, name, email;
    private int age;
    private double gpa;

    public Bai07_Student(String id, String name, int age, double gpa, String email){
        this.id = id; this.name = name; this.age = age; this.gpa = gpa; this.email = email;
    }

    public boolean setAge(int age){
        if(age >= 18){ this.age = age; return true; }
        return false;
    }

    public String hocLuc(){
        if(gpa >= 8) return "Gioi";
        if(gpa >= 6.5) return "Kha";
        if(gpa >= 5) return "Trung binh";
        return "Yeu";
    }

    public void updateEmail(String email){ this.email = email; }

    public void in(){
        System.out.println(id + " - " + name + " - age:" + age + " - gpa:" + gpa + " - " + hocLuc());
    }

    public static void main(String[] args){
        Bai07_Student s = new Bai07_Student("S01","Pham D",19,7.2,"pd@mail.com");
        s.in();
        s.setAge(17); // won't change
        s.updateEmail("pd2@mail.com");
        s.in();
    }
}
