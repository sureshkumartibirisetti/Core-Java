package LamdaExpression;
@FunctionalInterface
interface imp{
    public void drive();
}

public class Carr {
    public static void main(String[] args) {
        imp audi=()-> System.out.println("Audi car Driving");
        audi.drive();
        
    }
}
