package commands;

import manager.CollectionManager;

// info - вывести информацию о коллекции

public class Info extends Command {
    private final CollectionManager collectionManager;

    public Info(CollectionManager collectionManager) {
        super("info", "вывести в стандартный поток вывода информацию о коллекции");
        this.collectionManager = collectionManager;
    }

    @Override
    public boolean execute() {
        System.out.println(collectionManager.getInfo());
        return true;
    }
}