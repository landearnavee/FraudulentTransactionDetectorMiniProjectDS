# Fraudulent Transaction Detector

A Java-based desktop application that detects suspicious financial transactions using Data Structures and Algorithms (DSA). The project combines graph-based fraud detection, anomaly detection techniques, Java Swing for the graphical user interface, and JDBC with MySQL for persistent transaction storage.

## Features

- Detects multiple fraud patterns for every transaction.
- Generates multiple alerts for a single transaction when applicable.
- Interactive Java Swing dashboard.
- Stores transactions and alerts permanently using MySQL.
- Displays complete transaction history.
- Tracks alerts generated for suspicious transactions.
- Sliding window analysis for recent transactions.
- Graph-based fraud ring detection using DFS.
- Real-time transaction analysis.

---

## Fraud Detection Techniques

### High Value Transaction Detection
Flags transactions exceeding a predefined threshold.

Example:
```
Transaction Amount > ₹10,000
```

---

### Rapid Transaction Detection
Detects users making an unusually high number of transactions within one hour.

Uses:
- Queue
- HashMap

---

### Amount Spike Detection
Compares the current transaction amount with the user's historical average.

Flags transactions that are significantly larger than the normal spending pattern.

Uses:
- HashMap
- Running Average

---

### Fraud Ring Detection
Represents users and transactions as a directed graph.

Whenever a new transaction is added, Depth First Search (DFS) checks whether adding the edge creates a money transfer cycle.

Example:

```
Alice → Bob
Bob → Charlie
Charlie → Alice
```

This indicates a possible fraud ring.

Uses:
- Graph
- DFS
- Adjacency List

---

## Data Structures Used

| Data Structure | Purpose |
|---------------|---------|
| HashMap | User statistics, graph representation |
| ArrayList | Transaction history, alerts |
| Queue | Rapid transaction detection |
| Deque | Sliding window implementation |
| Graph | Transaction network |
| DFS | Fraud ring detection |

---

## Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- Object-Oriented Programming
- Data Structures & Algorithms

---

## Project Architecture

```
src
│
├── database
│   ├── DBConnection.java
│   └── TestConnection.java
│
├── manager
│   ├── FraudDetector.java
│   ├── AlertManager.java
│   ├── AnomalyDetector.java
│   ├── CycleDetector.java
│   ├── GraphManager.java
│   └── SlidingWindow.java
│
├── model
│   ├── Transaction.java
│   └── Alert.java
│
├── repository
│   ├── TransactionRepository.java
│   └── AlertRepository.java
│
├── ui
│   └── Dashboard.java
│
└── Main.java
```

---

## Database Schema

### Transactions Table

| Column | Type |
|---------|------|
| id | INT (Primary Key) |
| sender | VARCHAR |
| receiver | VARCHAR |
| amount | DOUBLE |
| transaction_time | BIGINT |

### Alerts Table

| Column | Type |
|---------|------|
| id | INT (Primary Key) |
| transaction_id | INT (Foreign Key) |
| type | VARCHAR |
| message | VARCHAR |
| alert_time | BIGINT |

---

## GUI Features

- Add new transactions
- Transaction history table
- Alert table
- Safe/Flagged transaction status
- Total transaction count
- Total alerts generated
- Color-coded transaction status
- Automatic data refresh

---

## How It Works

1. User enters transaction details.
2. Transaction is added to the sliding window.
3. User statistics are updated.
4. High-value transaction detection is performed.
5. Rapid transaction detection is performed.
6. Amount spike detection is performed.
7. Transaction graph is updated.
8. DFS checks for fraud rings.
9. Alerts are generated if suspicious activity is detected.
10. Transaction and alerts are stored in MySQL.
11. Dashboard updates automatically.

---

## Learning Outcomes

This project helped me strengthen my understanding of:

- Object-Oriented Programming
- Java Swing GUI development
- JDBC connectivity
- MySQL database operations
- Data Structures and Algorithms
- Graph traversal using DFS
- Sliding Window algorithms
- Collections Framework
- Software modularization
- Repository Design Pattern
- Event-driven programming

---

## Future Improvements

- User authentication
- CSV/Excel export
- Transaction search and filtering
- Date-wise analytics
- Interactive charts and graphs
- Configurable fraud detection thresholds
- Email or SMS alert notifications
- Machine Learning based anomaly detection
- REST API using Spring Boot

## Author

Arnavee Lande

Computer Science Undergraduate
