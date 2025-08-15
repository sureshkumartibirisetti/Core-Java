package Inheritance;
/*
🔧 Task: Banking System with Role-Based Access (Using Inheritance)
📝 Problem Statement:
You are building a Banking System where different types of users have different permissions:
User (Base class)
Fields: name, accountNumber, balance
Method: viewBalance() → displays balance
Method: deposit(amount) → adds to balance
-----
Customer (Inherits from User)
Additional Method: withdraw(amount) → subtracts from balance if enough funds
Overrides viewBalance() to add "Customer Access" label
------
Admin (Inherits from User)
Additional Method: viewAllAccounts() → (just prints a message for this task)
Overrides viewBalance() to add "Admin Access" label
Uses super to call base class logic
 */
class User{
   String name;
   int AccountNumber;
   int balance;
   public User(String n,int A,int B){
       this.name=n;
       this.AccountNumber=A;
       this.balance=B;
   }
   public void viewBalance(){
       System.out.println("Your Ac Balance: "+balance);
   }
   public void depositAmount(int a){
       this.balance=this.balance+a;
       System.out.println("updated Your Ac balance:"+ balance);
   }
}
class Customer extends User{
    public Customer(String n, int A, int B) {
        super(n, A, B);
    }
    public void withdrawAmount(int a){
        if(super.balance-a<0){
            System.out.println("Inefficient balance");
        }else {
            super.balance = super.balance - a;
        }
    }
    @Override
    public void viewBalance() {
        System.out.println("[customer access]");
        super.viewBalance();
    }
}


public class Admin1 extends User {
    public Admin1(String n, int A, int B) {
        super(n, A, B);
    }
    @Override
    public void viewBalance() {
        System.out.println("[Admin acess]");
        super.viewBalance();
    }
    public static void main(String[] args) {
        Admin1 obj=new Admin1("suresh",1234,5000);
        obj.viewBalance();
        obj.depositAmount(2000);
        Customer obj2=new Customer("suresh",12345,6000);
        obj2.withdrawAmount(7000);
        obj2.viewBalance();
    }
}
