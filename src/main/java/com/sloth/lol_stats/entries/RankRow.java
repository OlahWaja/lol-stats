package com.sloth.lol_stats.entries;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RankRow {
    private String queue;
    private String tier;
    private String rankText;
    private int leaguePoints;
    private int wins;
    private int losses;
    private int games;
    private int winRate;
}