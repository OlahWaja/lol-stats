package com.sloth.lol_stats.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class CachedAccount {
    @Id
    private String puuid;
    private String gameName;
    private String tagLine;
    private Instant cachedAt;
}