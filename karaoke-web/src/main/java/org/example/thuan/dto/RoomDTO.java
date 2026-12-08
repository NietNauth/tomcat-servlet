package org.example.thuan.dto;

public class RoomDTO {
    private final String code;
    private final String name;
    private final Long price;
    private final boolean occupied;

    public RoomDTO(String code, String name, Long price, boolean occupied) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.occupied = occupied;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public long getPrice() {
        return price;
    }

    public boolean isOccupied() {
        return occupied;
    }
}
