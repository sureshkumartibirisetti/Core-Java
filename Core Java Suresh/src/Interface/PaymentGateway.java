package Interface;

import java.sql.Struct;
import java.util.Scanner;

class Customer implements PaymentGateway{
    int i=0;
    public void initiatePayment(double amount,String name) {
        System.out.print("Paying $ "+amount );
        if(name.equals("UPI")){
            UPI();
        }else if(name.equals("NetBanking")){
            NetBanking();
        }
        else if(name.equals("DebitCard")){
            DebitCard();
        } else if (name.equals("CreditCard")) {
            CreditCard();
        }else{
            i=1;
            System.out.println("Invalid Payment mode");
        }
        validatePayment();
        completePayment();
    }
    public void validatePayment() {
        if(i==0) {
            System.out.println("Validating UPI credentials...");
        }
    }
    public void completePayment() {
        if(i==0) {
            System.out.println("Payment completed via UPI.");
        }
    }
    public void UPI(){
        System.out.println(" Using UPI...");
    }
    public void NetBanking(){
        System.out.println(" Using NetBanking...");
    }
    public void DebitCard(){
        System.out.println(" Using DebitCard");
    }
    public void CreditCard(){
        System.out.println(" Using CreditCard...");
    }
}
public interface PaymentGateway {
    public void initiatePayment(double amount, String name);
    public void validatePayment();
    public void completePayment();
}
class User1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Select Payment Mode (UPI,NetBanking,DebitCard,CreditCard ): ");
        String s=sc.next();
        Customer c=new Customer();
        c.initiatePayment(5000,s);

    }
}

