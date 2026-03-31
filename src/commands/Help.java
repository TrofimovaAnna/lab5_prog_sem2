package commands;

import manager.CommandManager;

// help - вывести справку по доступным командам.

public class Help extends Command {
    private final CommandManager commandManager;

    public Help(CommandManager commandManager) {
        super("help", "вывести справку по доступным командам");
        this.commandManager = commandManager;
    }

    @Override
    public boolean execute() {
        commandManager.showHelp();
        return true;
    }
}
