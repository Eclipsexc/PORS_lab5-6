package dev.honcharov.tracking.client;

import dev.honcharov.tracking.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.tracking.dto.response.RestPageImpl;
import dev.honcharov.tracking.dto.response.ShipmentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "shipment-service", url = "${services.shipment-service.url}")
public interface ShipmentServiceClient {

    @GetMapping("/{shipmentUUID}")
    ShipmentResponse findByUUID(@PathVariable UUID shipmentUUID);

    @GetMapping("/by_params")
    RestPageImpl<ShipmentResponse> findAll(@SpringQueryMap ShipmentSearchRequest searchRequest);

    @GetMapping("/{shipmentUUID}/arrive")
    void arriveToNextWarehouse(@PathVariable UUID shipmentUUID);

    @GetMapping("/{shipmentUUID}/assign/{transportRegistrationNumber}")
    void assignTransport(
            @PathVariable UUID shipmentUUID,
            @PathVariable String transportRegistrationNumber
    );
}
