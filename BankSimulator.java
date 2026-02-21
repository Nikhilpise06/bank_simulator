import java.util.Scanner;

public class BankSimulator {

    private static double balance = 5000;

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public double bankBalance() {
        return balance;
    }
}

class ATM {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("------ Welcome To The ATM ------");
            BankSimulator b1 = new BankSimulator();

            while (true) {
                System.out.println("\nChoose operation:");
                System.out.println("1) Withdraw");
                System.out.println("2) Deposit");
                System.out.println("3) Check Balance");
                System.out.println("4) Exit");

                int operation = sc.nextInt();

                switch (operation) {

                    case 1:
                        System.out.print("Enter amount to withdraw: ");
                        double money = sc.nextDouble();
                        b1.withdraw(money);
                        break;

                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        double deposited = sc.nextDouble();
                        b1.deposit(deposited);
                        break;

                    case 3:
                        System.out.println("Your Bank Balance: " + b1.bankBalance());
                        break;

                    case 4:
                        System.out.println("Thank You!!!");
                        return; 

                    default:
                        System.out.println("Invalid Choice");
                }
            }
        }
    }
}