package org.example.database;

import org.example.alerts.Alert;
import org.example.infrastructure.Server;
import org.example.monitoring.ResourceGroup;

import java.util.HashSet;
import java.util.Set;

public class Database {
    private static Database instance;
    Set<Server> servers;
    Set<ResourceGroup> resourceGroups;
    Set<Alert> alerts;

    private Database() {
        servers = new HashSet<>();
        resourceGroups = new HashSet<>();
        alerts = new HashSet<>();
    }

    public static Database getInstance() {
        if (instance == null)
            instance = new Database();
        return instance;
    }

    public void addServer(Server server) {
        this.servers.add(server);
    }
    public void addServers(Set<Server> servers) {
        this.servers.addAll(servers);
    }
    public void addResourceGroup(ResourceGroup resourceGroup) {
        this.resourceGroups.add(resourceGroup);
        if(getServer(resourceGroup.getIpAddress()) != null)
            getServer(resourceGroup.getIpAddress()).attachGroup(resourceGroup);
    }
    public void addResourceGroups(Set<ResourceGroup> resourceGroups) {
        this.resourceGroups.addAll(resourceGroups);
    }

    public ResourceGroup getResourceGroup(String ipAddress) {
        for(ResourceGroup group : resourceGroups) {
            if(group.getIpAddress().equals(ipAddress))
                return group;
        }
        return null;
    }

    public Server getServer(String ipAddress) {
        for(Server server : servers) {
            if(server.getIpAddress().equals(ipAddress))
                return server;
        }
        return null;
    }

    public String addAlert(Alert alert) {
        this.alerts.add(alert);
        return getServer(alert.getIpAddress()).notifyGroup(alert);
    }

    public boolean containsGroup(String ipAddress) {
        for(ResourceGroup group : resourceGroups) {
            if(group.getIpAddress().equals(ipAddress))
                return true;
        }
        return false;
    }

    public void removeGroup(String ipAddress) {
        resourceGroups.remove(getResourceGroup(ipAddress));
    }

}
