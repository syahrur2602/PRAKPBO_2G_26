package Jobsheet10.Tugas;

import Jobsheet10.Percobaan1.Customer;
import Jobsheet10.Percobaan1.InsufficientBalanceException;
import Jobsheet10.Percobaan7.SavingsAccount;
import Jobsheet10.Percobaan7.CheckingAccount;
import Jobsheet10.Percobaan7.Bank;
import Jobsheet10.Percobaan7.InMemoryAccountRepository;

public class Main {

    public static void main(String[] args) {

        Customer c1 = new Customer("Nadia", "0812-0000-0001");
        Customer c2 = new Customer("Sari", "0812-0000-0002");
        Customer c3 = new Customer("Rian", "0812-0000-0003");
        Customer c4 = new Customer("Budi", "0812-0000-0004");

        SavingsAccount acc1 =
                new SavingsAccount("A001", c1, 500000, 0.01);

        CheckingAccount acc2 =
                new CheckingAccount("A002", c2, 200000, 50000);

        SavingsAccount acc3 =
                new SavingsAccount("A003", c3, 100000, 0.02);

        BusinessAccount business =
                new BusinessAccount("A004", c4, 2000000);

        try {
            acc3.withdraw(70000);
            System.out.println("Withdrawal succeeded, new balance: "
                    + acc3.getBalance());

        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }

        try {
            acc3.withdraw(30000);
            System.out.println("Withdrawal succeeded, new balance: "
                    + acc3.getBalance());

        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }

        Bank bank = new Bank(new InMemoryAccountRepository());

        bank.addAccount(acc1);
        bank.addAccount(acc2);
        bank.addAccount(acc3);
        bank.addAccount(business);

        System.out.println("\n=== PROCESS MONTH END ===");
        bank.processMonthEnd();

        System.out.println("\n=== ALL ACCOUNTS ===");
        bank.printAllAccounts();

        System.out.println("\n=== TRANSACTION HISTORY ===");
        bank.printHistory("A003");
    }
}