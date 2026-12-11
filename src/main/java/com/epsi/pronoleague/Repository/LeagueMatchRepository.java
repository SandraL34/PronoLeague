package com.epsi.pronoleague.Repository;

import com.epsi.pronoleague.model.LeagueMatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeagueMatchRepository extends JpaRepository<LeagueMatch, Long> {
}