package dev.honcharov.poirslogisticscompany.repository.specification;

import dev.honcharov.poirslogisticscompany.dto.request.search.RouteSearchRequest;
import dev.honcharov.poirslogisticscompany.entity.Route;
import dev.honcharov.poirslogisticscompany.entity.RouteStop;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class RouteSpecificationBuilder {

    public Specification<Route> build(RouteSearchRequest searchRequest) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (searchRequest != null) {
                if (searchRequest.warehouseId() != null) {
                    Join<Route, RouteStop> stopsJoin = root.join("stops");
                    predicate = cb.and(predicate, cb.equal(stopsJoin.get("warehouse").get("id"), searchRequest.warehouseId()));
                    query.distinct(true);
                }
            }
            return predicate;
        };
    }
}
