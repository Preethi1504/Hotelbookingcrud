package com.codegnan.dao;

import java.sql.*;
import java.util.*;
import com.codegnan.model.Room;
import com.codegnan.exceptions.RoomNotFoundException;

public class RoomDaoImpl implements RoomDao {
    private static final String URL = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String USER = "root";
    private static final String PASSWORD = "yourpassword";

    private static final String INSERT = "INSERT INTO rooms VALUES (?, ?, ?, ?)";
    private static final String SELECT_ALL = "SELECT * FROM rooms";
    private static final String SELECT_BY_ID = "SELECT * FROM rooms WHERE room_number=?";
    private static final String UPDATE = "UPDATE rooms SET type=?, price=?, available=? WHERE room_number=?";
    private static final String DELETE = "DELETE FROM rooms WHERE room_number=?";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    @Override
    public void addRoom(Room room) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT)) {
            ps.setInt(1, room.getRoomNumber());
            ps.setString(2, room.getType());
            ps.setDouble(3, room.getPrice());
            ps.setBoolean(4, room.isAvailable());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Room> findAllRooms() {
        List<Room> list = new ArrayList<>();
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Room(
                        rs.getInt("room_number"),
                        rs.getString("type"),
                        rs.getDouble("price"),
                        rs.getBoolean("available")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Room findById(int roomNumber) throws RoomNotFoundException {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)) {
            ps.setInt(1, roomNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Room(
                        rs.getInt("room_number"),
                        rs.getString("type"),
                        rs.getDouble("price"),
                        rs.getBoolean("available")
                );
            } else {
                throw new RoomNotFoundException("Room with number " + roomNumber + " not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RoomNotFoundException("Database error occurred");
        }
    }

    @Override
    public void updateRoom(Room room) throws RoomNotFoundException {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE)) {
            ps.setString(1, room.getType());
            ps.setDouble(2, room.getPrice());
            ps.setBoolean(3, room.isAvailable());
            ps.setInt(4, room.getRoomNumber());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new RoomNotFoundException("Room not found for update");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRoom(int roomNumber) throws RoomNotFoundException {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE)) {
            ps.setInt(1, roomNumber);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new RoomNotFoundException("Room not found for deletion");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
