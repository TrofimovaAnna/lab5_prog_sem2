package manager;

import java.util.LinkedList;
import java.util.List;

// хранит историю команд
public class HistoryManager {
    private LinkedList<String> history;
    private static final int max_history_size = 13;

    public HistoryManager() {
        this.history = new LinkedList<>();
    }

    // добавляет команду в историю
    public void addCommand(String commandName) {
        history.addLast(commandName);
        if (history.size() > max_history_size) {
            history.removeFirst();  // удаление старой команды
        }
    }

    // история последних команд, возврат листа string
    public List<String> getHistory() {
        return new LinkedList<>(history);
    }
}