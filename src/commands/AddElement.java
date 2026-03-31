package commands;

import io.UserInput;
import manager.CollectionManager;
import model.Ticket;

import java.util.Scanner;

// add: добавить новый элемент в коллекцию

public class AddElement extends Command {
    private final CollectionManager collectionManager;  // хранит ссылку, она не будет изменена при инициализации

    public AddElement(CollectionManager collectionManager) {
        super("add", "добавить новый элемент в коллекцию");
        this.collectionManager = collectionManager;
    }

    // исп для стандартного ввода с консоли (System.in), return true если команда выполнена успешно
    @Override
    public boolean execute() {
        return executeWithScanner(new Scanner(System.in), null);    //программа ждет ввода с консоли
    }

    // вып команду с использованием указанного Scanner - чтение из консоли или файла
    @Override
    public boolean executeWithScanner(Scanner inputScanner) {
        try {
            // создаем локальный UserInput с переданным сканером для чтения, что позволяет читать данные из файла скрипта, а не только из System.in
            UserInput scriptInput = new UserInput(inputScanner);    //inputScanner источник ввода (файл скрипта или консоль)

            Ticket ticket = scriptInput.inputTicket(true); // true это автогенерация ид

            if (ticket != null) {
                collectionManager.add(ticket);
                System.out.println("Билет успешно добавлен.");
                return true;
            }
            return false;

        } catch (Exception e) {
            System.out.println("Ошибка при добавлении билета: " + e.getMessage());
            return false;
        }
    }
}