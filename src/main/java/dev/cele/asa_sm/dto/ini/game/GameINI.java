package dev.cele.asa_sm.dto.ini.game;

import dev.cele.asa_sm.dto.ini.IniExtraMap;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Getter @Setter
public class GameINI {
    private ShooterGameMode shooterGameMode = new ShooterGameMode();

    //sections not modeled by this class, each key can have multiple values
    @IniExtraMap
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private Map<String, Map<String, List<String>>> extraIniMap = new LinkedHashMap<>();
}
