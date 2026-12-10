package dev.cele.asa_sm.dto.ini.game_user_settings;

import dev.cele.asa_sm.dto.ini.IniExtraMap;
import dev.cele.asa_sm.dto.ini.IniSection;
import dev.cele.asa_sm.dto.ini.IniValue;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@IniSection("SessionSettings")
@Getter @Setter
public class SessionSettings {
    @IniValue("MultiHome")
    private String multiHome = null;
    @IniValue("Port")
    private Integer port = 7777;
    @IniValue("QueryPort")
    private Integer queryPort = 27015;
    @IniValue("SessionName")
    private String sessionName = "ARK #123456";

    //extra keys not modeled by this class, a key can have multiple values (e.g. Game.ini ConfigOverrideItemMaxQuantity)
    @IniExtraMap
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    Map<String, List<String>> extraIniMap;
}