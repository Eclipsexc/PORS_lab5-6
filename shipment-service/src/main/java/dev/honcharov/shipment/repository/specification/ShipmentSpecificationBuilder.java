package dev.honcharov.shipment.repository.specification;

import dev.honcharov.shipment.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.shipment.entity.Shipment;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class ShipmentSpecificationBuilder {

    public Specification<Shipment> build(ShipmentSearchRequest searchRequest) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (searchRequest != null) {
                if (searchRequest.getSenderId() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("senderId"), searchRequest.getSenderId()));
                }
                if (searchRequest.getReceiverId() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("receiverId"), searchRequest.getReceiverId()));
                }
                if (searchRequest.getShipmentStatus() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("shipmentStatus"), searchRequest.getShipmentStatus()));
                }
                if (searchRequest.getRouteId() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("routeId"), searchRequest.getRouteId()));
                }
                if (searchRequest.getCurrentWarehouseId() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("currentWarehouseId"), searchRequest.getCurrentWarehouseId()));
                }
                if (searchRequest.getCurrentTransportId() != null && !searchRequest.getCurrentTransportId().isEmpty()) {
                    predicate = cb.and(predicate, cb.equal(root.get("currentTransportId"), searchRequest.getCurrentTransportId()));
                }
                if (searchRequest.getType() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("type"), searchRequest.getType()));
                }
            }
            return predicate;
        };
    }
}
