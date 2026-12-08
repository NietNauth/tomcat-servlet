package org.example.thuan.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public class Booking {
    private UUID id;
    private String code;
    private String roomCode;
    private String customerName;
    private LocalDate date;
    private LocalTime time;

    public Booking() {
    }

    public Booking(UUID id, String code, String roomCode, String customerName, LocalDate date, LocalTime time) {
        this.id = id;
        this.code = code;
        this.roomCode = roomCode;
        this.customerName = customerName;
        this.date = date;
        this.time = time;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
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
}
