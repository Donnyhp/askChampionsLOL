package me.dio.sdw2024.adapters.in;

import io.swagger.v3.oas.annotations.tags.Tag;
import me.dio.sdw2024.application.AskChampionsUseCase;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Campeões", description = "Endpoints do domínio de Campeões do LOL.")
@RestController
@RequestMapping("/champions")
public record AskChampionsRestController(AskChampionsUseCase useCase) {

    @PostMapping("/{id}/ask")
    @CrossOrigin(origins = "http://127.0.0.1:5500")
    public AskChampionsResponse askChampions(
            @PathVariable Long id,
            @RequestBody AskChampionsRequest request) {

        String answer = useCase.askChampions(id, request.question());

        return new AskChampionsResponse(answer);
    }

    public record AskChampionsRequest(String question){ }
    public record AskChampionsResponse(String answer){ }
}
