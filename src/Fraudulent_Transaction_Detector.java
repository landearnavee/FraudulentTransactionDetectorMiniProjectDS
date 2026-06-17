// import java.util.*;

// public class Fraudulent_Transaction_Detector
// {
//     public static void main(String[] args) throws InterruptedException
//     {
//         Scanner sc=new Scanner(System.in);
//          FraudulentTransactionDetector fd = new FraudulentTransactionDetector(600000); // 10 mins window

//          /*long now = System.currentTimeMillis();
//          fd.addTransaction(new Transaction("Alice", "Bob", 200, now));
//          fd.addTransaction(new Transaction("Bob", "Charlie", 500, now + 1000));
//          fd.addTransaction(new Transaction("Charlie", "Alice", 700, now + 2000)); // forms cycle
//          fd.addTransaction(new Transaction("Alice", "Dave", 15000, now + 3000)); // high value*/
//         int c;
//          do{
//             System.out.println("Transaction from : ");
//             String from=sc.nextLine();

//             System.out.println("Transaction to : ");
//             String to=sc.nextLine();

//             System.out.println("Amount : ");
//             double amount=sc.nextInt();
//             sc.nextLine();

//             long now = System.currentTimeMillis();

//             fd.addTransaction(new Transaction(from, to, amount, now));

//             System.out.println("Enter 1 to add another transaction : ");
//             c=sc.nextInt();
//             sc.nextLine();
//          }
//          while(c==1);
//     }
// }

// // Handles Transaction data
// class Transaction
// {
//     String from;
//     String to;
//     double amount;
//     long timestamp;

//     Transaction(String from, String to, double amount, long timestamp)
//     {
//         this.from = from;
//         this.to = to;
//         this.amount = amount;
//         this.timestamp = timestamp;
//     }

//     @Override
//     public String toString()
//     {
//         return String.format("[%s -> %s : %.2f @ %d]", from, to, amount, timestamp);
//     }
// }

// // Sliding Window to maintain last k minutes of transactions
// class SlidingWindow
// {
//     private Deque<Transaction> window = new ArrayDeque<>();
//     private long windowSizeMillis;

//     SlidingWindow(long windowSizeMillis)
//     {
//         this.windowSizeMillis = windowSizeMillis;
//     }

//     // Add new transaction & remove expired ones
//     public List<Transaction> add(Transaction tx)
//     {
//         window.addLast(tx);
//         List<Transaction> expired = new ArrayList<>();

//         while (!window.isEmpty() && tx.timestamp - window.peekFirst().timestamp > windowSizeMillis)
//         {
//             expired.add(window.pollFirst());
//         }

//         return expired;
//     }

//     public List<Transaction> getCurrent()
//     {
//         return new ArrayList<>(window);
//     }

//     public int size()
//     {
//         return window.size();
//     }
// }

// // Person 2: Graph management
// class GraphManager
// {
//     Map<String, List<Transaction>> graph = new HashMap<>();

//     void addEdge(Transaction tx)
//     {
//         graph.computeIfAbsent(tx.from, k -> new ArrayList<>()).add(tx);
//     }

//     void removeEdge(Transaction tx)
//     {
//         List<Transaction> edges = graph.get(tx.from);
//         if (edges != null)
//         {
//             edges.remove(tx);
//             if (edges.isEmpty())
//                 graph.remove(tx.from); // clean empty entries
//         }
//     }

//     void printGraph()
//     {
//         System.out.println("Current Graph State:");
//         for (Map.Entry<String, List<Transaction>> entry : graph.entrySet())
//         {
//             System.out.println(" " + entry.getKey() + " -> " + entry.getValue());
//         }
//     }
// }
//  class AnomalyDetector
// {
//     static final double highValueLimit=10000;
//     static final double spikeMultiplier=3;
//     static final long one_hour_ms=60*60*1000;
//     static final int rapid_tx_threshold=5;

//     HashMap<String,Integer> transactionCount=new HashMap<>();
//     HashMap<String,Double> totalAmount=new HashMap<>();
//     HashMap<String,Double> averageAmount=new HashMap<>();
//     HashMap<String,Queue<Long>> userTimestamps=new HashMap<>();

//     void analyzeTransaction(Transaction tx)
//     {
//         String user=tx.from;

//         transactionCount.put(user,transactionCount.getOrDefault(user,0)+1);//increment transactioncount and overwrite or add it
//         totalAmount.put(user, totalAmount.getOrDefault(user,0.0)+tx.amount);//increment total amt and overwrite or add it

//         double avg=totalAmount.get(user)/transactionCount.get(user);//Recalc avg
//         averageAmount.put(user, avg);//Update avg amt

