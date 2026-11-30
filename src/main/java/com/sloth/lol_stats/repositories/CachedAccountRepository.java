package com.sloth.lol_stats.repositories;

import com.sloth.lol_stats.entities.CachedAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CachedAccountRepository extends JpaRepository<CachedAccount, String> {
    Optional<CachedAccount> findByGameNameIgnoreCaseAndTagLineIgnoreCase(String gameName, String tagLine);
}