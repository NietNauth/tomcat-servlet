package org.example.thuan.mapper;

import org.example.thuan.dto.BookingDTO;
import org.example.thuan.dto.BookingForm;
import org.example.thuan.entity.Booking;

import java.time.format.DateTimeFormatter;

public final class BookingMapper {
    private static final DateTimeFormatter DATE_TEXT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter TIME_TEXT = DateTimeFormatter.ofPattern("HH:mm");

    private BookingMapper() {
    }

    public static BookingDTO toDTO(Booking booking) {
        return new BookingDTO(
                booking.getCode(),
                booking.getRoomCode(),
                booking.getCustomerName(),
                booking.getDate().format(DATE_TEXT),
                booking.getTime().format(TIME_TEXT));
    }

    public static BookingForm toForm(Booking booking) {
        BookingForm form = new BookingForm();
        form.setCode(booking.getCode());
        form.setRoomCode(booking.getRoomCode());
        form.setCustomerName(booking.getCustomerName());
        form.setDate(booking.getDate().toString());
        form.setTime(booking.getTime().toString());
        return form;
    }
}
