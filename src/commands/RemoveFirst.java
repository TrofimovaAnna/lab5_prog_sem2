package commands;

import manager.CollectionManager;
import model.Ticket;

// remove_first - удалить первый элемент
public class RemoveFirst extends Command {
    private final CollectionManager collectionManager;

    public RemoveFirst(CollectionManager collectionManager) {
        super("remove_first", "удалить первый элемент из коллекции");
        this.collectionManager = collectionManager;
    }

    @Override
    public boolean execute() {
        if (collectionManager.isEmpty()) {
            System.out.println("Коллекция пуста.");
            return false;
        }

        Ticket first = collectionManager.removeFirst();
        System.out.println("Первый элемент удален: " + first);
        return true;
    }
}