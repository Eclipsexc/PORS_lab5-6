package dev.honcharov.poirslogisticscompany.mapper;

import dev.honcharov.poirslogisticscompany.dto.response.RouteResponse;
import dev.honcharov.poirslogisticscompany.dto.response.RouteStopResponse;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentResponse;
import dev.honcharov.poirslogisticscompany.entity.Route;
import dev.honcharov.poirslogisticscompany.entity.Shipment;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ShipmentMapper {

    public ShipmentResponse toResponse(Shipment shipment) {
        Long currentWarehouseId = shipment.getCurrentWarehouse() != null
                ? shipment.getCurrentWarehouse().getId()
                : null;

        Long nextWarehouseId = shipment.getNextWarehouse() != null
                ? shipment.getNextWarehouse().getId()
                : null;

        String currentTransportRegistrationNumber = shipment.getCurrentTransport() != null
                ? shipment.getCurrentTransport().getRegistrationNumber()
                : null;

        RouteResponse routeResponse = null;
        Route route = shipment.getRoute();
        if (route != null && route.getStops() != null) {
            List<RouteStopResponse> stops = route.getStops().stream()
                    .map(s -> new RouteStopResponse(s.getStopOrder(), s.getWarehouse().getId()))
                    .toList();
            routeResponse = new RouteResponse(stops);
        }

        return new ShipmentResponse(
                shipment.getShipmentUUID(),
                shipment.getReceiver().getId(),
                shipment.getSender().getId(),
                shipment.getStatus(),
                routeResponse,
                currentWarehouseId,
                currentTransportRegistrationNumber,
                nextWarehouseId
        );
    }
}
