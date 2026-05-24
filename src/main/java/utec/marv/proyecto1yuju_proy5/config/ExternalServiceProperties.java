package utec.marv.proyecto1yuju_proy5.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.external-services")
public record ExternalServiceProperties(
        Gemini gemini,
        Stripe stripe,
        Cloudinary cloudinary
) {
    public record Gemini(String apiKey, String model) {
    }

    public record Stripe(String secretKey) {
    }

    public record Cloudinary(String cloudName, String apiKey, String apiSecret) {
    }
}
