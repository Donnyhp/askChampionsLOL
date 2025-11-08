//Implementação da API IA criando um client http com a biblioteca FeignClient

package me.dio.sdw2024.adapters.out;

import feign.FeignException;
import feign.RequestInterceptor;
import me.dio.sdw2024.domain.ports.GenerativeAiApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@ConditionalOnProperty(name = "generative-ai.provider", havingValue = "GEMINI")
@FeignClient(name = "geminiChatApi", url = "${gemini.base-url}", configuration = GeminiChatApi.Config.class)
public interface GeminiChatApi extends GenerativeAiApi {

    @PostMapping("/v1beta/models/gemini-2.0-flash:generateContent")
    GeminiResp textOnlyInput(GeminiReq req);

    @Override
    default String generateContent(String objective, String context) {
        String prompt = """
                %s
                %s
                """.formatted(objective, context);

        GeminiReq req = new GeminiReq(
                List.of(new Content(List.of(new Part(prompt))))
        );
        try {
            GeminiResp resp = textOnlyInput(req);
            return resp.candidates().get(0).content().parts().get(0).text();
        } catch (FeignException httpErrors) {
            return "Foi mal! Erro de comunicação com a API do Google Gemini.";
        } catch (Exception unexpectedError) {
            return "Foi mal! O retorno da API do Google Gemini não contém os dados esperados.";
        }
    }

    record GeminiReq(List<Content> contents) {
    }

    record Content(List<Part> parts) {
    }

    record Part(String text) {
    }

    record GeminiResp(List<Candidate> candidates) {
    }

    record Candidate(Content content) {
    }

    class Config {
        @Bean
        public RequestInterceptor apiKeyRequestInterceptor(@Value("${gemini.api-key}") String apiKey) {
            return requestTemplate -> requestTemplate.query("key", apiKey);
        }
    }
}