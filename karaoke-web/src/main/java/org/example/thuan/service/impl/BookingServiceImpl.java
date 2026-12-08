package org.example.thuan.service.impl;

import org.example.thuan.dto.BookingDTO;
import org.example.thuan.dto.BookingForm;
import org.example.thuan.dto.RoomDTO;
import org.example.thuan.entity.Booking;
import org.example.thuan.entity.Room;
import org.example.thuan.exception.ValidationException;
import org.example.thuan.jdbc.JdbcTemplate;
import org.example.thuan.mapper.BookingMapper;
import org.example.thuan.mapper.RoomMapper;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.BookingRepository;
import org.example.thuan.repository.RoomRepository;
import org.example.thuan.service.BookingService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class BookingServiceImpl implements BookingService {
    private final JdbcTemplate jdbc;
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingServiceImpl(JdbcTemplate jdbc, BookingRepository bookingRepository, RoomRepository roomRepository) {
        this.jdbc = jdbc;
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    @Override
    public Page<BookingDTO> findPage(PageRequest pageRequest) {
        return bookingRepository.findPage(pageRequest).map(BookingMapper::toDTO);
    }

    @Override
    public long count() {
        return bookingRepository.count();
    }

    @Override
    public BookingForm newForm() {
        BookingForm form = new BookingForm();
        form.setDate(LocalDate.now().toString());
        return form;
    }

    @Override
    public Optional<BookingForm> findForm(String code) {
        return bookingRepository.findByCode(code).map(BookingMapper::toForm);
    }

    @Override
    public List<RoomDTO> findRoomOptions(String bookingCode) {
        List<RoomDTO> rooms = new ArrayList<>(roomRepository.findAvailable().stream().map(RoomMapper::toDTO).toList());
        if (bookingCode != null) {
            bookingRepository.findByCode(bookingCode)
                    .flatMap(booking -> roomRepository.findByCode(booking.getRoomCode()))
                    .filter(Room::isOccupied)
                    .ifPresent(room -> rooms.add(0, RoomMapper.toDTO(room)));
        }
        return rooms;
    }

    @Override
    public String create(BookingForm form) {
        normalize(form);
        ValidationException.throwIfAny(validate(form));
        Booking booking = new Booking(UUID.randomUUID(), null, form.getRoomCode(),
                form.getCustomerName(), parseDate(form.getDate()), parseTime(form.getTime()));
        jdbc.inTransaction(() -> {
            occupyRoom(booking.getRoomCode());
            booking.setCode(nextCode());
            bookingRepository.insert(booking);
        });
        return booking.getCode();
    }

    private String nextCode() {
        return String.format("HD%03d", bookingRepository.findMaxCodeNumber() + 1);
    }

    @Override
    public void update(BookingForm form) {
        normalize(form);
        ValidationException.throwIfAny(validate(form));
        Booking booking = getBooking(form.getCode());
        String oldRoomCode = booking.getRoomCode();
        booking.setRoomCode(form.getRoomCode());
        booking.setCustomerName(form.getCustomerName());
        booking.setDate(parseDate(form.getDate()));
        booking.setTime(parseTime(form.getTime()));
        jdbc.inTransaction(() -> {
            if (!booking.getRoomCode().equals(oldRoomCode)) {
                occupyRoom(booking.getRoomCode());
                roomRepository.release(oldRoomCode);
            }
            bookingRepository.update(booking);
        });
    }

    @Override
    public BookingDTO delete(String code) {
        Booking booking = getBooking(code);
        jdbc.inTransaction(() -> {
            bookingRepository.delete(code);
            roomRepository.release(booking.getRoomCode());
        });
        return BookingMapper.toDTO(booking);
    }

    private Booking getBooking(String code) {
        return bookingRepository.findByCode(code)
                .orElseThrow(() -> new ValidationException("Không tìm thấy đơn " + code));
    }

    private void occupyRoom(String roomCode) {
        if (!roomRepository.occupy(roomCode)) {
            throw new ValidationException("Phòng " + roomCode + " đang có khách");
        }
    }

    private void normalize(BookingForm form) {
        form.setCode(form.getCode().toUpperCase());
        form.setCustomerName(form.getCustomerName().replaceAll("\\s+", " "));
    }

    private List<String> validate(BookingForm form) {
        List<String> errors = new ArrayList<>();
        if (form.getRoomCode().isEmpty()) {
            errors.add("Hãy chọn phòng");
        }
        if (form.getCustomerName().isEmpty()) {
            errors.add("Tên khách hàng không được để trống");
        } else if (form.getCustomerName().length() > 100) {
            errors.add("Tên khách hàng tối đa 100 ký tự");
        }
        if (parseDate(form.getDate()) == null) {
            errors.add("Ngày đặt không hợp lệ");
        }
        if (parseTime(form.getTime()) == null) {
            errors.add("Giờ đặt không hợp lệ");
        }
        return errors;
    }

    private LocalDate parseDate(String text) {
        try {
            return LocalDate.parse(text);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private LocalTime parseTime(String text) {
        try {
            return LocalTime.parse(text);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
