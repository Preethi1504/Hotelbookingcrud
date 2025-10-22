package com.codegnan.service;

import java.util.List;
import com.codegnan.dao.RoomDao;
import com.codegnan.dao.RoomDaoImpl;
import com.codegnan.model.Room;
import com.codegnan.exceptions.RoomNotFoundException;

public class RoomServiceImpl implements RoomService {
    private RoomDao dao = new RoomDaoImpl();

    @Override
    public void addRoom(Room room) {
        dao.addRoom(room);
    }

    @Override
    public List<Room> findAllRooms() {
        return dao.findAllRooms();
    }

    @Override
    public Room findById(int roomNumber) throws RoomNotFoundException {
        return dao.findById(roomNumber);
    }

    @Override
    public void updateRoom(Room room) throws RoomNotFoundException {
        dao.updateRoom(room);
    }

    @Override
    public void deleteRoom(int roomNumber) throws RoomNotFoundException {
        dao.deleteRoom(roomNumber);
    }
}
