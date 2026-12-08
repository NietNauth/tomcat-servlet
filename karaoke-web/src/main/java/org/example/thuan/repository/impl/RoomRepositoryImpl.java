package org.example.thuan.repository.impl;

import org.example.thuan.entity.Room;
import org.example.thuan.jdbc.JdbcTemplate;
import org.example.thuan.jdbc.RowMapper;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.RoomRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class RoomRepositoryImpl implements RoomRepository {
    private static final RowMapper<Room> ROOM_MAPPER = rs -> new Room(
            UUID.fromString(rs.getString("id")),
            rs.getString("code"),
            rs.getString("name"),
            rs.getLong("price"),
            rs.getBoolean("occupied"));

    private final JdbcTemplate jdbc;

    public RoomRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Room> findAll() {
        return jdbc.query("SELECT * FROM room ORDER BY code", ROOM_MAPPER);
    }

    @Override
    public List<Room> findAvailable() {
        return jdbc.query("SELECT * FROM room WHERE occupied = FALSE ORDER BY code", ROOM_MAPPER);
    }

    @Override
    public Page<Room> findPage(PageRequest pageRequest, boolean onlyAvailable) {
        String where = onlyAvailable ? " WHERE occupied = FALSE" : "";
        return jdbc.queryPage(
                "SELECT * FROM room" + where + " ORDER BY code",
                "SELECT COUNT(*) FROM room" + where,
                ROOM_MAPPER, pageRequest);
    }

    @Override
    public Optional<Room> findByCode(String code) {
        return jdbc.queryOne("SELECT * FROM room WHERE code = ?", ROOM_MAPPER, code);
    }

    @Override
    public void insert(Room room) {
        jdbc.update("INSERT INTO room (id, code, name, price, occupied) VALUES (?, ?, ?, ?, ?)",
                room.getId().toString(), room.getCode(), room.getName(), room.getPrice(), room.isOccupied());
    }

    @Override
    public void update(Room room) {
        jdbc.update("UPDATE room SET name = ?, price = ? WHERE code = ?",
                room.getName(), room.getPrice(), room.getCode());
    }

    @Override
    public void delete(String code) {
        jdbc.update("DELETE FROM room WHERE code = ?", code);
    }

    @Override
    public boolean occupy(String code) {
        return jdbc.update("UPDATE room SET occupied = TRUE WHERE code = ? AND occupied = FALSE", code) > 0;
    }

    @Override
    public void release(String code) {
        jdbc.update("UPDATE room SET occupied = FALSE WHERE code = ?", code);
    }
}
