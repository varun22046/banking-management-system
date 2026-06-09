package banking;

public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNo, String holderName, double balance, String pin) {
        super(accountNo, holderName, balance, pin, "Savings");
        this.interestRate = 0.04; // 4% annual interest
    }

    public double calculateInterest() {
        return balance * interestRate;
    }

    @Override
    public synchronized void withdraw(double amount) throws Exception {
        if (amount <= 0) throw new Exception("Withdrawal amount must be positive.");
        if (amount > balance) throw new Exception("Insufficient funds in Savings Account.");
        balance -= amount;
    }

    public double getInterestRate() { return interestRate; }
}
