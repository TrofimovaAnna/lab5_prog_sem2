package manager;

import commands.*;
import io.UserInput;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Менеджер управления командами приложения.

public class CommandManager {
    private final Map<String, Command> commands;
    private final HistoryManager historyManager;
    private final CollectionManager collectionManager;
    private final UserInput userInput;
    private final Scanner scanner;

    public CommandManager(CollectionManager collectionManager,
                          HistoryManager historyManager,
                          Scanner scanner) {
        this.collectionManager = collectionManager;
        this.historyManager = historyManager;
        this.scanner = scanner;
        this.userInput = new UserInput(scanner);
        this.commands = new HashMap<>();
        initializeCommands();
    }

    private void initializeCommands() {
        commands.put("help", new Help(this));
        commands.put("info", new Info(collectionManager));
        commands.put("show", new Show(collectionManager));
        commands.put("clear", new Clear(collectionManager));
        commands.put("save", new Save(collectionManager));
        commands.put("exit", new Exit());
        commands.put("remove_by_id", new RemoveById(collectionManager));
        commands.put("remove_first", new RemoveFirst(collectionManager));
        commands.put("min_by_venue", new MinByVenue(collectionManager));
        commands.put("history", new History(historyManager));
        commands.put("filter_contains_name", new FilterContainsName(collectionManager));
        commands.put("print_field_descending_discount", new PrintFieldDescendingDiscount(collectionManager));
        commands.put("add", new AddElement(collectionManager));
        commands.put("update", new UpdateIdElement(collectionManager));
        commands.put("add_if_max", new AddIfMax(collectionManager));
        commands.put("execute_script", new ExecuteScript(this, scanner));
    }

    public boolean executeCommand(String commandLine) {
        return executeCommand(commandLine, scanner);
    }

    public boolean executeCommand(String commandLine, Scanner inputScanner) {
        if (commandLine == null || commandLine.trim().isEmpty()) {
            return false;
        }

        String[] parts = commandLine.trim().split("\\s+", 2);
        String commandName = parts[0].toLowerCase();
        String arguments = parts.length > 1 ? parts[1].trim() : null;

        Command command = commands.get(commandName);
        if (command == null) {
            System.out.println("Неизвестная команда: " + commandName);
            System.out.println("Введите 'help' для справки.");
            return false;
        }

        historyManager.addCommand(commandName);
        return command.executeWithScanner(inputScanner, arguments);
    }

    public void showHelp() {
        System.out.println("Доступные команды:");
        for (Command cmd : commands.values()) {
            System.out.println(cmd.getName() + " : " + cmd.getDescription());
        }
    }

    public CollectionManager getCollectionManager() {
        return collectionManager;
    }

    public HistoryManager getHistoryManager() {
        return historyManager;
    }

    public Map<String, Command> getCommands() {
        return commands;
    }
}