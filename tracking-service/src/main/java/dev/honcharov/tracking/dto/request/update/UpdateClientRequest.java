package dev.honcharov.tracking.dto.request.update;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdateClientRequest(
        @Size(min = 2, max = 50) String firstName,
        @Size(min = 2, max = 50) String lastName,
        @Size(max = 20) @Pattern(regexp = "\\+?[0-9]{7,15}") String phoneNumber
) {
}
