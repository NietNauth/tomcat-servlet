package org.example.thuan.repository;

import org.example.thuan.entity.MenuItem;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.util.Optional;

public interface MenuItemRepository {

    Page<MenuItem> findPage(PageRequest pageRequest);

    Optional<MenuItem> findByCode(String code);

    void insert(MenuItem item);

    void update(MenuItem item);

    void delete(String code);
}
