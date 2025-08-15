package Java_8Plus_Features.Functional_Interface;

public class User {
    public static void main(String[] args) {
        Function_Interface c=new Function_Interface() {
            @Override
            public void bark() {
                System.out.println("dog barking");
            }
        };
        c.bark();
    }
}
