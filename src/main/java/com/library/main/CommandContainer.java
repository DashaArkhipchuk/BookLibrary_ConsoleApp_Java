package com.library.main;


import com.library.main.command.Command;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CommandContainer {
    private Map<String, Command> commands = new HashMap<>();

    public void put(String commandName, Command command) {
        commands.put(commandName, command);
    }

    public Command getCommand(String commandName) {
        return commands.get(commandName);
    }

    public Set<String> getAllCommandNames() {
        return commands.keySet();
    }
}