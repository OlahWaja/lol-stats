package com.sloth.lol_stats.entries;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class MatchRow {
    private String championName;
    private boolean win;
    private int kills;
    private int deaths;
    private int assists;
    private String kda;
    private int cs;
    private long durationMinutes;
    private List<Participant> players;

}