//         checkHighValue(tx);
//         checkRapidTransaction(tx);
//         checkAmountSpike(tx);

//     }

//     void removeOldTransaction(Transaction tx)
//     {
//         String user=tx.from;

//         if(!transactionCount.containsKey(user))//if user is not present in list then return
//         {
//         return;
//         }

//         transactionCount.put(user, transactionCount.get(user)-1);//decrement transaction count of that user
//         totalAmount.put(user, totalAmount.get(user)-tx.amount);//update total amount 

//         if(transactionCount.get(user)<=0)//if user has no transactions left
//         {
//             transactionCount.remove(user);//remove user from list
//             totalAmount.remove(user);
//             averageAmount.remove(user);
//             userTimestamps.remove(user);
//         }

//         else
//         {
//             double avg=totalAmount.get(user)/transactionCount.get(user);//update average amount
//             averageAmount.put(user,avg);
//         }



//     }

//     void checkHighValue(Transaction tx)
//     {

//         if(tx.amount>highValueLimit)
//         {
//             System.out.println("\nALERT! High Value Transaction from "+tx.from+" "+tx.amount);
//         }
//     }

//     void checkRapidTransaction(Transaction tx)
//     {
//         String user=tx.from;
//         long now=tx.timestamp;

//         Queue<Long> q=userTimestamps.computeIfAbsent(user, k-> new LinkedList<>());

//         while(!q.isEmpty() && now-q.peek()>one_hour_ms)
//         {
//             q.poll();
//         }

//         q.add(now); //add the current transaction

//         if(q.size()>rapid_tx_threshold)
//         {
//             System.out.println("\nALERT! "+user+" made"+q.size()+" transactions made in 1 hour.");
//         }
//     }

//     void checkAmountSpike(Transaction tx)
//     {
//         String user=tx.from;
//         double avg=averageAmount.getOrDefault(user,0.0);

//         if(transactionCount.get(user)>=3 && avg>0 && tx.amount>spikeMultiplier*avg)//amt greater than 3 times avg transaction amt
//         {
//             System.out.println("\nALERT! Unusual transaction amount from"+tx.from+" "+tx.amount);
//         }
//     }

// }


// // Person 4: Detect fraud rings / cycles
// class CycleDetector
// {
//     boolean detectCycle(String start, String target, Map<String, List<Transaction>> graph)
//     {
//         Set<String> visited = new HashSet<>();
//         List<String> path = new ArrayList<>();
//         boolean hasCycle = dfs(start, target, graph, visited, path);

//         if (hasCycle)
//         {
//             path.add(target); // close the loop
//             System.out.println("🚨 Possible fraud ring detected: " + String.join(" -> ", path));
//         }

//         return hasCycle;
//     }

//     private boolean dfs(String curr, String target, Map<String, List<Transaction>> graph,
//                         Set<String> visited, List<String> path)
//     {
//         if (curr.equals(target))
//         {
//             return true;
//         }

//         visited.add(curr);

//         for (Transaction t : graph.getOrDefault(curr, Collections.emptyList()))
//         {
//             if (!visited.contains(t.to))
//             {
//                 path.add(curr);

//                 if (dfs(t.to, target, graph, visited, path))
//                 {
//                     return true;
//                 }

//                 path.remove(path.size() - 1); // backtrack
//             }
//         }
//         return false;
//     }
// }

// // Fraudulent Transaction Detector – combines sliding window, graph & cycle detection
// class FraudulentTransactionDetector
// {
//     private SlidingWindow window;
//     private GraphManager graph;
//     private CycleDetector cycle;
//     private AnomalyDetector anomaly;

//     FraudulentTransactionDetector(long windowSizeMillis)
//     {
//         this.window = new SlidingWindow(windowSizeMillis);
//         this.graph = new GraphManager();
//         this.cycle = new CycleDetector();
//         this.anomaly = new AnomalyDetector();
//     }

//     void addTransaction(Transaction tx)
//     {
//         // Remove expired transactions from window, graph & Hashmap
//         List<Transaction> expired = window.add(tx);
//         for (Transaction old : expired)
//         {
//             graph.removeEdge(old);
//             anomaly.removeOldTransaction(old);
//         }

//         // Add new transaction to graph
//         graph.addEdge(tx);

//         // Print graph for debugging
//         System.out.println("\nAdded Transaction: " + tx);
//         graph.printGraph();

//         //Check anomalies
//         anomaly.analyzeTransaction(tx);

//         // Check for fraud ring (cycle)
//         cycle.detectCycle(tx.to, tx.from, graph.graph);
//     }
// }
