package com.example.yandex_mock_server.controllers;

import com.example.yandex_mock_server.data.dto.requests.GptRequest;
import com.example.yandex_mock_server.data.dto.responses.GptResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MockGptController {

    @PostMapping("/foundationModels/v1/completion")
    public GptResponse mockGptCompletion(@RequestBody GptRequest request) {
        System.out.println("MockGPT: Получен запрос с текстом длиной: " + request.messages().get(0).text().length());

        // Формируем фейковый ответ
        String generatedText = "- Это первый сгенерированный тезис.\n" +
                "- Это второй, очень важный тезис.\n" +
                "- И наконец, третий ключевой пункт.";

        GptResponse.Message responseMessage = new GptResponse.Message("assistant", generatedText);
        GptResponse.Alternative alternative = new GptResponse.Alternative(responseMessage, "SUCCESS");
        GptResponse.Result result = new GptResponse.Result(List.of(alternative));

        return new GptResponse(result);
    }
}
