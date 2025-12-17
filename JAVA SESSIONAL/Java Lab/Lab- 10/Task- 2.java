interface ATMService {
    void withdraw(double amount);
    void deposit(double amount);
    void checkBalance();
}

class DBBL implements ATMService {
    private double balance;

    DBBL(double initialBalance) {
        this.balance = initialBalance;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance or invalid amount!");
        }
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    @Override
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

// Main class to test
public class MainClass {
    public static void main(String[] args) {
        ATMService atm = new DBBL(5000.00); // starting balance

        atm.checkBalance();
        atm.deposit(1500.00);
        atm.withdraw(2000.00);
        atm.withdraw(6000.00); // should show insufficient balance
        atm.checkBalance();
    }
}