package com.sloth.lol_stats.entries;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RegionTest {

    @Test
    void fromIgnoresCase() {
        assertEquals(Region.EUW, Region.from("euw"));
        assertEquals(Region.EUW, Region.from("EUW"));
        assertEquals(Region.EUW, Region.from("Euw"));
    }

    @Test
    void euwValues() {
        assertEquals("euw1", Region.EUW.getPlatform());
        assertEquals("europe", Region.EUW.getRouting());
    }

    @Test
    void naValues() {
        assertEquals("na1", Region.NA.getPlatform());
        assertEquals("americas", Region.NA.getRouting());
    }

    @Test
    void krValues() {
        assertEquals("kr", Region.KR.getPlatform());
        assertEquals("asia", Region.KR.getRouting());
    }

    @Test
    void unknownRegionGives404() {
        ResponseStatusException e = assertThrows(ResponseStatusException.class, () -> Region.from("xx"));
        assertEquals(404, e.getStatusCode().value());
    }

    @Test
    void emptyStringGives404() {
        ResponseStatusException e = assertThrows(ResponseStatusException.class, () -> Region.from(""));
        assertEquals(404, e.getStatusCode().value());
    }

    @Test
    void platformNameIsNotAValidRegion() {
        assertThrows(ResponseStatusException.class, () -> Region.from("euw1"));
    }

    @Test
    void allRegionsHaveValidRouting() {
        List<String> valid = List.of("europe", "americas", "asia", "sea");
        for (Region r : Region.values()) {
            assertTrue(valid.contains(r.getRouting()), r + " has a bad routing value");
        }
    }
}