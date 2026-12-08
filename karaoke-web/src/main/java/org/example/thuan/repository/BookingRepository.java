package org.example.thuan.repository;

import org.example.thuan.entity.Booking;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.util.Optional;

public interface BookingRepository {

    Page<Booking> findPage(PageRequest pageRequest);

    long count();

    /** Số lớn nhất trong các mã HDxxx hiện có, 0 nếu chưa có đơn nào. */
    long findMaxCodeNumber();

    Optional<Booking> findByCode(String code);

    void insert(Booking booking);

    void update(Booking booking);

    void delete(String code);
}
