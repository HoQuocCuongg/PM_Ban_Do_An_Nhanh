package Lab06_QuocCuong;

public class Cau17_Employee {
    protected String name;
    protected double salary;
    protected String role;
    protected double bonusPercent;
    protected String department;

    public Cau17_Employee(String name, double salary, String role, double bonusPercent, String department) {
        this.name = name; this.salary = salary; this.role = role; this.bonusPercent = bonusPercent; this.department = department;
    }

    public double calculateBonus() {
        return salary * bonusPercent / 100;
    }

    public void setSalary(double salary) { this.salary = salary; }
    public double getTotalIncome() { return salary + calculateBonus(); }
    public void inThongTin() {
        System.out.printf("%s - %s | Lương: %.0f | Bonus: %.0f | Total: %.0f%n", name, role, salary, calculateBonus(), getTotalIncome());
    }

    public static void main(String[] args) {
        Cau17_Employee e = new Cau17_Employee("Minh",10000000,"Dev",10,"IT");
        e.inThongTin();
    }
}
