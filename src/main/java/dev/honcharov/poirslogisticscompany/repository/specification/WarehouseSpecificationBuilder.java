package dev.honcharov.poirslogisticscompany.repository.specification;

import dev.honcharov.poirslogisticscompany.dto.request.search.WarehouseSearchRequest;
import dev.honcharov.poirslogisticscompany.entity.Warehouse;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class WarehouseSpecificationBuilder {

    public Specification<Warehouse> build(WarehouseSearchRequest searchRequest) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (searchRequest != null) {
                if (searchRequest.city() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("city"), searchRequest.city()));
                }
            }
            return predicate;
        };
    }
}
