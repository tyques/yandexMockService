package com.example.yandex_mock_server.controllers;

import com.example.yandex_mock_server.data.dto.responses.AsyncSearchResponse;
import com.example.yandex_mock_server.data.dto.responses.OperationResponse;
import com.example.yandex_mock_server.services.MockSearchService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class MockSearchController {

    private final MockSearchService mockSearchService;

    public MockSearchController(MockSearchService mockSearchService) {
        this.mockSearchService = mockSearchService;
    }

    @PostMapping("/v2/web/searchAsync")
    public AsyncSearchResponse mockSearchAsync(@RequestBody Map<String, Object> body) {
        String query = (String) ((Map<String, Object>) body.get("query")).get("queryText");
        System.out.println("MockSearch: Получен запрос на асинхронный поиск: " + query);

        String operationId = mockSearchService.createSearchTask(query);

        return new AsyncSearchResponse(operationId, false, "Running search", LocalDateTime.now(), "mock-user", LocalDateTime.now());
    }

    @GetMapping("/operations/{operationId}")
    public OperationResponse mockGetOperation(@PathVariable String operationId) throws InterruptedException {
        System.out.println("MockSearch: Получен запрос на операцию: " + operationId);

        Thread.sleep(1000);

        String base64Result = mockSearchService.getSearchResult(operationId);

        if (base64Result == null) {
            return new OperationResponse(operationId, false, null);
        }

        // Формируем финальный ответ с данными в Base64
        Map<String, Object> responseData = Map.of(
                "@type", "type.googleapis.com/yandex.cloud.ai.search.v2.SearchWebResponse",
                "rawData", base64Result
        );

        return new OperationResponse(operationId, true, responseData);
    }
}
