package com.ngtrustLtd.ngtrustBackend.controller;

import com.ngtrustLtd.ngtrustBackend.model.MissingItem;
import com.ngtrustLtd.ngtrustBackend.service.MissingItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/missing-items")
public class MissingItemController {

    @Autowired
    private MissingItemService missingItemService;

    @PostMapping(value = "/save", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveMissingItem(@RequestBody Map<String, Object> missingItemData) {
        try {
            Long productId = Long.valueOf(missingItemData.get("productId").toString());
            Long clientId = missingItemData.get("clientId") != null
                    ? Long.valueOf(missingItemData.get("clientId").toString())
                    : null;
            Integer quantity = Integer.valueOf(missingItemData.get("quantity").toString());
            String notes = missingItemData.get("notes") != null ? missingItemData.get("notes").toString() : null;

            String result = missingItemService.saveMissingItem(productId, clientId, quantity, notes);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAllMissingItems() {
        List<MissingItem> missingItems = missingItemService.getAllMissingItems();
        if (missingItems != null) {
            return new ResponseEntity<>(missingItems, HttpStatus.OK);
        }
        return new ResponseEntity<>("No missing items found", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getMissingItemById(@PathVariable Long id) {
        MissingItem missingItem = missingItemService.getMissingItemById(id);
        if (missingItem != null) {
            return new ResponseEntity<>(missingItem, HttpStatus.OK);
        }
        return new ResponseEntity<>("Missing item not found", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/product/{productId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getMissingItemsByProduct(@PathVariable Long productId) {
        List<MissingItem> missingItems = missingItemService.getMissingItemsByProduct(productId);
        if (missingItems != null && !missingItems.isEmpty()) {
            return new ResponseEntity<>(missingItems, HttpStatus.OK);
        }
        return new ResponseEntity<>("No missing items found for this product", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/client/{clientId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getMissingItemsByClient(@PathVariable Long clientId) {
        List<MissingItem> missingItems = missingItemService.getMissingItemsByClient(clientId);
        if (missingItems != null && !missingItems.isEmpty()) {
            return new ResponseEntity<>(missingItems, HttpStatus.OK);
        }
        return new ResponseEntity<>("No missing items found for this client", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> deleteMissingItem(@PathVariable Long id) {
        String result = missingItemService.deleteMissingItem(id);
        if (result.contains("successfully")) {
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
    }
}
