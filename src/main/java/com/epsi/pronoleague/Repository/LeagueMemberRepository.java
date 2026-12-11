package com.epsi.pronoleague.Repository;

import com.epsi.pronoleague.model.LeagueMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeagueMemberRepository extends JpaRepository<LeagueMember, Long> {
}