package main;

import manager.CollectionManager;
import manager.CommandManager;
import manager.HistoryManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.exit(1); //принудительное прерывание работы, если отсутствует имя файла
        }

        String fileName = args[0];

        Scanner scanner = new Scanner(System.in);

        // инициализация managers
        CollectionManager collectionManager = new CollectionManager();
        HistoryManager historyManager = new HistoryManager();
        CommandManager commandManager = new CommandManager(collectionManager, historyManager, scanner);

        collectionManager.initializeFromFile(fileName);     // Загрузка данных из файла

        System.out.println("Приложение запущено. Введите 'help' для справки.");

        while (true) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();   //trim - удаление пробелов и т.п., построковое чтение команд

            if (input.isEmpty()) {  //пропуск пустых строк
                continue;
            }

            try {
                commandManager.executeCommand(input);   // выполнение команды
            } catch (Exception e) {
                System.out.println("Ошибка при выполнении команды: " + e.getMessage());
            }
        }
    }
}