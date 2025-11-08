package me.dio.sdw2024.domain.ports;
//Interface para IA's generativas
public interface GenerativeAiApi {

    String generateContent(String objective, String context);
}
