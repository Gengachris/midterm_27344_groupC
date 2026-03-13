package com.ngtrustLtd.ngtrustBackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ngtrustLtd.ngtrustBackend.model.Address;
import com.ngtrustLtd.ngtrustBackend.repository.AddressRepository;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    public String saveAddress(Address address) {
        try {
            // Validate that client exists
            if (address.getClient() == null || address.getClient().getId() == null) {
                return "Error: Client information is required";
            }

            // Check if client already has an address (One-to-One enforcement)
            Address existingAddress = addressRepository.findByClient(address.getClient());
            if (existingAddress != null) {
                return "Error: Client already has an address. Use update instead.";
            }

            addressRepository.save(address);
            return "Address saved successfully";
        } catch (Exception e) {
            return "Error saving address: " + e.getMessage();
        }
    }

    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    public Address getAddressById(Long id) {
        return addressRepository.findById(id).orElse(null);
    }

}
