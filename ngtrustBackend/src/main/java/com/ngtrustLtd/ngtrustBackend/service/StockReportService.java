package com.ngtrustLtd.ngtrustBackend.service;

import com.ngtrustLtd.ngtrustBackend.model.*;
import com.ngtrustLtd.ngtrustBackend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StockReportService {

    @Autowired
    private StockReportRepository stockReportRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProductRepository productRepository;

    public String saveStockReport(Long employeeId, Long productId, Integer quantity, String notes) {
        try {
            Employee employee = employeeRepository.findById(employeeId).orElse(null);
            if (employee == null) {
                return "Employee not found";
            }

            Product product = productRepository.findById(productId).orElse(null);
            if (product == null) {
                return "Product not found";
            }

            StockReport stockReport = new StockReport();
            stockReport.setEmployee(employee);
            stockReport.setProduct(product);
            stockReport.setQuantity(quantity);
            stockReport.setNotes(notes);
            stockReport.setReportedAt(new Date());

            stockReportRepository.save(stockReport);
            return "Stock report submitted successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public List<StockReport> getAllStockReports() {
        try {
            return stockReportRepository.findAll();
        } catch (Exception e) {
            return null;
        }
    }

    public StockReport getStockReportById(Long id) {
        try {
            return stockReportRepository.findById(id).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public List<StockReport> getStockReportsByEmployee(Long employeeId) {
        try {
            Employee employee = employeeRepository.findById(employeeId).orElse(null);
            if (employee == null) {
                return null;
            }
            return stockReportRepository.findByEmployee(employee);
        } catch (Exception e) {
            return null;
        }
    }

    public List<StockReport> getStockReportsByProduct(Long productId) {
        try {
            Product product = productRepository.findById(productId).orElse(null);
            if (product == null) {
                return null;
            }
            return stockReportRepository.findByProduct(product);
        } catch (Exception e) {
            return null;
        }
    }

    public List<Map<String, Object>> getStockComparison() {
        try {
            List<Product> products = productRepository.findAll();
            List<Map<String, Object>> comparisonList = new ArrayList<Map<String, Object>>();

            for (Product product : products) {
                List<StockReport> reports = stockReportRepository.findByProduct(product);

                if (reports != null && !reports.isEmpty()) {
                    // Sort by reportedAt descending
                    Collections.sort(reports, new Comparator<StockReport>() {
                        public int compare(StockReport r1, StockReport r2) {
                            return r2.getReportedAt().compareTo(r1.getReportedAt());
                        }
                    });

                    StockReport currentReport = reports.get(0);
                    StockReport previousReport = reports.size() > 1 ? reports.get(1) : null;

                    Map<String, Object> comparison = new HashMap<String, Object>();
                    comparison.put("productName", product.getName());
                    comparison.put("currentEmployee", currentReport.getEmployee().getName());
                    comparison.put("currentQuantity", currentReport.getQuantity());
                    comparison.put("currentReportTime", currentReport.getReportedAt());

                    if (previousReport != null) {
                        comparison.put("previousEmployee", previousReport.getEmployee().getName());
                        comparison.put("previousQuantity", previousReport.getQuantity());
                        comparison.put("difference", currentReport.getQuantity() - previousReport.getQuantity());
                    } else {
                        comparison.put("previousEmployee", "-");
                        comparison.put("previousQuantity", "-");
                        comparison.put("difference", "-");
                    }

                    comparisonList.add(comparison);
                }
            }

            return comparisonList;
        } catch (Exception e) {
            return null;
        }
    }

    public String deleteStockReport(Long id) {
        try {
            StockReport stockReport = stockReportRepository.findById(id).orElse(null);
            if (stockReport == null) {
                return "Stock report not found";
            }
            stockReportRepository.delete(stockReport);
            return "Stock report deleted successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
