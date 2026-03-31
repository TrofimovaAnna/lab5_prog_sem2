package model;

import java.util.Objects;

// Место проведения
public class Venue implements Comparable<Venue> {
    private Long id; //Поле не может быть null, Значение поля должно быть больше 0, Значение этого поля должно быть уникальным, Значение этого поля должно генерироваться автоматически
    private String name; //Поле не может быть null, Строка не может быть пустой
    private long capacity; //Значение поля должно быть больше 0 (вместимость)
    private VenueType type; //Поле не может быть null

    public Venue(Long id, String name, long capacity, VenueType type) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Поле id не может быть null, значение должно быть > 0");
        } if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Поле name не может быть null, строка не может быть пустой");
        } if (capacity <= 0) {
            throw new IllegalArgumentException("Значение поля capacity должно быть > 0");
        } if (type == null) {
            throw new IllegalArgumentException("Поле type не может быть null");
        }
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.type = type;
    }

    public Long getId() { return id; }

    public String getName() { return name; }

    public long getCapacity() { return capacity; }

    public VenueType getType() { return type; }

    @Override
    public int compareTo(Venue other) {
        if (other == null) return 1;
        return this.name.compareTo(other.name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Venue)) return false;
        Venue venue = (Venue) o;
        return capacity == venue.capacity &&
                Objects.equals(id, venue.id) &&
                Objects.equals(name, venue.name) &&
                type == venue.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, capacity, type);
    }

    @Override
    public String toString() {
        return "Venue{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", capacity=" + capacity +
                ", type=" + type +
                '}';
    }
}