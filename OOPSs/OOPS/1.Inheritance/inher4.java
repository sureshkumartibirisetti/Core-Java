/*create a java application where we have one class like College having instance variables like college_name,
 college_code, and we have another class like Student having instance variables like student_name, student_id,
  student_branch, we have a display method to display details of college  aswell as student. create the data for
   3 students under the main method of Student class and display the details using the display method.*/

   class college  
   {
    static java.util.Scanner sc=new java.util.Scanner(System.in);
     String college_name=sc.next();
     int college_code=sc.nextInt();
   }
   class student extends college
   {
   int student_id=sc.nextInt();
     String student_name=sc.next();
     String student_branch=sc.next();
    void display()
   {
    System.out.println(college_name);
    System.out.println(college_code);
    System.out.println(student_id);
    System.out.println(student_name);
    System.out.println(student_branch);
     }
     public static void main(String[]args)
     {
        student std1=new student();
        student std2=new student();
        student std3=new student();
        std1. display();
        std2.display();
        std3.display();

     }
   }   