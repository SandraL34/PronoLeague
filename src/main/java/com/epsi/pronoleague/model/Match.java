package com.epsi.pronoleague.model;

import com.epsi.pronoleague.model.MatchVenue;
import com.epsi.pronoleague.model.User;
import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String teamName;

    @Column(nullable = false)
    private String opponentName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MatchVenue venue;

    @Column(nullable = false)
    private Instant kickoffUtc;

    private Integer teamScore;

    private Integer opponentScore;

    @ManyToOne
    @JoinColumn(name = "created_by_admin")
    private User createdByAdmin;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public Match() {
    }
}