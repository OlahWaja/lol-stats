package com.sloth.lol_stats.entries;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParticipantTest {

    private Participant makePlayer(int kills, int deaths, int assists) {
        Participant p = new Participant();
        p.setKills(kills);
        p.setDeaths(deaths);
        p.setAssists(assists);
        return p;
    }

    @Test
    void kdaNormalGame() {
        Participant p = makePlayer(9, 2, 7);
        assertEquals(8.0, p.getKda(), 0.001);
    }

    @Test
    void kdaWithDecimals() {
        Participant p = makePlayer(3, 6, 4);
        assertEquals(1.1667, p.getKda(), 0.001);
    }

    @Test
    void kdaNoKills() {
        Participant p = makePlayer(0, 4, 2);
        assertEquals(0.5, p.getKda(), 0.001);
    }

    @Test
    void kdaZeroDeathsDividesByOne() {
        Participant p = makePlayer(5, 0, 3);
        assertEquals(8.0, p.getKda(), 0.001);
    }

    @Test
    void kdaAllZero() {
        Participant p = makePlayer(0, 0, 0);
        assertEquals(0.0, p.getKda(), 0.001);
    }

    @Test
    void csAddsMinionsAndJungle() {
        Participant p = new Participant();
        p.setTotalMinionsKilled(150);
        p.setNeutralMinionsKilled(37);
        assertEquals(187, p.getCs());
    }

    @Test
    void csWithNoFarm() {
        Participant p = new Participant();
        assertEquals(0, p.getCs());
    }
}