package dev.cele.asa_sm.ui.components.server_tab_accordions;

import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.dto.ini.game_user_settings.ServerSettings;
import dev.cele.asa_sm.ui.components.AccordionPanel;
import dev.cele.asa_sm.ui.components.forms.SettingsForm;

import java.util.function.Supplier;

public class ChatAndNotificationsAccordion extends AccordionPanel {

    public ChatAndNotificationsAccordion(AsaServerConfigDto configDto) {
        super("Chat and Notifications", true);

        Supplier<ServerSettings> s = () -> configDto.getGameUserSettingsINI().getServerSettings();

        var form = SettingsForm.grid(2);
        form.checkbox("Enable Global Voice Chat",
                () -> s.get().getGlobalVoiceChat(), v -> s.get().setGlobalVoiceChat(v));
        form.checkbox("Enable 'Player Left' Notifications",
                () -> s.get().getAlwaysNotifyPlayerLeft(), v -> s.get().setAlwaysNotifyPlayerLeft(v));
        form.checkbox("Enable Proximity Text Chat",
                () -> s.get().getProximityChat(), v -> s.get().setProximityChat(v));
        form.checkboxInverted("Enable 'Player Joined' Notifications",
                () -> s.get().getDontAlwaysNotifyPlayerJoined(), v -> s.get().setDontAlwaysNotifyPlayerJoined(v));

        setContent(form);
    }
}
