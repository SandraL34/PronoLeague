package com.epsi.pronoleague.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "league_matches",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {
                                "league_id",
                                "match_id"
                        }
                )
        }
)
public class LeagueMatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "league_id")
    private League league;

    @ManyToOne(optional = false)
    @JoinColumn(name = "match_id")
    private Match match;

    public LeagueMatch() {
    }
}