package dev.honcharov.shipment.client;

import dev.honcharov.shipment.dto.response.ClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "tracking-service", url = "${services.tracking-service.url}")
public interface TrackingServiceClient {

    @GetMapping("/{id}")
    ClientResponse findById(@PathVariable Long id);
}
