package org.example.thuan.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;

//TODO khong su dung 1 doi tuong controller -> servie -> repo
public class Booking {
    // TODO sao lai cho vao dto
    private static final DateTimeFormatter DATE_TEXT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter TIME_TEXT = DateTimeFormatter.ofPattern("HH:mm");

    private UUID id;
    private String code;
    private String roomCode;
    private String customerCode;
    private LocalDate date;
    private LocalTime time;

    public Booking() {
    }

    public Booking(String code, String roomCode, String customerCode, LocalDate date, LocalTime time) {
        this.id = UUID.randomUUID();
        this.code = code;
        this.roomCode = roomCode;
        this.customerCode = customerCode;
        this.date = date;
        this.time = time;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }

    public String getCustomerCode() {
        return customerCode;
    }

    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getDateText() {
        return date == null ? "" : date.format(DATE_TEXT);
    }

    public String getTimeText() {
        return time == null ? "" : time.format(TIME_TEXT);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Booking other))
            return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
