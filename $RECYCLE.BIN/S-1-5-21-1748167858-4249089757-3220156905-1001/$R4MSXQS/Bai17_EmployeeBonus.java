
class Emp {
    String id,name;
    double salary;
    public Emp(String id,String name,double salary){ this.id=id; this.name=name; this.salary=salary; }
    public double calculateBonus(){ return salary * 0.05; } // base 5%
    @Override public String toString(){ return id + " - " + name + " - " + salary + " - Bonus:" + calculateBonus(); }
}

class Manager extends Emp {
    public Manager(String id,String name,double salary){ super(id,name,salary); }
    @Override public double calculateBonus(){ return salary * 0.15; }
}

public class Bai17_EmployeeBonus {
    public static void main(String[] args){
        Emp e = new Emp("E01","A",1000);
        Manager m = new Manager("M01","Boss",5000);
        System.out.println(e);
        System.out.println(m);
    }
}
