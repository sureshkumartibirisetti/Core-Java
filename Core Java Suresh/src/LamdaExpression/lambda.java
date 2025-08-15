package LamdaExpression;

/**
 * Verbose code :- clear and full detail
 *
 * Anonymous Class:-
 *              car c1=new car() {
 *             @Override
 *             public void drive() {
 *                 System.out.println("c1 drive");
 *             }
 *             };
 *
 *
 * lamda expression:- to create anonymous function /
 *            to reduce the lines of code
 *            lambda expression can work in functional programming only
 *
 *Anonymous Function :-
 *
 *              -> (Arrow Token)
 *
 *
 *
 */
@FunctionalInterface
interface car1{
    void drive();
}
class Audi implements car1 {

    @Override
    public void drive() {
        System.out.println("drive audi");
    }
}

public class lambda {
    public static void main(String[] args) {
        //Anonymous class
        car1 c1=new car1() {
            @Override
            public void drive() {
                System.out.println("c1 drive");
            }
        };
        Audi audi=new Audi();
        car1 c2=()-> System.out.println("suresh Anonymous");
        c2.drive();

    }
}
