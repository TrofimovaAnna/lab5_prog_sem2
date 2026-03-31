package model;

public enum VenueType {
    OPEN_AREA,
    CINEMA,
    STADIUM;

    public static String names() {
        StringBuilder nameList = new StringBuilder();
        for (VenueType type : values()) {
            nameList.append(type.name()).append(", ");
        }
        return nameList.substring(0, nameList.length() - 2);
    }
}