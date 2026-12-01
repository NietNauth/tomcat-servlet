package org.example.thuan.service;

import org.example.thuan.model.Room;

import java.sql.SQLException;
import java.util.List;

public interface RoomService {

    List<Room> findAll() throws SQLException;

    List<Room> findAvailable() throws SQLException;

    Room findByCode(String code) throws SQLException;

    void insert(Room room) throws SQLException;

    void update(Room room) throws SQLException;

    void delete(String code) throws SQLException;
}
