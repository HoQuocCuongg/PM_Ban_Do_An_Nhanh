public class Employee {
    protected String name;
    protected double salary;
    protected String role;
    protected double bonus;
    protected String department;

    public Employee(String name, double salary, String role, String department) {
        this.name = name;
        this.salary = salary;
        this.role = role;
        this.department = department;
    }

    // Tính bonus (có thể override)
    public double calculateBonus() {
        this.bonus = 0.1 * salary; // mặc định 10% lương
        return bonus;
    }

    public void setSalary(double salary) {
        if (salary >= 0) this.salary = salary;
    }

    public double getTotalIncome() {
        return salary + bonus;
    }

    public void inThongTin() {
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Income: " + getTotalIncome());
        System.out.println("Department: " + department);
    }
}

// Lớp con Manager (override calculateBonus)
class Manager extends Employee {
    public Manager(String name, double salary, String department) {
        super(name, salary, "Manager", department);
    }

    @Override
    public double calculateBonus() {
        this.bonus = 0.2 * salary; // manager nhận 20%
        return bonus;
    }
}
