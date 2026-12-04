package com.sloth.lol_stats.entries;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


// account/match use regional routing, league uses the platform
public enum Region {
    EUW("euw1", "europe"),
    EUNE("eun1", "europe"),
    TR("tr1", "europe"),
    RU("ru", "europe"),
    ME("me1", "europe"),
    NA("na1", "americas"),
    BR("br1", "americas"),
    LAN("la1", "americas"),
    LAS("la2", "americas"),
    KR("kr", "asia"),
    JP("jp1", "asia"),
    OCE("oc1", "sea"),
    SG("sg2", "sea"),
    TW("tw2", "sea"),
    VN("vn2", "sea");

    private final String platform;
    private final String routing;

    Region(String platform, String routing) {
        this.platform = platform;
        this.routing = routing;
    }

    public String getPlatform() { return platform; }
    public String getRouting() { return routing; }

    public static Region from(String value) {
        try {
            return valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Unknown region: " + value);
        }
    }
}