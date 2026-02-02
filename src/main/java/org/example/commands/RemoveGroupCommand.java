package org.example.commands;

import org.example.database.Database;

public class RemoveGroupCommand extends Command {
    private final Database database;
    private final String ipAddress;

    public RemoveGroupCommand(Database database, String ipAddress) {
        this.database = database;
        this.ipAddress = ipAddress;
    }

    public String execute() {
        if(database.containsGroup(ipAddress)) {
            database.removeGroup(ipAddress);
            return "REMOVE GROUP: " + ipAddress + "\n";
        } else {
            return "REMOVE GROUP: Group not found: ipAddress = " + ipAddress + "\n";
        }
    }
}
