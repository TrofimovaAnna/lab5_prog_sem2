package commands;

import manager.CollectionManager;
import model.Ticket;

import java.util.List;
import java.util.Scanner;

// filter_contains_name: фильтрация по подстроке в name

public class FilterContainsName extends Command {
    private final CollectionManager collectionManager;

    public FilterContainsName(CollectionManager collectionManager) {
        super("filter_contains_name","вывести элементы, значение поля name которых содержит заданную подстроку (ищет в ticket.name и venue.name)");
        this.collectionManager = collectionManager;
    }

    @Override
    public boolean execute() {
        return executeWithScanner(new Scanner(System.in), null);
    }

    @Override
    public boolean executeWithScanner(Scanner inputScanner, String arguments) {
        try {
            String substring = null;

            // сначала пробует взять из аргумента команды
            if (arguments != null && !arguments.isEmpty()) {
                substring = arguments.trim();
            }
            // при отсутствии аргумента мы читаем из inputScanner
            else {
                System.out.print("Введите подстроку для поиска: ");
                if (!inputScanner.hasNextLine()) {
                    System.out.println("Ошибка: ожидаются данные для поиска.");
                    return false;
                }
                substring = inputScanner.nextLine().trim();
            }

            if (substring.isEmpty()) {
                System.out.println("Ошибка: подстрока не может быть пустой.");
                return false;
            }

            List<Ticket> filtered = collectionManager.filterByName(substring);

            if (filtered.isEmpty()) {
                System.out.println("Билеты не найдены.");
                return false;
            }

            System.out.println("Найденные билеты:");
            for (Ticket ticket : filtered) {
                System.out.println(ticket);
            }
            return true;

        } catch (Exception e) {
            System.out.println("Ошибка при выполнении команды: " + e.getMessage());
            return false;
        }
    }
}