package com.ngtrustLtd.ngtrustBackend.service;

import com.ngtrustLtd.ngtrustBackend.model.*;
import com.ngtrustLtd.ngtrustBackend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MissingItemService {

    @Autowired
    private MissingItemRepository missingItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ClientRepository clientRepository;

    public String saveMissingItem(Long productId, Long clientId, Integer quantity, String notes) {
        try {
            Product product = productRepository.findById(productId).orElse(null);
            if (product == null) {
                return "Product not found";
            }

            Client client = null;
            if (clientId != null) {
                client = clientRepository.findById(clientId).orElse(null);
            }

            MissingItem missingItem = new MissingItem();
            missingItem.setProduct(product);
            missingItem.setClient(client);
            missingItem.setQuantity(quantity);
            missingItem.setNotes(notes);
            missingItem.setReportedAt(new Date());

            missingItemRepository.save(missingItem);
            return "Missing item report submitted successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public List<MissingItem> getAllMissingItems() {
        try {
            return missingItemRepository.findAll();
        } catch (Exception e) {
            return null;
        }
    }

    public MissingItem getMissingItemById(Long id) {
        try {
            return missingItemRepository.findById(id).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public List<MissingItem> getMissingItemsByProduct(Long productId) {
        try {
            Product product = productRepository.findById(productId).orElse(null);
            if (product == null) {
                return null;
            }
            return missingItemRepository.findByProduct(product);
        } catch (Exception e) {
            return null;
        }
    }

    public List<MissingItem> getMissingItemsByClient(Long clientId) {
        try {
            Client client = clientRepository.findById(clientId).orElse(null);
            if (client == null) {
                return null;
            }
            return missingItemRepository.findByClient(client);
        } catch (Exception e) {
            return null;
        }
    }

    public String deleteMissingItem(Long id) {
        try {
            MissingItem missingItem = missingItemRepository.findById(id).orElse(null);
            if (missingItem == null) {
                return "Missing item not found";
            }
            missingItemRepository.delete(missingItem);
            return "Missing item deleted successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
