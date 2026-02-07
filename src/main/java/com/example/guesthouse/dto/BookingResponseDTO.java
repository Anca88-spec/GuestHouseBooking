package com.example.guesthouse.dto;

import java.time.LocalDate;

public class BookingResponseDTO {

    private Long bookingId;
    private String guestName;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private Long roomId;
    private String roomStatus;
    private String guesthouseName;
    private String guesthouseLocation;

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public String getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(String roomStatus) {
        this.roomStatus = roomStatus;
    }

    public String getGuesthouseName() {
        return guesthouseName;
    }

    public void setGuesthouseName(String guesthouseName) {
        this.guesthouseName = guesthouseName;
    }

    public String getGuesthouseLocation() {
        return guesthouseLocation;
    }

    public void setGuesthouseLocation(String guesthouseLocation) {
        this.guesthouseLocation = guesthouseLocation;
    }
}

