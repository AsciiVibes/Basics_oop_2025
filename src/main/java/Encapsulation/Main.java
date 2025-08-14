package Encapsulation;

public class Main {
    public static void main(String[] args) {
              BankAccount account = new BankAccount("Pallavi",50000);



        // Accessing data via methods (not directly)
        System.out.println("Account Holder: " + account.getAccountHolderName());
        System.out.println("Current Balance: " + account.getBalance());

        // Modifying balance using methods
        account.deposit(1500);
        account.withdraw(2000);
        System.out.println("Updated Balance: " + account.getBalance());
    }
}
