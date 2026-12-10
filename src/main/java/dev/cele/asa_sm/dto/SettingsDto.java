package dev.cele.asa_sm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SettingsDto {
    private String theme = "classpath:/dev/cele/asa_sm/themes/nord.theme.json";

    /** check for a new release at startup and offer to install it */
    private Boolean autoUpdate = true;

    /** release tag the user chose to skip ("Skip this version") */
    private String ignoredUpdateVersion = "";
}
