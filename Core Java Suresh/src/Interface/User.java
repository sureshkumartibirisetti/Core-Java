package Interface;

public class User {
    public static void main(String[] args) {
        HP hp=new HP();
        hp.copy();
        hp.cut();
        hp.paste();
        hp.extraHp();
        hp.security();
        Laptop.audio();
        System.out.println("------------");
        Mi mi=new Mi();
        mi.copy();
        mi.extraMi();
        mi.cut();
        mi.paste();
    }
}
