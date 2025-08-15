package Inheritance;

class guest{
    public void read(){
        System.out.println("guest");
    }
}
class developer extends guest{
    public void write(){
        System.out.println("developer write");
    }
    public void test(){
        System.out.println("dev test");
    }
}
public class Admin extends developer{
    public void delete(){
        System.out.println("del admin");
    }

    public static void main(String[] args) {
        Admin obj=new Admin();
        obj.delete();
        obj.test();
        obj.write();
        obj.read();
    }
}
