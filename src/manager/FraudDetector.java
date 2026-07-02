package manager;

import java.util.ArrayList;
import java.util.List;

import detector.AnomalyDetector;
import detector.CycleDetector;
import ds.GraphManager;
import ds.SlidingWindow;
import model.Alert;
import model.Transaction;

// Fraudulent Transaction Detector – combines sliding window, graph & cycle detection
public class FraudDetector
{
    private SlidingWindow window;
    private GraphManager graph;
    private CycleDetector cycle;
    private AnomalyDetector anomaly;
    private AlertManager alertManager;
    private List<Transaction> transactionHistory;

    public FraudDetector(long windowSizeMillis)
    {
        this.window = new SlidingWindow(windowSizeMillis);
        this.graph = new GraphManager();
        this.cycle = new CycleDetector();
        this.alertManager=new AlertManager();
        this.anomaly = new AnomalyDetector(alertManager);
        this.transactionHistory = new ArrayList<>();
    }

    public void addTransaction(Transaction tx)
    {
        //add transaction to permanent history
        transactionHistory.add(tx);

        // Remove expired transactions from window, graph & Hashmap
        List<Transaction> expired = window.add(tx);
        for (Transaction old : expired)
        {
            graph.removeEdge(old);
            anomaly.removeOldTransaction(old);
        }

        // Add new transaction to graph
        graph.addEdge(tx);

        // Print graph for debugging
        System.out.println("\nAdded Transaction: " + tx);
        graph.printGraph();

        //Check anomalies
        anomaly.analyzeTransaction(tx);

        // Check for fraud ring (cycle)
        if(cycle.detectCycle(tx.getTo(), tx.getFrom(), graph.graph))
        {
            alertManager.createAlert("FRAUD RING DETECTED", "Suspicious money transfer cycle detected", tx);
        }
    }


    public List<Transaction> getTransactionHistory()
    {
        return transactionHistory;
    }

    public List<Alert> getAlerts()
    {
        return alertManager.getAlerts();
    }
}