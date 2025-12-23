package com.example.yandex_mock_server.data.dto.requests;

import java.util.List;

public record GptRequest(
        String modelUri,
        CompletionOptions completionOptions,
        List<Message> messages
) {
    public record CompletionOptions(
            boolean stream,
            double temperature,
            int maxTokens
    ) {
    }

    public record Message(
            String role,
            String text
    ) {
    }
}