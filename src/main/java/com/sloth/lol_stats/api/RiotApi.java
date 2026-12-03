package com.sloth.lol_stats.api;


import com.sloth.lol_stats.entries.Account;
import com.sloth.lol_stats.entries.MatchResponse;
import com.sloth.lol_stats.entries.RankedEntry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class RiotApi {

    private final RestClient client;
    private final String apiKey;


    public RiotApi(@Value("${riot.api-key}") String apiKey){
        this.apiKey = apiKey;
        this.client = RestClient.create();
    }

    public String apiRequest(String uri){
        var response = client.get()
                .uri(uri)
                .header("X-Riot-Token", apiKey)
                .retrieve()
                .body(String.class);
        return response;
    }

    public Account getAccount(String server, String gameName, String tagLine) {
        Account account = client.get()
                .uri("https://{server}.api.riotgames.com/riot/account/v1/accounts/by-riot-id/{gameName}/{tagLine}", server, gameName, tagLine)
                .header("X-Riot-Token", apiKey)
                .retrieve()
                .body(Account.class);
        return account;
    }

    public String getPuuid(String server, String gameName, String tagLine) {
        Account account = client.get()
                .uri("https://{server}.api.riotgames.com/riot/account/v1/accounts/by-riot-id/{gameName}/{tagLine}", server, gameName, tagLine)
                .header("X-Riot-Token", apiKey)
                .retrieve()
                .body(Account.class);
        return account.getPuuid();
    }

    public List<String> getMatchIds(String server, String puuid, int start, int count) {
        return client.get()
                .uri("https://{server}.api.riotgames.com/lol/match/v5/matches/by-puuid/{puuid}/ids?queue=420&start={start}&count={count}", server, puuid, start, count)
                .header("X-Riot-Token", apiKey)
                .retrieve()
                .body(new ParameterizedTypeReference<List<String>>() {});
    }

    public MatchResponse getMatch(String server, String matchId) {
        return client.get()
                .uri("https://" + server + ".api.riotgames.com/lol/match/v5/matches/{matchId}", matchId)
                .header("X-Riot-Token", apiKey)
                .retrieve()
                .body(MatchResponse.class);
    }

    public void printMatch(String server, String puuid) {
        List<String> ids = getMatchIds(server, puuid, 0,2);
        MatchResponse match = getMatch(server, ids.get(0));
        match.getInfo().getParticipants().forEach(p ->
                System.out.println(p.getRiotIdGameName() + " " + p.getChampionName() + " "
                        + p.getKills() + "/" + p.getDeaths() + "/" + p.getAssists()
                        + " KDA " + String.format("%.2f", p.getKda())));
    }

    public String getMatchRaw(String server, String matchId) {
        return client.get()
                .uri("https://" + server + ".api.riotgames.com/lol/match/v5/matches/{matchId}", matchId)
                .header("X-Riot-Token", apiKey)
                .retrieve()
                .body(String.class);
    }

    public List<RankedEntry> getRankedEntries(String platform, String puuid) {
        return client.get()
                .uri("https://{platform}.api.riotgames.com/lol/league/v4/entries/by-puuid/{puuid}", platform, puuid)
                .header("X-Riot-Token", apiKey)
                .retrieve()
                .body(new ParameterizedTypeReference<List<RankedEntry>>() {});
    }


}

















        // /////////////////////////////////////////////////////////////////////////////////////////////////////
        // Get different leagues data from riot api
//        String challenger = apiRequest(challengerUri);
//        String gm = apiRequest(gmUri);
//        String master = apiRequest(masterUri);
//
//        // Convert JSON strings into Java objects
//        LeagueResponse challengerLeague = objectMapper.readValue(challenger, LeagueResponse.class);
//
//        LeagueResponse gmLeague = objectMapper.readValue(gm, LeagueResponse.class);
//
//        LeagueResponse masterLeague = objectMapper.readValue(master, LeagueResponse.class);
//
//        // Create one combined list
//        List<LeagueEntry> allPlayers = new ArrayList<>();
//
//        allPlayers.addAll(challengerLeague.getEntries());
//        allPlayers.addAll(gmLeague.getEntries());
//        allPlayers.addAll(masterLeague.getEntries());
//
//        System.out.println("Total players: " + allPlayers.size());
//        System.out.println("Total chall players: " + challengerLeague.getEntries().size());
//        System.out.println("Total gm players: " + gmLeague.getEntries().size());
//        System.out.println("Total master players: " + masterLeague.getEntries().size());
//
//        System.out.println(getMatchIds("EUROPE" , "NrdsHdhGbTGP4SQ-ntvqVuLq7jsAp-JVuBoyQZsNzEEuoFi4vjjVqIaDqmr_t59C7ERTA7SQUpZfCA"));
//
//
//        //System.out.println(challengerLeague);
//
//        List<LeagueEntry> sortedPlayers = allPlayers
//                .stream()
//                .sorted(Comparator.comparingInt(LeagueEntry::getLeaguePoints))
//                .toList()
//                .reversed();
//
//        List<LeagueEntry> top2000 = allPlayers
//                .stream()
//                .limit(2000)
//                .sorted(Comparator.comparingInt(LeagueEntry::getLeaguePoints))
//                .toList()
//                .reversed();

        // ////////////////////////////////////////////////////

