package com.ngtrustLtd.ngtrustBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ngtrustLtd.ngtrustBackend.model.Location;

import java.util.List;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    List<Location> findByName(String name);

    List<Location> findByCode(String code);

    List<Location> findByType(String type);

    List<Location> findByParentLocation(Location parentLocation);
}
