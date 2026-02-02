package org.example.commands;

import org.example.database.Database;
import org.example.infrastructure.Server;

public class AddServerCommand extends Command {
    private final Database database;
    private final Server server;

    public AddServerCommand(Database database, Server server) {
        this.database = database;
        this.server = server;
    }

    public String execute() {
        database.addServer(server);
        return "ADD SERVER: " + server.getIpAddress() + ": " + server.getStatus() + "\n";
    }
}
