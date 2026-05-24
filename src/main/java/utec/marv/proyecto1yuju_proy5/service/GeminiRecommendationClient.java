package utec.marv.proyecto1yuju_proy5.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;
import utec.marv.proyecto1yuju_proy5.config.ExternalServiceProperties;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class GeminiRecommendationClient {
    private static final String GEMINI_BASE_URL = "https://generativelanguage.googleapis.com";

    private final RestClient restClient;
    private final ExternalServiceProperties properties;

    public GeminiRecommendationClient(RestClient.Builder restClientBuilder, ExternalServiceProperties properties) {
        this.restClient = restClientBuilder.baseUrl(GEMINI_BASE_URL).build();
        this.properties = properties;
    }

    public Optional<String> generateRecommendation(String prompt) {
        return generateText(prompt, 300);
    }

    public Optional<String> generateText(String prompt, int maxOutputTokens) {
        ExternalServiceProperties.Gemini gemini = properties.gemini();
        if (gemini == null || !StringUtils.hasText(gemini.apiKey()) || !StringUtils.hasText(gemini.model())) {
            return Optional.empty();
        }

        try {
            GenerateContentResponse response = restClient.post()
                    .uri("/v1beta/models/{model}:generateContent?key={apiKey}", gemini.model(), gemini.apiKey())
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new GenerateContentRequest(
                            List.of(new Content(List.of(new Part(prompt)))),
                            new GenerationConfig(0.7, maxOutputTokens)))
                    .retrieve()
                    .body(GenerateContentResponse.class);

            return extractText(response).filter(StringUtils::hasText);
        } catch (RuntimeException ex) {
            log.warn("Gemini generation failed: {}", ex.getMessage());
            return Optional.empty();
        }
    }

    private Optional<String> extractText(GenerateContentResponse response) {
        if (response == null || response.candidates() == null || response.candidates().isEmpty()) {
            return Optional.empty();
        }
        Candidate candidate = response.candidates().getFirst();
        if (candidate.content() == null || candidate.content().parts() == null) {
            return Optional.empty();
        }
        String text = candidate.content().parts().stream()
                .map(Part::text)
                .filter(StringUtils::hasText)
                .reduce("", (left, right) -> left + right);
        return Optional.of(text).filter(StringUtils::hasText);
    }

    private record GenerateContentRequest(List<Content> contents, GenerationConfig generationConfig) {
    }

    private record Content(List<Part> parts) {
    }

    private record Part(String text) {
    }

    private record GenerationConfig(Double temperature, Integer maxOutputTokens) {
    }

    private record GenerateContentResponse(List<Candidate> candidates) {
    }

    private record Candidate(Content content) {
    }
}
