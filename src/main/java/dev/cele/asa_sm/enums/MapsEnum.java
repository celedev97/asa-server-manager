package dev.cele.asa_sm.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MapsEnum {
    THE_ISLAND("TheIsland_WP"),
    THE_CENTER("TheCenter_WP"),
    SCORCHED_EARTH("ScorchedEarth_WP"),
    ABERRATION("Aberration_WP"),
    EXTINCTION("Extinction_WP"),
    RAGNAROK("Ragnarok_WP"),
    ASTRAEOS("Astraeos_WP"),
    LOST_COLONY("LostColony_WP"),
    VALGUERO("Valguero_WP"),
    GENESIS("Genesis_WP"),
    /** needs the Club ARK mod (1005639) */
    CLUB_ARK("BobsMissions_WP"),
    ;

    private final String mapName;
}
