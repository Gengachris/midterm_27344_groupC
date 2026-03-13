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
import com.ngtrustLtd.ngtrustBackend.model.LocationType;
import com.ngtrustLtd.ngtrustBackend.service.LocationService;

@RestController
@RequestMapping("/api/locations")
public class LocationController {

    @Autowired
    private LocationService locationService;

    // ─── save / list / get
    

    @PostMapping(value = "/save", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveLocation(@RequestBody Location location) {
        String result = locationService.saveLocation(location);
        if (result.equals("Location saved successfully")) {
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(result, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Location>> getAllLocations() {
        return new ResponseEntity<>(locationService.getAllLocations(), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getLocationById(@PathVariable Long id) {
        Location location = locationService.getLocationById(id);
        if (location != null) {
            return new ResponseEntity<>(location, HttpStatus.OK);
        }
        return new ResponseEntity<>("Location not found with ID: " + id, HttpStatus.NOT_FOUND);
    }

    // ─── hierarchy tree navigation
    
    @GetMapping(value = "/type/{type}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getLocationsByType(@PathVariable String type) {
        try {
            LocationType locationType = LocationType.valueOf(type.toUpperCase());
            List<Location> locations = locationService.getLocationsByType(locationType);
            if (locations != null && !locations.isEmpty()) {
                return new ResponseEntity<>(locations, HttpStatus.OK);
            }
            return new ResponseEntity<>("No locations found of type: " + type, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(
                    "Invalid location type. Valid values: PROVINCE, DISTRICT, SECTOR, CELL, VILLAGE",
                    HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * GET /api/locations/type/{type}/search?name=
     * Search locations by type and partial name
     */
    @GetMapping(value = "/type/{type}/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> searchLocationsByType(@PathVariable String type, @RequestParam String name) {
        try {
            LocationType locationType = LocationType.valueOf(type.toUpperCase());
            List<Location> locations = locationService.searchLocationsByType(locationType, name);
            if (locations != null && !locations.isEmpty()) {
                return new ResponseEntity<>(locations, HttpStatus.OK);
            }
            return new ResponseEntity<>("No " + type + " found matching: " + name, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(
                    "Invalid location type. Valid values: PROVINCE, DISTRICT, SECTOR, CELL, VILLAGE",
                    HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * GET /api/locations/{id}/children
     * Returns all direct children of a location (e.g. all districts under a
     * province)
     */
    @GetMapping(value = "/{id}/children", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getChildLocations(@PathVariable Long id) {
        List<Location> children = locationService.getChildLocations(id);
        if (children != null && !children.isEmpty()) {
            return new ResponseEntity<>(children, HttpStatus.OK);
        }
        return new ResponseEntity<>("No children found for location ID: " + id, HttpStatus.NOT_FOUND);
    }

    /**
     * GET /api/locations/{id}/children/{type}
     */
    @GetMapping(value = "/{id}/children/{type}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getChildLocationsByType(@PathVariable Long id, @PathVariable String type) {
        try {
            LocationType locationType = LocationType.valueOf(type.toUpperCase());
            List<Location> children = locationService.getChildLocationsByType(id, locationType);
            if (children != null && !children.isEmpty()) {
                return new ResponseEntity<>(children, HttpStatus.OK);
            }
            return new ResponseEntity<>("No " + type + " found under location ID: " + id, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(
                    "Invalid location type. Valid values: PROVINCE, DISTRICT, SECTOR, CELL, VILLAGE",
                    HttpStatus.BAD_REQUEST);
        }
    }

    // province
   

    @GetMapping(value = "/province", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getClientsByProvinceName(@RequestParam String name) {
        List<Client> clients = locationService.getClientsByProvinceName(name);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found in province: " + name, HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/province/code", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getClientsByProvinceCode(@RequestParam String code) {
        List<Client> clients = locationService.getClientsByProvinceCode(code);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found with province code: " + code, HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/province/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> searchClientsByProvinceNameOrCode(@RequestParam String q) {
        List<Client> clients = locationService.searchClientsByProvinceNameOrCode(q);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found matching: " + q, HttpStatus.NOT_FOUND);
    }

    // district
    

    @GetMapping(value = "/district", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getClientsByDistrict(@RequestParam String name) {
        List<Client> clients = locationService.getClientsByDistrict(name);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found in district: " + name, HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/district/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> searchClientsByDistrict(@RequestParam String q) {
        List<Client> clients = locationService.searchClientsByDistrict(q);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found in district matching: " + q, HttpStatus.NOT_FOUND);
    }

    //sector


    @GetMapping(value = "/sector", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getClientsBySector(@RequestParam String name) {
        List<Client> clients = locationService.getClientsBySector(name);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found in sector: " + name, HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/sector/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> searchClientsBySector(@RequestParam String q) {
        List<Client> clients = locationService.searchClientsBySector(q);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found in sector matching: " + q, HttpStatus.NOT_FOUND);
    }

    // cell
    

    @GetMapping(value = "/cell", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getClientsByCell(@RequestParam String name) {
        List<Client> clients = locationService.getClientsByCell(name);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found in cell: " + name, HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/cell/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> searchClientsByCell(@RequestParam String q) {
        List<Client> clients = locationService.searchClientsByCell(q);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found in cell matching: " + q, HttpStatus.NOT_FOUND);
    }

    // village


    @GetMapping(value = "/village", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getClientsByVillage(@RequestParam String name) {
        List<Client> clients = locationService.getClientsByVillage(name);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found in village: " + name, HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/village/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> searchClientsByVillage(@RequestParam String q) {
        List<Client> clients = locationService.searchClientsByVillage(q);
        if (clients != null && !clients.isEmpty()) {
            return new ResponseEntity<>(clients, HttpStatus.OK);
        }
        return new ResponseEntity<>("No clients found in village matching: " + q, HttpStatus.NOT_FOUND);
    }

}
