package com.ngtrustLtd.ngtrustBackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngtrustLtd.ngtrustBackend.model.BookingItem;
import com.ngtrustLtd.ngtrustBackend.service.BookingItemService;

@RestController
@RequestMapping("/api/booking-items")
public class BookingItemController {

    @Autowired
    private BookingItemService bookingItemService;

    @PostMapping(value = "/save", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveBookingItem(@RequestBody BookingItem bookingItem) {
        String result = bookingItemService.saveBookingItem(bookingItem);

        if (result.equals("Booking item added successfully")) {
            return new ResponseEntity<String>(result, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<String>(result, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<BookingItem>> getAllBookingItems() {
        List<BookingItem> bookingItems = bookingItemService.getAllBookingItems();
        return new ResponseEntity<List<BookingItem>>(bookingItems, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getBookingItemById(@PathVariable Long id) {
        BookingItem bookingItem = bookingItemService.getBookingItemById(id);

        if (bookingItem != null) {
            return new ResponseEntity<BookingItem>(bookingItem, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("Booking item not found with ID: " + id, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping(value = "/booking/{bookingId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<BookingItem>> getBookingItemsByBookingId(@PathVariable Long bookingId) {
        List<BookingItem> bookingItems = bookingItemService.getBookingItemsByBookingId(bookingId);
        return new ResponseEntity<List<BookingItem>>(bookingItems, HttpStatus.OK);
    }

}
