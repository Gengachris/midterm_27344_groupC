package com.ngtrustLtd.ngtrustBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ngtrustLtd.ngtrustBackend.model.Return;
import com.ngtrustLtd.ngtrustBackend.model.Booking;
import com.ngtrustLtd.ngtrustBackend.model.Client;
import com.ngtrustLtd.ngtrustBackend.model.Product;

import java.util.Date;
import java.util.List;

@Repository
public interface ReturnRepository extends JpaRepository<Return, Long> {
    List<Return> findByClient(Client client);

    List<Return> findByBooking(Booking booking);

    List<Return> findByProduct(Product product);

    List<Return> findByReturnDate(Date returnDate);

    List<Return> findByReturnDateBetween(Date startDate, Date endDate);
}
