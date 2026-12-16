const seatLayout = document.getElementById("seatLayout");
const selectedSeatText = document.getElementById("selectedSeat");
const message = document.getElementById("message");

const bookBtn = document.getElementById("bookBtn");
const cancelBtn = document.getElementById("cancelBtn");
const bookingModal = document.getElementById("bookingModal");
const confirmSeatText = document.getElementById("confirmSeatText");
const confirmBookingBtn = document.getElementById("confirmBookingBtn");
const closeModalBtn = document.getElementById("closeModalBtn");
const historyBtn = document.getElementById("historyBtn");
const clearHistoryBtn=document.getElementById("clearHistoryBtn");

let selectedSeat=null;
let selectedSeatBooked = false;
bookBtn.disabled=true;
cancelBtn.disabled=true;

// Load seats from Spring Boot
async function loadSeats() {
    try {
        const response = await fetch("/seats");

        if (!response.ok) {
            throw new Error("Unable to load seats");
        }
		seatLayout.innerHTML='<div class="loading">LOADING SEATS...</div>';
        const seats = await response.json();

        seatLayout.innerHTML = "";

        seats.sort((a, b) => a.seatNumber - b.seatNumber);

		seats.forEach(seat => {
		    const button = document.createElement("button");

		    button.textContent = seat.seatNumber;
		    button.classList.add("seat");

		    if (seat.booked) {
		        button.classList.add("booked");
		    }

		    // Select a seat
		    button.addEventListener("click", () => {
		        selectedSeat = seat.seatNumber;
		        selectedSeatBooked = seat.booked;

		        document.querySelectorAll(".seat")
		            .forEach(item => item.classList.remove("selected"));

		        button.classList.add("selected");

		        selectedSeatText.textContent =
		            "Selected Seat: " + selectedSeat;

		        bookBtn.disabled = selectedSeatBooked;
		        cancelBtn.disabled = !selectedSeatBooked;

		        message.textContent = "";
		    });

		    seatLayout.appendChild(button);
		});
    } catch (error) {
        message.textContent = error.message;
    }
}

// Open booking confirmation popup
bookBtn.addEventListener("click", () => {
    if (selectedSeat === null) {
        message.textContent = "Please select a seat first.";
        return;
    }

    confirmSeatText.textContent =
        "You selected Seat " + selectedSeat;

    bookingModal.style.display = "flex";
});

// Close confirmation popup
closeModalBtn.addEventListener("click", () => {
    console.log("Cancel button clicked");
    bookingModal.style.display = "none";
});

// Confirm and book selected seat
confirmBookingBtn.addEventListener("click", async () => {
    try {
        confirmBookingBtn.disabled = true;
        confirmBookingBtn.textContent = "BOOKING...";

        const response = await fetch(
            `/seats/${selectedSeat}/book`,
            { method: "POST" }
        );

        const result = await response.text();

        message.textContent = result;
        message.style.color = response.ok ? "#269b68" : "#e05252";

        if (response.ok) {
            bookingModal.style.display = "none";

            selectedSeat = null;
            selectedSeatBooked = false;

            selectedSeatText.textContent = "No seat selected";
            bookBtn.disabled = true;
            cancelBtn.disabled = true;

            await loadSeats();
        }

    } catch (error) {
        message.textContent = "Booking failed. Please try again.";
    } finally {
        confirmBookingBtn.disabled = false;
        confirmBookingBtn.textContent = "CONFIRM";
    }
});

// Cancel selected seat
cancelBtn.addEventListener("click", async () => {

    if (selectedSeat === null) {
        message.textContent = "Please select a seat first.";
        return;
    }

    try {
        const response = await fetch(
            `/seats/${selectedSeat}/cancel`,
            { method: "POST" }
        );

        const result = await response.text();

        message.textContent = response.ok
		     ?"Seat cancelled successfully!"
			 :result;
	    message.style.color=response.ok?
		"#269b68":"#e05252";
			
		    if (response.ok) {
            selectedSeat = null;
			selectedSeatBooked=false;
            selectedSeatText.textContent = "No seat selected";
			bookBtn.disabled=true;
			cancelBtn.disabled=true;
            await loadSeats();
        }

    } catch (error) {
        message.textContent = "Cancellation failed. Please try again.";
    }
});

// View booking history
historyBtn.addEventListener("click", async () => {

    try {
        const response = await fetch("/bookings/history");

        if (!response.ok) {
            throw new Error("Unable to load booking history");
        }

        const history = await response.json();

        const historyList = document.getElementById("historyList");

        historyList.innerHTML = "";

        if (history.length === 0) {
            historyList.textContent = "No booking history found.";
            return;
        }

        history.forEach(booking => {
            const item = document.createElement("div");

            item.classList.add("history-item");

            item.textContent =
                `Booking ID: ${booking.bookingId} | ` +
                `Seat: ${booking.seatNumber} | ` +
                `Status: ${booking.status} | ` +
                `Time: ${booking.bookingTime}`;

            historyList.appendChild(item);
        });

    } catch (error) {
        message.textContent = error.message;
    }
});

// Load seats when page opens
loadSeats();
//clear History
clearHistoryBtn.addEventListener("click", async () => {

    const confirmDelete = confirm(
        "Are you sure you want to permanently delete all booking history?"
    );

    if (!confirmDelete) {
        return;
    }

    try {
        const response = await fetch("/bookings/history", {
            method: "DELETE"
        });

        const result = await response.text();

        if (!response.ok) {
            throw new Error(result);
        }

        document.getElementById("historyList").innerHTML = "";
        message.textContent = result;

    } catch (error) {
        message.textContent = "Failed to delete booking history.";
    }
});