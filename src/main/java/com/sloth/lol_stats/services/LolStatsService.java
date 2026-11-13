package com.sloth.lol_stats.services;


import com.sloth.lol_stats.api.RiotApi;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class LolStatsService {
    private final RiotApi riotApi;

    public LolStatsService(RiotApi riotApi){
        this.riotApi = riotApi;
    }

}
