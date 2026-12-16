package com.example.demo;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.example.demo.Seat; 
import com.example.demo.SeatService;
import com.example.demo.SeatBooking;
import com.example.demo.dto.BookingResponse;

@RestController
public class Controller {
	private final SeatService seatService; 
		public Controller(SeatService seatService) {
			this.seatService=seatService;
	} 
		@GetMapping("/seats")
public List<Seat> getSeats() {
			return
				seatService.viewSeats();
			
		}
		@GetMapping("/bookings/history")
 public List<BookingResponse> getBookingHistory(){
	 return seatService.viewBookingHistory();
 }
	@PostMapping("/seats/{seatNumber}/book")
public ResponseEntity<String>bookSeat(@PathVariable int seatNumber) {
		String result=seatService.bookSeat(seatNumber);
		if(result.startsWith("Invalid")) {
			return ResponseEntity.badRequest().body(result);
		}
		else if(result.equals("seat not found!")) {
			return ResponseEntity.notFound().build();
		}
		else if(result.equals("Seat already booked!")) {
			return ResponseEntity.status(409).body(result);
		}
		else {
			return ResponseEntity.ok(result);
		}
		}

		@PostMapping("/seats/{seatNumber}/cancel")
		public ResponseEntity<String> cancelSeat(@PathVariable int seatNumber) {

		    String result = seatService.cancelSeat(seatNumber);

		    if (result.startsWith("Invalid")) {
		        return ResponseEntity.badRequest().body(result);
		    }
		    else if (result.equals("Seat not found!")) {
		        return ResponseEntity.notFound().build();
		    }
		    else if (result.equals("Seat is not booked.")) {
		        return ResponseEntity.status(409).body(result);
		    }
		    else {
		        return ResponseEntity.ok(result);
		    }
		}
 @DeleteMapping("/bookings/history")
 public ResponseEntity<String>clearBookingHistory(){
	 String result=seatService.clearBookingHistory();
	 seatService.clearBookingHistory();
	 return ResponseEntity.ok(result);
	 
 }
		}

		
	


