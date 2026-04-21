package dev.honcharov.tracking.repository.specification;

import dev.honcharov.tracking.dto.request.search.TransportSearchRequest;
import dev.honcharov.tracking.entity.Transport;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class TransportSpecificationBuilder {

    public Specification<Transport> build(TransportSearchRequest searchRequest) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (searchRequest != null) {
                if (StringUtils.hasText(searchRequest.getRegistrationNumber())) {
                    predicate = cb.and(predicate, cb.like(cb.lower(root.get("registrationNumber")), "%" + searchRequest.getRegistrationNumber().toLowerCase() + "%"));
                }
                if (searchRequest.getWarehouseId() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("currentWarehouseId"), searchRequest.getWarehouseId()));
                }
            }
            return predicate;
        };
    }
}
