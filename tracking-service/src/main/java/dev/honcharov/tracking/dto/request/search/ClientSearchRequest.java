package dev.honcharov.tracking.dto.request.search;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientSearchRequest {
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
}
