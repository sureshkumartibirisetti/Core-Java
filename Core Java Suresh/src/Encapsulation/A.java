package Encapsulation;

public class A {
    public static void main(String[] args) {
        B b=new B();
        b.setRollnumber(121);
        b.setName("suresh");
        b.setMobileNumber("9347929628");
        System.out.println(b.getRollnumber());
        System.out.println(b.getMobileNumber());
        System.out.println(b.getName());

    }
}
