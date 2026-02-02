package org.example.mainLogic;

import org.example.alerts.Alert;
import org.example.commands.AddAlertCommand;
import org.example.commands.Command;
import org.example.commands.AddGroupCommand;
import org.example.commands.AddServerCommand;
import org.example.commands.FindGroupCommand;
import org.example.commands.RemoveGroupCommand;
import org.example.commands.AddMemberCommand;
import org.example.commands.FindMemberCommand;
import org.example.commands.RemoveMemberCommand;
import org.example.database.Database;
import org.example.exceptions.LocationException;
import org.example.exceptions.MissingIpAddressException;
import org.example.exceptions.UserException;
import org.example.factories.InfrastructureFactory;
import org.example.infrastructure.Server;
import org.example.monitoring.ResourceGroup;
import org.example.operators.User;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class Controller {
    private final Database database = Database.getInstance();
    private final InfrastructureFactory infrastructureFactory = new InfrastructureFactory();

    public void checkForExceptionsFindGroup(String[] properties, int lineNumber) throws MissingIpAddressException {
        if(properties.length <= 1 || properties[1].isEmpty())
            throw new MissingIpAddressException("FIND GROUP: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber + "\n");
    }

    public void checkForExceptionsRemoveGroup(String[] properties, int lineNumber) throws MissingIpAddressException {
        if(properties.length <= 1 || properties[1].isEmpty())
            throw new MissingIpAddressException("REMOVE GROUP: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber + "\n");
    }

    public void checkForExceptionsFindMember(String[] properties, int lineNumber) throws MissingIpAddressException, UserException {
        if(properties.length <= 1 || properties[1].isEmpty())
            throw new MissingIpAddressException("FIND MEMBER: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber + "\n");
        if(properties.length <= 3 || properties[2].isEmpty() || properties[3].isEmpty())
            throw new UserException("FIND MEMBER: UserException: Name and role can't be empty. ## line no: " + lineNumber + "\n");
    }

    public void checkForExceptionsRemoveMember(String[] properties, int lineNumber) throws MissingIpAddressException, UserException {
        if(properties.length <= 1 || properties[1].isEmpty())
            throw new MissingIpAddressException("REMOVE MEMBER: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber + "\n");
        if(properties.length <= 3 || properties[2].isEmpty() || properties[3].isEmpty())
            throw new UserException("REMOVE MEMBER: UserException: Name and role can't be empty. ## line no: " + lineNumber + "\n");
    }

    public void executeCommands(String path) {
        File inFile = new File(path + ".in");
        Path outPath = Paths.get(path + ".out");

        try (Scanner scanner = new Scanner(inFile)) {
            if(scanner.hasNextLine()) scanner.nextLine(); // Skip header

            int lineNumber = 0;
            while(scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] words = line.split("\\|");
                lineNumber++;

                String outputMessage = "";

                try {
                    switch (words[0]) {
                        case "ADD SERVER":
                            Server server = infrastructureFactory.createServer(words, lineNumber);
                            Command addServerCommand = new AddServerCommand(database, server);
                            outputMessage = addServerCommand.execute();
                            break;
                        case "ADD GROUP":
                            ResourceGroup group = infrastructureFactory.createGroup(words, lineNumber);
                            Command addGroupCommand = new AddGroupCommand(database, group);
                            outputMessage = addGroupCommand.execute();
                            break;
                        case "FIND GROUP":
                            checkForExceptionsFindGroup(words, lineNumber);
                            Command findGroupCommand = new FindGroupCommand(database, words[1]);
                            outputMessage = findGroupCommand.execute();
                            break;
                        case "REMOVE GROUP":
                            checkForExceptionsRemoveGroup(words, lineNumber);
                            Command removeGroupCommand = new RemoveGroupCommand(database, words[1]);
                            outputMessage = removeGroupCommand.execute();
                            break;
                        case "ADD MEMBER":
                            User member = infrastructureFactory.createMember(words, lineNumber);
                            Command addMemberCommand = new AddMemberCommand(database, words[1], member);
                            outputMessage = addMemberCommand.execute();
                            break;
                        case "FIND MEMBER":
                            checkForExceptionsFindMember(words, lineNumber);
                            Command findMemberCommand = new FindMemberCommand(database, words[1], words[2], words[3]);
                            outputMessage = findMemberCommand.execute();
                            break;
                        case "REMOVE MEMBER":
                            checkForExceptionsRemoveMember(words, lineNumber);
                            Command removeMemberCommand = new RemoveMemberCommand(database, words[1], words[2], words[3]);
                            outputMessage = removeMemberCommand.execute();
                            break;
                        case "ADD EVENT":
                            Alert alert = infrastructureFactory.createAlert(words);
                            Command addAlertCommand = new AddAlertCommand(database, alert);
                            outputMessage = addAlertCommand.execute();
                            break;
                    }
                } catch (MissingIpAddressException | UserException | LocationException e) {
                    outputMessage = e.getMessage();
                }

                if (!outputMessage.isEmpty()) {
                    try {
                        Files.writeString(outPath, outputMessage, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                    } catch (IOException ioException) {
                        System.out.println(ioException.getMessage());
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
