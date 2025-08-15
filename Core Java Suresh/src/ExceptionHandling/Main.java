package ExceptionHandling;

import java.util.*;
import java.util.stream.*;

class Employee {
    String name;
    String department;
    double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return name + " - " + salary;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
                new Employee("Suresh", "IT", 60000),
                new Employee("Ravi", "HR", 50000),
                new Employee("Anil", "IT", 70000),
                new Employee("Kiran", "Finance", 55000),
                new Employee("Ajay", "HR", 52000)
        );

        // Group employees by department
        Map<String, List<Employee>> map = list.stream()
                .collect(Collectors.groupingBy(emp -> emp.department));

        // Print each department with employee salaries
        for (Map.Entry<String, List<Employee>> entry : map.entrySet()) {
            System.out.println("Department: " + entry.getKey());
            for (Employee e : entry.getValue()) {
                System.out.println("  " + e.name + " - " + e.salary);
            }
        }
    }
}
