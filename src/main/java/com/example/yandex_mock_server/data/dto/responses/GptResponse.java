package com.example.yandex_mock_server.data.dto.responses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GptResponse(
        Result result
) {
    public record Result(List<Alternative> alternatives) {}
    public record Alternative(Message message, String status) {}
    public record Message(String role, String text) {}
}
