package classAndObject;

public class Student {

    int rollNumber;
    String name;
    int age;
    String grade;
    Student(int a,String b,int c,String d){
        this.rollNumber=a;
        this.name=b;
        this.age=c;
        this.grade=d;
    }
    void displayDetails(){
        System.out.println(rollNumber);
        System.out.println(name);
        System.out.println(age);
        System.out.println(grade);
    }
    public String toString(){
        return rollNumber+" "+name+" "+age+" "+grade;
    }
}
