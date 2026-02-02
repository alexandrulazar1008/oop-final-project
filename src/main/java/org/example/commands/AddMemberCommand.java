package org.example.commands;

import org.example.database.Database;
import org.example.operators.User;

public class AddMemberCommand extends Command {
    private final Database database;
    private final String ipAddress;
    private final User member;

    public AddMemberCommand(Database database, String ipAddress, User member) {
        this.database = database;
        this.ipAddress = ipAddress;
        this.member = member;
    }

    public String execute() {
        if(database.containsGroup(ipAddress)) {
            database.getResourceGroup(ipAddress).addMember(member);
            return "ADD MEMBER: " + ipAddress + ": name = " + member.getName() + " && role = " + member.getRole() + "\n";
        } else {
            return "ADD MEMBER: Group not found: ipAddress = " + ipAddress + "\n";
        }
    }
}
