package Encapsulation;

public class EmployeeTest {

    public static void main(String[] args) {
        Employee e=new Employee();
        e.setEmployeeId(101);
        e.setName("suresh");
        e.setDepartment("IT");
        e.setSalary(4000);
        e.displayDetails();
    }
}
