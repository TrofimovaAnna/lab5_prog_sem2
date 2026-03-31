package manager;

import model.Ticket;
import model.Venue;
import model.Coordinates;
import model.TicketType;
import model.VenueType;
import utility.IdGenerator;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

// менеджер управления коллекцией билетов
public class CollectionManager {
    private LinkedList<Ticket> collection;
    private LocalDateTime initializationDate;
    private String fileName;

    public CollectionManager() {
        this.collection = new LinkedList<>();
    }

    public void initializeFromFile(String fileName) {
        this.fileName = fileName;
        this.initializationDate = LocalDateTime.now();

        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Файл не найден. Создана новая коллекция.");
            return;
        }

        try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8)) {
            scanner.useDelimiter("\\Z");
            String content = scanner.next();
            parseXML(content);
            System.out.println("Коллекция успешно загружена из файла.");
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: файл не найден.");
        } catch (Exception e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }

    private void parseXML(String xml) {
        Set<Long> usedIds = new HashSet<>();

        int startIndex = 0;
        while ((startIndex = xml.indexOf("<ticket>", startIndex)) != -1) {
            int endIndex = xml.indexOf("</ticket>", startIndex);
            if (endIndex == -1) break;

            String ticketXml = xml.substring(startIndex, endIndex + 9);
            try {
                Ticket ticket = parseTicket(ticketXml);
                if (ticket != null) {
                    collection.add(ticket);
                    usedIds.add(ticket.getId());
                    if (ticket.getVenue() != null && ticket.getVenue().getId() != null) {
                        usedIds.add(ticket.getVenue().getId());
                    }
                }
            } catch (Exception e) {
                System.out.println("Ошибка при парсинге билета: " + e.getMessage());
            }
            startIndex = endIndex + 9;
        }

        IdGenerator.initializeFromExistingIds(usedIds);
    }

    private Ticket parseTicket(String xml) {
        try {
            long id = Long.parseLong(extractValue(xml, "id"));
            String name = extractValue(xml, "name");
            float price = Float.parseFloat(extractValue(xml, "price"));
            long discount = Long.parseLong(extractValue(xml, "discount"));
            String typeStr = extractValue(xml, "type");
            TicketType type = TicketType.valueOf(typeStr);

            String coordsXml = extractSection(xml, "coordinates");
            Double x = Double.parseDouble(extractValue(coordsXml, "x"));
            int y = Integer.parseInt(extractValue(coordsXml, "y"));
            Coordinates coordinates = new Coordinates(x, y);

            Venue venue = null;
            if (xml.contains("<venue>") && !xml.contains("<venue>null</venue>")) {
                String venueXml = extractSection(xml, "venue");
                if (!venueXml.isEmpty()) {
                    venue = parseVenue(venueXml);
                }
            }

            return new Ticket(id, name, coordinates, LocalDateTime.now(),
                    price, discount, type, venue);
        } catch (Exception e) {
            System.out.println("Ошибка при парсинге билета: " + e.getMessage());
            return null;
        }
    }

    private Venue parseVenue(String xml) {
        try {
            Long id = Long.parseLong(extractValue(xml, "id"));
            String name = extractValue(xml, "name");
            long capacity = Long.parseLong(extractValue(xml, "capacity"));
            String typeStr = extractValue(xml, "type");
            VenueType type = VenueType.valueOf(typeStr);

            return new Venue(id, name, capacity, type);
        } catch (Exception e) {
            System.out.println("Ошибка при парсинге venue: " + e.getMessage());
            return null;
        }
    }

    private String extractValue(String xml, String tagName) {
        String startTag = "<" + tagName + ">";
        String endTag = "</" + tagName + ">";
        int start = xml.indexOf(startTag);
        int end = xml.indexOf(endTag);
        if (start == -1 || end == -1) return "";
        return xml.substring(start + startTag.length(), end).trim();
    }

    private String extractSection(String xml, String tagName) {
        String startTag = "<" + tagName + ">";
        String endTag = "</" + tagName + ">";
        int start = xml.indexOf(startTag);
        int end = xml.lastIndexOf(endTag);
        if (start == -1 || end == -1) return "";
        return xml.substring(start + startTag.length(), end);
    }

    public void saveToFile() {
        if (fileName == null) {
            System.out.println("Ошибка: файл не указан.");
            return;
        }

        try (OutputStreamWriter writer = new OutputStreamWriter(
                new FileOutputStream(fileName), StandardCharsets.UTF_8)) {

            StringBuilder xml = new StringBuilder();
            xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            xml.append("<collection>\n");

            for (Ticket ticket : collection) {
                xml.append(ticketToXML(ticket));
            }

            xml.append("</collection>");
            writer.write(xml.toString());
            System.out.println("Коллекция успешно сохранена.");

        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла: " + e.getMessage());
        }
    }

    private String ticketToXML(Ticket ticket) {
        StringBuilder xml = new StringBuilder();
        xml.append("  <ticket>\n");
        xml.append("    <id>").append(ticket.getId()).append("</id>\n");
        xml.append("    <name>").append(escapeXml(ticket.getName())).append("</name>\n");
        xml.append("    <coordinates>\n");
        xml.append("      <x>").append(ticket.getCoordinates().getX()).append("</x>\n");
        xml.append("      <y>").append(ticket.getCoordinates().getY()).append("</y>\n");
        xml.append("    </coordinates>\n");
        xml.append("    <creationDate>").append(ticket.getCreationDate()).append("</creationDate>\n");
        xml.append("    <price>").append(ticket.getPrice()).append("</price>\n");
        xml.append("    <discount>").append(ticket.getDiscount()).append("</discount>\n");
        xml.append("    <type>").append(ticket.getType().name()).append("</type>\n");

        if (ticket.getVenue() != null) {
            xml.append("    <venue>\n");
            xml.append("      <id>").append(ticket.getVenue().getId()).append("</id>\n");
            xml.append("      <name>").append(escapeXml(ticket.getVenue().getName())).append("</name>\n");
            xml.append("      <capacity>").append(ticket.getVenue().getCapacity()).append("</capacity>\n");
            xml.append("      <type>").append(ticket.getVenue().getType().name()).append("</type>\n");
            xml.append("    </venue>\n");
        } else {
            xml.append("    <venue>null</venue>\n");
        }

        xml.append("  </ticket>\n");
        return xml.toString();
    }

    private String escapeXml(String str) {
        if (str == null) return "";
        return str.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

    public String getInfo() {
        StringBuilder info = new StringBuilder();
        info.append("Тип коллекции: ").append(collection.getClass().getSimpleName()).append("\n");
        info.append("Дата инициализации: ").append(initializationDate).append("\n");
        info.append("Количество элементов: ").append(collection.size()).append("\n");
        return info.toString();
    }

    public LinkedList<Ticket> getCollection() {
        return collection;
    }

    public boolean add(Ticket ticket) {
        return collection.add(ticket);
    }

    public boolean update(long id, Ticket newTicket) {
        for (int i = 0; i < collection.size(); i++) {
            if (collection.get(i).getId() == id) {
                collection.set(i, newTicket);
                return true;
            }
        }
        return false;
    }

    public boolean existsById(long id) {
        return collection.stream().anyMatch(t -> t.getId() == id);
    }

    public boolean removeById(long id) {
        return collection.removeIf(ticket -> ticket.getId() == id);
    }

    public void clear() {
        collection.clear();
    }

    public Ticket getFirst() {
        return collection.isEmpty() ? null : collection.getFirst();
    }

    public Ticket removeFirst() {
        return collection.isEmpty() ? null : collection.removeFirst();
    }

    public Ticket getMinByVenue() {
        return collection.stream()
                .filter(ticket -> ticket.getVenue() != null)
                .min(Comparator.comparing(ticket -> ticket.getVenue().getName()))
                .orElse(null);
    }

    public Ticket getMax() {
        return collection.stream()
                .max(Comparator.comparing(Ticket::getPrice))
                .orElse(null);
    }

    public List<Ticket> filterByName(String substring) {
        if (substring == null || substring.isEmpty()) {
            return new ArrayList<>();
        }
        String lowerSubstring = substring.toLowerCase();

        return collection.stream()
                .filter(ticket -> {
                    if (ticket.getName() != null &&
                            ticket.getName().toLowerCase().contains(lowerSubstring)) {
                        return true;
                    }
                    if (ticket.getVenue() != null &&
                            ticket.getVenue().getName() != null &&
                            ticket.getVenue().getName().toLowerCase().contains(lowerSubstring)) {
                        return true;
                    }
                    return false;
                })
                .collect(Collectors.toList());
    }

    public List<Long> getDiscountsDescending() {
        return collection.stream()
                .map(Ticket::getDiscount)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
    }

    public boolean isEmpty() {
        return collection.isEmpty();
    }
}