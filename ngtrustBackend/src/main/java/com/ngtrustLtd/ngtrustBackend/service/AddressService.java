package com.ngtrustLtd.ngtrustBackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ngtrustLtd.ngtrustBackend.dto.AddressByVillageDTO;
import com.ngtrustLtd.ngtrustBackend.model.Address;
import com.ngtrustLtd.ngtrustBackend.model.Client;
import com.ngtrustLtd.ngtrustBackend.model.Location;
import com.ngtrustLtd.ngtrustBackend.model.LocationType;
import com.ngtrustLtd.ngtrustBackend.repository.AddressRepository;
import com.ngtrustLtd.ngtrustBackend.repository.ClientRepository;
import com.ngtrustLtd.ngtrustBackend.repository.LocationRepository;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private LocationRepository locationRepository;

    public String saveAddressByVillage(AddressByVillageDTO request) {
        try {
            if (request.getClientId() == null) {
                return "Error: clientId is required";
            }

            Client client = clientRepository.findById(request.getClientId()).orElse(null);
            if (client == null) {
                return "Error: Client not found";
            }

            Address existingAddress = addressRepository.findByClient(client);
            if (existingAddress != null) {
                return "Error: Client already has an address. Use update instead.";
            }

            Location village = resolveVillage(request);
            if (village == null) {
                return "Error: Village not found. Provide valid villageId, villageCode, or villageName";
            }

            if (village.getType() != LocationType.VILLAGE) {
                return "Error: Provided location is not a VILLAGE";
            }

            Location cell = village.getParentLocation();
            if (cell == null || cell.getType() != LocationType.CELL) {
                return "Error: Invalid hierarchy. Village must have parent CELL";
            }

            Location sector = cell.getParentLocation();
            if (sector == null || sector.getType() != LocationType.SECTOR) {
                return "Error: Invalid hierarchy. CELL must have parent SECTOR";
            }

            Location district = sector.getParentLocation();
            if (district == null || district.getType() != LocationType.DISTRICT) {
                return "Error: Invalid hierarchy. SECTOR must have parent DISTRICT";
            }

            Location province = district.getParentLocation();
            if (province == null || province.getType() != LocationType.PROVINCE) {
                return "Error: Invalid hierarchy. DISTRICT must have parent PROVINCE";
            }

            Address address = new Address();
            address.setClient(client);
            address.setStreetAddress(request.getStreetAddress());
            address.setLocation(village);

            // Auto-resolve full hierarchy from selected village
            address.setVillage(village.getName());
            address.setCell(cell.getName());
            address.setSector(sector.getName());
            address.setDistrict(district.getName());
            address.setProvince(province.getName());
            address.setProvinceCode(province.getCode());

            addressRepository.save(address);
            return "Address saved successfully";
        } catch (Exception e) {
            return "Error saving address: " + e.getMessage();
        }
    }

    private Location resolveVillage(AddressByVillageDTO request) {
        if (request.getVillageId() != null) {
            return locationRepository.findById(request.getVillageId()).orElse(null);
        }

        if (request.getVillageCode() != null && !request.getVillageCode().isEmpty()) {
            List<Location> byCode = locationRepository.findByTypeAndCode(LocationType.VILLAGE,
                    request.getVillageCode());
            if (!byCode.isEmpty()) {
                return byCode.get(0);
            }
        }

        if (request.getVillageName() != null && !request.getVillageName().isEmpty()) {
            List<Location> byName = locationRepository.findByTypeAndNameIgnoreCase(LocationType.VILLAGE,
                    request.getVillageName());
            if (!byName.isEmpty()) {
                return byName.get(0);
            }
        }

        return null;
    }

    public String saveAddress(Address address) {
        try {
            if (address.getClient() == null || address.getClient().getId() == null) {
                return "Error: Client information is required";
            }

            Client client = clientRepository.findById(address.getClient().getId()).orElse(null);
            if (client == null) {
                return "Error: Client not found";
            }

            Address existingAddress = addressRepository.findByClient(client);
            if (existingAddress != null) {
                return "Error: Client already has an address. Use update instead.";
            }

            if (address.getLocation() == null || address.getLocation().getId() == null) {
                return "Error: location.id is required and must reference a VILLAGE";
            }

            Location village = locationRepository.findById(address.getLocation().getId()).orElse(null);
            if (village == null) {
                return "Error: Village not found";
            }
            if (village.getType() != LocationType.VILLAGE) {
                return "Error: location.id must reference a VILLAGE";
            }

            String hierarchyValidationError = applyHierarchyFromVillage(address, village);
            if (hierarchyValidationError != null) {
                return hierarchyValidationError;
            }

            address.setClient(client);
            address.setLocation(village);

            addressRepository.save(address);
            return "Address saved successfully";
        } catch (Exception e) {
            return "Error saving address: " + e.getMessage();
        }
    }

    private String applyHierarchyFromVillage(Address address, Location village) {
        Location cell = village.getParentLocation();
        if (cell == null || cell.getType() != LocationType.CELL) {
            return "Error: Invalid hierarchy. Village must have parent CELL";
        }

        Location sector = cell.getParentLocation();
        if (sector == null || sector.getType() != LocationType.SECTOR) {
            return "Error: Invalid hierarchy. CELL must have parent SECTOR";
        }

        Location district = sector.getParentLocation();
        if (district == null || district.getType() != LocationType.DISTRICT) {
            return "Error: Invalid hierarchy. SECTOR must have parent DISTRICT";
        }

        Location province = district.getParentLocation();
        if (province == null || province.getType() != LocationType.PROVINCE) {
            return "Error: Invalid hierarchy. DISTRICT must have parent PROVINCE";
        }

        // Always derive hierarchy from village to avoid inconsistent manual input.
        address.setVillage(village.getName());
        address.setCell(cell.getName());
        address.setSector(sector.getName());
        address.setDistrict(district.getName());
        address.setProvince(province.getName());
        address.setProvinceCode(province.getCode());
        return null;
    }

    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    public Address getAddressById(Long id) {
        return addressRepository.findById(id).orElse(null);
    }

}
