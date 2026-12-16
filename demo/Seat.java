package com.example.demo;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="seats")
public class Seat{
	@Id
	private int seatNumber;
	private boolean booked;
	 public Seat() {
	   }
public Seat(int seatNumber,boolean booked) {
		this.seatNumber=seatNumber;
		this.booked=booked;
	}
  
	public int getSeatNumber() {
		return seatNumber;
	}
	public boolean isBooked() {
		return booked;
		
	}
	public void setBooked(boolean booked) {
		this.booked=booked;
	}
	}
