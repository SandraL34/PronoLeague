package com.epsi.pronoleague.controller;

import com.epsi.pronoleague.dto.MatchDTO;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MatchControllerTest {

    private final MatchController controller =
            new MatchController();

    @Test
    void shouldReturnAtLeastThreeMatches() {

        List<MatchDTO> matches = controller.getMatches();

        assertNotNull(matches);

        assertTrue(matches.size() >= 3);
    }

    @Test
    void shouldReturnMatchesWithTeams() {

        List<MatchDTO> matches = controller.getMatches();

        for (MatchDTO match : matches) {

            assertNotNull(match.teamName());

            assertNotNull(match.opponentName());

            assertFalse(match.teamName().isBlank());

            assertFalse(match.opponentName().isBlank());
        }
    }

    @Test
    void shouldReturnMatchesWithUtcKickoff() {

        List<MatchDTO> matches = controller.getMatches();

        for (MatchDTO match : matches) {

            assertNotNull(match.kickoffUtc());

        }
    }

    @Test
    void shouldReturnValidVenue() {

        List<MatchDTO> matches = controller.getMatches();

        for (MatchDTO match : matches) {

            assertTrue(
                    match.venue().equals("HOME")
                            || match.venue().equals("AWAY")
            );
        }
    }
}