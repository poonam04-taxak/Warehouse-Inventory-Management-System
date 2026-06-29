package com.Warehouse.demo.Repo;

import com.Warehouse.demo.Entity.InventoryItem;
import com.Warehouse.demo.Entity.Product;
import com.Warehouse.demo.Entity.StorageBin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventoryRepo extends JpaRepository<InventoryItem, Long>
{

    Optional<InventoryItem> findByProductAndStorageBin(Product product, StorageBin storageBin);
}
