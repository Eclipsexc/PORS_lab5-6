package dev.honcharov.poirslogisticscompany.dto;

import dev.honcharov.poirslogisticscompany.model.OperatedCountries;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AddressDto(

        @NotNull(message = "Країна є обов'язковою")
        OperatedCountries country,

        @NotBlank(message = "Регіон є обов'язковим")
        @Size(max = 100, message = "Назва регіону не може перевищувати 100 символів")
        String region,

        @NotBlank(message = "Місто є обов'язковим")
        @Size(max = 100, message = "Назва міста не може перевищувати 100 символів")
        String city,

        @NotBlank(message = "Вулиця є обов'язковою")
        @Size(max = 150, message = "Назва вулиці не може перевищувати 150 символів")
        String street,

        @NotBlank(message = "Номер будинку є обов'язковим")
        @Size(max = 20, message = "Номер будинку не може перевищувати 20 символів")
        String houseNumber
) {}
