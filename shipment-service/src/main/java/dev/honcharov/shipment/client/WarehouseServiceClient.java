package dev.honcharov.shipment.client;

import dev.honcharov.shipment.dto.response.WarehouseResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "warehouse-service", url = "${services.warehouse-service.url}")
public interface WarehouseServiceClient {

    @GetMapping("/{id}")
    WarehouseResponse findById(@PathVariable Long id);
}
