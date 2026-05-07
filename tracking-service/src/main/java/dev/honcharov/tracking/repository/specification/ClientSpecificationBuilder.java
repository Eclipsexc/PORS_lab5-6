package dev.honcharov.tracking.repository.specification;

import dev.honcharov.tracking.dto.request.search.ClientSearchRequest;
import dev.honcharov.tracking.entity.Client;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class ClientSpecificationBuilder {

    public Specification<Client> build(ClientSearchRequest searchRequest) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (searchRequest != null) {
                if (StringUtils.hasText(searchRequest.getEmail())) {
                    predicate = cb.and(predicate, cb.like(cb.lower(root.get("email")), "%" + searchRequest.getEmail().toLowerCase() + "%"));
                }
                if (StringUtils.hasText(searchRequest.getFirstName())) {
                    predicate = cb.and(predicate, cb.like(cb.lower(root.get("firstName")), "%" + searchRequest.getFirstName().toLowerCase() + "%"));
                }
                if (StringUtils.hasText(searchRequest.getLastName())) {
                    predicate = cb.and(predicate, cb.like(cb.lower(root.get("lastName")), "%" + searchRequest.getLastName().toLowerCase() + "%"));
                }
                if (StringUtils.hasText(searchRequest.getPhoneNumber())) {
                    predicate = cb.and(predicate, cb.like(root.get("phoneNumber"), "%" + searchRequest.getPhoneNumber() + "%"));
                }
            }
            return predicate;
        };
    }
}
