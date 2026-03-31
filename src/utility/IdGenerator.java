package utility;

import java.util.Set;

// Генератор ид для билетов и venue.
public class IdGenerator {
    private static long nextTicketId = 1;
    private static long nextVenueId = 1;

    // учитывает уже существующие ид из файла, находит максимальный ид и устанавливает следующее значение, usedIds - множество всех использованных id (билеты и venue)
    public static void initializeFromExistingIds(Set<Long> usedIds) {
        if (usedIds != null && !usedIds.isEmpty()) {
            long maxId = 0;
            for (Long id : usedIds) {
                if (id > maxId) {
                    maxId = id;
                }
            }
            nextTicketId = maxId + 1;
            nextVenueId = maxId + 1;
        }
    }

    // возвращает следующий свободный id для билета, usedTicketIds - множество уже использованных id билетов, проверка исключительности ид
    public static long nextTicketId(Set<Long> usedTicketIds) {
        long nowTicketId = nextTicketId;
        while (usedTicketIds.contains(nowTicketId)) {
            nowTicketId++;
        }
        nextTicketId = nowTicketId + 1;
        return nowTicketId;
    }

    // Возвращает следующий свободный id для venue, usedVenueIds - это множество уже использованных ID venue, проверка исключительности ид
    public static long nextVenueId(Set<Long> usedVenueIds) {
        long nowVenueId = nextVenueId;
        while (usedVenueIds.contains(nowVenueId)) {
            nowVenueId++;
        }
        nextVenueId = nowVenueId + 1;
        return nowVenueId;
    }
}