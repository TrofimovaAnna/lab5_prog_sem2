package io;

import model.*;
import utility.IdGenerator;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Scanner;

// ввод данных с консоли или из файла
public class UserInput {
    private Scanner scanner;

    public UserInput(Scanner scanner) {
        this.scanner = scanner;
    }

    // ввод билета
    public Ticket inputTicket(boolean autoGenerateId) {
        try {
            System.out.println("Ввод билета:");
            long id = autoGenerateId ? 0 : inputLong("id", true);   // Ввод ID (если не автогенерация)
            String name = inputString("Name", false, true);

            System.out.println("Ввод координат:");
            Coordinates coordinates = inputCoordinates();
            while (coordinates == null) {
                System.out.println("Повторите ввод координат, значение не может быть пустым:");
                coordinates = inputCoordinates();
            }

            LocalDateTime creationDate = LocalDateTime.now();
            float price = inputFloat("Price", true, 0);
            long discount = inputLongRange("Discount", 1, 100);

            System.out.println("Типы билетов: " + TicketType.names());
            TicketType type = inputEnum("Type", TicketType.class);

            System.out.println("Хотите ввести venue (yes/no):");
            String venueChoice = scanner.nextLine();
            Venue venue = null;
            if (venueChoice.equalsIgnoreCase("yes") || venueChoice.equalsIgnoreCase("y")) {
                venue = inputVenue();
                while (venue == null) {
                    System.out.println("Повторите ввод venue:");
                    venue = inputVenue();
                }
            }

            if (autoGenerateId) {
                id = IdGenerator.nextTicketId(new HashSet<>());
            }

            return new Ticket(id, name, coordinates, creationDate, price, discount, type, venue);
        } catch (Exception e) {
            System.out.println("Ошибка при вводе билета: " + e.getMessage());
            return null;
        }
    }

    // ввод координат
    public Coordinates inputCoordinates() {
        while (true) {
            try {
                System.out.println("X(double):");
                String xInput = scanner.nextLine().trim();
                Double x = xInput.isEmpty() ? null : Double.parseDouble(xInput);
                if (x == null) {
                    System.out.println("X не может быть null.");
                    continue;
                }
                System.out.println("Y(только int):");
                String yInput = scanner.nextLine().trim();
                int y = Integer.parseInt(yInput);
                return new Coordinates(x, y);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    //ввод данных venue
    public Venue inputVenue() {
        while (true) {
            try {
                System.out.println("Ввод venue:");
                Long id = IdGenerator.nextVenueId(new HashSet<>());
                String name = inputString("Name", false, true);
                long capacity = inputLong("Capacity", true);

                System.out.println("Типы venue: " + VenueType.names());
                VenueType type = inputEnum("Type", VenueType.class);

                return new Venue(id, name, capacity, type);
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private String inputString(String fieldName, boolean canBeNull, boolean nonEmpty) {
        while (true) {
            System.out.println("Введите " + fieldName + ":");
            String value = scanner.nextLine().trim();
            if (value.isEmpty() && canBeNull) {
                return null;
            }
            if (nonEmpty && value.isEmpty()) {
                System.out.println("Поле не может быть пустым.");
                continue;
            }
            return value;
        }
    }

    private long inputLong(String fieldName, boolean positive) {
        while (true) {
            System.out.println("Введите " + fieldName + ":");
            try {
                long value = Long.parseLong(scanner.nextLine().trim());
                if (positive && value <= 0) {
                    System.out.println("Значение должно быть больше 0.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное число.");
            }
        }
    }

    private long inputLongRange(String fieldName, long min, long max) {
        while (true) {
            System.out.println("Введите " + fieldName + " (" + min + "-" + max + "):");
            try {
                long value = Long.parseLong(scanner.nextLine().trim());
                if (value < min || value > max) {
                    System.out.println("Значение должно быть в диапазоне " + min + "-" + max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное число.");
            }
        }
    }

    private float inputFloat(String fieldName, boolean positive, float minValue) {
        while (true) {
            System.out.println("Введите " + fieldName + ":");
            try {
                float value = Float.parseFloat(scanner.nextLine().trim());
                if (positive && value <= minValue) {
                    System.out.println("Значение должно быть больше " + minValue);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное число.");
            }
        }
    }

    private <T extends Enum<T>> T inputEnum(String fieldName, Class<T> enumClass) {
        while (true) {
            System.out.println("Введите " + fieldName + ":");
            String input = scanner.nextLine().trim().toUpperCase();
            try {
                return Enum.valueOf(enumClass, input);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: неверное значение. Доступные типы:");
                for (Enum constant : enumClass.getEnumConstants()) {
                    System.out.println(constant.name());
                }
                System.out.println("Попробуйте снова.");
            }
        }
    }
}