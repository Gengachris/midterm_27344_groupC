package com.ngtrustLtd.ngtrustBackend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ngtrustLtd.ngtrustBackend.model.Address;
import com.ngtrustLtd.ngtrustBackend.model.Client;
import com.ngtrustLtd.ngtrustBackend.model.Location;
import com.ngtrustLtd.ngtrustBackend.model.LocationType;
import com.ngtrustLtd.ngtrustBackend.repository.AddressRepository;
import com.ngtrustLtd.ngtrustBackend.repository.LocationRepository;

@Service
public class LocationService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private LocationRepository locationRepository;

    // helpers

    private List<Client> clientsFromAddresses(List<Address> addresses) {
        List<Client> clients = new ArrayList<>();
        for (Address address : addresses) {
            if (address.getClient() != null && !clients.contains(address.getClient())) {
                clients.add(address.getClient());
            }
        }
        return clients;
    }

    // province

    public List<Client> getClientsByProvinceName(String provinceName) {
        try {
            return clientsFromAddresses(addressRepository.findByProvince(provinceName));
        } catch (Exception e) {
            return null;
        }
    }

    public List<Client> getClientsByProvinceCode(String provinceCode) {
        try {
            return clientsFromAddresses(addressRepository.findByProvinceCode(provinceCode));
        } catch (Exception e) {
            return null;
        }
    }

    public List<Client> searchClientsByProvinceNameOrCode(String query) {
        try {
            return clientsFromAddresses(
                    addressRepository.findByProvinceContainingIgnoreCaseOrProvinceCodeContainingIgnoreCase(query,
                            query));
        } catch (Exception e) {
            return null;
        }
    }

    // district

    public List<Client> getClientsByDistrict(String district) {
        try {
            return clientsFromAddresses(addressRepository.findByDistrict(district));
        } catch (Exception e) {
            return null;
        }
    }

    public List<Client> searchClientsByDistrict(String query) {
        try {
            return clientsFromAddresses(addressRepository.findByDistrictContainingIgnoreCase(query));
        } catch (Exception e) {
            return null;
        }
    }

    // sector

    public List<Client> getClientsBySector(String sector) {
        try {
            return clientsFromAddresses(addressRepository.findBySector(sector));
        } catch (Exception e) {
            return null;
        }
    }

    public List<Client> searchClientsBySector(String query) {
        try {
            return clientsFromAddresses(addressRepository.findBySectorContainingIgnoreCase(query));
        } catch (Exception e) {
            return null;
        }
    }

    // cell

    public List<Client> getClientsByCell(String cell) {
        try {
            return clientsFromAddresses(addressRepository.findByCell(cell));
        } catch (Exception e) {
            return null;
        }
    }

    public List<Client> searchClientsByCell(String query) {
        try {
            return clientsFromAddresses(addressRepository.findByCellContainingIgnoreCase(query));
        } catch (Exception e) {
            return null;
        }
    }

    // village

    public List<Client> getClientsByVillage(String village) {
        try {
            return clientsFromAddresses(addressRepository.findByVillage(village));
        } catch (Exception e) {
            return null;
        }
    }

    public List<Client> searchClientsByVillage(String query) {
        try {
            return clientsFromAddresses(addressRepository.findByVillageContainingIgnoreCase(query));
        } catch (Exception e) {
            return null;
        }
    }

    // location tree

    public List<Location> getLocationsByType(LocationType type) {
        return locationRepository.findByType(type);
    }

    public List<Location> searchLocationsByType(LocationType type, String name) {
        return locationRepository.findByTypeAndNameContainingIgnoreCase(type, name);
    }

    public List<Location> getChildLocations(Long parentId) {
        Location parent = locationRepository.findById(parentId).orElse(null);
        if (parent == null) {
            return new ArrayList<>();
        }
        return locationRepository.findByParentLocation(parent);
    }

    public List<Location> getChildLocationsByType(Long parentId, LocationType type) {
        Location parent = locationRepository.findById(parentId).orElse(null);
        if (parent == null) {
            return new ArrayList<>();
        }
        return locationRepository.findByParentLocationAndType(parent, type);
    }

    public String saveLocation(Location location) {
        try {
            if (location.getType() == null) {
                return "Location type is required (PROVINCE, DISTRICT, SECTOR, CELL, VILLAGE)";
            }

            // Provinces must not have a parent; all other levels must have one
            if (location.getType() == LocationType.PROVINCE && location.getParentLocation() != null) {
                return "A PROVINCE must not have a parent location";
            }
            if (location.getType() != LocationType.PROVINCE && location.getParentLocation() == null) {
                return "A " + location.getType() + " must have a parent location";
            }

            // Validate parent type matches expected hierarchy
            if (location.getParentLocation() != null) {
                Location parent = locationRepository.findById(location.getParentLocation().getId()).orElse(null);
                if (parent == null) {
                    return "Parent location not found";
                }
                LocationType expectedParentType = expectedParentType(location.getType());
                if (parent.getType() != expectedParentType) {
                    return "A " + location.getType() + " must have a parent of type " + expectedParentType
                            + ", but got " + parent.getType();
                }
                location.setParentLocation(parent);
            }

            // Prevent duplicate code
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

    private LocationType expectedParentType(LocationType type) {
        switch (type) {
            case DISTRICT:
                return LocationType.PROVINCE;
            case SECTOR:
                return LocationType.DISTRICT;
            case CELL:
                return LocationType.SECTOR;
            case VILLAGE:
                return LocationType.CELL;
            default:
                return null;
        }
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public Location getLocationById(Long id) {
        return locationRepository.findById(id).orElse(null);
    }

}
