package org.example.thuan.dto;

public class MenuItemDTO {
    private final String code;
    private final String name;
    private final Long price;

    public MenuItemDTO(String code, String name, Long price) {
        this.code = code;
        this.name = name;
        this.price = price;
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
}
