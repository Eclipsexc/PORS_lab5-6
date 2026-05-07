package dev.honcharov.routing.validation;

import dev.honcharov.routing.dto.request.create.CreateRouteStopRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class ConsecutiveStopOrderValidator implements ConstraintValidator<ConsecutiveStopOrder, List<CreateRouteStopRequest>> {

    @Override
    public boolean isValid(
            List<CreateRouteStopRequest> stops,
            ConstraintValidatorContext context
    ) {
        if (stops == null || stops.isEmpty()) return true;

        for (int i = 0; i < stops.size(); i++) {
            if (stops.get(i).stopOrder() != i + 1) {
                return false;
            }
        }
        return true;
    }
}
