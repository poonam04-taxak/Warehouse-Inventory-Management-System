package com.Warehouse.demo.Controller;


import com.Warehouse.demo.Service.WarehouseService;
import com.Warehouse.demo.dto.WarehouseRequest;
import com.Warehouse.demo.dto.WarehouseResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @PostMapping
    public ResponseEntity<WarehouseResponse> create(
            @Valid @RequestBody WarehouseRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(warehouseService.createWarehouse(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseResponse> getById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                warehouseService.getWarehouseById(id));
    }

    @GetMapping
    public ResponseEntity<List<WarehouseResponse>> getAll(){

        return ResponseEntity.ok(
                warehouseService.getAllWarehouses());
    }

    @PutMapping("/{id}")
    public ResponseEntity<WarehouseResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody WarehouseRequest request){

        return ResponseEntity.ok(
                warehouseService.updateWarehouse(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id){

        warehouseService.deleteWarehouse(id);

        return ResponseEntity.noContent().build();
    }

}