package com.ngtrustLtd.ngtrustBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ngtrustLtd.ngtrustBackend.model.BookingItem;
import com.ngtrustLtd.ngtrustBackend.model.Booking;
import com.ngtrustLtd.ngtrustBackend.model.Product;

import java.util.List;

@Repository
public interface BookingItemRepository extends JpaRepository<BookingItem, Long> {
    List<BookingItem> findByBooking(Booking booking);

    List<BookingItem> findByProduct(Product product);
}
