package com.sloth.lol_stats.services;

import com.sloth.lol_stats.api.RiotApi;
import com.sloth.lol_stats.entries.Account;
import com.sloth.lol_stats.entries.MatchResponse;
import com.sloth.lol_stats.entries.MatchRow;
import com.sloth.lol_stats.entries.Participant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LolStatsService {
    private static final String SERVER = "europe";

    private final RiotApi riotApi;

    public LolStatsService(RiotApi riotApi) {
        this.riotApi = riotApi;
    }

    public Account getAccount(String name, String tag) {
        return riotApi.getAccount(SERVER, name, tag);
    }

    private final Map<String, MatchResponse> matchCache = new ConcurrentHashMap<>();

    private MatchResponse getMatchCached(String id) {
        return matchCache.computeIfAbsent(id, i -> riotApi.getMatch(SERVER, i));
    }

    public List<MatchRow> getRecentMatches(String puuid, int start, int count) {
        List<MatchRow> rows = new ArrayList<>();
        for (String id : riotApi.getMatchIds(SERVER, puuid, start, count)) {
            MatchResponse match = riotApi.getMatch(SERVER, id);
            List<Participant> players = match.getInfo().getParticipants();
            match.getInfo().getParticipants().stream()
                    .filter(p -> p.getPuuid().equals(puuid))
                    .findFirst()
                    .ifPresent(p -> rows.add(new MatchRow(
                            p.getChampionName(),
                            p.isWin(),
                            p.getKills(),
                            p.getDeaths(),
                            p.getAssists(),
                            String.format("%.2f", p.getKda()),
                            p.getCs(),
                            match.getInfo().getGameDuration() / 60,
                            players)));
        }
        return rows;
    }
}