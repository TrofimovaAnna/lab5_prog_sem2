package commands;

import manager.CollectionManager;
import model.Ticket;

// show - вывести все элементы коллекции

public class Show extends Command {
    private final CollectionManager collectionManager;

    public Show(CollectionManager collectionManager) {
        super("show", "вывести в стандартный поток вывода все элементы коллекции");
        this.collectionManager = collectionManager;
    }

    @Override
    public boolean execute() {
        if (collectionManager.isEmpty()) {
            System.out.println("Коллекция пуста.");
            return true;
        }

        for (Ticket ticket : collectionManager.getCollection()) {
            System.out.println(ticket);
        }
        return true;
    }
}