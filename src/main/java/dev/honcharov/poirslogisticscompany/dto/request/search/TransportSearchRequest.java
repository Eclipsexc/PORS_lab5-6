package dev.honcharov.poirslogisticscompany.dto.request.search;

public record TransportSearchRequest(
    String registrationNumber,
    Long warehouseId
) {}
