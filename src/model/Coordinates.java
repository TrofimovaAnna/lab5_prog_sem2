package model;

import java.util.Objects;

public class Coordinates implements Comparable<Coordinates>{
    private Double x; //Поле не может быть null
    private int y;

    public Coordinates(Double x, int y){
        if (x == null){
            throw new IllegalArgumentException("Значение Х не может быть нулем");
        }
        this.x = x;
        this.y = y;
    }

    public Double getX() {
        return x;
    }

    public void setX(Double x) {
        if (x == null){
            throw new IllegalArgumentException("Значение не может быть нулем");
        }
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    // Сравнивает сначала Х, затем Y
    @Override
    public int compareTo(Coordinates other) {
        if (other == null) return 1;

        int xCompare = this.x.compareTo(other.x);
        if (xCompare != 0) {
            return xCompare;
        } else {
            return Integer.compare(this.y, other.y);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coordinates that = (Coordinates) o;
        return Objects.equals(x, that.x) && Objects.equals(y, that.y);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "Координаты Х = " + x + "; Координаты Y = " + y;
    }
}
