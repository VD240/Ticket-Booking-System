package com.example.demo;
import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name="seat_booking_history")
public class SeatBooking {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int bookingId;
	@ManyToOne
	@JoinColumn(name="seat_number")
	private Seat seat;
	private LocalDateTime bookingTime;
	private String status;
	public SeatBooking() {
	}
	public SeatBooking(Seat seat,LocalDateTime bookingTime,String status) {
		this.seat=seat;
		this.bookingTime=bookingTime;
		this.status=status;
	}
		public int getBookingId() {
			return bookingId;
		}
	public Seat getSeat() {
		return seat;
	}
	public LocalDateTime getBookingTime() {
		return bookingTime;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status=status;
	}
	
		}
	
