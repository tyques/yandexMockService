package com.example.yandex_mock_server.data.dto.responses;

public record OperationResponse(
        String id,
        boolean done,
        Object response
) {
    // В поле 'response' будет лежать результат в виде Map
}
