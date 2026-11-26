package com.sloth.lol_stats.entries;


import lombok.Data;

import java.util.List;

@Data
public class Info{
        private String endOfGameResult;
        private long gameCreation;
        private long gameDuration;
        private int queueId;
        private String gameVersion;
        private List<Participant> participants;
}
