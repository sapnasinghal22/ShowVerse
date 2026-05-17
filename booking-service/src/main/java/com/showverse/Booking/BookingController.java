package src.main.java.com.showverse.Booking;

import  com.showverse.Booking.BookingService;

import src.main.java.com.showverse.common.dto.BookingDto;
import src.main.java.com.showverse.common.dto.BookingRequestdto;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/booking ")
public class BookingController {
BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingDto> createBooking(@Valid @RequestBody BookingRequestdto bookingRequest) {

        return new ResponseEntity<>(bookingService.createBooking(bookingRequest) , HttpStatus.CREATED);

    }

    @GetMapping({"/{id}"})
    public ResponseEntity<BookingDto> getBookingById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

}