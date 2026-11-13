package com.sloth.lol_stats.entries;


import lombok.Data;

@Data
public class LeagueEntry {
    private String puuid;
    private int leaguePoints;
    private int wins;
    private int losses;
}
