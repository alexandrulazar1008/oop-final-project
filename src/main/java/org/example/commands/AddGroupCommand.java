package org.example.commands;

import org.example.database.Database;
import org.example.monitoring.ResourceGroup;

public class AddGroupCommand extends Command {
    private Database database;
    private ResourceGroup group;

    public AddGroupCommand(Database database, ResourceGroup group) {
        this.database = database;
        this.group = group;
    }

    public String execute() {
        database.addResourceGroup(group);
        return "ADD GROUP: " + group.getIpAddress() + "\n";
    }
}
