package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

import database.DBConnection;
import model.Alert;
import model.Transaction;
import java.sql.ResultSet;

public class AlertRepository {
    public void saveAlert(Alert alert)
    {
        String sql = "INSERT INTO alerts(transaction_id, type, message, alert_time) VALUES(?,?,?,?)";

        try(
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        )
        {
            ps.setInt(1,alert.getTransaction().getId());
            ps.setString(2, alert.getType());
            ps.setString(3,alert.getMessage());
            ps.setLong(4,alert.getTime());

            ps.executeUpdate();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    public void loadAlerts(List<Transaction> transactions)
    {
        String sql = "SELECT * FROM alerts";

        try(
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();
        )
        {
            while(rs.next())
            {
                int transactionId = rs.getInt("transaction_id");

                String type = rs.getString("type");

                String message = rs.getString("message");

                long time = rs.getLong("alert_time");

                Transaction transaction = null;

                for(Transaction tx : transactions)
                {
                    if(tx.getId() == transactionId)
                    {
                        transaction = tx;
                        break;
                    }
                }

                if(transaction != null)
                {
                    Alert alert = new Alert(type, message, transaction, time);

                    transaction.addAlert(alert);
                }
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
