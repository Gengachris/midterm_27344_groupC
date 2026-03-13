package com.ngtrustLtd.ngtrustBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ngtrustLtd.ngtrustBackend.model.StockReport;
import com.ngtrustLtd.ngtrustBackend.model.Employee;
import com.ngtrustLtd.ngtrustBackend.model.Product;

import java.util.List;

@Repository
public interface StockReportRepository extends JpaRepository<StockReport, Long> {
    List<StockReport> findByEmployee(Employee employee);

    List<StockReport> findByProduct(Product product);

    List<StockReport> findByProductAndEmployee(Product product, Employee employee);
}
