package me.dio.sdw2024.domain.exception;

public class ChampionsNotFoundException extends RuntimeException {
    public ChampionsNotFoundException(Long id) {
        super("Champion %d not found.".formatted(id));
    }
}
