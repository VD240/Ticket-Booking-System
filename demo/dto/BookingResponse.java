package com.example.demo.dto;
import java.time.LocalDateTime;
public class BookingResponse {
	private int bookingId;
	private int seatNumber;
	private LocalDateTime bookingTime;
	private String status;
	public BookingResponse(
			int bookingId,
			int seatNumber,LocalDateTime bookingTime, String status) {
	this.bookingId=bookingId;
	this.seatNumber=seatNumber;
	this.bookingTime=bookingTime;
	this.status=status;
	}
	public int getBookingId() {
		return bookingId;
	}
    public int getSeatNumber() {
    	return seatNumber;
    }
    public LocalDateTime getBookingTime() {
    	return bookingTime;
    }
    public String getStatus() {
    	return status;
    }
}
		
	
