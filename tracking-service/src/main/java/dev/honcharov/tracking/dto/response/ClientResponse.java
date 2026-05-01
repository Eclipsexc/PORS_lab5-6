package dev.honcharov.tracking.dto.response;

public record ClientResponse(
        Long id,
        String email,
        String firstName,
        String lastName,
        String phoneNumber
) {
}
