public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String ownerName, double initialBalance, double interestRate) throws InvalidAmountException {
        super(ownerName, initialBalance);

        if (interestRate < 0) {
            throw new InvalidAmountException("Interest rate cannot be negative");
        }

        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) throws InvalidAmountException {
        if (interestRate < 0) {
            throw new InvalidAmountException("Interest rate cannot be negative");
        }

        this.interestRate = interestRate;
    }

    public void addInterest() throws InvalidAmountException {
        double interest = getBalance() * interestRate / 100;
        deposit(interest);
    }

    @Override
    public String toString() {
        return "SavingsAccount{" +
                "ownerName='" + getOwnerName() + '\'' +
                ", balance=" + getBalance() +
                ", interestRate=" + interestRate +
                '}';
    }
}
