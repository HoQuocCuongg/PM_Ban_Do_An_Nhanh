
import java.util.*;

public class Bai13_EmployeeList {
    static class Employee {
        String id,name;
        double salary;
        Employee(String id,String name,double salary){ this.id=id;this.name=name;this.salary=salary; }
        @Override public String toString(){ return id + " - " + name + " - " + salary; }
    }

    public static void main(String[] args){
        List<Employee> list = new ArrayList<>();
        list.add(new Employee("E01","A",5000));
        list.add(new Employee("E02","B",4500));
        list.add(new Employee("E03","C",6000));

        // Tim
        System.out.println("Tim E02: " + list.stream().filter(e->e.id.equals("E02")).findFirst().orElse(null));

        // Sap xep theo salary giam dan
        list.sort(Comparator.comparingDouble((Employee e)->e.salary).reversed());
        System.out.println("Sau sap xep:");
        list.forEach(System.out::println);

        // Xoa E01
        list.removeIf(e->e.id.equals("E01"));
        System.out.println("Sau xoa:");
        list.forEach(System.out::println);
    }
}
