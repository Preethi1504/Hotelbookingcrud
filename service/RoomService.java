package com.codegnan.service;

import java.util.List;
import com.codegnan.model.Room;
import com.codegnan.exceptions.RoomNotFoundException;

public interface RoomService {
    void addRoom(Room room);
    List<Room> findAllRooms();
    Room findById(int roomNumber) throws RoomNotFoundException;
    void updateRoom(Room room) throws RoomNotFoundException;
    void deleteRoom(int roomNumber) throws RoomNotFoundException;
}
