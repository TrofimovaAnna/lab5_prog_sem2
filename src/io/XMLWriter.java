package io;

import model.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

// запись коллекции в XML файл
public class XMLWriter {

    public static void writeToFile(String fileName, List<Ticket> tickets) {
        try (OutputStreamWriter writer = new OutputStreamWriter(
                new FileOutputStream(fileName), StandardCharsets.UTF_8)) {

            StringBuilder xml = new StringBuilder();
            xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            xml.append("<collection>\n");

            for (Ticket ticket : tickets) {
                xml.append(ticketToXML(ticket));
            }

            xml.append("</collection>");
            writer.write(xml.toString());
            System.out.println("Коллекция успешно сохранена в файл: " + fileName);
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }
    }

    // билет преобр в xml
    private static String ticketToXML(Ticket ticket) {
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

    // для спец симв для xml
    private static String escapeXml(String str) {
        if (str == null) return "";
        return str.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}