package dev.honcharov.poirslogisticscompany.repository.specification;

import dev.honcharov.poirslogisticscompany.dto.request.search.TransportSearchRequest;
import dev.honcharov.poirslogisticscompany.entity.Transport;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class TransportSpecificationBuilder {

    public Specification<Transport> build(TransportSearchRequest searchRequest) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (searchRequest != null) {
                if (StringUtils.hasText(searchRequest.registrationNumber())) {
                    predicate = cb.and(predicate, cb.like(cb.lower(root.get("registrationNumber")), "%" + searchRequest.registrationNumber().toLowerCase() + "%"));
                }
                if (searchRequest.warehouseId() != null) {
                    predicate = cb.and(predicate, cb.equal(root.get("currentWarehouse").get("id"), searchRequest.warehouseId()));
                }
            }
            return predicate;
        };
    }
}
