package commands;

import manager.CollectionManager;
import model.Ticket;

// min_by_venue - вывести элемент с минимальным venue

public class MinByVenue extends Command {
    private final CollectionManager collectionManager;

    public MinByVenue(CollectionManager collectionManager) {
        super("min_by_venue", "вывести любой объект, значение поля venue которого является минимальным");
        this.collectionManager = collectionManager;
    }

    @Override
    public boolean execute() {
        Ticket minTicket = collectionManager.getMinByVenue();
        if (minTicket == null) {
            System.out.println("В коллекции нет билетов с venue");
            return false;
        }

        System.out.println("Билет с минимальным venue:");
        System.out.println(minTicket);
        return true;
    }
}