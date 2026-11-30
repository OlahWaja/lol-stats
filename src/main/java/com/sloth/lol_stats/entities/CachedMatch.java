package com.sloth.lol_stats.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CachedMatch {
    @Id
    private String matchId;

    @Column(columnDefinition = "TEXT")
    private String rawJson;
}