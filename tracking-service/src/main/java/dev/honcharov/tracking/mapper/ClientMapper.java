package dev.honcharov.tracking.mapper;

import dev.honcharov.tracking.dto.response.ClientResponse;
import dev.honcharov.tracking.entity.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public ClientResponse toResponse(Client client) {
        return new ClientResponse(
                client.getId(),
                client.getEmail(),
                client.getFirstName(),
                client.getLastName(),
                client.getPhoneNumber()
        );
    }
}
