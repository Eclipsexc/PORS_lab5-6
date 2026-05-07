package dev.honcharov.shipment.client;

import dev.honcharov.shipment.dto.response.RouteResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "routing-service", url = "${services.routing-service.url}")
public interface RoutingServiceClient {

    @GetMapping("/{id}")
    RouteResponse findById(@PathVariable Long id);
}
