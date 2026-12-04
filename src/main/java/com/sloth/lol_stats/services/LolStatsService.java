package com.sloth.lol_stats.services;

import com.sloth.lol_stats.api.RiotApi;
import com.sloth.lol_stats.entities.CachedAccount;
import com.sloth.lol_stats.entities.CachedMatch;
import com.sloth.lol_stats.entries.*;
import com.sloth.lol_stats.repositories.CachedAccountRepository;
import com.sloth.lol_stats.repositories.CachedMatchRepository;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class LolStatsService {
    private static final String SERVER = "europe";
    private static final Duration ACCOUNT_TTL = Duration.ofDays(1);

    private final RiotApi riotApi;
    private final CachedAccountRepository accountRepo;
    private final CachedMatchRepository matchRepo;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public LolStatsService(RiotApi riotApi,
                           CachedAccountRepository accountRepo,
                           CachedMatchRepository matchRepo) {
        this.riotApi = riotApi;
        this.accountRepo = accountRepo;
        this.matchRepo = matchRepo;
    }

    public Account getAccount(Region region, String name, String tag) {
        Optional<CachedAccount> cached =
                accountRepo.findByGameNameIgnoreCaseAndTagLineIgnoreCase(name, tag);

        if (cached.isPresent() && cached.get().getCachedAt().isAfter(Instant.now().minus(ACCOUNT_TTL))) {
            Account account = new Account();
            account.setPuuid(cached.get().getPuuid());
            account.setGameName(cached.get().getGameName());
            account.setTagLine(cached.get().getTagLine());
            return account;
        }

        Account fresh = riotApi.getAccount(region.getRouting(), name, tag);

        CachedAccount entity = cached.orElseGet(CachedAccount::new);
        entity.setPuuid(fresh.getPuuid());
        entity.setGameName(fresh.getGameName());
        entity.setTagLine(fresh.getTagLine());
        entity.setCachedAt(Instant.now());
        accountRepo.save(entity);

        return fresh;
    }

    public List<MatchRow> getRecentMatches(Region region, String puuid, int start, int count) {
        List<String> ids = riotApi.getMatchIds(region.getRouting(), puuid, start, count);
        Map<String, MatchResponse> matches = loadMatches(region, ids);

        List<MatchRow> rows = new ArrayList<>();
        for (String id : ids) {
            MatchResponse match = matches.get(id);
            if (match == null) continue;

            List<Participant> players = match.getInfo().getParticipants();
            players.stream()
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

    public List<RankRow> getRanks(Region region, String puuid) {
        List<RankedEntry> entries = riotApi.getRankedEntries(region.getPlatform(), puuid);
        List<RankRow> rows = new ArrayList<>();

        for (String queueType : List.of("RANKED_SOLO_5x5", "RANKED_FLEX_SR")) {
            entries.stream()
                    .filter(e -> queueType.equals(e.getQueueType()))
                    .findFirst()
                    .ifPresent(e -> {
                        int games = e.getWins() + e.getLosses();
                        int winRate = games == 0 ? 0 : (int) Math.round(100.0 * e.getWins() / games);
                        rows.add(new RankRow(
                                queueType.equals("RANKED_SOLO_5x5") ? "Ranked Solo/Duo" : "Ranked Flex",
                                e.getTier(),
                                rankText(e),
                                e.getLeaguePoints(),
                                e.getWins(),
                                e.getLosses(),
                                games,
                                winRate));
                    });
        }
        return rows;
    }

    private String rankText(RankedEntry e) {
        String tier = e.getTier().charAt(0) + e.getTier().substring(1).toLowerCase();
        boolean apex = List.of("MASTER", "GRANDMASTER", "CHALLENGER").contains(e.getTier());
        return apex ? tier : tier + " " + e.getRank();
    }


    // check the DB first, only call Riot for matches we don't have
    private Map<String, MatchResponse> loadMatches(Region region, List<String> ids) {
        Map<String, MatchResponse> result = new HashMap<>();

        for (CachedMatch cm : matchRepo.findAllById(ids)) {
            result.put(cm.getMatchId(), objectMapper.readValue(cm.getRawJson(), MatchResponse.class));
        }

        List<CachedMatch> toSave = new ArrayList<>();
        for (String id : ids) {
            if (!result.containsKey(id)) {
                String json = riotApi.getMatchRaw(region.getRouting(), id);
                result.put(id, objectMapper.readValue(json, MatchResponse.class));
                toSave.add(new CachedMatch(id, json));
            }
        }
        matchRepo.saveAll(toSave);

        return result;
    }
}