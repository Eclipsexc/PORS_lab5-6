package dev.honcharov.poirslogisticscompany.dto.request.search;

public record ClientSearchRequest(
    String email,
    String firstName,
    String lastName,
    String phoneNumber
) {}
