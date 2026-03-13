package com.ngtrustLtd.ngtrustBackend.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ngtrustLtd.ngtrustBackend.model.Booking;
import com.ngtrustLtd.ngtrustBackend.model.Client;
import com.ngtrustLtd.ngtrustBackend.model.Return;
import com.ngtrustLtd.ngtrustBackend.repository.BookingItemRepository;
import com.ngtrustLtd.ngtrustBackend.repository.BookingRepository;
import com.ngtrustLtd.ngtrustBackend.repository.ReturnRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BookingItemRepository bookingItemRepository;

    @Autowired
    private ReturnRepository returnRepository;

    public String saveBooking(Booking booking) {
        try {
            if (booking.getCreatedAt() == null) {
                booking.setCreatedAt(new Date());
            }
            if (booking.getStatus() == null) {
                booking.setStatus("PENDING");
            }

            bookingRepository.save(booking);
            return "Booking created successfully";
        } catch (Exception e) {
            return "Error creating booking: " + e.getMessage();
        }
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        try {
            return bookingRepository.findById(id).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public List<Booking> getBookingsByClient(Client client) {
        return bookingRepository.findByClient(client);
    }

    public List<Booking> getBookingsByStatus(String status) {
        return bookingRepository.findByStatus(status);
    }

    public String updateBookingStatus(Long id, String status) {
        try {
            Booking booking = bookingRepository.findById(id).orElse(null);
            if (booking != null) {
                booking.setStatus(status);
                bookingRepository.save(booking);
                return "Booking status updated successfully";
            } else {
                return "Booking not found with ID: " + id;
            }
        } catch (Exception e) {
            return "Error updating booking status: " + e.getMessage();
        }
    }

    public String deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking == null) {
            return "Booking not found with ID: " + id;
        }

        try {
            bookingItemRepository.deleteAll(bookingItemRepository.findByBooking(booking));

            List<Return> linkedReturns = returnRepository.findByBooking(booking);
            for (Return linkedReturn : linkedReturns) {
                linkedReturn.setBooking(null);
            }
            returnRepository.saveAll(linkedReturns);

            bookingRepository.delete(booking);
            return "Booking deleted successfully";
        } catch (Exception e) {
            return "Error deleting booking: " + e.getMessage();
        }
    }

}
