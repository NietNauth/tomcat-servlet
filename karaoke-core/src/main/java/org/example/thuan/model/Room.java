package org.example.thuan.model;

import java.util.Objects;
import java.util.UUID;

public class Room {
    private UUID id;
    private String code;
    private String name;
    private Long price;
    private boolean occupied;

    public Room() {
    }

    public Room(String code, String name, Long price) {
        this.id = UUID.randomUUID();
        this.code = code;
        this.name = name;
        this.price = price;
        this.occupied = false;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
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

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Room other))
            return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
