package org.example.thuan.mapper;

import org.example.thuan.dto.RoomDTO;
import org.example.thuan.dto.RoomForm;
import org.example.thuan.entity.Room;

public final class RoomMapper {

    private RoomMapper() {
    }

    public static RoomDTO toDTO(Room room) {
        return new RoomDTO(room.getCode(), room.getName(), room.getPrice(), room.isOccupied());
    }

    public static RoomForm toForm(Room room) {
        RoomForm form = new RoomForm();
        form.setCode(room.getCode());
        form.setName(room.getName());
        form.setPrice(String.valueOf(room.getPrice()));
        return form;
    }
}
