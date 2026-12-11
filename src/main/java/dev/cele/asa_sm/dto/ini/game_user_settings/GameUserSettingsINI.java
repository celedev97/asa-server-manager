package dev.cele.asa_sm.dto.ini.game_user_settings;

import dev.cele.asa_sm.dto.ini.IniExtraMap;
import dev.cele.asa_sm.dto.ini.IniSection;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import org.ini4j.Profile;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Getter @Setter
public class GameUserSettingsINI {
    private ServerSettings ServerSettings = new ServerSettings();
    private SessionSettings SessionSettings = new SessionSettings();
    private MessageOfTheDay MessageOfTheDay = new MessageOfTheDay();
    private Ragnarok Ragnarok = new Ragnarok();

    //sections not modeled by this class, each key can have multiple values
    @IniExtraMap
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private Map<String, Map<String, List<String>>> extraIniMap = new LinkedHashMap<>();
}
