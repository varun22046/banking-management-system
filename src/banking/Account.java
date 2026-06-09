package banking;

public class Account {
    protected String accountNo;
    protected String holderName;
    protected double balance;
    protected String pin;
    protected String accountType;
    protected String status;

    public Account(String accountNo, String holderName, double balance, String pin, String accountType) {
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.balance = balance;
        this.pin = pin;
        this.accountType = accountType;
        this.status = "active";
    }

    public synchronized void deposit(double amount) throws Exception {
        if (amount <= 0) throw new Exception("Deposit amount must be positive.");
        this.balance += amount;
    }

    public synchronized void withdraw(double amount) throws Exception {
        if (amount <= 0) throw new Exception("Withdrawal amount must be positive.");
        if (amount > balance) throw new Exception("Insufficient funds.");
        this.balance -= amount;
    }

    public double getBalance() { return balance; }
    public String getAccountNo() { return accountNo; }
    public String getHolderName() { return holderName; }
    public String getPin() { return pin; }
    public String getAccountType() { return accountType; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public void setBalance(double balance) { this.balance = balance; }
}
