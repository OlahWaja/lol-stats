package com.sloth.lol_stats.controllers;

import com.sloth.lol_stats.entries.Account;
import com.sloth.lol_stats.services.DataDragonService;
import com.sloth.lol_stats.services.LolStatsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProfileController {
    private final LolStatsService service;
    private final DataDragonService dataDragon;

    private static final int PAGE_SIZE = 5;


    public ProfileController(LolStatsService service, DataDragonService dataDragon) {
        this.service = service;
        this.dataDragon = dataDragon;

    }

    @GetMapping("/profile/{name}/{tag}")
    public String profile(@PathVariable String name, @PathVariable String tag, Model model) {
        Account account = service.getAccount(name, tag);
        model.addAttribute("account", account);
        model.addAttribute("puuid", account.getPuuid());
        model.addAttribute("matches", service.getRecentMatches(account.getPuuid(), 0, PAGE_SIZE));
        model.addAttribute("pageSize", PAGE_SIZE);
        model.addAttribute("ddVersion", dataDragon.getVersion());
        return "profile";
    }

    @GetMapping("/matches/{puuid}")
    public String moreMatches(@PathVariable String puuid, @RequestParam int start, Model model) {
        model.addAttribute("puuid", puuid);
        model.addAttribute("matches", service.getRecentMatches(puuid, Math.max(start, 0), PAGE_SIZE));
        model.addAttribute("ddVersion", dataDragon.getVersion());
        return "fragments/matches :: matchList";
    }
}