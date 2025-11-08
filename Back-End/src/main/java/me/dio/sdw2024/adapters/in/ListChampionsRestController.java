package me.dio.sdw2024.adapters.in;

import io.swagger.v3.oas.annotations.tags.Tag;
import me.dio.sdw2024.application.ListChampionsUseCase;
import me.dio.sdw2024.domain.model.Champions;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Campeões", description = "Endpoints do domínio de Campeões do LOL.")
@RestController
@RequestMapping("/champions")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public record ListChampionsRestController(ListChampionsUseCase useCase) {

    @GetMapping(produces = "application/json; charset=UTF-8")
    public List<Champions> findAllChampions() {
        return useCase.findAll();
    }
}
