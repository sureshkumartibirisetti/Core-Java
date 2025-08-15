package Java_8Plus_Features.Functional_Interface;

/**
 * Functional Interface:- A Functional interface can only contain one abstract method
 *                       and can contain n number of non abstract Methods
 *                       Functional Interface can Introduce in java 8
 *                       functiona; interface can anotate @functionalInterface
 *  in-Built Interfaces:-we want to check the in-Built interface
 *                          java.util.interface
 *                          1)BiCOnsumer
 *                          2)BiFunction
 *                          3)Bipredicate
 */
@FunctionalInterface
public interface Function_Interface {
    void bark();
}
