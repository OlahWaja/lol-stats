package com.sloth.lol_stats.entries;

import lombok.Data;

import java.util.Map;

@Data
public class ChampionList {
    private Map<String, ChampionInfo> data;
}