package manager;

import java.util.ArrayList;
import java.util.List;

import model.Alert;
import model.Transaction;

public class AlertManager {
    private List<Alert> alerts=new ArrayList<>();

    public void createAlert(String type, String message, Transaction tx)
    {
        Alert a=new Alert(type, message, tx);
        alerts.add(a);
        tx.addAlert(a);
    }

    public List<Alert> getAlerts()
    {
        return alerts;
    }
}
