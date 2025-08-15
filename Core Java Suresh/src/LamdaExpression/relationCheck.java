package LamdaExpression;

@FunctionalInterface
interface suresh{
    public void check();
}
public class relationCheck {
    public static void main(String[] args) {
        suresh maha=()-> System.out.println("friends");
        suresh geetha=()-> System.out.println("Love");
        suresh deepika=()-> System.out.println("friends");
        maha.check();
        geetha.check();
        deepika.check();
    }
}
