package detector;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

import model.Transaction;

public class AnomalyDetector
{
    static final double highValueLimit=10000;
    static final double spikeMultiplier=3;
    static final long one_hour_ms=60*60*1000;
    static final int rapid_tx_threshold=5;

    HashMap<String,Integer> transactionCount=new HashMap<>();
    HashMap<String,Double> totalAmount=new HashMap<>();
    HashMap<String,Double> averageAmount=new HashMap<>();
    HashMap<String,Queue<Long>> userTimestamps=new HashMap<>();

    public void analyzeTransaction(Transaction tx)
    {
        String user=tx.from;

        transactionCount.put(user,transactionCount.getOrDefault(user,0)+1);//increment transactioncount and overwrite or add it
        totalAmount.put(user, totalAmount.getOrDefault(user,0.0)+tx.amount);//increment total amt and overwrite or add it

        double avg=totalAmount.get(user)/transactionCount.get(user);//Recalc avg
        averageAmount.put(user, avg);//Update avg amt

        checkHighValue(tx);
        checkRapidTransaction(tx);
        checkAmountSpike(tx);

    }

    public void removeOldTransaction(Transaction tx)
    {
        String user=tx.from;

        if(!transactionCount.containsKey(user))//if user is not present in list then return
        {
        return;
        }

        transactionCount.put(user, transactionCount.get(user)-1);//decrement transaction count of that user
        totalAmount.put(user, totalAmount.get(user)-tx.amount);//update total amount 

        if(transactionCount.get(user)<=0)//if user has no transactions left
        {
            transactionCount.remove(user);//remove user from list
            totalAmount.remove(user);
            averageAmount.remove(user);
            userTimestamps.remove(user);
        }

        else
        {
            double avg=totalAmount.get(user)/transactionCount.get(user);//update average amount
            averageAmount.put(user,avg);
        }



    }

    void checkHighValue(Transaction tx)
    {

        if(tx.amount>highValueLimit)
        {
            System.out.println("\nALERT! High Value Transaction from "+tx.from+" "+tx.amount);
        }
    }

    void checkRapidTransaction(Transaction tx)
    {
        String user=tx.from;
        long now=tx.timestamp;

        Queue<Long> q=userTimestamps.computeIfAbsent(user, k-> new LinkedList<>());

        while(!q.isEmpty() && now-q.peek()>one_hour_ms)
        {
            q.poll();
        }

        q.add(now); //add the current transaction

        if(q.size()>rapid_tx_threshold)
        {
            System.out.println("\nALERT! "+user+" made"+q.size()+" transactions made in 1 hour.");
        }
    }

    void checkAmountSpike(Transaction tx)
    {
        String user=tx.from;
        double avg=averageAmount.getOrDefault(user,0.0);

        if(transactionCount.get(user)>=3 && avg>0 && tx.amount>spikeMultiplier*avg)//amt greater than 3 times avg transaction amt
        {
            System.out.println("\nALERT! Unusual transaction amount from"+tx.from+" "+tx.amount);
        }
    }

}