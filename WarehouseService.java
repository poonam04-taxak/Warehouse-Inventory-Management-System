package com.Warehouse.demo.Service;


import com.Warehouse.demo.dto.WarehouseRequest;
import jakarta.validation.Valid;

import java.util.List;

public interface WarehouseService {

    WarehouseResponse createWarehouse(WarehouseRequest request);

    WarehouseResponse getWarehouseById(Long id);

    List<WarehouseResponse> getAllWarehouses();

    WarehouseResponse updateWarehouse(Long id,
                                      @Valid WarehouseRequest request);

    void deleteWarehouse(Long id);

}