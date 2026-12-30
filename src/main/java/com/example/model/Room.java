package main.java.com.example.model;

public class Room {
    private int RoomID;
    private String RoomName;
    private String RoomAddress;
    private float RoomCost;
    private String RoomState;
    private float RoomArea;

    public Room(int roomID, String roomName, String roomAddress, float roomCost, String roomState, float roomArea) {
        RoomID = roomID;
        RoomName = roomName;
        RoomAddress = roomAddress;
        RoomCost = roomCost;
        RoomState = roomState;
        RoomArea = roomArea;
    }

    public int getRoomID() {
        return RoomID;
    }

    public void setRoomID(int roomID) {
        RoomID = roomID;
    }

    public String getRoomName() {
        return RoomName;
    }

    public void setRoomName(String roomName) {
        RoomName = roomName;
    }

    public String getRoomAddress() {
        return RoomAddress;
    }

    public void setRoomAddress(String roomAddress) {
        RoomAddress = roomAddress;
    }

    public float getRoomCost() {
        return RoomCost;
    }

    public void setRoomCost(float roomCost) {
        RoomCost = roomCost;
    }

    public String getRoomState() {
        return RoomState;
    }

    public void setRoomState(String roomState) {
        RoomState = roomState;
    }

    public float getRoomArea() {
        return RoomArea;
    }

    public void setRoomArea(float roomArea) {
        RoomArea = roomArea;
    }
}
