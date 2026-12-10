package dev.cele.asa_sm.dto.ini.game_user_settings;

import dev.cele.asa_sm.dto.ini.IniExtraMap;
import dev.cele.asa_sm.dto.ini.IniSection;
import dev.cele.asa_sm.dto.ini.IniValue;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@IniSection("MessageOfTheDay")
@Getter @Setter
public class MessageOfTheDay {
    @IniValue("Duration")
    private Integer duration = 20;

    @IniValue("Message")
    private String message = null;

    //extra keys not modeled by this class, a key can have multiple values (e.g. Game.ini ConfigOverrideItemMaxQuantity)
    @IniExtraMap
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    Map<String, List<String>> extraIniMap;
}
