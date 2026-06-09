package banking;

import java.util.Date;

public class Transaction {
    private int txnId;
    private String accountNo;
    private String type;
    private double amount;
    private Date txnDate;

    public Transaction(int txnId, String accountNo, String type, double amount, Date txnDate) {
        this.txnId = txnId;
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
        this.txnDate = txnDate;
    }

    public String getDetails() {
        return "TxnID: " + txnId + " | Account: " + accountNo +
               " | Type: " + type + " | Amount: " + amount + " | Date: " + txnDate;
    }

    public int getTxnId() { return txnId; }
    public String getAccountNo() { return accountNo; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public Date getTxnDate() { return txnDate; }
}
