import java.util.*;
class Student implements Comparable<Student>{
    private int id;
    private String name;
    private float marks;
    Student(int id,String name,float marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    public void setid(int id){
        this.id=id;
    }
    public int getid(){
        return id;
    }
    public void setname(String name){
        this.name=name;
    }
    public String getname(){
        return name;
    }
    public void setmarks(float marks){
        this.marks=marks;
    }
    public float getmarks(){
        return marks;
    }
    public String toString(){
        return id+" "+name+" "+marks;
    }
    public int compareTo(Student obj){
        return this.id-obj.id;  // al.compareTo(al)   this.name-obj.name    for name
    }
}
class Main{
    public static void main(String[] args){
        ArrayList<Student> al= new ArrayList<>();
        al.add(new Student(10,"sandeep",91.3f));
        al.add(new Student(11,"venky",85.3f));
        al.add(new Student(14,"sameer",90.0f));
        al.add(new Student(17,"bhanu",74.6f));
        al.add(new Student(12,"koti",80.6f));
        
        System.out.println("details of students");
        for(Student f:al){
            System.out.println(f);
        }
        System.out.println("after sorting");
        Collections.sort(al);
        for(Student res:al){
            System.out.println(res);
        }
        System.out.println("after desending order");
        Collections.reverse(al);
        for(Student re:al){
            System.out.println(re);
        }
    }
}
/*output
 * 
 details of students
10 sandeep 91.3
11 venky 85.3
14 sameer 90.0
17 bhanu 74.6
12 koti 80.6
after sorting
10 sandeep 91.3
11 venky 85.3
12 koti 80.6
14 sameer 90.0
17 bhanu 74.6
after desending order
17 bhanu 74.6
14 sameer 90.0
12 koti 80.6
11 venky 85.3
10 sandeep 91.3
 */