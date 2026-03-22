package dev.honcharov.poirslogisticscompany.mapper;

import dev.honcharov.poirslogisticscompany.dto.response.TransportResponse;
import dev.honcharov.poirslogisticscompany.entity.Transport;
import org.springframework.stereotype.Component;

@Component
public class TransportMapper {

    public TransportResponse toResponse(Transport transport) {
        if (transport == null) return null;

        Long currentWarehouseId = transport.getCurrentWarehouse() != null
                ? transport.getCurrentWarehouse().getId()
                : null;

        return new TransportResponse(
                transport.getRegistrationNumber(),
                currentWarehouseId,
                transport.getLoadCapacity()
        );
    }
}
