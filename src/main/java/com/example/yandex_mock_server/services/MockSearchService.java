package com.example.yandex_mock_server.services;

import com.example.yandex_mock_server.data.dto.responses.YandexSearchResult;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class MockSearchService {

    private static final ConcurrentHashMap<String, String> searchResults = new ConcurrentHashMap<>();

    public String createSearchTask(String query) {
        String operationId = UUID.randomUUID().toString();

        List<YandexSearchResult> fakeResults = IntStream.rangeClosed(1, 50)
                .mapToObj(i -> new YandexSearchResult(
                        "Фейковая новость №" + i + " по запросу '" + query + "'",
                        "Это краткое описание для новости №" + i + ". Здесь рассказывается о чем-то очень интересном.",
                        "https://habr.com/ru/companies/pvs-studio/news/1"
                ))
                .collect(Collectors.toList());

        String xmlResponse = buildXmlResponse(fakeResults);

        String base64Xml = Base64.getEncoder().encodeToString(xmlResponse.getBytes());
        searchResults.put(operationId, base64Xml);

        return operationId;
    }

    public String getSearchResult(String operationId) {
        return searchResults.remove(operationId);
    }

    private String buildXmlResponse(List<YandexSearchResult> results) {
        StringBuilder xmlBuilder = new StringBuilder();
        xmlBuilder.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?><yandexsearch><response><results><grouping><group>");

        for (YandexSearchResult result : results) {
            xmlBuilder.append("<doc>");
            xmlBuilder.append("<title>").append(result.title()).append("</title>");
            xmlBuilder.append("<url>").append(result.url()).append("</url>");
            xmlBuilder.append("<headline>").append(result.snippet()).append("</headline>");
            xmlBuilder.append("</doc>");
        }

        xmlBuilder.append("</group></grouping></results></response></yandexsearch>");
        return xmlBuilder.toString();
    }
}
