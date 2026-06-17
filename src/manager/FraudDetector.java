package manager;

import java.util.List;

import detector.AnomalyDetector;
import detector.CycleDetector;
import ds.GraphManager;
import ds.SlidingWindow;
import model.Transaction;

// Fraudulent Transaction Detector – combines sliding window, graph & cycle detection
public class FraudDetector
{
    private SlidingWindow window;
    private GraphManager graph;
    private CycleDetector cycle;
    private AnomalyDetector anomaly;

    public FraudDetector(long windowSizeMillis)
    {
        this.window = new SlidingWindow(windowSizeMillis);
        this.graph = new GraphManager();
        this.cycle = new CycleDetector();
        this.anomaly = new AnomalyDetector();
    }

    public void addTransaction(Transaction tx)
    {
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
        cycle.detectCycle(tx.to, tx.from, graph.graph);
    }
}