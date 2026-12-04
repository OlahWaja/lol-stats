package com.sloth.lol_stats.entries;

import lombok.Data;

@Data
public class Participant {
    private String puuid;
    private String riotIdGameName;
    private String riotIdTagline;
    private boolean win;
    private int teamId;
    private String teamPosition;
    private String championName;
    private int champLevel;
    private int kills;
    private int deaths;
    private int assists;
    private boolean firstBloodKill;
    private boolean firstTowerKill;
    private int totalMinionsKilled;
    private int neutralMinionsKilled;
    private int damageDealtToTurrets;
    private int goldEarned;
    private int totalDamageDealtToChampions;
    private int visionScore;
    private int summoner1Id;
    private int summoner2Id;
    private int item0;
    private int item1;
    private int item2;
    private int item3;
    private int item4;
    private int item5;
    private int item6;

    // Ensures no division by 0
    public double getKda() {
        return (kills + assists) / (double) Math.max(deaths, 1);
    }

    public int getCs() {
        return totalMinionsKilled + neutralMinionsKilled;
    }
}