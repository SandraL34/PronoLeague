package com.epsi.pronoleague.dto;

import java.time.Instant;

public record MatchDTO(
        Long id,
        String teamName,
        String opponentName,
        String venue,
        Instant kickoffUtc
) {
}