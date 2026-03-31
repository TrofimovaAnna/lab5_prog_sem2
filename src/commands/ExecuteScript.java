package commands;

import manager.CommandManager;

import java.io.File;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

// execute_script: считать и исполнить скрипт из файла

public class ExecuteScript extends Command {
    private final CommandManager commandManager;
    private final Scanner scanner;  //для ввода имени файла
    // set хранит все имена всех файлов, что в данный момент выполняются, исп для защиты от рекурсии
    private static final Set<String> executedScripts = new HashSet<>();

    public ExecuteScript(CommandManager commandManager, Scanner scanner) {
        super("execute_script", "считать и исполнить скрипт из указанного файла");
        this.commandManager = commandManager;
        this.scanner = scanner;
    }

    @Override
    public boolean execute() {  // исп при использовании консоли
        return executeWithScanner(scanner, null);
    }

    @Override
    public boolean executeWithScanner(Scanner inputScanner, String arguments) {
        String fileName = null;

        // сначала пробует взять имя файла из аргумента команды
        if (arguments != null && !arguments.isEmpty()) {
            fileName = arguments.trim();
        }
        // если аргумента не обнаружен, то читает из ввода
        else {
            System.out.print("Введите имя файла скрипта: ");
            if (!inputScanner.hasNextLine()) {
                System.out.println("Ошибка: ожидается имя файла.");
                return false;
            }
            fileName = inputScanner.nextLine().trim();
        }

        if ((fileName.endsWith(".txt")) == false) {
            fileName = fileName + ".txt";
        }

        if (executedScripts.contains(fileName)) {
            System.out.println("Обнаружена рекурсия скрипта");
            return false;
        }

        File file = new File(fileName);
        if ((file.exists()) == false) {
            System.out.println("Ошибка. Файл не найден.");
            System.out.println("Файл должен лежать в папке проекта");
            return false;
        }

        try {
            executedScripts.add(fileName);

            // 1 Scanner для всего файла
            try (Scanner fileScanner = new Scanner(file, "UTF-8")) {
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine().trim();
                    if (line.isEmpty() || line.startsWith("#")) continue; //для пропуска комментариев и пустых строк

                    // используется для того, чтобы было разделение команды и аргумента (прим:remove_by_id 123), смотрит, что строку можно разделить максимум на 2 части
                    String[] parts = line.split("\\s+", 2);
                    String cmdName = parts[0];  //команда
                    String cmdArgs = parts.length > 1 ? parts[1].trim() : null; //аргумент

                    Command cmd = commandManager.getCommands().get(cmdName.toLowerCase());  //регистрнезависимость
                    if (cmd != null) {
                        commandManager.getHistoryManager().addCommand(cmdName.toLowerCase());   // сохраняет команду в историю
                        cmd.executeWithScanner(fileScanner, cmdArgs);
                    }
                }
            }
            return true;
        } catch (Exception e) {
            System.out.println("Ошибка при выполнении скрипта: " + e.getMessage());
            return false;
        } finally {
            executedScripts.remove(fileName);
        }
    }
}