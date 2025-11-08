
import java.util.*;
import java.util.stream.Collectors;

record Account(String name, String accountNo, double balance) {

    private static final double MIN_BALANCE = 1000;

    public final void displayAccountInfo() {
        System.out.println("Account Holder: " + name);
        System.out.println("Account No: " + accountNo);
        System.out.println("Balance: ₹" + balance);
    }

    public final boolean hasSufficientFunds(double amount) {
        return balance - amount >= MIN_BALANCE;
    }

    public final Account updateBalance(double newBalance) {
        return new Account(name, accountNo, newBalance);
    }

    public static void showBankPolicy() {
        System.out.println("\n[Bank Policy] Minimum balance required: ₹" + MIN_BALANCE);
    }
}

public class FundTransfer {

    public static void main(String[] args) {

        var acc1 = new Account("Saketh", "ACC1001", 50000);
        var acc2 = new Account("Keerthika", "ACC1002", 4000);
        var acc3 = new Account("Bhavana", "ACC1003", 8000);
        var acc4 = new Account("Arjun", "ACC1004", 55000);
        var acc5 = new Account("Ridhima", "ACC1005", 12000);

        var accounts = new ArrayList<Account>(List.of(acc1, acc2, acc3, acc4, acc5));

        // Display all account details
        accounts.forEach(Account::displayAccountInfo);

        // Filter using Stream
        System.out.println("\nAccounts with balance > 10000:");
        var richAccounts = accounts.stream()
                .filter(a -> a.balance() > 10000)
                .collect(Collectors.toList());
        richAccounts.forEach(a -> System.out.println(a.name() + " -> ₹" + a.balance()));

        // Extract Names
        System.out.println("\nList of all account holders:");
        var accountNames = accounts.stream()
                .map(Account::name)
                .collect(Collectors.toList());
        accountNames.forEach(System.out::println);

        // Calculate total balance
        var totalBalance = accounts.stream()
                .map(Account::balance)
                .reduce(0.0, Double::sum);
        System.out.println("\nTotal balance across all accounts: ₹" + totalBalance);

        // Demonstrate Fund Transfer
        System.out.println("\nFund Transfer Example:");
        transferFunds(acc1, acc2, 30000);

       

        var numbers = new ArrayList<Integer>(Arrays.asList(10, 3, 7, 1, 9, 2));
        System.out.println("\nOriginal List: " + numbers);

        //Normal Sorting
        Collections.sort(numbers);
        System.out.println("Normal Sorting : " + numbers);

        //Comparator Sorting
        Collections.sort(numbers, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a-b; 
            }
        });
        System.out.println("Comparator Sorting : " + numbers);

        // Stream-based Sorting
        var sortedAsc = numbers.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Stream Sorted (Ascending): " + sortedAsc);

        var sortedDesc = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("Stream Sorted (Descending): " + sortedDesc);

        // Sorting accounts by balance using Comparator
        System.out.println("\nSorting Accounts by Balance (Ascending):");
        accounts.sort(Comparator.comparing(Account::balance));
        accounts.forEach(a -> System.out.println(a.name() + " -> ₹" + a.balance()));

        System.out.println("\nSorting Accounts by Balance (Descending):");
        accounts.sort(Comparator.comparing(Account::balance).reversed());
        accounts.forEach(a -> System.out.println(a.name() + " -> ₹" + a.balance()));
    }

    public static void transferFunds(Account sender, Account receiver, double amount) {
        System.out.println("\nInitiating Fund Transfer...");

        if (sender.hasSufficientFunds(amount)) {
            var newSender = sender.updateBalance(sender.balance() - amount);
            var newReceiver = receiver.updateBalance(receiver.balance() + amount);

            System.out.println("\nTransfer Successful!");
            newSender.displayAccountInfo();
            newReceiver.displayAccountInfo();
        } else {
            System.out.println("Transfer failed. Insufficient funds in " + sender.name() + "'s account.");
        }
    }
}
