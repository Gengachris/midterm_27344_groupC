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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ngtrustLtd.ngtrustBackend.model.Client;
import com.ngtrustLtd.ngtrustBackend.model.Location;
import com.ngtrustLtd.ngtrustBackend.service.LocationService;

@RestController
@RequestMapping("/api/locations")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @GetMapping(value = "/province", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getClientsByProvinceName(@RequestParam String name) {
        List<Client> clients = locationService.getClientsByProvinceName(name);

        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<List<Client>>(clients, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("No clients found in province: " + name, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping(value = "/province/code", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getClientsByProvinceCode(@RequestParam String code) {
        List<Client> clients = locationService.getClientsByProvinceCode(code);

        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<List<Client>>(clients, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("No clients found with province code: " + code, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping(value = "/province/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> searchClientsByProvinceNameOrCode(@RequestParam String q) {
        List<Client> clients = locationService.searchClientsByProvinceNameOrCode(q);

        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<List<Client>>(clients, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("No clients found matching: " + q, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping(value = "/save", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveLocation(@RequestBody Location location) {
        String result = locationService.saveLocation(location);

        if (result.equals("Location saved successfully")) {
            return new ResponseEntity<String>(result, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<String>(result, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Location>> getAllLocations() {
        List<Location> locations = locationService.getAllLocations();
        return new ResponseEntity<List<Location>>(locations, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getLocationById(@PathVariable Long id) {
        Location location = locationService.getLocationById(id);

        if (location != null) {
            return new ResponseEntity<Location>(location, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("Location not found with ID: " + id, HttpStatus.NOT_FOUND);
        }
    }

}
