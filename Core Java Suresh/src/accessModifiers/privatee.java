package accessModifiers;

public class privatee {
    private int prollno=1234;
    private privatee(){
        System.out.println("construt");
    }
    private void mprivatee(){
        System.out.println("private method");
    }
    public static void main(String[] args) {
        privatee obj=new privatee();
        System.out.println(obj.prollno);
        obj.mprivatee();
    }
}
