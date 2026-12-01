package org.example.thuan.service.impl;

import org.example.thuan.service.RoomService;
import org.example.thuan.db.DBConnection;
import org.example.thuan.model.Room;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class RoomServiceImpl implements RoomService {

    @Override
    public List<Room> findAll() throws SQLException {
        return findBySql("SELECT * FROM room ORDER BY code");
    }

    @Override
    public List<Room> findAvailable() throws SQLException {
        return findBySql("SELECT * FROM room WHERE occupied = FALSE ORDER BY code");
    }

    @Override
    public Room findByCode(String code) throws SQLException {
        String sql = "SELECT * FROM room WHERE code = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void insert(Room room) throws SQLException {
        String sql = "INSERT INTO room (id, code, name, price, occupied) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, room.getId().toString());
            ps.setString(2, room.getCode());
            ps.setString(3, room.getName());
            ps.setLong(4, room.getPrice());
            ps.setBoolean(5, room.isOccupied());
            ps.executeUpdate();
        }
    }

    @Override
    public void update(Room room) throws SQLException {
        String sql = "UPDATE room SET name = ?, price = ? WHERE code = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, room.getName());
            ps.setLong(2, room.getPrice());
            ps.setString(3, room.getCode());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(String code) throws SQLException {
        String sql = "DELETE FROM room WHERE code = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            ps.executeUpdate();
        }
    }

    private List<Room> findBySql(String sql) throws SQLException {
        List<Room> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    private Room mapRow(ResultSet rs) throws SQLException {
        Room room = new Room();
        room.setId(UUID.fromString(rs.getString("id")));
        room.setCode(rs.getString("code"));
        room.setName(rs.getString("name"));
        room.setPrice(rs.getLong("price"));
        room.setOccupied(rs.getBoolean("occupied"));
        return room;
    }
}
