Task1

import java.util.Scanner;
class BankAccount {
    private String name;
    private String accountNumber;
    private double balance;
    BankAccount(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public String getName() {
        return name;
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
class UPIPayment {
    private String pin;
    UPIPayment(String pin) {
        this.pin = pin;
    }
    public void transfer(BankAccount sender, BankAccount receiver,String enteredPin, double amount) {
        if (!pin.equals(enteredPin)) {
            System.out.println("\nUPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
        }
        else if (amount <= 0) {
            System.out.println("\nUPI Transaction Failed");
            System.out.println("Reason: Invalid Amount");
        }
        else if (sender.getBalance() < amount) {
            System.out.println("\nUPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance");
        }
        else {
            sender.debit(amount);
            receiver.credit(amount);
            System.out.println("\nUPI Transaction Successful");
            System.out.println("\nSender: " + sender.getName());
            System.out.println("Receiver: " + receiver.getName());
            System.out.println("Transferred Amount: " + amount);
        }
        System.out.println("\nSender Balance: " + sender.getBalance());
        System.out.println("Receiver Balance: " + receiver.getBalance());
    }
}
public class Day11Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== SMART BANKING SYSTEM =====");
        System.out.println("\nEnter Sender Details");
        System.out.print("Enter Customer Name: ");
        String name1 = sc.nextLine();
        System.out.print("Enter Account Number: ");
        String acc1 = sc.nextLine();
        System.out.print("Enter Balance: ");
        double balance1 = sc.nextDouble();
        sc.nextLine();
        System.out.print("Create UPI PIN: ");
        String pin1 = sc.nextLine();
        System.out.println("\nEnter Receiver Details");
        System.out.print("Enter Customer Name: ");
        String name2 = sc.nextLine();
        System.out.print("Enter Account Number: ");
        String acc2 = sc.nextLine();
        System.out.print("Enter Balance: ");
        double balance2 = sc.nextDouble();
        sc.nextLine();
        System.out.print("Create UPI PIN: ");
        String pin2 = sc.nextLine();
        BankAccount sender =new BankAccount(name1, acc1, balance1);
        BankAccount receiver =new BankAccount(name2, acc2, balance2);
        UPIPayment upi = new UPIPayment(pin1);
        System.out.println("\n===== UPI PAYMENT =====");
        System.out.print("Enter UPI PIN: ");
        String enteredPin = sc.nextLine();
        System.out.print("Enter Transfer Amount: ");
        double amount = sc.nextDouble();
        upi.transfer(sender, receiver, enteredPin, amount);
        sc.close();
    }
}
        