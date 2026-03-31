package commands;

import manager.CollectionManager;

import java.util.List;

// print_field_descending_discount - вывести discount по убыванию

public class PrintFieldDescendingDiscount extends Command {
    private final CollectionManager collectionManager;

    public PrintFieldDescendingDiscount(CollectionManager collectionManager) {
        super("print_field_descending_discount", "вывести значения поля discount всех элементов в порядке убывания");
        this.collectionManager = collectionManager;
    }

    @Override
    public boolean execute() {
        List<Long> discounts = collectionManager.getDiscountsDescending();
        if (discounts.isEmpty()) {
            System.out.println("Коллекция пуста.");
            return false;
        }

        System.out.println("Discount в порядке убывания:");
        for (Long discount : discounts) {
            System.out.println(discount);
        }
        return true;
    }
}