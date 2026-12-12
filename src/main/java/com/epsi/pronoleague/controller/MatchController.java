package com.epsi.pronoleague.controller;

import com.epsi.pronoleague.dto.MatchDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;

@RestController
public class MatchController {

    @GetMapping("/matches")
    public List<MatchDTO> getMatches() {

        return List.of(

                new MatchDTO(
                        1L,
                        "Montpellier",
                        "Marseille",
                        "HOME",
                        Instant.parse("2027-01-15T20:00:00Z")
                ),

                new MatchDTO(
                        2L,
                        "Montpellier",
                        "Lyon",
                        "AWAY",
                        Instant.parse("2027-01-20T21:00:00Z")
                ),

                new MatchDTO(
                        3L,
                        "Montpellier",
                        "Paris",
                        "HOME",
                        Instant.parse("2027-01-25T20:45:00Z")
                )
        );
    }
}