package com.ngtrustLtd.ngtrustBackend.controller;

import com.ngtrustLtd.ngtrustBackend.model.Return;
import com.ngtrustLtd.ngtrustBackend.service.ReturnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/returns")
public class ReturnController {

    @Autowired
    private ReturnService returnService;

    @PostMapping(value = "/save", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveReturn(@RequestBody Map<String, Object> returnData) {
        try {
            Long clientId = Long.valueOf(returnData.get("clientId").toString());
            Long productId = Long.valueOf(returnData.get("productId").toString());
            Long bookingId = returnData.get("bookingId") != null ? Long.valueOf(returnData.get("bookingId").toString())
                    : null;
            Integer quantity = Integer.valueOf(returnData.get("quantity").toString());
            java.util.Date returnDate = returnData.get("returnDate") != null
                    ? Date.valueOf(returnData.get("returnDate").toString())
                    : new java.util.Date();
            String notes = returnData.get("notes") != null ? returnData.get("notes").toString() : null;

            String result = returnService.saveReturn(clientId, productId, bookingId, quantity, returnDate, notes);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAllReturns() {
        List<Return> returns = returnService.getAllReturns();
        if (returns != null) {
            return new ResponseEntity<>(returns, HttpStatus.OK);
        }
        return new ResponseEntity<>("No returns found", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getReturnById(@PathVariable Long id) {
        Return returnItem = returnService.getReturnById(id);
        if (returnItem != null) {
            return new ResponseEntity<>(returnItem, HttpStatus.OK);
        }
        return new ResponseEntity<>("Return not found", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/client/{clientId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getReturnsByClient(@PathVariable Long clientId) {
        List<Return> returns = returnService.getReturnsByClient(clientId);
        if (returns != null && !returns.isEmpty()) {
            return new ResponseEntity<>(returns, HttpStatus.OK);
        }
        return new ResponseEntity<>("No returns found for this client", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/product/{productId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getReturnsByProduct(@PathVariable Long productId) {
        List<Return> returns = returnService.getReturnsByProduct(productId);
        if (returns != null && !returns.isEmpty()) {
            return new ResponseEntity<>(returns, HttpStatus.OK);
        }
        return new ResponseEntity<>("No returns found for this product", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> deleteReturn(@PathVariable Long id) {
        String result = returnService.deleteReturn(id);
        if (result.contains("successfully")) {
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
    }
}
