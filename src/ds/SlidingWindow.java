package ds;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import model.Transaction;

// Sliding Window to maintain last k minutes of transactions
public class SlidingWindow
{
    private Deque<Transaction> window = new ArrayDeque<>();
    private long windowSizeMillis;

    public SlidingWindow(long windowSizeMillis)
    {
        this.windowSizeMillis = windowSizeMillis;
    }

    // Add new transaction & remove expired ones
    public List<Transaction> add(Transaction tx)
    {
        window.addLast(tx);
        List<Transaction> expired = new ArrayList<>();

        while (!window.isEmpty() && tx.getTimestamp() - window.peekFirst().getTimestamp() > windowSizeMillis)
        {
            expired.add(window.pollFirst());
        }

        return expired;
    }

    public List<Transaction> getCurrent()
    {
        return new ArrayList<>(window);
    }

    public int size()
    {
        return window.size();
    }
}
