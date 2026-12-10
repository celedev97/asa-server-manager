package dev.cele.asa_sm.ui.components.server_tab_accordions;

import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.dto.ini.game_user_settings.ServerSettings;
import dev.cele.asa_sm.ui.components.AccordionPanel;
import dev.cele.asa_sm.ui.components.forms.SettingsForm;

import java.util.function.Supplier;

public class HUDAndVisuals extends AccordionPanel {

    public HUDAndVisuals(AsaServerConfigDto configDto) {
        super("HUD And Visuals", true);

        Supplier<ServerSettings> s = () -> configDto.getGameUserSettingsINI().getServerSettings();

        var form = SettingsForm.grid(3);
        form.checkbox("Allow Crosshair",
                () -> s.get().getServerCrosshair(), v -> s.get().setServerCrosshair(v));
        form.checkbox("Allow Third-Person View",
                () -> s.get().getAllowThirdPersonPlayer(), v -> s.get().setAllowThirdPersonPlayer(v));
        form.checkbox("Allow Player Gamma Settings in PvP",
                () -> s.get().getEnablePvPGamma(), v -> s.get().setEnablePvPGamma(v));
        form.checkboxInverted("Allow HUD",
                () -> s.get().getServerForceNoHUD(), v -> s.get().setServerForceNoHUD(v));
        form.checkbox("Show Floating Damage Text",
                () -> s.get().getShowFloatingDamageText(), v -> s.get().setShowFloatingDamageText(v));
        //checkbox means "allow", the ini option is inverted (DisablePvEGamma)
        form.checkboxInverted("Allow Player Gamma Settings in PvE",
                () -> s.get().getDisablePvEGamma(), v -> s.get().setDisablePvEGamma(v));
        form.checkbox("Allow Map Player Location",
                () -> s.get().getShowMapPlayerLocation(), v -> s.get().setShowMapPlayerLocation(v));
        form.checkbox("Allow Hit Markers",
                () -> s.get().getAllowHitMarkers(), v -> s.get().setAllowHitMarkers(v));

        setContent(form);
    }
}
