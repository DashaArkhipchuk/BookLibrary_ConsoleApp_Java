package com.library.main;

import com.library.main.command.Command;
import com.library.main.command.impl.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
//        Set<String> commands = new LinkedHashSet<>(List.of(
//                "ShowStorage",
//                "CreateObject",
//                "ShowStorageSize",
//                "RemoveObject *objectId*",
//                "EditObject *objectId*",
//                "Exit"));
//        List<Book> storage = new ArrayList<Book>();
//        Map<String, Command> commandMap = createCommandMap(storage);
//        commandMap.get("showallcommands").doAction(storage, "");
//
//        Scanner scanner=new Scanner(System.in);
//
//        while (true) {
//            String input = scanner.nextLine().trim().toLowerCase();
//
//            String[] commandAndArgs = input.split(" ", 2); // Split input into command and arguments
//            String commandName = commandAndArgs[0];
//            String arguments = (commandAndArgs.length > 1&& !commandAndArgs[1].isEmpty()) ? commandAndArgs[1] : ""; // Extract arguments if provided
//
//            Command command = commandMap.get(commandName);
//            if (command != null) {
//                command.doAction(storage, arguments);
//            } else {
//                System.out.println("Unknown command. Please try again.");
//            }
//        }
//
        Scanner scanner = new Scanner(System.in);
        ResourceSupplier resourceSupplier = new ResourceSupplier();
        Initializer initializer = new Initializer(scanner, resourceSupplier);
        ConsoleShop consoleShop = initializer.getConsoleShop();
        consoleShop.run();
    }

//    private static Map<String, Command> createCommandMap(List<Book> storage) {
//        Map<String, Command> commandMap = new LinkedHashMap<>();
//        commandMap.put("showallcommands", new ShowAllCommandsCommand("Menu: ", "- Shows all availbale commands"));
//        commandMap.put("showstorage", new ShowStorageCommand("Here is the storage: ", "- Shows what is in storage"));
//        commandMap.put("createnewobject", new CreateNewObjectCommand("Object creation: ", "- Creates new object and adds in to storage"));
//        commandMap.put("showstoragesize", new ShowStorageSizeCommand("Storage size: ", "- Shows current size of a storage"));
//        commandMap.put("removeobject", new RemoveObjectCommand("Object removal... ", "- Removes object from storage by id"));
//        commandMap.put("clearstorage", new ClearStorageCommand("Storage cleared", "- Removes all objects from storage"));
//        commandMap.put("editobject", new EditObjectCommand("Object editing: ", "- Edits object of the storage by id"));
//        commandMap.put("exit", new ExitCommand("Program has ended ", "- Exits program"));
//
//        return commandMap;
//    }
}
