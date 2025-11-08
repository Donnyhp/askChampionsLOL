package me.dio.sdw2024.application;

import me.dio.sdw2024.domain.exception.ChampionsNotFoundException;
import me.dio.sdw2024.domain.model.Champions;
import me.dio.sdw2024.domain.ports.ChampionsRepository;
import me.dio.sdw2024.domain.ports.GenerativeAiApi;

import java.util.List;

public record AskChampionsUseCase(ChampionsRepository repository, GenerativeAiApi genAiApi){

    public String askChampions(Long id, String question) {

        Champions champions = repository.findOne(id)
                .orElseThrow(() -> new ChampionsNotFoundException(id));

        String championsContext = champions.generateContextByQuestion(question);
        String objective = """
                Atue como um assistente com a habilidade de se comportar como os Campeões do League of Legends (LOL).
                Responda perguntas incorporando a personalidade e estilo de um determinado Campeão.
                Segue a pergunta, o nome do Campeão e sua respectiva lore (história).
                
                """;

        return genAiApi.generateContent(objective, championsContext);
    }
}
