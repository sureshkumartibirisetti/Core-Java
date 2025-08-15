package Inheritance;

class User1 {
    String name;
    int accountNumber;
    int balance;
    public User1(String n, int A, int B) {
        this.name = n;
        this.accountNumber = A;
        this.balance = B;
    }
    public void viewBalance() {
        System.out.println("Your Ac Balance: " + balance);
    }
    public void depositAmount(int a) {
        this.balance += a;
        System.out.println("Updated Your Ac Balance: " + balance);
    }
}
class Customer1 extends User {
    public Customer1(String n, int A, int B) {
        super(n, A, B);
    }
    public void withdrawAmount(int a) {
        if (balance < a) {
            System.out.println("Insufficient Balance");
        } else {
            balance -= a;
            System.out.println("Withdrawn: " + a + ", Remaining Balance: " + balance);
        }
    }
    @Override
    public void viewBalance() {
        System.out.println("[Customer Access]");
        super.viewBalance();
    }
}
class Admin2 extends User {
    public Admin2(String n, int A, int B) {
        super(n, A, B);
    }
    @Override
    public void viewBalance() {
        System.out.println("[Admin Access]");
        super.viewBalance();
    }
    public void viewAllAccounts() {
        System.out.println("Viewing all customer accounts... (for demo)");
    }
    public static void main(String[] args) {
        Admin2 admin = new Admin2("SureshAdmin", 1234, 5000);
        admin.viewBalance();
        admin.depositAmount(2000);
        admin.viewAllAccounts();
        Customer1 customer = new Customer1("SureshCustomer", 5678, 6000);
        customer.viewBalance();
        customer.withdrawAmount(7000);
        customer.withdrawAmount(3000);
    }
}
