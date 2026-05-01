package dev.honcharov.warehouse.client;

import dev.honcharov.warehouse.exception.BadRequestException;
import dev.honcharov.warehouse.exception.NotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Component
public class DefaultErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder defaultDecoder = new Default();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Exception decode(
            String s,
            Response response
    ) {
        String message = extractMessage(response);
        return switch (response.status()) {
            case 400 -> new BadRequestException(message);
            case 404 -> new NotFoundException(message);
            default -> defaultDecoder.decode(s, response);
        };
    }

    private String extractMessage(Response response) {
        if (response.body() == null) {
            return "HTTP " + response.status();
        }
        try (InputStream stream = response.body().asInputStream()) {
            String body = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            JsonNode root = objectMapper.readTree(body);
            JsonNode messageNode = root.get("message");
            return messageNode != null ? messageNode.asText() : body;
        } catch (IOException e) {
            return "HTTP " + response.status();
        }
    }
}
