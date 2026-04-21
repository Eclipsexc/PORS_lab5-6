package dev.honcharov.tracking.client;

import dev.honcharov.tracking.dto.response.WarehouseResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "warehouse-service", url = "${services.warehouse-service.url}")
public interface WarehouseServiceClient {

    @GetMapping("/{id}")
    WarehouseResponse findById(@PathVariable Long id);

    @GetMapping
    List<WarehouseResponse> findAll();
}
