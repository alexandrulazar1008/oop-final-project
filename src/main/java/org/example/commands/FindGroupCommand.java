package org.example.commands;

import org.example.database.Database;

public class FindGroupCommand extends Command {
    private final Database database;
    private final String ipAddress;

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
