package org.example.commands;

import org.example.database.Database;

public class FindGroupCommand extends Command {
    private Database database;
    private String ipAddress;

    public FindGroupCommand(Database database, String ipAddress) {
        this.database = database;
        this.ipAddress = ipAddress;
    }

    public String execute() {
        if(database.containsGroup(ipAddress))
            return "FIND GROUP: " + ipAddress + "\n";
        else
            return "FIND GROUP: Group not found: ipAddress = " + ipAddress + "\n";
    }
}
