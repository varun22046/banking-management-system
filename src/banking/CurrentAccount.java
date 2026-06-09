package banking;

public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNo, String holderName, double balance, String pin) {
        super(accountNo, holderName, balance, pin, "Current");
        this.overdraftLimit = 5000.0;
    }

    public boolean checkOverdraft(double amount) {
        return (balance - amount) >= -overdraftLimit;
    }

    @Override
    public synchronized void withdraw(double amount) throws Exception {
        if (amount <= 0) throw new Exception("Withdrawal amount must be positive.");
        if (!checkOverdraft(amount)) throw new Exception("Overdraft limit exceeded.");
        balance -= amount;
    }

    public double getOverdraftLimit() { return overdraftLimit; }
}
