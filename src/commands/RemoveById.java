package commands;

import manager.CollectionManager;

import java.util.Scanner;

// remove_by_id удалить элемент по id

public class RemoveById extends Command {
    private final CollectionManager collectionManager;

    public RemoveById(CollectionManager collectionManager) {
        super("remove_by_id", "удалить элемент из коллекции по его id");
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
                System.out.print("Введите ID для удаления: ");
                if (!inputScanner.hasNextLine()) {
                    System.out.println("Ошибка: ожидается ввод ID.");
                    return false;
                }
                idStr = inputScanner.nextLine().trim();
            }

            long id = Long.parseLong(idStr);

            if (collectionManager.removeById(id)) {
                System.out.println("Элемент с ID " + id + " удален.");
                return true;
            } else {
                System.out.println("Элемент с ID " + id + " не найден.");
                return false;
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: некорректный формат ID.");
            return false;
        }
    }
}