/* Create a java application where we have one class like Bank contains a variable balance and we have a undefined method named 
payment having parameter as amount and no return type. We have 3 classes like Paytm phonepe and Google pay which inherits the 
class Bank. Override the payment method in each of the classes with respective logics of your own. we have a seperate class like
 User, under the main method of user ask the user through which app he wants to perform the payment and invoke that respective 
 method in that class. */

 import java.util.Scanner;
 abstract class Bank{
    static Scanner sc=new Scanner(System.in);
    long balance=sc.nextLong();
    abstract void payment(int amt);
 }
 class Paytm extends Bank{
    void payment(int amt)
    {
        if(balance>=amt){
            balance=balance-amt;
            System.out.println("your Transistion is sucssesful");
            if(amt>=200){
                balance = balance+20;
                System.out.println("You won a cashback of rupees 20");
            }
        }
        else{
            System.out.println("Insufficient Funds");
        }
        System.out.println(balance);
    }
     public static void main(String[] args) {
         Paytm obj = new Paytm();
         System.out.println("Enter how much amount transfer");
         obj.payment(sc.nextInt());
     }
 }
 