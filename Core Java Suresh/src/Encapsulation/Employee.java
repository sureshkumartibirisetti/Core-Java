package Encapsulation;

public class Employee {
    private int employeeId;
    private String name;
    private double salary;
    private String department;

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if(salary>0) {
            this.salary = salary;
        }
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if(department.equals("IT")||department.equals("Finance")||department.equals("HR")) {
            this.department = department;
        }
    }
    public void displayDetails(){
        System.out.println("Employee ID: "+getEmployeeId());
        System.out.println("Employee Name: "+getName());
        System.out.println("salary: "+getSalary());
        System.out.println("Department: "+getDepartment());

    }
}
