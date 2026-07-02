package ds;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Transaction;

// Person 2: Graph management
public class GraphManager
{
    public Map<String, List<Transaction>> graph = new HashMap<>();

    public void addEdge(Transaction tx)
    {
        graph.computeIfAbsent(tx.getFrom(), k -> new ArrayList<>()).add(tx);
    }

    public void removeEdge(Transaction tx)
    {
        List<Transaction> edges = graph.get(tx.getFrom());
        if (edges != null)
        {
            edges.remove(tx);
            if (edges.isEmpty())
                graph.remove(tx.getFrom()); // clean empty entries
        }
    }

    public void printGraph()
    {
        System.out.println("Current Graph State:");
        for (Map.Entry<String, List<Transaction>> entry : graph.entrySet())
        {
            System.out.println(" " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}