import java.util.Scanner;
class Account {
    private String accountNumber;
    private double balance;
    private String upiPin;
    Account(String accountNumber, double balance, String upiPin) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.upiPin = upiPin;
    }
    public boolean validateAccount() {
        return accountNumber != null && !accountNumber.isEmpty();
    }
    public boolean validatePin(String pin) {
        return pin.matches("[0-9]{4}") && upiPin.equals(pin);
    }
    public double getBalance() {
        return balance;
    }
    public void debit(double amount) {
        balance -= amount;
    }
    public void credit(double amount) {
        balance += amount;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account sender = new Account("ACC101", 20000, "1234");
        Account receiver = new Account("ACC102", 5000, "5678");
        System.out.print("Enter Sender Account Number: ");
        String acc = sc.nextLine();
        System.out.print("Enter UPI PIN: ");
        String pin = sc.nextLine();
        System.out.print("Enter Transfer Amount: ");
        double amount = sc.nextDouble();
        if (!sender.validateAccount() || !acc.equals("ACC101")) {
            System.out.println("Invalid Account Number");
        }
        else if (!sender.validatePin(pin)) {
            System.out.println("Invalid UPI PIN");
        }
        else if (amount <= 0) {
            System.out.println("Invalid Transfer Amount");
        }
        else if (amount > sender.getBalance()) {
            System.out.println("Insufficient Balance");
        }
        else {
            sender.debit(amount);
            receiver.credit(amount);
            System.out.println("Transaction Successful");
        }
        System.out.println("Sender Balance: " + sender.getBalance());
        System.out.println("Receiver Balance: " + receiver.getBalance());    
        sc.close();
    }
}
