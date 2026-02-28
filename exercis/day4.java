// // abstract class vehicle {
// //     abstract void start();
// //     void sound(){

// //     }
// // }

// // class car extends vehicle{
// //     void start(){
// //         System.out.println("car is starting");
// //     }
// //     void sound(){
// //         System.out.println("vroooooom");
// //     }
// // }
// // class day4{
// //     public static void main(String[] args) {
// //         vehicle p;
// //         p=new car();
// //         p.start();
// //         p.sound();
// //     }
// // }


// import java.util.*;
// abstract class Main1{
//     abstract void BankingService();
// }

// class pinverify{
//     void input(int sc){
//         int s=sc;
//     }
//     void verify(int pin){
//         int password  = 1234;
//         if(password==pin){
//             call c= new call();
//             while (true){
//                 System.out.println("1.deposit"+"\n"+"2.withdraw"+"\n"+"3.balance"+"\n"+"transfer"+"\n"+"5.exit");
//                 int serv = s.nextInt();
//                 c.BankingService(serv);
//             }
//         }
//     }
    
// }
// class call {
//     void BankingService(int serv){
//         if (serv==1){
//             int amount = sc.nextInt();
//             deposit();
//         }
//         else if(serv==2){
//             withdraw();
//         }
//         else if(serv==3){
//             balance();
//         }
//         else if(serv==4){
//             transfer();
//         }

//     }

//     void deposit(float val){


//     }

//     void withdraw(float amt){

//     }

//     void balance(){

//     }

//     void transfer(int payee,int reci){

//     }
// }
// class day4{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int pin=sc.nextInt();
//         pinverify v = new pinverify();
//         v.input(sc);
//         v.verify(pin);

        
//     }
// }










import java.util.*;

abstract class Bank {

    abstract void BankingService();
}
class pinverify {

    int correctPin = 1234;
    boolean verifyPin() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == correctPin) {
            System.out.println("PIN Verified");
            return true;
        } else {
            System.out.println("Incorrect PIN");
            return false;
        }
    }
}
class call {

    Scanner sc = new Scanner(System.in);
    int balance = 1000;

    void deposit() {
        System.out.print("Enter amount to deposit: ");
        int amt = sc.nextInt();
        balance += amt;
        System.out.println("Deposited Successfully");
        System.out.println("Balance: " + balance);
    }

    void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        int amt = sc.nextInt();

        if (amt <= balance) {
            balance -= amt;
            System.out.println("Withdraw Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
        System.out.println("Balance: " + balance);
    }

    void balance() {
        System.out.println("Current Balance: " + balance);
    }

    void transfer() {
        System.out.print("Enter Payee Account: ");
        int acc = sc.nextInt();

        System.out.print("Enter amount: ");
        int amt = sc.nextInt();

        if (amt <= balance) {
            balance -= amt;
            System.out.println("Transferred to " + acc);
        } else {
            System.out.println("Insufficient Balance");
        }
        System.out.println("Balance: " + balance);
    }
}

class day4 {
    public static void main(String[] args) {
        pinverify p = new pinverify();

        if (p.verifyPin()) {

            call c = new call();

            while (true) {

                System.out.println("\n--- ATM MENU ---");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Balance");
                System.out.println("4. Transfer");
                System.out.println("5. Exit");

                System.out.print("Choose option: ");
                Scanner sc = new Scanner(System.in);
                int ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        c.deposit();
                        break;

                    case 2:
                        c.withdraw();
                        break;

                    case 3:
                        c.balance();
                        break;

                    case 4:
                        c.transfer();
                        break;

                    case 5:
                        System.out.println("Thank You!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice");
                }
            }
        }
    }

}