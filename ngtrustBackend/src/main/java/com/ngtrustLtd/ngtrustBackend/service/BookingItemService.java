package com.ngtrustLtd.ngtrustBackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ngtrustLtd.ngtrustBackend.model.BookingItem;
import com.ngtrustLtd.ngtrustBackend.repository.BookingItemRepository;

@Service
public class BookingItemService {

    @Autowired
    private BookingItemRepository bookingItemRepository;

    public String saveBookingItem(BookingItem bookingItem) {
        try {
            if (bookingItem.getBooking() == null || bookingItem.getBooking().getId() == null) {
                return "Error: Booking information is required";
            }

            if (bookingItem.getProduct() == null || bookingItem.getProduct().getId() == null) {
                return "Error: Product information is required";
            }

            if (bookingItem.getQuantity() == null || bookingItem.getQuantity() <= 0) {
                return "Error: Quantity must be greater than 0";
            }

            bookingItemRepository.save(bookingItem);
            return "Booking item added successfully";
        } catch (Exception e) {
            return "Error saving booking item: " + e.getMessage();
        }
    }

    public List<BookingItem> getAllBookingItems() {
        return bookingItemRepository.findAll();
    }

    public BookingItem getBookingItemById(Long id) {
        return bookingItemRepository.findById(id).orElse(null);
    }

    public List<BookingItem> getBookingItemsByBookingId(Long bookingId) {
        return bookingItemRepository.findAll().stream()
                .filter(item -> item.getBooking() != null && item.getBooking().getId().equals(bookingId))
                .toList();
    }

}
