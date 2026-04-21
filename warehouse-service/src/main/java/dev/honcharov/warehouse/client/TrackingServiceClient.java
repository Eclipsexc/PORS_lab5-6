package dev.honcharov.warehouse.client;

import dev.honcharov.warehouse.dto.request.search.TransportSearchRequest;
import dev.honcharov.warehouse.dto.response.RestPageImpl;
import dev.honcharov.warehouse.dto.response.TransportResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "tracking-service", url = "${services.tracking-service.url}")
public interface TrackingServiceClient {

    @GetMapping("/by_params")
    RestPageImpl<TransportResponse> findAll(@SpringQueryMap TransportSearchRequest searchRequest);
}
