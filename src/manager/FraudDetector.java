package manager;

import java.util.ArrayList;
import java.util.List;

import detector.AnomalyDetector;
import detector.CycleDetector;
import ds.GraphManager;
import ds.SlidingWindow;
import model.Alert;
import model.Transaction;
import repository.TransactionRepository;
import repository.AlertRepository;

// Fraudulent Transaction Detector – combines sliding window, graph & cycle detection
public class FraudDetector
{
    private SlidingWindow window;
    private GraphManager graph;
    private CycleDetector cycle;
    private AnomalyDetector anomaly;
    private AlertManager alertManager;
    private List<Transaction> transactionHistory;
    private TransactionRepository transactionRepository;
    private AlertRepository alertRepository;

    public FraudDetector(long windowSizeMillis)
    {
        this.window = new SlidingWindow(windowSizeMillis);
        this.graph = new GraphManager();
        this.cycle = new CycleDetector();
        this.alertManager = new AlertManager();
        this.anomaly = new AnomalyDetector(alertManager);

        transactionRepository = new TransactionRepository();
        alertRepository = new AlertRepository();

        // Load previously saved transactions
        this.transactionHistory = transactionRepository.loadTransactions();

        // Attach alerts to transactions
        alertRepository.loadAlerts(transactionHistory);

        // Rebuild graph and sliding window
        for(Transaction tx : transactionHistory)
        {
            graph.addEdge(tx);
            window.add(tx);
        }
    }

    public void addTransaction(Transaction tx)
    {
        //add transaction to permanent history
        transactionHistory.add(tx);
        transactionRepository.saveTransaction(tx);
        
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

        for(Alert alert : tx.getAlerts())
        {
            alertRepository.saveAlert(alert);
        }
    }


    public List<Transaction> getTransactionHistory()
    {
        return transactionHistory;
    }

    public List<Alert> getAlerts()
    {
        List<Alert> allAlerts = new ArrayList<>();

        for(Transaction tx : transactionHistory)
        {
            allAlerts.addAll(tx.getAlerts());
        }

        return allAlerts;
    }
}