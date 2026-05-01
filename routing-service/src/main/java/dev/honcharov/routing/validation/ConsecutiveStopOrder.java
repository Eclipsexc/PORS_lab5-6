package dev.honcharov.routing.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ConsecutiveStopOrderValidator.class)
public @interface ConsecutiveStopOrder {
    String message() default "Stop orders must be consecutive starting from 1";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
