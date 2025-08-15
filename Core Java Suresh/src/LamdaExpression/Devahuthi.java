package LamdaExpression;
@FunctionalInterface
interface addorsub{
    void cal(int a,int b);
}
public class Devahuthi {
    public static void main(String[] args) {
        addorsub add=(a,b)-> System.out.println(a+b);
        addorsub sub=(a,b)-> System.out.println(a-b);
        add.cal(10,20);
        sub.cal(20,10);
    }
}
