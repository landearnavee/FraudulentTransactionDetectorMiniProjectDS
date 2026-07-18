package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import model.Transaction;

public class TransactionRepository {
    public void saveTransaction(Transaction tx)
    {
        String sql = "INSERT INTO transactions VALUES(?,?,?,?,?)";

        try(
            Connection con = database.DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        )
        {
            ps.setInt(1,tx.getId());
            ps.setString(2,tx.getFrom());
            ps.setString(3,tx.getTo());
            ps.setDouble(4,tx.getAmount());
            ps.setLong(5,tx.getTimestamp());

            ps.executeUpdate();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }


    public List<Transaction> loadTransactions()
    {
        List<Transaction> transactions = new ArrayList<>();

        String sql = "SELECT * FROM transactions";

        try(
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        )
        {
            while(rs.next())
            {
                Transaction tx = new Transaction(
                    rs.getInt("id"),
                    rs.getString("sender"), 
                    rs.getString("receiver"),
                    rs.getDouble("amount"),
                    rs.getLong("transaction_time")
                );
                transactions.add(tx);
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        return transactions;
    }
}
