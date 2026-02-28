import java.util.*;

class Customer {

    private int deposite;
    private int withdraw;
    private int balance;
    private int pin;

    public int getPin() {
        return pin;
    }

    public int getBalance() {
        return balance;
    }

    public int getDeposite() {
        return deposite;
    }

    public int getWithdraw() {
        return withdraw;
    }

    public void setWithdraw(int withdraw) {
        this.withdraw = withdraw;
    }

    public void setDeposite(int deposite) {
        this.deposite = deposite;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void user1() {

    }
}

public class Employee {

    public static void main(String[] args) {

        Customer obj = new Customer();

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome IOB");

        System.out.println("Enter your name");

        String name = sc.next();

        int pin;

        int DefaultPin = 7474;

        while (true) {
            System.out.println("Enter your pin");
            pin = sc.nextInt();
            obj.setPin(pin);
            if (obj.getPin() == DefaultPin) {
                System.out.println("Successfully Verified your pin");
                break;
            }
            else{
                System.err.println("Please enter a valid pin number");
                continue;
            }
            }
            
            int key;
                do {
                    System.out.println("1) Deposite");
                    System.out.println("2) Balance");
                    System.out.println("3) Exit");
                    System.out.println("Enter key");
                    key = sc.nextInt();
                    int deposite;
                    int balance = 0;
                    if (key == 1) {
                        System.out.println("Enter your Deposite Amount");
                        deposite = sc.nextInt();

                        obj.setDeposite(deposite);

                        if (deposite > 0) {
                            System.out.println("Thank you Your Processing Successfully !");
                        }
                    }

                    if (key == 2) {
                        balance += obj.getDeposite();

                        obj.setBalance(balance);

                        System.out.println("This is For your Balance Amount :" + obj.getBalance());
                    }

                    if (key == 3) {
                        System.out.println("Thank you for visiting my branch " + name);
                    }

                } while (key != 3);

            }

    }
