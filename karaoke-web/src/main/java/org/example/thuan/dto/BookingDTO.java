package org.example.thuan.dto;

public class BookingDTO {
    private final String code;
    private final String roomCode;
    private final String customerName;
    private final String dateText;
    private final String timeText;

    public BookingDTO(String code, String roomCode, String customerName, String dateText, String timeText) {
        this.code = code;
        this.roomCode = roomCode;
        this.customerName = customerName;
        this.dateText = dateText;
        this.timeText = timeText;
    }

    public String getCode() {
        return code;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDateText() {
        return dateText;
    }

    public String getTimeText() {
        return timeText;
    }
}
