package com.sloth.lol_stats.controllers;

import com.sloth.lol_stats.api.RiotApi;
import com.sloth.lol_stats.entries.Account;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PlayerController {
    private final RiotApi riotApi;

    public PlayerController(RiotApi riotApi) {
        this.riotApi = riotApi;
    }

    @GetMapping("/api/account/{name}/{tag}")
    public Account account(@PathVariable String name, @PathVariable String tag) {
        return riotApi.getAccount("europe", name, tag);
    }


}
