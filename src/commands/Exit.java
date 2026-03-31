package commands;

// exit: завершить программу.

public class Exit extends Command {

    public Exit() {
        super("exit", "завершить программу (без сохранения в файл)");
    }

    @Override
    public boolean execute() {
        System.out.println("Завершение программы...");
        System.exit(0);
        return true;
    }
}