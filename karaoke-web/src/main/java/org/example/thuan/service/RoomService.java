package org.example.thuan.service;

import org.example.thuan.dto.RoomDTO;
import org.example.thuan.dto.RoomForm;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.util.List;
import java.util.Optional;

public interface RoomService {

    List<RoomDTO> findAll();

    Page<RoomDTO> findPage(PageRequest pageRequest, boolean onlyAvailable);

    long countAvailable();

    Optional<RoomForm> findForm(String code);

    void create(RoomForm form);

    void update(RoomForm form);

    void delete(String code);
}
