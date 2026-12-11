package dev.cele.asa_sm.dto.ini.game_user_settings;

import com.fasterxml.jackson.annotation.JsonFormat;
import dev.cele.asa_sm.dto.ini.IniExtraMap;
import dev.cele.asa_sm.dto.ini.IniSection;
import dev.cele.asa_sm.dto.ini.IniValue;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

/** Ragnarok only options, null values are not written. */
@IniSection("Ragnarok")
@Getter @Setter
public class Ragnarok {
    @IniValue("AllowMultipleTamedUnicorns") //false
    private Boolean allowMultipleTamedUnicorns = null;
    @IniValue("EnableVolcano") //true
    private Boolean enableVolcano = null;
    @IniValue("UnicornSpawnInterval") //24 hours
    private Integer unicornSpawnInterval = null;
    @IniValue("VolcanoIntensity") //1
    private Double volcanoIntensity = null;
    @IniValue("VolcanoInterval") //0
    private Integer volcanoInterval = null;

    @IniExtraMap
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    Map<String, List<String>> extraIniMap;
}
