package com.ngtrustLtd.ngtrustBackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ngtrustLtd.ngtrustBackend.model.Booking;
import com.ngtrustLtd.ngtrustBackend.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping(value = "/save", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveBooking(@RequestBody Booking booking) {
        String result = bookingService.saveBooking(booking);

        if (result.equals("Booking created successfully")) {
            return new ResponseEntity<String>(result, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<String>(result, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Booking>> getAllBookings() {
        List<Booking> bookings = bookingService.getAllBookings();
        return new ResponseEntity<List<Booking>>(bookings, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getBookingById(@PathVariable Long id) {
        Booking booking = bookingService.getBookingById(id);

        if (booking != null) {
            return new ResponseEntity<Booking>(booking, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("Booking not found with ID: " + id, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping(value = "/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getBookingsByStatus(@RequestParam String status) {
        List<Booking> bookings = bookingService.getBookingsByStatus(status);

        if (bookings != null && !bookings.isEmpty()) {
            return new ResponseEntity<List<Booking>>(bookings, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("No bookings found with status: " + status, HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping(value = "/{id}/status", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateBookingStatus(@PathVariable Long id, @RequestParam String status) {
        String result = bookingService.updateBookingStatus(id, status);

        if (result.equals("Booking status updated successfully")) {
            return new ResponseEntity<String>(result, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>(result, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> deleteBooking(@PathVariable Long id) {
        String result = bookingService.deleteBooking(id);

        if (result.equals("Booking deleted successfully")) {
            return new ResponseEntity<String>(result, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>(result, HttpStatus.NOT_FOUND);
        }
    }

}
