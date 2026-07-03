public class Abstraction {
    static abstract class ATM {
        abstract void withdraw(int amount);

        abstract void checkBalance();
    }

    static class SBI extends ATM {
        int balance = 10000;

        void withdraw(int amount) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println();
                System.out.println("---------- SBI BANK AMOUNT WITHDRAWN ----------");
                System.out.println();
                System.out.println("Amount " + amount + " is withdrawn.");
                System.out.println();
                System.out.println("--------------------------------------------------");
            }
        }

        void checkBalance() {
            System.out.println();
            System.out.println("----------- BALANCE AMOUNT ICICI BANK -------------");
            System.out.println();
            System.out.println("Balance Amount : " + balance);
            System.out.println();
            System.out.println("--------------------------------------------------");
        }
    }

    static class ICICI extends ATM {
        int balance = 10000;

        void withdraw(int amount) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println();
                System.out.println("---------- ICICI BANK AMOUNT WITHDRAWN ----------");
                System.out.println();
                System.out.println("Amount " + amount + " is withdrawn");
                System.out.println();
                System.out.println("--------------------------------------------------");
            }
        }

        void checkBalance() {
            System.out.println();
            System.out.println("----------- BALANCE AMOUNT ICICI BANK -------------");
            System.out.println();
            System.out.println("Balance Amount :" + balance);
            System.out.println();
            System.out.println("--------------------------------------------------");
        }
    }

    public static void main(String[] args) {
        SBI obj = new SBI();
        obj.withdraw(500);
        obj.checkBalance();

        ICICI obj2 = new ICICI();
        obj.withdraw(1000);
        obj.checkBalance();
        obj2.checkBalance();
        obj2.checkBalance();
    }
}