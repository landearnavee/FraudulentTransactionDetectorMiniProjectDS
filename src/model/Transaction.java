package model;

import java.util.ArrayList;
import java.util.List;

// Handles Transaction data
public class Transaction
{
    private int id;
    private String from;
    private String to;
    private double amount;
    private long timestamp;

    List<Alert> alerts=new ArrayList<>();

    private static int counter=1;

    public Transaction(String from, String to, double amount, long timestamp)
    {
        this.id=counter++;
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.timestamp = timestamp;
    }
    public Transaction(int id, String from, String to, double amount, long timestamp)
    {
        this.id = id;
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.timestamp = timestamp;

        alerts = new ArrayList<>();

        // Keep the counter ahead of the highest loaded ID
        if(id >= counter)
        {
            counter = id + 1;
        }
    }


    public void addAlert(Alert a)
    {
        alerts.add(a);
    }

    public int getId()
    {
        return id;
    }
    public String getFrom()
    {
        return from;
    }
    public String getTo()
    {
        return to;
    }
    public double getAmount()
    {
        return amount;
    }
    public long getTimestamp()
    {
        return timestamp;
    }
    public List<Alert> getAlerts()
    {
        return alerts;
    }

    @Override
    public String toString()
    {
        return String.format("[%s -> %s : %.2f @ %d]", from, to, amount, timestamp);
    }
}