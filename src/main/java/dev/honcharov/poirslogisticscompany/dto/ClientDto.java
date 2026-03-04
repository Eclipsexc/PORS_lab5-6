package dev.honcharov.poirslogisticscompany.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ClientDto(

        @NotBlank(message = "Email є обов'язковим")
        @Email(message = "Невірний формат email")
        String email,

        @NotBlank(message = "Ім'я є обов'язковим")
        @Size(max = 50, message = "Ім'я не може перевищувати 50 символів")
        String firstName,

        @NotBlank(message = "Прізвище є обов'язковим")
        @Size(max = 50, message = "Прізвище не може перевищувати 50 символів")
        String lastName,

        @NotBlank(message = "Номер телефону є обов'язковим")
        @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Невірний формат номера телефону")
        String phoneNumber
) {}
