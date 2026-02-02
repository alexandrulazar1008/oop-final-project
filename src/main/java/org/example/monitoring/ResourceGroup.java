package org.example.monitoring;

import org.example.alerts.Alert;
import org.example.operators.User;

import java.util.ArrayList;
import java.util.List;

public class ResourceGroup {
    private final List<User> members;
    private final String ipAddress;

    public ResourceGroup(String ipAddress) {
        this.ipAddress = ipAddress;
        members = new ArrayList<>();
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    public void addMember(User member) {
        members.add(member);
    }

    public boolean containsMember(String name, String role) {
        for(User member : members)
            if(member.getName().equals(name) && member.getRole().equals(role))
                return true;
        return false;
    }

    public List<User> getMembers() {
        return members;
    }

    public User getMember(String name, String role) {
        for(User member : members)
            if(member.getName().equals(name) && member.getRole().equals(role))
                return member;
        return null;
    }

    public void removeMember(String name, String role) {
        if(containsMember(name, role))
            members.remove(getMember(name, role));
    }

    public String update(Alert alert) {
        return alert.getIpAddress() + ": type = " + alert.getType() +
                " && severity = " + alert.getSeverity() +
                " && message = " + alert.getMessage();
    }
}
