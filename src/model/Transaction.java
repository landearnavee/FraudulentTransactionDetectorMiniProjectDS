package model;

// Handles Transaction data
public class Transaction
{
    public String from;
    public String to;
    public double amount;
    public long timestamp;

    public Transaction(String from, String to, double amount, long timestamp)
    {
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    @Override
    public String toString()
    {
        return String.format("[%s -> %s : %.2f @ %d]", from, to, amount, timestamp);
    }
}