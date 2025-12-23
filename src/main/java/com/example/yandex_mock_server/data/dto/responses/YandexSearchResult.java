package com.example.yandex_mock_server.data.dto.responses;

public record YandexSearchResult(
        String title,
        String snippet,
        String url
) {
}
