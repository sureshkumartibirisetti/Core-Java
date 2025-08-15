package accessModifiers;

class universityMember{
    private String ssn="ssn"; //private
    String name="name"; //default
    protected String department="department";
    public void showInfo(){
        System.out.println("public Method");
    }

}
public class student  extends universityMember{
    public static void main(String[] args) {
        student obj=new student();
//        System.out.println(obj.ssn); //private can access in that package only
        System.out.println(obj.name);
        System.out.println(obj.department);
        obj.showInfo();

    }
}
