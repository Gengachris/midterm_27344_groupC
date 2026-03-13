package com.ngtrustLtd.ngtrustBackend.service;

import com.ngtrustLtd.ngtrustBackend.model.*;
import com.ngtrustLtd.ngtrustBackend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ReturnService {

    @Autowired
    private ReturnRepository returnRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private BookingRepository bookingRepository;

    public String saveReturn(Long clientId, Long productId, Long bookingId, Integer quantity, Date returnDate, String notes) {
        try {
            Client client = clientRepository.findById(clientId).orElse(null);
            if (client == null) {
                return "Client not found";
            }

            Product product = productRepository.findById(productId).orElse(null);
            if (product == null) {
                return "Product not found";
            }

            Booking booking = null;
            if (bookingId != null) {
                booking = bookingRepository.findById(bookingId).orElse(null);
            }

            Return returnItem = new Return();
            returnItem.setClient(client);
            returnItem.setProduct(product);
            returnItem.setBooking(booking);
            returnItem.setQuantity(quantity);
            returnItem.setReturnDate(returnDate != null ? returnDate : new Date());
            returnItem.setNotes(notes);
            returnItem.setCreatedAt(new Date());

            returnRepository.save(returnItem);
            return "Return submitted successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public List<Return> getAllReturns() {
        try {
            return returnRepository.findAll();
        } catch (Exception e) {
            return null;
        }
    }

    public Return getReturnById(Long id) {
        try {
            return returnRepository.findById(id).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public List<Return> getReturnsByClient(Long clientId) {
        try {
            Client client = clientRepository.findById(clientId).orElse(null);
            if (client == null) {
                return null;
            }
            return returnRepository.findByClient(client);
        } catch (Exception e) {
            return null;
        }
    }

    public List<Return> getReturnsByProduct(Long productId) {
        try {
            Product product = productRepository.findById(productId).orElse(null);
            if (product == null) {
                return null;
            }
            return returnRepository.findByProduct(product);
        } catch (Exception e) {
            return null;
        }
    }

    public List<Return> getReturnsByDateRange(Date startDate, Date endDate) {
        try {
            return returnRepository.findByReturnDateBetween(startDate, endDate);
        } catch (Exception e) {
            return null;
        }
    }

    public String deleteReturn(Long id) {
        try {
            Return returnItem = returnRepository.findById(id).orElse(null);
            if (returnItem == null) {
                return "Return not found";
            }
            returnRepository.delete(returnItem);
            return "Return deleted successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
