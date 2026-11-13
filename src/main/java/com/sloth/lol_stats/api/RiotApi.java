package com.sloth.lol_stats.api;


import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;
import com.sloth.lol_stats.entries.LeagueEntry;
import com.sloth.lol_stats.entries.LeagueResponse;

import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

@Component
public class RiotApi {

    private final RestClient client;
    private final String apiKey;

    private final String challengerUri = "https://euw1.api.riotgames.com/lol/league/v4/challengerleagues/by-queue/RANKED_SOLO_5x5";
    private final String gmUri = "https://euw1.api.riotgames.com/lol/league/v4/grandmasterleagues/by-queue/RANKED_SOLO_5x5";
    private final String masterUri = "https://euw1.api.riotgames.com/lol/league/v4/masterleagues/by-queue/RANKED_SOLO_5x5";


    public RiotApi(@Value("${riot.api-key}") String apiKey){
        System.out.println("Loaded key: " + apiKey.substring(0, 6));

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

    public String getMatchIds(String server, String puuid){
        String uri = "https://" + server + ".api.riotgames.com" + "/lol/match/v5/matches/by-puuid/" + puuid + "/ids";

        var response = client.get()
                .uri(uri)
                .header("X-Riot-Token", apiKey)
                .retrieve()
                .body(String.class);
        return response;

    }



    @PostConstruct
    public void test(){

        ObjectMapper objectMapper = new ObjectMapper();




        //System.out.println(sortedPlayers);
        System.out.println(getMatchIds("EUROPE" , "NrdsHdhGbTGP4SQ-ntvqVuLq7jsAp-JVuBoyQZsNzEEuoFi4vjjVqIaDqmr_t59C7ERTA7SQUpZfCA"));
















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








    }




}
