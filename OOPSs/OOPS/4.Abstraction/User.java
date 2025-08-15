import java.util.Scanner;

// Abstract class Bank with an abstract payment method
abstract class Bank {
    long balance; // balance should not be static as each instance should have its own balance

    // Constructor to initialize the balance
    Bank(long initialBalance) {
        this.balance = initialBalance;
    }

    abstract void payment(long amt); // Abstract method to be implemented by subclasses
}

// Paytm class extending Bank and implementing the payment method
class Paytm extends Bank {
    Paytm(long initialBalance) {
        super(initialBalance);
    }

    @Override
    void payment(long amt) {
        if (balance >= amt) {
            balance -= amt;
            System.out.println("Your transaction is successful.");
            if (amt >= 200) {
                balance += 20;
                System.out.println("Congratulations! You win a cashback of 20 rupees.");
            }
        } else {
            System.out.println("Insufficient funds.");
        }
        System.out.println("Current balance: " + balance);
    }
}

// Phonepe class extending Bank and implementing the payment method
class Phonepe extends Bank {
    Phonepe(long initialBalance) {
        super(initialBalance);
    }

    @Override
    void payment(long amt) {
        if (balance >= amt) {
            balance -= amt;
            System.out.println("Your transaction is successful.");
            if (amt >= 150) {
                balance += 30;
                System.out.println("Congratulations! You win a cashback of 30 rupees.");
            }
        } else {
            System.out.println("Insufficient funds.");
        }
        System.out.println("Current balance: " + balance);
    }
}

// Googlepay class extending Bank and implementing the payment method
class Googlepay extends Bank {
    Googlepay(long initialBalance) {
        super(initialBalance);
    }

    @Override
    void payment(long amt) {
        if (balance >= amt) {
            balance -= amt;
            System.out.println("Your transaction is successful.");
            if (amt >= 500) {
                balance += 50;
                System.out.println("Congratulations! You win a cashback of 50 rupees.");
            }
        } else {
            System.out.println("Insufficient funds.");
        }
        System.out.println("Current balance: " + balance);
    }
}

// User class to handle user input and initiate transactions
public class User {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter initial balance: ");
        long initialBalance = sc.nextLong();

        System.out.println("Enter 1 for Paytm, 2 for Phonepe, and 3 for Googlepay");
        int choice = sc.nextInt();

        Bank bank = null; // Reference to Bank, will be assigned a specific subclass

        switch (choice) {
            case 1:
                bank = new Paytm(initialBalance);
                break;
            case 2:
                bank = new Phonepe(initialBalance);
                break;
            case 3:
                bank = new Googlepay(initialBalance);
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        System.out.print("Enter amount to transfer: ");
        long amount = sc.nextLong();

        bank.payment(amount); // Invoke the payment method of the selected subclass

        sc.close();
    }
}
