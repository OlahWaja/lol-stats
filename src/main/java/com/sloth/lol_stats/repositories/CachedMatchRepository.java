package com.sloth.lol_stats.repositories;

import com.sloth.lol_stats.entities.CachedMatch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CachedMatchRepository extends JpaRepository<CachedMatch, String> {
}