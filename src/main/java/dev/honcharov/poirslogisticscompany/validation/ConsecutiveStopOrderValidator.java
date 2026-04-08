package dev.honcharov.poirslogisticscompany.validation;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateRouteStopRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class ConsecutiveStopOrderValidator
        implements ConstraintValidator<ConsecutiveStopOrder, List<CreateRouteStopRequest>> {

    @Override
    public boolean isValid(
            List<CreateRouteStopRequest> routeStops,
            ConstraintValidatorContext context
    ) {
        if (routeStops == null || routeStops.isEmpty()) return true;

        List<Integer> stopOrders = routeStops.stream()
                .map(CreateRouteStopRequest::stopOrder)
                .sorted()
                .toList();

        for (int i = 0; i < stopOrders.size(); i++) {
            if (stopOrders.get(i) != i + 1) return false;
        }

        return true;
    }
}