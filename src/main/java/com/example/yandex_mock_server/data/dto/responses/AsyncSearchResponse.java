package com.example.yandex_mock_server.data.dto.responses;

import java.time.LocalDateTime;

public record AsyncSearchResponse(
        String id,
        boolean done,
        String description,
        LocalDateTime createdAt,
        String createdBy,
        LocalDateTime modifiedAt
) {
}
