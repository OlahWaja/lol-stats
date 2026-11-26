package com.sloth.lol_stats.controllers;

import com.sloth.lol_stats.entries.Account;
import com.sloth.lol_stats.services.LolStatsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProfileController {
    private final LolStatsService service;
    private static final int PAGE_SIZE = 5;


    public ProfileController(LolStatsService service) {
        this.service = service;
    }

    @GetMapping("/profile/{name}/{tag}")
    public String profile(@PathVariable String name, @PathVariable String tag,
                          @RequestParam(defaultValue = "0") int start, Model model) {
        start = Math.max(start, 0);
        Account account = service.getAccount(name, tag);
        model.addAttribute("account", account);
        model.addAttribute("matches", service.getRecentMatches(account.getPuuid(), start, PAGE_SIZE));
        model.addAttribute("start", start);
        model.addAttribute("pageSize", PAGE_SIZE);
        return "profile";}
}