import java.util.Scanner;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;
class Student{
    String name;
    int id;
    float marks;
    Student(String name,int id,float marks){
        this.name=name;
        this.id=id;
        this.marks=marks;
    }
    public String toString(){
        return name+" "+id+" "+marks;
    }
}
class Sortbyname implements Comparator<Student>{
    public int compare(Student s1,Student s2){
        return s1.name.compareTo(s2.name);
    }
} 
class Sortbyid implements Comparator<Student>{
    public int compare(Student s1,Student s2){
        return s1.id-s2.id;
    }
} 
class Sortbymarks implements Comparator<Student>{
    public int compare(Student s1,Student s2){
        if(s1.marks>s2.marks){
            return 1;
        }
        else if(s1.marks<s2.marks){
            return -1;
        }
        return 0;
    }
} 
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Student> al=new ArrayList<>();
        al.add(new Student("sandeep",10,91.3f));
        al.add(new Student("venky",18,85.3f));
        al.add(new Student("sameer",21,90.0f));
        al.add(new Student("bhanu",5,74.6f));
        al.add(new Student("koti",40,80.6f));
        System.out.println("details of Student:");
        System.out.println(al);
        System.out.println("1 for name\n2 for id\n3 for marks");
        int n=sc.nextInt();
        switch (n) {
            case 1:{
                Collections.sort(al,new Sortbyname());
                break;
            }
            case 2:{
                Collections.sort(al,new Sortbyid());
                break;
            }
            case 3:{
                Collections.sort(al,new Sortbymarks());
                break;
            }
        }
        System.out.println(al); 
    }
}

/*output

 details of Student:
[sandeep 10 91.3, venky 18 85.3, sameer 21 90.0, bhanu 5 74.6, koti 40 80.6]
1 for name
2 for id
3 for marks
3
[bhanu 5 74.6, koti 40 80.6, venky 18 85.3, sameer 21 90.0, sandeep 10 91.3]
 */