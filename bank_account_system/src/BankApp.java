public class BankApp {
    public static void main(String[] args) {
        try {
            BankAccount account = new BankAccount("Alex Popescu", 1000);
            account.deposit(250);
            account.withdraw(300);
            System.out.println(account);

            SavingsAccount savingsAccount = new SavingsAccount("Maria Ionescu", 2000, 5);
            savingsAccount.deposit(500);
            savingsAccount.addInterest();
            savingsAccount.withdraw(400);
            System.out.println(savingsAccount);

            account.withdraw(5000);
        } catch (InvalidAmountException e) {
            System.out.println("Invalid amount: " + e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println("Insufficient funds: " + e.getMessage());
        }
    }
}
