package com.example.demo;
import java.util.List;

import org.springframework.stereotype.Service;
import com.example.demo.Seat;
import com.example.demo.SeatBooking;
import com.example.demo.repository.SeatRepository;
import com.example.demo.repository.SeatBookingRepository;
import com.example.demo.dto.BookingResponse;
import java.time.LocalDateTime;
import jakarta.annotation.PostConstruct;

@Service
public class SeatService {
	private static final int TOTAL_SEATS=10; 
	private final SeatRepository seatRepository;
	private final SeatBookingRepository bookingRepository;
	public SeatService(SeatRepository seatRepository,SeatBookingRepository bookingRepository) {
		this.seatRepository=seatRepository;
		this.bookingRepository=bookingRepository;
	}
	public String clearBookingHistory() {
		bookingRepository.deleteAll();
		return "Booking history deleted successfully.";
		}
	public List<BookingResponse>viewBookingHistory(){
		return bookingRepository.findAll()
		.stream()
		.map(booking -> new BookingResponse(booking.getBookingId(),booking.getSeat().getSeatNumber(),booking.getBookingTime(),booking.getStatus())).toList();
	}
	
	
	@PostConstruct
	public void initializedSeats() {
			for (int i=1;i<=TOTAL_SEATS;i++) {
				if(!seatRepository.existsById(i)) {
					seatRepository.save(new Seat(i,false));		
				}
}
		}
public List<Seat>viewSeats(){
	return
seatRepository.findAll();
}
public String bookSeat(int seatNumber) {
	if (seatNumber<1 || seatNumber > TOTAL_SEATS) {
		return "Invalid seat number!";
	}
Seat seat=seatRepository.findById(seatNumber).orElse(null);
if(seat==null) {
	return "Seat not found!";
}
if(seat.isBooked()) {
	return "Seat already booked!";
}
seat.setBooked(true);
seatRepository.save(seat);
SeatBooking booking=new SeatBooking(seat,LocalDateTime.now(),"BOOKED");
bookingRepository.save(booking);
return "Seat "+seatNumber + " booked successfully.";
}
public String cancelSeat(int seatNumber) {
	if(seatNumber<1 || seatNumber >TOTAL_SEATS) {
		return "Invalid seat number!";
	}
	Seat seat=seatRepository.findById(seatNumber).orElse(null);

if(seat==null) {
	return "Seat not found!";
}
if(!seat.isBooked()) {
	return "Seat is not booked.";
}
seat.setBooked(false);
seatRepository.save(seat);
SeatBooking booking=new SeatBooking(seat,LocalDateTime.now(),"CANCELLED");
bookingRepository.save(booking);
return "Seat " +seatNumber + " cancelled successfully.";
}
}
	
	
	
	


	