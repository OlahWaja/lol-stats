package com.sloth.lol_stats.controllers;

import com.sloth.lol_stats.entries.Account;
import com.sloth.lol_stats.entries.Region;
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

    @GetMapping("/profile/{region}/{name}/{tag}")
    public String profile(@PathVariable String region, @PathVariable String name, @PathVariable String tag, Model model) {
        Region r = Region.from(region);
        String cleanTag = tag.trim().replaceFirst("^#", "");
        Account account = service.getAccount(r, name.trim(), cleanTag);
        model.addAttribute("account", account);
        model.addAttribute("puuid", account.getPuuid());
        model.addAttribute("region", r.name());
        model.addAttribute("regions", Region.values());
        model.addAttribute("ranks", service.getRanks(r, account.getPuuid()));
        model.addAttribute("matches", service.getRecentMatches(r, account.getPuuid(), 0, PAGE_SIZE));
        model.addAttribute("pageSize", PAGE_SIZE);
        model.addAttribute("ddVersion", dataDragon.getVersion());
        model.addAttribute("championNames", dataDragon.getChampionNames());
        return "profile";
    }

    @GetMapping("/matches/{region}/{puuid}")
    public String moreMatches(@PathVariable String region, @PathVariable String puuid, @RequestParam int start, Model model) {
        Region r = Region.from(region);
        model.addAttribute("puuid", puuid);
        model.addAttribute("region", r.name());
        model.addAttribute("matches", service.getRecentMatches(r, puuid, Math.max(start, 0), PAGE_SIZE));
        model.addAttribute("ddVersion", dataDragon.getVersion());
        model.addAttribute("championNames", dataDragon.getChampionNames());
        return "fragments/matches :: matchList";
    }
}