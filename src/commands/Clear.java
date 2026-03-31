package commands;

import manager.CollectionManager;

// clear - очистить коллекцию
public class Clear extends Command {
    private final CollectionManager collectionManager;

    public Clear(CollectionManager collectionManager) {
        super("clear", "очистить коллекцию");
        this.collectionManager = collectionManager;
    }

    @Override
    public boolean execute() {
        collectionManager.clear();
        System.out.println("Коллекция очищена.");
        return true;
    }
}