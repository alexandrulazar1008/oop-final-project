package org.example.commands;

import org.example.alerts.Alert;
import org.example.database.Database;


public class AddAlertCommand extends Command {
    private final Database database;
    private final Alert alert;

    public AddAlertCommand(Database database, Alert alert) {
        this.database = database;
        this.alert = alert;
    }

    public String execute() {
        return "ADD EVENT: " + database.addAlert(alert) + "\n";
    }
}
