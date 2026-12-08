package org.example.thuan.mapper;

import org.example.thuan.dto.MenuItemDTO;
import org.example.thuan.dto.MenuItemForm;
import org.example.thuan.entity.MenuItem;

public final class MenuItemMapper {

    private MenuItemMapper() {
    }

    public static MenuItemDTO toDTO(MenuItem item) {
        return new MenuItemDTO(item.getCode(), item.getName(), item.getPrice());
    }

    public static MenuItemForm toForm(MenuItem item) {
        MenuItemForm form = new MenuItemForm();
        form.setCode(item.getCode());
        form.setName(item.getName());
        form.setPrice(String.valueOf(item.getPrice()));
        return form;
    }
}
