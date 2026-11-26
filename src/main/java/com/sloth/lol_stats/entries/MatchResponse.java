package com.sloth.lol_stats.entries;

import lombok.Data;

@Data

public class MatchResponse {
    private Metadata metadata;
    private Info info;
}
