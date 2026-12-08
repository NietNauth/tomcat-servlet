package org.example.thuan.entity;

import java.util.UUID;

public class Room {
    private UUID id;
    private String code;
    private String name;
    private long price;
    private boolean occupied;

    public Room() {
    }

    public Room(UUID id, String code, String name, long price, boolean occupied) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.price = price;
        this.occupied = occupied;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }
}
