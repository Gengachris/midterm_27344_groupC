package com.ngtrustLtd.ngtrustBackend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ngtrustLtd.ngtrustBackend.model.Address;
import com.ngtrustLtd.ngtrustBackend.model.Client;
import com.ngtrustLtd.ngtrustBackend.model.Location;
import com.ngtrustLtd.ngtrustBackend.repository.AddressRepository;
import com.ngtrustLtd.ngtrustBackend.repository.LocationRepository;

@Service
public class LocationService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private LocationRepository locationRepository;

    public List<Client> getClientsByProvinceName(String provinceName) {
        try {
            List<Address> addresses = addressRepository.findByProvince(provinceName);
            List<Client> clients = new ArrayList<Client>();

            for (int i = 0; i < addresses.size(); i++) {
                Address address = addresses.get(i);
                if (address.getClient() != null) {
                    clients.add(address.getClient());
                }
            }

            return clients;
        } catch (Exception e) {
            return null;
        }
    }

    public List<Client> getClientsByProvinceCode(String provinceCode) {
        try {
            List<Address> addresses = addressRepository.findByProvinceCode(provinceCode);
            List<Client> clients = new ArrayList<Client>();

            for (int i = 0; i < addresses.size(); i++) {
                Address address = addresses.get(i);
                if (address.getClient() != null) {
                    clients.add(address.getClient());
                }
            }

            return clients;
        } catch (Exception e) {
            return null;
        }
    }

    public List<Client> searchClientsByProvinceNameOrCode(String query) {
        try {
            List<Address> addresses = addressRepository
                    .findByProvinceContainingIgnoreCaseOrProvinceCodeContainingIgnoreCase(query, query);

            List<Client> clients = new ArrayList<Client>();

            for (int i = 0; i < addresses.size(); i++) {
                Address address = addresses.get(i);
                if (address.getClient() != null && !clients.contains(address.getClient())) {
                    clients.add(address.getClient());
                }
            }

            return clients;
        } catch (Exception e) {
            return null;
        }
    }

    public String saveLocation(Location location) {
        try {
            // Check if location with the same code already exists
            if (location.getCode() != null && !location.getCode().isEmpty()) {
                List<Location> existingLocations = locationRepository.findByCode(location.getCode());
                if (!existingLocations.isEmpty()) {
                    return "Location with code " + location.getCode() + " already exists";
                }
            }

            locationRepository.save(location);
            return "Location saved successfully";
        } catch (Exception e) {
            return "Error saving location: " + e.getMessage();
        }
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public Location getLocationById(Long id) {
        return locationRepository.findById(id).orElse(null);
    }

}
