package commands;

import manager.HistoryManager;

import java.util.List;

// history - вывести последние 13 команд

public class History extends Command {
    private final HistoryManager historyManager;

    public History(HistoryManager historyManager) {
        super("history", "вывести последние 13 команд (без их аргументов)");
        this.historyManager = historyManager;
    }

    @Override
    public boolean execute() {
        List<String> history = historyManager.getHistory();

        if (history.isEmpty()) {
            System.out.println("История пуста");
            return true;
        }

        System.out.println("История команд:");
        for (String cmd : history) {
            System.out.println(cmd);
        }
        return true;
    }
}