package model;

public class Alert {
    String type;
    String message;
    Transaction transaction;
    long time;

    public Alert(String type, String message, Transaction tx)
    {
        this.type=type;
        this.message=message;
        this.transaction=tx;
        time=System.currentTimeMillis();
    }

    public Alert(String type, String message, Transaction transaction, long time)
    {
        this.type = type;
        this.message = message;
        this.transaction = transaction;
        this.time = time;
    }

    public String getType()
    {
        return type;
    }
    public String getMessage()
    {
        return message;
    }
    public Transaction getTransaction()
    {
        return transaction;
    }
    public long getTime()
    {
        return time;
    }

    public String toString()
    {
        return type+" : "+message;
    }
}
