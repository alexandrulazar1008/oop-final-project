package org.example;

import org.example.mainLogic.Controller;

public class Main {
    public static void main(String[] args) {

        Controller controller = new Controller();

        int count = args.length;
        if (count == 2) {
            String path = args[1];

            controller.executeCommands(path);
        } else if (count == 4) {
            String path1 = args[1];
            String path2 = args[2];
            String path3 = args[3];

            controller.executeCommands(path1);
            controller.executeCommands(path2);
            controller.executeCommands(path3);
        } else {
            System.out.println("Should have 2 or 4 command-line arguments");
        }

    }
}