package dev.honcharov.poirslogisticscompany.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = RouteStopsReachableValidator.class)
public @interface RouteStopsReachable {
    String message() default "One or more consecutive route stops are not reachable from each other";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}