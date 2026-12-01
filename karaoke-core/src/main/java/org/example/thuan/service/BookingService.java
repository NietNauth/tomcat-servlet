package org.example.thuan.service;

import org.example.thuan.model.Booking;

import java.sql.SQLException;
import java.util.List;

public interface BookingService {

    List<Booking> findAll() throws SQLException;

    Booking findByCode(String code) throws SQLException;

    boolean insert(Booking b) throws SQLException;

    boolean update(Booking b, String oldRoomCode) throws SQLException;

    void delete(Booking b) throws SQLException;
}
