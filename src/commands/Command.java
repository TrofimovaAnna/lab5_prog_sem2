package commands;

import java.util.Objects;
import java.util.Scanner;

public abstract class Command {
    private final String name;
    private final String description;

    public Command(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }    //возвращ имя команды для регистрации в CommandManager
    public String getDescription() { return description; }  //выводится в help

    public abstract boolean execute();  // метод выполнения команды

    public boolean executeWithScanner(Scanner inputScanner) {
        return execute();
    }

    public boolean executeWithScanner(Scanner inputScanner, String arguments) {
        return executeWithScanner(inputScanner);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Command command = (Command) o;
        return Objects.equals(name, command.name) &&
                Objects.equals(description, command.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description);
    }

    @Override
    public String toString() {
        return "Command{name='" + name + "', description='" + description + "'}";
    }
}