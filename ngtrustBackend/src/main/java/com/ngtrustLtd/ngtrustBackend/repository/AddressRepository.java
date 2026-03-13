package com.ngtrustLtd.ngtrustBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ngtrustLtd.ngtrustBackend.model.Address;
import com.ngtrustLtd.ngtrustBackend.model.Client;
import com.ngtrustLtd.ngtrustBackend.model.Location;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
    Address findByClient(Client client);

    List<Address> findByProvince(String province);

    List<Address> findByProvinceCode(String provinceCode);

    List<Address> findByProvinceContainingIgnoreCaseOrProvinceCodeContainingIgnoreCase(String province,
            String provinceCode);

    List<Address> findByLocation(Location location);

    List<Address> findByDistrict(String district);

    List<Address> findByDistrictContainingIgnoreCase(String district);

    List<Address> findBySector(String sector);

    List<Address> findBySectorContainingIgnoreCase(String sector);

    List<Address> findByCell(String cell);

    List<Address> findByCellContainingIgnoreCase(String cell);

    List<Address> findByVillage(String village);

    List<Address> findByVillageContainingIgnoreCase(String village);
}
