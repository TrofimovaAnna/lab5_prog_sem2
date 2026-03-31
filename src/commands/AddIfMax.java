package commands;

import io.UserInput;
import manager.CollectionManager;
import model.Ticket;

import java.util.Scanner;

// add_if_max: добавить элемент, если он больше максимального

public class AddIfMax extends Command {
    private final CollectionManager collectionManager;

    public AddIfMax(CollectionManager collectionManager) {
        super("add_if_max", "добавить новый элемент, если его значение превышает значение наибольшего элемента");
        this.collectionManager = collectionManager;
    }

    @Override
    public boolean execute() {
        return executeWithScanner(new Scanner(System.in), null);
    }

    @Override
    public boolean executeWithScanner(Scanner inputScanner) {
        try {
            UserInput scriptInput = new UserInput(inputScanner);
            Ticket newTicket = scriptInput.inputTicket(true);
            if (newTicket == null) return false;

            Ticket maxTicket = collectionManager.getMax();
            if (maxTicket == null || newTicket.compareTo(maxTicket) > 0) {
                collectionManager.add(newTicket);
                System.out.println("Билет добавлен.");
                return true;
            } else {
                System.out.println("Билет не добавлен: его значение не превышает максимальное.");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            return false;
        }
    }
}