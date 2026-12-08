package org.example.thuan.service;

import org.example.thuan.dto.BookingDTO;
import org.example.thuan.dto.BookingForm;
import org.example.thuan.dto.RoomDTO;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.util.List;
import java.util.Optional;

public interface BookingService {

    Page<BookingDTO> findPage(PageRequest pageRequest);

    long count();

    BookingForm newForm();

    Optional<BookingForm> findForm(String code);

    List<RoomDTO> findRoomOptions(String bookingCode);

    /** Tạo đơn mới, trả về mã hóa đơn được tạo tự động. */
    String create(BookingForm form);

    void update(BookingForm form);

    BookingDTO delete(String code);
}
