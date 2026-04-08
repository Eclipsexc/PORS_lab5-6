package dev.honcharov.poirslogisticscompany.repository.specification;

import dev.honcharov.poirslogisticscompany.dto.request.search.ClientSearchRequest;
import dev.honcharov.poirslogisticscompany.entity.Client;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class ClientSpecificationBuilder {

    public Specification<Client> build(ClientSearchRequest searchRequest) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (searchRequest != null) {
                if (StringUtils.hasText(searchRequest.email())) {
                    predicate = cb.and(predicate, cb.like(cb.lower(root.get("email")), "%" + searchRequest.email().toLowerCase() + "%"));
                }
                if (StringUtils.hasText(searchRequest.firstName())) {
                    predicate = cb.and(predicate, cb.like(cb.lower(root.get("firstName")), "%" + searchRequest.firstName().toLowerCase() + "%"));
                }
                if (StringUtils.hasText(searchRequest.lastName())) {
                    predicate = cb.and(predicate, cb.like(cb.lower(root.get("lastName")), "%" + searchRequest.lastName().toLowerCase() + "%"));
                }
                if (StringUtils.hasText(searchRequest.phoneNumber())) {
                    predicate = cb.and(predicate, cb.like(cb.lower(root.get("phoneNumber")), "%" + searchRequest.phoneNumber().toLowerCase() + "%"));
                }
            }
            return predicate;
        };
    }
}
