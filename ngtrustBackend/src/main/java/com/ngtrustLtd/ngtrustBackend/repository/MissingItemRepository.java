package com.ngtrustLtd.ngtrustBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ngtrustLtd.ngtrustBackend.model.MissingItem;
import com.ngtrustLtd.ngtrustBackend.model.Product;
import com.ngtrustLtd.ngtrustBackend.model.Client;

import java.util.List;

@Repository
public interface MissingItemRepository extends JpaRepository<MissingItem, Long> {
    List<MissingItem> findByProduct(Product product);

    List<MissingItem> findByClient(Client client);
}
