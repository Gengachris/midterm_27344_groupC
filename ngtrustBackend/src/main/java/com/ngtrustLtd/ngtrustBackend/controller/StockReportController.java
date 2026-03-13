package com.ngtrustLtd.ngtrustBackend.controller;

import com.ngtrustLtd.ngtrustBackend.model.StockReport;
import com.ngtrustLtd.ngtrustBackend.service.StockReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stock-reports")
public class StockReportController {

    @Autowired
    private StockReportService stockReportService;

    @PostMapping(value = "/save", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveStockReport(@RequestBody Map<String, Object> stockReportData) {
        try {
            Long employeeId = Long.valueOf(stockReportData.get("employeeId").toString());
            Long productId = Long.valueOf(stockReportData.get("productId").toString());
            Integer quantity = Integer.valueOf(stockReportData.get("quantity").toString());
            String notes = stockReportData.get("notes") != null ? stockReportData.get("notes").toString() : null;

            String result = stockReportService.saveStockReport(employeeId, productId, quantity, notes);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAllStockReports() {
        List<StockReport> stockReports = stockReportService.getAllStockReports();
        if (stockReports != null) {
            return new ResponseEntity<>(stockReports, HttpStatus.OK);
        }
        return new ResponseEntity<>("No stock reports found", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getStockReportById(@PathVariable Long id) {
        StockReport stockReport = stockReportService.getStockReportById(id);
        if (stockReport != null) {
            return new ResponseEntity<>(stockReport, HttpStatus.OK);
        }
        return new ResponseEntity<>("Stock report not found", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/employee/{employeeId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getStockReportsByEmployee(@PathVariable Long employeeId) {
        List<StockReport> stockReports = stockReportService.getStockReportsByEmployee(employeeId);
        if (stockReports != null && !stockReports.isEmpty()) {
            return new ResponseEntity<>(stockReports, HttpStatus.OK);
        }
        return new ResponseEntity<>("No stock reports found for this employee", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/product/{productId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getStockReportsByProduct(@PathVariable Long productId) {
        List<StockReport> stockReports = stockReportService.getStockReportsByProduct(productId);
        if (stockReports != null && !stockReports.isEmpty()) {
            return new ResponseEntity<>(stockReports, HttpStatus.OK);
        }
        return new ResponseEntity<>("No stock reports found for this product", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/comparison", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getStockComparison() {
        List<Map<String, Object>> comparison = stockReportService.getStockComparison();
        if (comparison != null) {
            return new ResponseEntity<>(comparison, HttpStatus.OK);
        }
        return new ResponseEntity<>("Error generating stock comparison", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> deleteStockReport(@PathVariable Long id) {
        String result = stockReportService.deleteStockReport(id);
        if (result.contains("successfully")) {
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
    }
}
