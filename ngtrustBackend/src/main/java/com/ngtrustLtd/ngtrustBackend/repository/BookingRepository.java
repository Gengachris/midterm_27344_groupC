package com.ngtrustLtd.ngtrustBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ngtrustLtd.ngtrustBackend.model.Booking;
import com.ngtrustLtd.ngtrustBackend.model.Client;

import java.util.Date;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByClient(Client client);

    List<Booking> findByStatus(String status);

    List<Booking> findByBookingDate(Date bookingDate);

    List<Booking> findByBookingDateBetween(Date startDate, Date endDate);
}
