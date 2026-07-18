package database;
import model.Alert;
import model.Transaction;
import repository.TransactionRepository;
import repository.AlertRepository;

public class TestConnection
{
    public static void main(String[] args)
    {
        AlertRepository alertRepo = new AlertRepository();

Transaction tx =
        new Transaction(
                "Alice",
                "Bob",
                20000,
                System.currentTimeMillis());

TransactionRepository txRepo =
        new TransactionRepository();

txRepo.saveTransaction(tx);

Alert alert =
        new Alert(
                "HIGH VALUE",
                "Amount exceeds limit",
                tx);

alertRepo.saveAlert(alert);

System.out.println("Saved Successfully");
    }
}