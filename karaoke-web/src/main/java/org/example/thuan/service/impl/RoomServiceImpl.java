package org.example.thuan.service.impl;

import org.example.thuan.dto.RoomDTO;
import org.example.thuan.dto.RoomForm;
import org.example.thuan.entity.Room;
import org.example.thuan.exception.ValidationException;
import org.example.thuan.mapper.RoomMapper;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.RoomRepository;
import org.example.thuan.service.RoomService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;

    public RoomServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public List<RoomDTO> findAll() {
        return roomRepository.findAll().stream().map(RoomMapper::toDTO).toList();
    }

    @Override
    public Page<RoomDTO> findPage(PageRequest pageRequest, boolean onlyAvailable) {
        return roomRepository.findPage(pageRequest, onlyAvailable).map(RoomMapper::toDTO);
    }

    @Override
    public long countAvailable() {
        return roomRepository.findAvailable().size();
    }

    @Override
    public Optional<RoomForm> findForm(String code) {
        return roomRepository.findByCode(code).map(RoomMapper::toForm);
    }

    @Override
    public void create(RoomForm form) {
        normalize(form);
        List<String> errors = validate(form);
        if (errors.isEmpty() && roomRepository.findByCode(form.getCode()).isPresent()) {
            errors.add("Mã phòng " + form.getCode() + " đã tồn tại");
        }
        ValidationException.throwIfAny(errors);
        roomRepository.insert(new Room(UUID.randomUUID(), form.getCode(), form.getName(),
                parsePrice(form.getPrice()), false));
    }

    @Override
    public void update(RoomForm form) {
        normalize(form);
        ValidationException.throwIfAny(validate(form));
        Room room = getRoom(form.getCode());
        room.setName(form.getName());
        room.setPrice(parsePrice(form.getPrice()));
        roomRepository.update(room);
    }

    @Override
    public void delete(String code) {
        Room room = getRoom(code);
        if (room.isOccupied()) {
            throw new ValidationException("Phòng " + code + " đang có khách, không thể xóa");
        }
        roomRepository.delete(code);
    }

    private Room getRoom(String code) {
        return roomRepository.findByCode(code)
                .orElseThrow(() -> new ValidationException("Không tìm thấy phòng " + code));
    }

    private void normalize(RoomForm form) {
        form.setCode(form.getCode().toUpperCase());
    }

    private List<String> validate(RoomForm form) {
        List<String> errors = new ArrayList<>();
        if (!form.getCode().matches("P\\d{3}")) {
            errors.add("Mã phòng phải có dạng P + 3 chữ số (VD: P101)");
        }
        if (form.getName().isEmpty()) {
            errors.add("Tên phòng không được để trống");
        }
        Long price = parsePrice(form.getPrice());
        if (price == null) {
            errors.add("Giá phòng phải là số");
        } else if (price <= 0) {
            errors.add("Giá phòng phải lớn hơn 0");
        }
        return errors;
    }

    private Long parsePrice(String text) {
        try {
            return Long.parseLong(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
