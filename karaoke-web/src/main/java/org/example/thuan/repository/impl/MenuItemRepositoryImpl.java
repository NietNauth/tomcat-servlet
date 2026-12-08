package org.example.thuan.repository.impl;

import org.example.thuan.entity.MenuItem;
import org.example.thuan.jdbc.JdbcTemplate;
import org.example.thuan.jdbc.RowMapper;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.MenuItemRepository;

import java.util.Optional;
import java.util.UUID;

public class MenuItemRepositoryImpl implements MenuItemRepository {
    private static final RowMapper<MenuItem> MENU_ITEM_MAPPER = rs -> new MenuItem(
            UUID.fromString(rs.getString("id")),
            rs.getString("code"),
            rs.getString("name"),
            rs.getLong("price"));

    private final JdbcTemplate jdbc;

    public MenuItemRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Page<MenuItem> findPage(PageRequest pageRequest) {
        return jdbc.queryPage(
                "SELECT * FROM menu_item ORDER BY code",
                "SELECT COUNT(*) FROM menu_item",
                MENU_ITEM_MAPPER, pageRequest);
    }

    @Override
    public Optional<MenuItem> findByCode(String code) {
        return jdbc.queryOne("SELECT * FROM menu_item WHERE code = ?", MENU_ITEM_MAPPER, code);
    }

    @Override
    public void insert(MenuItem item) {
        jdbc.update("INSERT INTO menu_item (id, code, name, price) VALUES (?, ?, ?, ?)",
                item.getId().toString(), item.getCode(), item.getName(), item.getPrice());
    }

    @Override
    public void update(MenuItem item) {
        jdbc.update("UPDATE menu_item SET name = ?, price = ? WHERE code = ?",
                item.getName(), item.getPrice(), item.getCode());
    }

    @Override
    public void delete(String code) {
        jdbc.update("DELETE FROM menu_item WHERE code = ?", code);
    }
}
