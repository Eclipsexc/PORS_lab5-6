package dev.honcharov.warehouse.repository.specification;

import dev.honcharov.warehouse.dto.request.search.WarehouseSearchRequest;
import dev.honcharov.warehouse.entity.Warehouse;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class WarehouseSpecificationBuilder {

    public Specification<Warehouse> build(WarehouseSearchRequest searchRequest) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (searchRequest != null && searchRequest.getCity() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("city"), searchRequest.getCity()));
            }
            return predicate;
        };
    }
}
