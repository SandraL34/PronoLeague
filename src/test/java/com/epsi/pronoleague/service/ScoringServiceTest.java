package com.epsi.pronoleague.service;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ScoringServiceTest {

    private final ScoringService scoringService = new ScoringService();

    @Test
    void shouldReturn3PointsForExactScore() {
        assertEquals(
                3,
                scoringService.computePoints(2, 1, 2, 1)
        );
    }

    @Test
    void shouldReturn3PointsForExactDraw() {
        assertEquals(
                3,
                scoringService.computePoints(0, 0, 0, 0)
        );
    }

    @Test
    void shouldReturn1PointForCorrectHomeWin() {
        assertEquals(
                1,
                scoringService.computePoints(3, 1, 2, 0)
        );
    }

    @Test
    void shouldReturn1PointForCorrectAwayWin() {
        assertEquals(
                1,
                scoringService.computePoints(1, 3, 0, 2)
        );
    }

    @Test
    void shouldReturn1PointForCorrectDrawWithoutExactScore() {
        assertEquals(
                1,
                scoringService.computePoints(1, 1, 2, 2)
        );
    }

    @Test
    void shouldReturn0PointForWrongOutcome() {
        assertEquals(
                0,
                scoringService.computePoints(2, 1, 1, 2)
        );
    }

    @Test
    void shouldRejectNegativePredictedScore() {
        assertThrows(
                IllegalArgumentException.class,
                () -> scoringService.computePoints(-1, 2, 1, 1)
        );
    }

    @Test
    void shouldRejectNegativeResultScore() {
        assertThrows(
                IllegalArgumentException.class,
                () -> scoringService.computePoints(1, 2, -1, 1)
        );
    }

    @Test
    void shouldAllowPredictionBeforeKickoff() {

        Instant kickoff = Instant.parse("2026-01-01T20:00:00Z");
        Instant now = Instant.parse("2026-01-01T19:59:59Z");

        assertTrue(
                scoringService.canSubmitPrediction(kickoff, now)
        );
    }

    @Test
    void shouldRejectPredictionAtKickoff() {

        Instant kickoff = Instant.parse("2026-01-01T20:00:00Z");
        Instant now = Instant.parse("2026-01-01T20:00:00Z");

        assertFalse(
                scoringService.canSubmitPrediction(kickoff, now)
        );
    }

    @Test
    void shouldRejectPredictionAfterKickoff() {

        Instant kickoff = Instant.parse("2026-01-01T20:00:00Z");
        Instant now = Instant.parse("2026-01-01T20:00:01Z");

        assertFalse(
                scoringService.canSubmitPrediction(kickoff, now)
        );
    }

    @Test
    void shouldCompareInstantsAndNotTimeZones() {

        Instant kickoff = Instant.parse("2026-01-01T20:00:00Z");

        Instant now = OffsetDateTime
                .parse("2026-01-01T21:00:00+01:00")
                .toInstant();

        assertFalse(
                scoringService.canSubmitPrediction(kickoff, now)
        );
    }
}