package commands;

import manager.CollectionManager;

// save - сохранить коллекцию в файл

public class Save extends Command {
    private final CollectionManager collectionManager;

    public Save(CollectionManager collectionManager) {
        super("save", "сохранить коллекцию в файл");
        this.collectionManager = collectionManager;
    }

    @Override
    public boolean execute() {
        collectionManager.saveToFile();
        return true;
    }
}