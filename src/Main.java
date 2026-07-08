import java.util.*;

import javax.swing.SwingUtilities;
import ui.Dashboard;
import manager.FraudDetector;
import model.Transaction;

public class Main
{
    public static void main(String[] args) throws InterruptedException
    {
        SwingUtilities.invokeLater(() -> new Dashboard());
        // Scanner sc=new Scanner(System.in);
        //  FraudDetector fd = new FraudDetector(600000); // 10 mins window

        //  /*long now = System.currentTimeMillis();
        //  fd.addTransaction(new Transaction("Alice", "Bob", 200, now));
        //  fd.addTransaction(new Transaction("Bob", "Charlie", 500, now + 1000));
        //  fd.addTransaction(new Transaction("Charlie", "Alice", 700, now + 2000)); // forms cycle
        //  fd.addTransaction(new Transaction("Alice", "Dave", 15000, now + 3000)); // high value*/
        // int c;
        //  do{
        //     System.out.println("Transaction from : ");
        //     String from=sc.nextLine();

        //     System.out.println("Transaction to : ");
        //     String to=sc.nextLine();

        //     System.out.println("Amount : ");
        //     double amount=sc.nextInt();
        //     sc.nextLine();

        //     long now = System.currentTimeMillis();

        //     fd.addTransaction(new Transaction(from, to, amount, now));

        //     System.out.println("Enter 1 to add another transaction : ");
        //     c=sc.nextInt();
        //     sc.nextLine();
        //  }
        //  while(c==1);
    }
}