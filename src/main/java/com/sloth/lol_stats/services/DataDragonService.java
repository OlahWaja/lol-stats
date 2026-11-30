package com.sloth.lol_stats.services;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Service
public class DataDragonService {
    private static final String VERSIONS_URL = "https://ddragon.leagueoflegends.com/api/versions.json";
    private static final Duration TTL = Duration.ofHours(6);

    private final RestClient client = RestClient.create();
    private String version;
    private Instant fetchedAt = Instant.EPOCH;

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
}