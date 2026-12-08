package org.example.thuan.service;

import org.example.thuan.dto.MenuItemDTO;
import org.example.thuan.dto.MenuItemForm;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.util.Optional;

public interface MenuItemService {

    Page<MenuItemDTO> findPage(PageRequest pageRequest);

    Optional<MenuItemForm> findForm(String code);

    void create(MenuItemForm form);

    void update(MenuItemForm form);

    void delete(String code);
}
