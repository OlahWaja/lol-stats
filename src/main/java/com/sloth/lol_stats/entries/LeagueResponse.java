package com.sloth.lol_stats.entries;

import lombok.Data;
import java.util.List;

@Data
public class LeagueResponse {
    private String tier;
    private String queue;
    private List<LeagueEntry> entries;
}
