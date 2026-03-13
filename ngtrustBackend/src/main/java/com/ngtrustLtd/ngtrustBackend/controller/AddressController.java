package com.ngtrustLtd.ngtrustBackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngtrustLtd.ngtrustBackend.dto.AddressByVillageDTO;
import com.ngtrustLtd.ngtrustBackend.model.Address;
import com.ngtrustLtd.ngtrustBackend.service.AddressService;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @PostMapping(value = "/save", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveAddress(@RequestBody Address address) {
        String result = addressService.saveAddress(address);

        if (result.equals("Address saved successfully")) {
            return new ResponseEntity<String>(result, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<String>(result, HttpStatus.CONFLICT);
        }
    }

    @PostMapping(value = "/save-by-village", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveAddressByVillage(@RequestBody AddressByVillageDTO request) {
        String result = addressService.saveAddressByVillage(request);

        if (result.equals("Address saved successfully")) {
            return new ResponseEntity<String>(result, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<String>(result, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Address>> getAllAddresses() {
        List<Address> addresses = addressService.getAllAddresses();
        return new ResponseEntity<List<Address>>(addresses, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAddressById(@PathVariable Long id) {
        Address address = addressService.getAddressById(id);

        if (address != null) {
            return new ResponseEntity<Address>(address, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("Address not found with ID: " + id, HttpStatus.NOT_FOUND);
        }
    }

}
