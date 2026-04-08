package dev.honcharov.poirslogisticscompany.repository.specification;

import dev.honcharov.poirslogisticscompany.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.poirslogisticscompany.entity.Shipment;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class ShipmentSpecificationBuilder {

    public Specification<Shipment> build(ShipmentSearchRequest searchRequest) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (searchRequest != null) {
                if (searchRequest.senderId() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("sender").get("id"), searchRequest.senderId()));
                }
                if (searchRequest.receiverId() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("receiver").get("id"), searchRequest.receiverId()));
                }
                if (searchRequest.shipmentStatus() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("shipmentStatus"), searchRequest.shipmentStatus()));
                }
                if (searchRequest.routeId() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("route").get("id"), searchRequest.routeId()));
                }
                if (searchRequest.currentWarehouseId() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("currentWarehouse").get("id"), searchRequest.currentWarehouseId()));
                }
                if (searchRequest.currentTransportId() != null && !searchRequest.currentTransportId().isEmpty()) {
                    predicate = cb.and(predicate, cb.equal(root.get("currentTransport").get("registrationNumber"), searchRequest.currentTransportId()));
                }
                if (searchRequest.type() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("type"), searchRequest.type()));
                }
            }
            return predicate;
        };
    }
}
