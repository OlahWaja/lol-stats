## LoL Stats

LoL Stats is a small web app for League of Legends.
With the app you can search a player by their summoner ID and see their ranked solo/duo rank, win rate and recent matches with full scoreboards.

![Searching for player, expanding a match and loading more](docs/lol_stats.gif)

## Features

- Player lookup by Riot ID (name + tag) across all regions
- Ranked solo/duo rank, LP and win rate
- Recent ranked matches with KDA, CS and champion icons
- Expandable matches showing both teams and every player
- "Load more" button that fetches older matches without reloading the page
- Friendly error pages for unknown players, rate limits and Riot outages

## Tech stack

- Java 21, Spring Boot 4, Maven
- Spring Data JPA with PostgreSQL
- Thymeleaf for server-side rendering, a little JavaScript for "Load more"
- Riot Games API and Data Dragon (champion icons and names)
- JUnit 5 for tests

## Architecture

Requests go controller → service → Riot API client. 
`LolStatsService` caches accounts and match data in PostgreSQL, so a match is only fetched from Riot once. 
This keeps the app inside Riot's rate limits and makes repeat lookups fast. 
All Riot calls live in one class (`RiotApi`), and `GlobalExceptionHandler` turns Riot errors (404, 429, outages) into readable error pages.


## How to run

You need Java 21, PostgreSQL and a Riot API key(The key can be generated for free at https://developer.riotgames.com and expires after 24 hours)

1. Create a database
2. Set the environment variables:
   ```
   RIOT_API_KEY=RGAPI-your-key-here
   DB_PASSWORD=your-postgres-password
   ```
3. Start the app
4. Open `http://localhost:8080/profile/<Region>/<name>/<tag>`


## Will add:

- A home page with a search form
- Items icons in the scoreboard
