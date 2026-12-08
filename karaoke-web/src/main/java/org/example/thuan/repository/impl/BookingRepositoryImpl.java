package org.example.thuan.repository.impl;

import org.example.thuan.entity.Booking;
import org.example.thuan.jdbc.JdbcTemplate;
import org.example.thuan.jdbc.RowMapper;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.BookingRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;
import java.util.UUID;

public class BookingRepositoryImpl implements BookingRepository {
    private static final RowMapper<Booking> BOOKING_MAPPER = rs -> new Booking(
            UUID.fromString(rs.getString("id")),
            rs.getString("code"),
            rs.getString("room_code"),
            rs.getString("customer_name"),
            rs.getObject("date", LocalDate.class),
            rs.getObject("time", LocalTime.class));

    private final JdbcTemplate jdbc;

    public BookingRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Page<Booking> findPage(PageRequest pageRequest) {
        return jdbc.queryPage(
                "SELECT * FROM booking ORDER BY date, time",
                "SELECT COUNT(*) FROM booking",
                BOOKING_MAPPER, pageRequest);
    }

    @Override
    public long count() {
        return jdbc.queryForLong("SELECT COUNT(*) FROM booking");
    }

    @Override
    public long findMaxCodeNumber() {
        return jdbc.queryForLong(
                "SELECT COALESCE(MAX(CAST(SUBSTRING(code, 3) AS UNSIGNED)), 0) FROM booking WHERE code REGEXP '^HD[0-9]+$'");
    }

    @Override
    public Optional<Booking> findByCode(String code) {
        return jdbc.queryOne("SELECT * FROM booking WHERE code = ?", BOOKING_MAPPER, code);
    }

    @Override
    public void insert(Booking booking) {
        jdbc.update("INSERT INTO booking (id, code, room_code, customer_name, date, time) VALUES (?, ?, ?, ?, ?, ?)",
                booking.getId().toString(), booking.getCode(), booking.getRoomCode(),
                booking.getCustomerName(), booking.getDate(), booking.getTime());
    }

    @Override
    public void update(Booking booking) {
        jdbc.update("UPDATE booking SET room_code = ?, customer_name = ?, date = ?, time = ? WHERE code = ?",
                booking.getRoomCode(), booking.getCustomerName(), booking.getDate(),
                booking.getTime(), booking.getCode());
    }

    @Override
    public void delete(String code) {
        jdbc.update("DELETE FROM booking WHERE code = ?", code);
    }
}
