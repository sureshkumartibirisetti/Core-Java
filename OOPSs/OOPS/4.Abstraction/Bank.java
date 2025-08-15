
/* Create a java application where we have one class like Bank contains a variable balance and we have a undefined method named 
payment having parameter as amount and no return type. We have 3 classes like Paytm phonepe and Google pay which inherits the 
class Bank. Override the payment method in each of the classes with respective logics of your own. we have a seperate class like
 User, under the main method of user ask the user through which app he wants to perform the payment and invoke that respective 
 method in that class. */

 import java.util.Scanner;
 abstract class Bank{
    static Scanner sc=new Scanner(System.in);
    long balance =sc.nextLong();
    abstract void payment(long amt);
 }
 class Paytm extends Bank{
    void payment(long amt){
    if(balance>=amt){
        balance=balance-amt;
        System.out.println("your trastion is sucessful");
        if(amt>=200){
            balance=balance+20;
            System.out.println("congratulations you win a cashback of 20 rupees");
        }
    }
    else{
        System.out.println("Insufficient funds");
    }
    System.out.println(balance);
}
 }
 class Phonepe extends Bank{
    void payment(long amt){
    if(balance>=amt){
        balance=balance-amt;
        System.out.println("your trastion is sucessful");
        if(amt>=150){
            balance=balance+30;
            System.out.println("congratulations you win a cashback of 30 rupees");
        }
    }
    else{
        System.out.println("Insufficient funds");
    }
    System.out.println(balance);
}
 }
 class Googlepay extends Bank{
    void payment(long amt){
    if(balance>=amt){
        balance=balance-amt;
        System.out.println("your trastion is sucessful");
        if(amt>=500){
            balance=balance+50;
            System.out.println("congratulations you win a cashback of 50 rupees");
        }
    }
    else{
        System.out.println("Insufficient funds");
    }
    System.out.println(balance);
}
}
 class user {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("enter 1 for paytm 2 for Phonepay and 3 for Googlepay");
        int n=sc.nextInt();
        if(n==1){
            
            Paytm obj=new Paytm();
            System.out.println("enter how much amount transfer");
            obj.payment(sc.nextLong());
        }
        if(n==2){
            
            Phonepe obj=new Phonepe();
            System.out.println("enter how much amount transfer");
            obj.payment(sc.nextLong());
        }
        if(n==3){
            
            Googlepay obj=new Googlepay();
            System.out.println("enter how much amount transfer");
            obj.payment(sc.nextLong());
        }
    }
 } 