package ExceptionHandling;

public class ArithmeticExceptionnRunTimeUnchecked {
    public static void main(String[] args) {
        int a=10;
        int b=0;
        int result=0;
        System.out.println("start");
        try{
            result=a/b;
            System.out.println("output is : "+result);
        }
        catch (ArithmeticException ae){
            System.out.println(ae.toString());
            System.out.println(ae.getMessage());

            throw ae;
        }
        finally {
            System.out.println("finally block");
        }
        System.out.println("end");
    }
}
