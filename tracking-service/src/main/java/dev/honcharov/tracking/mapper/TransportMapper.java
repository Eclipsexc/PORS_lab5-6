package dev.honcharov.tracking.mapper;

import dev.honcharov.tracking.dto.response.TransportResponse;
import dev.honcharov.tracking.entity.Transport;
import org.springframework.stereotype.Component;

@Component
public class TransportMapper {

    public TransportResponse toResponse(Transport transport) {
        if (transport == null) return null;

        return new TransportResponse(
                transport.getRegistrationNumber(),
                transport.getCurrentWarehouseId(),
                transport.getLoadCapacity()
        );
    }
}
