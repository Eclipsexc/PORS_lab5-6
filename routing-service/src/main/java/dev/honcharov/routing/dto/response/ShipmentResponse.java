package dev.honcharov.routing.dto.response;

import java.util.UUID;

public record ShipmentResponse(UUID shipmentUUID, String shipmentStatus, Long routeId) {
}
