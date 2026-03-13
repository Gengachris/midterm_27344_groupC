package com.ngtrustLtd.ngtrustBackend.service;

import java.util.List;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ngtrustLtd.ngtrustBackend.model.Address;
import com.ngtrustLtd.ngtrustBackend.model.Booking;
import com.ngtrustLtd.ngtrustBackend.model.Client;
import com.ngtrustLtd.ngtrustBackend.repository.AddressRepository;
import com.ngtrustLtd.ngtrustBackend.repository.BookingItemRepository;
import com.ngtrustLtd.ngtrustBackend.repository.BookingRepository;
import com.ngtrustLtd.ngtrustBackend.repository.ClientRepository;
import com.ngtrustLtd.ngtrustBackend.repository.MissingItemRepository;
import com.ngtrustLtd.ngtrustBackend.repository.ReturnRepository;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BookingItemRepository bookingItemRepository;

    @Autowired
    private ReturnRepository returnRepository;

    @Autowired
    private MissingItemRepository missingItemRepository;

    public String registerClient(Client client) {
        try {
            // Validate personal ID (must be 16 characters)
            if (client.getPersonalId() == null || client.getPersonalId().length() != 16) {
                return "Error: Personal ID must be exactly 16 characters";
            }

            // Validate phone number (Rwandan format: +25078XXXXXXX or +25079XXXXXXX)
            if (client.getPhone() != null) {
                Pattern phonePattern = Pattern.compile("^\\+2507[89]\\d{7}$");
                if (!phonePattern.matcher(client.getPhone()).matches()) {
                    return "Error: Please enter a valid Rwandan phone number starting with +25078 or +25079 followed by 7 digits (total 13 characters)";
                }
            }

            // Validate password (minimum 6 characters)
            if (client.getPasswordHash() == null || client.getPasswordHash().length() < 6) {
                return "Error: Password should be at least 6 characters long";
            }

            if (clientRepository.existsByEmail(client.getEmail())) {
                return "Error: Email already exists";
            }

            if (clientRepository.existsByPersonalId(client.getPersonalId())) {
                return "Error: Personal ID already exists";
            }

            // In production: Hash password using BCrypt before saving
            // client.setPasswordHash(BCryptEncoder.encode(client.getPasswordHash()));

            clientRepository.save(client);
            return "Client registered successfully";
        } catch (Exception e) {
            return "Error registering client: " + e.getMessage();
        }
    }

    public Client login(String email, String password) {
        try {
            Client client = clientRepository.findByEmail(email);
            if (client != null) {
                // In production: Verify password using BCrypt
                // if (BCryptEncoder.matches(password, client.getPasswordHash()))
                if (client.getPasswordHash().equals(password)) {
                    return client;
                } else {
                    return null;
                }
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Page<Client> getAllClientsPaginated(Pageable pageable) {
        return clientRepository.findAll(pageable);
    }

    public Client getClientById(Long id) {
        try {
            return clientRepository.findById(id).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public Client getClientByEmail(String email) {
        return clientRepository.findByEmail(email);
    }

    public String updateClient(Long id, Client updatedClient) {
        try {
            Client client = clientRepository.findById(id).orElse(null);
            if (client != null) {
                client.setFullName(updatedClient.getFullName());
                client.setPhone(updatedClient.getPhone());
                client.setWorkplace(updatedClient.getWorkplace());

                clientRepository.save(client);
                return "Client updated successfully";
            } else {
                return "Client not found with ID: " + id;
            }
        } catch (Exception e) {
            return "Error updating client: " + e.getMessage();
        }
    }

    public String deleteClient(Long id) {
        Client client = clientRepository.findById(id).orElse(null);
        if (client == null) {
            return "Client not found with ID: " + id;
        }
        try {
            // 1. Delete booking_items for each booking of this client
            List<Booking> bookings = bookingRepository.findByClient(client);
            for (Booking booking : bookings) {
                bookingItemRepository.deleteAll(bookingItemRepository.findByBooking(booking));
            }
            // 2. Delete bookings
            bookingRepository.deleteAll(bookings);
            // 3. Delete returns
            returnRepository.deleteAll(returnRepository.findByClient(client));
            // 4. Delete missing items
            missingItemRepository.deleteAll(missingItemRepository.findByClient(client));
            // 5. Delete address
            Address address = addressRepository.findByClient(client);
            if (address != null) {
                addressRepository.delete(address);
            }
            // 6. Delete client
            clientRepository.delete(client);
            return "Client deleted successfully";
        } catch (Exception e) {
            return "Error deleting client: " + e.getMessage();
        }
    }

}
