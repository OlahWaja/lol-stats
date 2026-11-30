package com.sloth.lol_stats.services;

import com.sloth.lol_stats.entries.ChampionList;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DataDragonService {
    private static final String VERSIONS_URL = "https://ddragon.leagueoflegends.com/api/versions.json";
    private static final Duration TTL = Duration.ofHours(6);

    private final RestClient client = RestClient.create();
    private String version;
    private Instant fetchedAt = Instant.EPOCH;

    private Map<String, String> championNames = Map.of();
    private String namesVersion;

    public synchronized String getVersion() {
        if (fetchedAt.isBefore(Instant.now().minus(TTL))) {
            try {
                List<String> versions = client.get()
                        .uri(VERSIONS_URL)
                        .retrieve()
                        .body(new ParameterizedTypeReference<List<String>>() {});
                if (versions != null && !versions.isEmpty()) {
                    version = versions.get(0);
                    fetchedAt = Instant.now();
                }
            } catch (Exception e) {
                // keep the old version if the request fails
            }
        }
        return version;
    }


    public synchronized Map<String, String> getChampionNames() {
        String v = getVersion();
        if (v != null && !v.equals(namesVersion)) {
            try {
                ChampionList list = client.get()
                        .uri("https://ddragon.leagueoflegends.com/cdn/{v}/data/en_US/champion.json", v)
                        .retrieve()
                        .body(ChampionList.class);
                if (list != null && list.getData() != null) {
                    Map<String, String> names = new HashMap<>();
                    list.getData().forEach((id, info) -> names.put(id, info.getName()));
                    championNames = names;
                    namesVersion = v;
                }
            } catch (Exception e) {
                // keep whatever we had before
            }
        }
        return championNames;
    }
}