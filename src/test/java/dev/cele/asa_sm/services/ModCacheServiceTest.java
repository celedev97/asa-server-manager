package dev.cele.asa_sm.services;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ModCacheServiceTest {

    @Test
    void parseIdsIsTolerant() {
        assertEquals(List.of(900062, 1005639), ModCacheService.parseIds("900062, 1005639"));
        assertEquals(List.of(1, 2), ModCacheService.parseIds(",1,,abc,2,"));
        assertEquals(List.of(), ModCacheService.parseIds(""));
        assertEquals(List.of(), ModCacheService.parseIds(null));
    }
}
