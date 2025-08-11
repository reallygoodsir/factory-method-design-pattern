package com.games;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class FactoryGame {

    public static Optional<Game> getInstance(final GameNames name) {
        if (Objects.isNull(name) || name.name().isEmpty()) {
            return Optional.empty();
        }
        if (GameNames.CHESS.equals(name)) {
            return Optional.of(new Chess(UUID.randomUUID().toString()));
        }
        if (GameNames.CALL_OF_DUTY.equals(name)) {
            return Optional.of(new CallOfDuty());
        }
        if (GameNames.MARIO.equals(name)) {
            return Optional.of(new Mario("Super Mario"));
        }
        return Optional.empty();
    }
}
