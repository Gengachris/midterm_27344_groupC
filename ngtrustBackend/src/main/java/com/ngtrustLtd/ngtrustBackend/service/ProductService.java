package com.ngtrustLtd.ngtrustBackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ngtrustLtd.ngtrustBackend.model.Product;
import com.ngtrustLtd.ngtrustBackend.repository.BookingItemRepository;
import com.ngtrustLtd.ngtrustBackend.repository.MissingItemRepository;
import com.ngtrustLtd.ngtrustBackend.repository.ProductRepository;
import com.ngtrustLtd.ngtrustBackend.repository.ReturnRepository;
import com.ngtrustLtd.ngtrustBackend.repository.StockReportRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private BookingItemRepository bookingItemRepository;

    @Autowired
    private ReturnRepository returnRepository;

    @Autowired
    private MissingItemRepository missingItemRepository;

    @Autowired
    private StockReportRepository stockReportRepository;

    public String saveProduct(Product product) {
        try {
            productRepository.save(product);
            return "Product saved successfully";
        } catch (Exception e) {
            return "Error saving product: " + e.getMessage();
        }
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Page<Product> getAllProductsPaginated(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public Product getProductById(Long id) {
        try {
            Product product = productRepository.findById(id).orElse(null);
            return product;
        } catch (Exception e) {
            return null;
        }
    }

    public List<Product> searchByCategory(String category) {
        List<Product> products = productRepository.findByCategory(category);
        if (products != null && !products.isEmpty()) {
            return products;
        } else {
            return null;
        }
    }

    public List<Product> searchByPriceRange(Double minPrice, Double maxPrice) {
        List<Product> products = productRepository.findByPriceBetween(minPrice, maxPrice);
        if (products != null && !products.isEmpty()) {
            return products;
        } else {
            return null;
        }
    }

    public String updateProduct(Long id, Product updatedProduct) {
        try {
            Product product = productRepository.findById(id).orElse(null);
            if (product != null) {
                product.setName(updatedProduct.getName());
                product.setDescription(updatedProduct.getDescription());
                product.setPrice(updatedProduct.getPrice());
                product.setCategory(updatedProduct.getCategory());

                productRepository.save(product);
                return "Product updated successfully";
            } else {
                return "Product not found with ID: " + id;
            }
        } catch (Exception e) {
            return "Error updating product: " + e.getMessage();
        }
    }

    public String deleteProduct(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return "Product not found with ID: " + id;
        }

        try {
            bookingItemRepository.deleteAll(bookingItemRepository.findByProduct(product));
            returnRepository.deleteAll(returnRepository.findByProduct(product));
            missingItemRepository.deleteAll(missingItemRepository.findByProduct(product));
            stockReportRepository.deleteAll(stockReportRepository.findByProduct(product));

            productRepository.delete(product);
            return "Product deleted successfully";
        } catch (Exception e) {
            return "Error deleting product: " + e.getMessage();
        }
    }

}
