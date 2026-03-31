package commands;

import io.UserInput;
import manager.CollectionManager;
import model.Ticket;

import java.util.Scanner;

//Команда update: обновить элемент по id

public class UpdateIdElement extends Command {
    private final CollectionManager collectionManager;

    // 🔥 Конструктор БЕЗ UserInput
    public UpdateIdElement(CollectionManager collectionManager) {
        super("update", "обновить значение элемента коллекции, id которого равен заданному");
        this.collectionManager = collectionManager;
    }

    @Override
    public boolean execute() {
        return executeWithScanner(new Scanner(System.in), null);
    }

    @Override
    public boolean executeWithScanner(Scanner inputScanner, String arguments) {
        try {
            String idStr = null;

            if (arguments != null && !arguments.isEmpty()) {
                idStr = arguments.trim();
            } else {
                System.out.print("Введите ID для обновления: ");
                if (!inputScanner.hasNextLine()) {
                    System.out.println("Ошибка: ожидается ввод ID.");
                    return false;
                }
                idStr = inputScanner.nextLine().trim();
            }

            long id = Long.parseLong(idStr);

            if (!collectionManager.existsById(id)) {
                System.out.println("Элемент с ID " + id + " не найден.");
                return false;
            }

            System.out.println("Введите новые данные для билета:");
            UserInput scriptInput = new UserInput(inputScanner);
            Ticket newTicket = scriptInput.inputTicket(false);

            if (newTicket != null) {
                newTicket.setId(id);
                collectionManager.update(id, newTicket);
                System.out.println("Билет успешно обновлён.");
                return true;
            }
            return false;
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: некорректный формат ID.");
            return false;
        } catch (Exception e) {
            System.out.println("Ошибка при обновлении: " + e.getMessage());
            return false;
        }
    }
}