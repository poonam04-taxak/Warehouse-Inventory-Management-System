package com.Warehouse.demo.Repo;

import com.Warehouse.demo.Entity.StorageBin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StorageBinRepo extends JpaRepository<StorageBin, Long> {

    Optional<StorageBin> findByBinCode(String binCode);
}
