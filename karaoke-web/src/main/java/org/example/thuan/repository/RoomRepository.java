package org.example.thuan.repository;

import org.example.thuan.entity.Room;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.util.List;
import java.util.Optional;

public interface RoomRepository {

    List<Room> findAll();

    List<Room> findAvailable();

    Page<Room> findPage(PageRequest pageRequest, boolean onlyAvailable);

    Optional<Room> findByCode(String code);

    void insert(Room room);

    void update(Room room);

    void delete(String code);

    boolean occupy(String code);

    void release(String code);
}
