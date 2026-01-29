package org.example.infrastructure;

import org.example.alerts.Alert;
import org.example.enums.ServerStatus;
import org.example.exceptions.LocationException;
import org.example.exceptions.MissingIpAddressException;
import org.example.exceptions.UserException;
import org.example.monitoring.ResourceGroup;
import org.example.operators.Admin;
import org.example.operators.Operator;
import org.example.operators.User;

public class Server {
    // parametri obligatorii
    private String ipAddress;
    private Location location;
    private User owner;

    // parametri optionali
    private String hostname;
    private ServerStatus status;
    private Integer cpuCores;
    private Integer ramGB;
    private Integer storageGB;

    private ResourceGroup resourceGroup;

    private Server(ServerBuilder serverBuilder) {
        this.ipAddress = serverBuilder.ipAddress;
        this.location = serverBuilder.location;
        this.owner = serverBuilder.owner;
        this.hostname = serverBuilder.hostname;
        this.status = serverBuilder.status;
        this.cpuCores = serverBuilder.cpuCores;
        this.ramGB = serverBuilder.ramGB;
        this.storageGB = serverBuilder.storageGB;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public ServerStatus getStatus() {
        return status;
    }

    public void attachGroup(ResourceGroup resourceGroup) {
        this.resourceGroup = resourceGroup;
    }

    public String notifyGroup(Alert alert) {
        return resourceGroup.update(alert);
    }


    public static class ServerBuilder {
        private String ipAddress;
        private Location location;
        private User owner;
        private String hostname;
        private ServerStatus status;
        private Integer cpuCores;
        private Integer ramGB;
        private Integer storageGB;

        public ServerBuilder(String ipAddress, Location location, User owner) {
            this.ipAddress = ipAddress;
            this.location = location;
            this.owner = owner;
        }

        public ServerBuilder setHostname(String hostname) {
            this.hostname = hostname;
            return this;
        }

        public ServerBuilder setStatus(ServerStatus status) {
            this.status = status;
            return this;
        }

        public ServerBuilder setCpuCores(Integer cpuCores) {
            this.cpuCores = cpuCores;
            return this;
        }
        public ServerBuilder setRamGB(Integer ramGB) {
            this.ramGB = ramGB;
            return this;
        }
        public ServerBuilder setStorageGB(Integer storageGB) {
            this.storageGB = storageGB;
            return this;
        }

        public Server build() {
            return new Server(this);
        }
    }
}
