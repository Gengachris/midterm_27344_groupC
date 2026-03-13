package com.ngtrustLtd.ngtrustBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ngtrustLtd.ngtrustBackend.model.Location;
import com.ngtrustLtd.ngtrustBackend.model.LocationType;

import java.util.List;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    List<Location> findByName(String name);

    List<Location> findByNameContainingIgnoreCase(String name);

    List<Location> findByCode(String code);

    List<Location> findByType(LocationType type);

    List<Location> findByTypeAndCode(LocationType type, String code);

    List<Location> findByTypeAndNameIgnoreCase(LocationType type, String name);

    List<Location> findByTypeAndNameContainingIgnoreCase(LocationType type, String name);

    List<Location> findByParentLocation(Location parentLocation);

    List<Location> findByParentLocationAndType(Location parentLocation, LocationType type);
}
