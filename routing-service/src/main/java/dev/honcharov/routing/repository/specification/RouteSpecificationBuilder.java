package dev.honcharov.routing.repository.specification;

import dev.honcharov.routing.dto.request.search.RouteSearchRequest;
import dev.honcharov.routing.entity.Route;
import dev.honcharov.routing.entity.RouteStop;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class RouteSpecificationBuilder {

    public Specification<Route> build(RouteSearchRequest searchRequest) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (searchRequest != null && searchRequest.getWarehouseId() != null) {
                Join<Route, RouteStop> stopsJoin = root.join("stops");
                predicate = cb.and(predicate, cb.equal(stopsJoin.get("warehouseId"), searchRequest.getWarehouseId()));
                query.distinct(true);
            }
            return predicate;
        };
    }
}
