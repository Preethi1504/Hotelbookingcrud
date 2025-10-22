package com.codegnan.controller;

import com.codegnan.model.Room;
import com.codegnan.service.RoomServiceImpl;
import com.codegnan.exceptions.RoomNotFoundException;

import java.util.List;

public class HotelBooking {
    public static void main(String[] args) throws RoomNotFoundException {
        RoomServiceImpl service = new RoomServiceImpl();

        // Add rooms
        service.addRoom(new Room(101, "Single", 1200, true));
        service.addRoom(new Room(102, "Double", 1800, true));
        service.addRoom(new Room(103, "Suite", 3000, false));

        System.out.println("All Rooms:");
        List<Room> rooms = service.findAllRooms();
        for (Room r : rooms) {
            System.out.println(r);
        }

        System.out.println("\nFind Room by ID 101:");
        System.out.println(service.findById(101));

        System.out.println("\nUpdating Room 102:");
        Room updated = new Room(102, "Double Deluxe", 2200, false);
        service.updateRoom(updated);
        System.out.println("Updated Room: " + service.findById(102));

        System.out.println("\nDeleting Room 103:");
        service.deleteRoom(103);

        System.out.println("\nRooms After Deletion:");
        for (Room r : service.findAllRooms()) {
            System.out.println(r);
        }
    }
}
