package org.example.factories;

import org.example.alerts.Alert;
import org.example.enums.AlertType;
import org.example.enums.ServerStatus;
import org.example.enums.Severity;
import org.example.exceptions.LocationException;
import org.example.exceptions.MissingIpAddressException;
import org.example.exceptions.UserException;
import org.example.infrastructure.Location;
import org.example.infrastructure.Server;
import org.example.monitoring.ResourceGroup;
import org.example.operators.Admin;
import org.example.operators.Operator;
import org.example.operators.User;

public class InfrastructureFactory {
    public MemberFactory memberFactory = new MemberFactory();

    public Location createLocation(String[] properties) {
        Location.LocationBuilder locationBuilder = new Location.LocationBuilder(properties[4]);
        if(!properties[5].isEmpty())
            locationBuilder.setCity(properties[5]);
        if(!properties[6].isEmpty())
            locationBuilder.setAddress(properties[6]);
        if(!properties[7].isEmpty())
            locationBuilder.setLatitude(Double.parseDouble(properties[7]));
        if(!properties[8].isEmpty())
            locationBuilder.setLongitude(Double.parseDouble(properties[8]));

        return locationBuilder.build();
    }

    public User createMemberForServer(String[] properties) {
        if(properties[10].equals("Admin"))
            return new Admin(properties[9], properties[10], properties[11], properties[12], Integer.parseInt(properties[13]));
        else if(properties[10].equals("Operator"))
            return new Operator(properties[9], properties[10], properties[11], properties[12]);
        else
            return new User(properties[9], properties[10], properties[11]);
    }

    public Server createServer(String[] properties, int lineNumber) throws MissingIpAddressException, UserException, LocationException {
        if(properties[2].isEmpty())
            throw new MissingIpAddressException("ADD SERVER: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber + "\n");
        if(properties[9].isEmpty() || properties[10].isEmpty())
            throw new UserException("ADD SERVER: UserException: Name and role can't be empty. ## line no: " + lineNumber + "\n");
        if(properties[4].isEmpty())
            throw new LocationException("ADD SERVER: LocationException: Country is missing. ## line no: " + lineNumber + "\n");

        Location location = createLocation(properties);
        User member = createMemberForServer(properties);

        Server.ServerBuilder serverBuilder = new Server.ServerBuilder(properties[2], location, member);

        if(!properties[1].isEmpty())
            serverBuilder.setHostname(properties[1]);
        if(!properties[3].isEmpty())
            serverBuilder.setStatus(ServerStatus.valueOf(properties[3]));
        if(!properties[14].isEmpty())
            serverBuilder.setCpuCores(Integer.parseInt(properties[14]));
        if(!properties[15].isEmpty())
            serverBuilder.setRamGB(Integer.parseInt(properties[15]));
        if(!properties[16].isEmpty())
            serverBuilder.setStorageGB(Integer.parseInt(properties[16]));

        return serverBuilder.build();
    }

    public ResourceGroup createGroup(String[] properties, int lineNumber) throws MissingIpAddressException {
        if(properties.length <= 1 || properties[1].isEmpty())
            throw new MissingIpAddressException("ADD GROUP: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber + "\n");
        return new ResourceGroup(properties[1]);
    }

    public User createMember(String[] properties, int lineNumber) throws MissingIpAddressException {
        if(properties.length <= 1 || properties[1].isEmpty())
            throw new MissingIpAddressException("ADD MEMBER: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber + "\n");

        if(properties[3].equals("Admin"))
            return memberFactory.create(properties[2], properties[3], properties[4], properties[5], Integer.parseInt(properties[6]));
        else if (properties[3].equals("Operator"))
            return memberFactory.create(properties[2], properties[3], properties[4], properties[5], 0);
        else
            return memberFactory.create(properties[2], properties[3], properties[4], "User", 0);
    }

    public  Alert createAlert(String[] properties) {
        return new Alert(AlertType.valueOf(properties[1]), Severity.valueOf(properties[2]), properties[4], properties[3]);
    }
}
