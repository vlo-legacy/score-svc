package vn.f19.truecaller.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${services.score-provider.url:http://localhost:8083}")
    private String scoreProviderUrl;

//    @Primary
    @Bean
    public WebClient scoreProviderServiceClient(WebClient.Builder builder) {
        return builder.baseUrl(scoreProviderUrl).build();
    }
}

