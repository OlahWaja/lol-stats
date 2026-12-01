package com.sloth.lol_stats.entries;

import lombok.Data;

@Data
public class RankedEntry {
    private String queueType;
    private String tier;
    private String rank;
    private int leaguePoints;
    private int wins;
    private int losses;
}