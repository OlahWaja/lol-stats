package com.sloth.lol_stats.entries;

import lombok.Data;

import java.util.List;

@Data

public class Metadata {
    private String dataVersion;
    private String matchId;
    private List<String> participants;
}
