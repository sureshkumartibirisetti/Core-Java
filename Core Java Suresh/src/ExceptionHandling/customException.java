package ExceptionHandling;


import java.util.Arrays;

class InvalidSalaryException extends Exception{
    public InvalidSalaryException(String message) {
        super(message);
    }
}

public class customException {
    public String salary(double salary) throws InvalidSalaryException{
        if(salary<0){
            throw new InvalidSalaryException("salary must be greater than zero");
        }else{
            return "Coreect salary";
        }
    }
    public static void main(String[] args) {
        customException obj=new customException();
        try{
            obj.salary(-100);
        }
        catch (InvalidSalaryException e){
            System.out.println("caught exception: "+ Arrays.toString(e.getStackTrace()));
        }

    }
}
