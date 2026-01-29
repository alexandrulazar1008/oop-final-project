package org.example.commands;

import org.example.database.Database;

public class RemoveMemberCommand extends Command {
    private Database database;
    private String ipAddress;
    private String name;
    private String role;

    public RemoveMemberCommand(Database database, String ipAddress, String name, String role) {
        this.database = database;
        this.ipAddress = ipAddress;
        this.name = name;
        this.role = role;
    }

    public String execute() {
        if(database.containsGroup(ipAddress)) {
            if(database.getResourceGroup(ipAddress).containsMember(name, role)) {
                database.getResourceGroup(ipAddress).removeMember(name, role);
                return "REMOVE MEMBER: " + ipAddress + ": name = " + name + " && role = " + role + "\n";
            } else {
                return "REMOVE MEMBER: Member not found: ipAddress = " + ipAddress + ": name = " + name + " && role = " + role + "\n";
            }
        } else {
            return "REMOVE MEMBER: Group not found: ipAddress = " + ipAddress + "\n";
        }
    }
}
