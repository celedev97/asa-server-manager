package dev.cele.asa_sm.ui.components.server_tab_accordions;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdvancedAccordionTest {

    @Test
    void iniLinesRoundTripKeepsRepeatedKeys() {
        var text = "ConfigOverrideItemMaxQuantity=(ItemClassString=\"A\")\r\n"
                + "garbage line\n"
                + "ConfigOverrideItemMaxQuantity=(ItemClassString=\"B\")\n"
                + "NPCReplacements=(FromClassName=\"X\",ToClassName=\"Y\")\n";
        var map = AdvancedAccordion.fromLines(text);
        assertEquals(List.of("(ItemClassString=\"A\")", "(ItemClassString=\"B\")"), map.get("ConfigOverrideItemMaxQuantity"));
        assertEquals(2, map.size());
        assertEquals(map, AdvancedAccordion.fromLines(AdvancedAccordion.toLines(map)));
    }

    @Test
    void emptyInput() {
        assertTrue(AdvancedAccordion.fromLines("").isEmpty());
        assertEquals("", AdvancedAccordion.toLines(null));
    }
}
