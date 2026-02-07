package com.example.guesthouse.dto;

public class RoomResponseDTO {
    private Long id;
    private int roomNumber;
    private int capacity;
    private double pricePerNight;
    private String status;
    private String guesthouseName;
    private String guesthouseLocation;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(double pricePerNight) { this.pricePerNight = pricePerNight; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getGuesthouseName() { return guesthouseName; }
    public void setGuesthouseName(String guesthouseName) { this.guesthouseName = guesthouseName; }
    public String getGuesthouseLocation() { return guesthouseLocation; }
    public void setGuesthouseLocation(String guesthouseLocation) { this.guesthouseLocation = guesthouseLocation; }
}


