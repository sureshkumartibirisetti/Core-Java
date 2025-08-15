//package ExceptionHandling;
//// Custom checked exception
//class InvalidAgeException extends Exception {
//    public InvalidAgeException(String message) {
//        super(message);
//    }
//}
//
//public class InvalidAgeExceptionCustomException {
//    public static void age(int age) throws InvalidAgeException{
//        if (age < 18) {
//            throw new InvalidAgeException("Age must be 18 or older to vote.");
//        } else {
//            System.out.println("You are eligible to vote.");
//        }
//    }
//    public static void main(String[] args) {
//        try{
//            age(19);
//        }catch (InvalidAgeException e){
//            System.out.println("Exception caught: " + e.);
//        }
//
//    }
//}
