package dev.honcharov.routing.client;

import dev.honcharov.routing.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.routing.dto.response.RestPageImpl;
import dev.honcharov.routing.dto.response.ShipmentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "shipment-service", url = "${services.shipment-service.url}")
public interface ShipmentServiceClient {

    @GetMapping("/by_params")
    RestPageImpl<ShipmentResponse> findAll(@SpringQueryMap ShipmentSearchRequest searchRequest);
}
