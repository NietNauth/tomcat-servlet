package org.example.thuan.service.impl;

import org.example.thuan.service.BookingService;
import org.example.thuan.db.DBConnection;
import org.example.thuan.model.Booking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

//TODO khong truy van truc tiep db tu service
//TODO tao them tang repo
public class BookingServiceImpl implements BookingService {
    private static final String OCCUPY_ROOM = "UPDATE room SET occupied = TRUE WHERE code = ? AND occupied = FALSE";
    private static final String RELEASE_ROOM = "UPDATE room SET occupied = FALSE WHERE code = ?";

    @Override
    public List<Booking> findAll() throws SQLException { //TODO khong co paging
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM booking ORDER BY date, time";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public Booking findByCode(String code) throws SQLException { //TODO sao ko co optional
        String sql = "SELECT * FROM booking WHERE code = ?";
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
    public boolean insert(Booking b) throws SQLException {
        String sql = "INSERT INTO booking (id, code, room_code, customer_code, date, time) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false); //TODO cai nay khong can thiet voi sql don
            try {
                if (!runUpdate(conn, OCCUPY_ROOM, b.getRoomCode())) {
                    conn.rollback();
                    return false;
                }
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, b.getId().toString());
                    ps.setString(2, b.getCode());
                    ps.setString(3, b.getRoomCode());
                    ps.setString(4, b.getCustomerCode());
                    ps.setObject(5, b.getDate());
                    ps.setObject(6, b.getTime());
                    ps.executeUpdate();
                }
                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    @Override
    public boolean update(Booking b, String oldRoomCode) throws SQLException {
        String sql = "UPDATE booking SET room_code = ?, customer_code = ?, date = ?, time = ? WHERE code = ?";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                if (!b.getRoomCode().equals(oldRoomCode)) {
                    if (!runUpdate(conn, OCCUPY_ROOM, b.getRoomCode())) {
                        conn.rollback();
                        return false;
                    }
                    runUpdate(conn, RELEASE_ROOM, oldRoomCode);
                }
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, b.getRoomCode());
                    ps.setString(2, b.getCustomerCode());
                    ps.setObject(3, b.getDate());
                    ps.setObject(4, b.getTime());
                    ps.setString(5, b.getCode());
                    ps.executeUpdate();
                }
                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    @Override
    public void delete(Booking b) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                runUpdate(conn, "DELETE FROM booking WHERE code = ?", b.getCode());
                runUpdate(conn, RELEASE_ROOM, b.getRoomCode());
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    private boolean runUpdate(Connection conn, String sql, String code) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            return ps.executeUpdate() > 0;
        }
    }

    private Booking mapRow(ResultSet rs) throws SQLException {
        Booking b = new Booking();
        b.setId(UUID.fromString(rs.getString("id")));
        b.setCode(rs.getString("code"));
        b.setRoomCode(rs.getString("room_code"));
        b.setCustomerCode(rs.getString("customer_code"));
        b.setDate(rs.getObject("date", LocalDate.class));
        b.setTime(rs.getObject("time", LocalTime.class));
        return b;
    }
}
