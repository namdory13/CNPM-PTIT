package main.java.com.example.controller;

import main.java.com.example.model.Room;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {
    private static Connection connection;

    public RoomDAO() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/room", "root", "123456");
        } catch (Exception e) {
            System.out.println("Error connecting to database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    /**
     * Cập nhật thông tin phòng
     */
    public boolean updateRoomInfo(int roomID, String roomName, String roomAddress,
                                  float roomCost, String roomState, float roomArea) {
        String sql = "UPDATE rooms SET RoomName = ?, RoomAddress = ?, RoomCost = ?, " +
                "RoomState = ?, RoomArea = ? WHERE RoomID = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, roomName);
            statement.setString(2, roomAddress);
            statement.setFloat(3, roomCost);
            statement.setString(4, roomState);
            statement.setFloat(5, roomArea);
            statement.setInt(6, roomID);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Tìm kiếm danh sách phòng theo từ khóa
     */
    public static List<Room> searchRooms(String keyword) {
        List<Room> result = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE RoomName LIKE ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, "%" + keyword + "%");

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Room room = new Room(
                        rs.getInt("RoomID"),
                        rs.getString("RoomName"),
                        rs.getString("RoomAddress"),
                        rs.getFloat("RoomCost"),
                        rs.getString("RoomState"),
                        rs.getFloat("RoomArea")
                );
                result.add(room);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}
