package model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Ticket implements Comparable<Ticket> {
    private long id; //Значение поля должно быть больше 0, Значение этого поля должно быть уникальным, Значение этого поля должно генерироваться автоматически
    private String name; //Поле не может быть null, Строка не может быть пустой
    private Coordinates coordinates; //Поле не может быть null
    private LocalDateTime creationDate; //Поле не может быть null, Значение этого поля должно генерироваться автоматически
    private float price; //Значение поля должно быть больше 0
    private long discount; //Значение поля должно быть больше 0, Максимальное значение поля: 100
    private TicketType type; //Поле не может быть null
    private Venue venue; //Поле может быть null

    public Ticket(long id, String name, Coordinates coordinates, LocalDateTime creationDate,
                  float price, long discount, TicketType type, Venue venue) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID должен быть > 0");
        } if (name == null || name.isEmpty()){
            throw new IllegalArgumentException("Name не может быть пустым");
        } if (coordinates == null){
            throw new IllegalArgumentException("Coordinates не может быть null");
        } if (creationDate == null){
            throw new IllegalArgumentException("CreationDate не может быть null");
        } if (price <= 0){
            throw new IllegalArgumentException("Price должен быть > 0");
        } if (discount <= 0 || discount > 100){
            throw new IllegalArgumentException("Discount: 1..100");
        } if (type == null){
            throw new IllegalArgumentException("Type не может быть null");
        }
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.price = price;
        this.discount = discount;
        this.type = type;
        this.venue = venue;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public Coordinates getCoordinates() {
        return coordinates;
    }
    public LocalDateTime getCreationDate() {
        return creationDate;
    }
    public float getPrice() {
        return price;
    }
    public long getDiscount() {
        return discount;
    }
    public TicketType getType() {
        return type;
    }
    public Venue getVenue() {
        return venue;
    }

    // Сравнение билетов: сначала их цена, затем сравнение по ID.
    @Override
    public int compareTo(Ticket other) {
        if (other == null) return 1;
        int priceCompare = Float.compare(this.price, other.price);
        return (priceCompare != 0) ? priceCompare : Long.compare(this.id, other.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Ticket)) return false;
        Ticket ticket = (Ticket) o;
        return id == ticket.id &&
                Float.compare(ticket.price, price) == 0 &&
                discount == ticket.discount &&
                Objects.equals(name, ticket.name) &&
                Objects.equals(coordinates, ticket.coordinates) &&
                Objects.equals(creationDate, ticket.creationDate) &&
                type == ticket.type &&
                Objects.equals(venue, ticket.venue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, coordinates, creationDate, price, discount, type, venue);
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", coordinates=" + coordinates +
                ", creationDate=" + creationDate +
                ", price=" + price +
                ", discount=" + discount +
                ", type=" + type +
                ", venue=" + (venue != null ? venue : "null") +
                '}';
    }
}