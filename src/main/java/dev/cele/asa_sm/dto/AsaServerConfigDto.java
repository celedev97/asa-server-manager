package dev.cele.asa_sm.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import dev.cele.asa_sm.Const;
import dev.cele.asa_sm.dto.ini.game.GameINI;
import dev.cele.asa_sm.dto.ini.game_user_settings.GameUserSettingsINI;
import dev.cele.asa_sm.enums.MapsEnum;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.nio.file.Path;
import java.util.*;
import java.util.function.Consumer;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@FieldNameConstants
@Slf4j
public class AsaServerConfigDto {

    //region stuff for management of profiles
    @JsonIgnore
    private Boolean justImported = false;
    private String customInstallPath = null;

    public Path getServerPath(){
        if(customInstallPath != null){
            return Path.of(customInstallPath);
        }else{
            return Const.SERVERS_DIR.resolve(guid);
        }
    }

    //endregion

    //region stuff for the unsaved variable
    @JsonIgnore
    private Boolean unsaved = false;
    public void setUnsaved(Boolean value){
        unsaved = value;
        unsavedChangeListeners.forEach(listener -> listener.accept(value));
    }

    @JsonIgnore
    private List<Consumer<Boolean>> unsavedChangeListeners = new ArrayList<>();
    @JsonIgnore
    public void addUnsavedChangeListener(Consumer<Boolean> listener){
        unsavedChangeListeners.add(listener);
    }
    @JsonIgnore
    public void removeUnsavedChangeListener(Consumer<Boolean> listener){
        unsavedChangeListeners.remove(listener);
    }
    //endregion

    //region Administration
    private String map = MapsEnum.THE_ISLAND.getMapName();
    private String guid = UUID.randomUUID().toString();

    private String profileName = "Server";
    private String serverName = "";

    private String serverPassword = "";
    private String serverAdminPassword = "";
    private String serverSpectatorPassword = "";

    private int serverPort = 7777;
    private int serverQueryPort = 27015;
    @ExtraCommandLineArgument("WinLiveMaxPlayers") @IgnoreIfEqual(type = Integer.class, value = "70")
    private int serverMaxPlayers = 70;

    private Boolean rconEnabled = false;
    private int rconPort = 27020;
    private int rconServerLogBuffer = 600;

    @ExtraCommandLineArgument("mods")
    private String modIds = "";

    @ExtraCommandLineArgument("MaxNumOfSaveBackups") @IgnoreIfEqual(type = Integer.class, value = "20")
    private Integer maxBackupQuantity = 20;
    //endregion


    GameUserSettingsINI gameUserSettingsINI = new GameUserSettingsINI();
    GameINI gameINI = new GameINI();


    @ExtraCommandLineArgument(value = "NoBattlEye", invertBoolean = true)
    private Boolean battlEye = false;

    @ExtraCommandLineArgument("EnableIdlePlayerKick")
    private Boolean enableIdlePlayerKick = false;

    @ExtraCommandLineArgument("culture")
    private String culture = null;

    @ExtraCommandLineArgument(value = "insecure")
    private Boolean vacDisabled = false;

    @ExtraCommandLineArgument("noantispeedhack")
    private Boolean antiSpeedHackDisabled = false;

    @ExtraCommandLineArgument("speedhackbias") @IgnoreIfEqual(type = Double.class, value = "1.0")
    private Double speedHackBias = 1.0;

    @ExtraCommandLineArgument("nocombineclientmoves")
    private Boolean disablePlayerMovePhysicsOptimization = false;

    @ExtraCommandLineArgument("servergamelog")
    private Boolean serverGameLog = false;

    @ExtraCommandLineArgument("NoHangDetection")
    private Boolean disableHangDetection = false;

    @ExtraCommandLineArgument("nodinos")
    private Boolean disableDinos = false;

    @ExtraCommandLineArgument("noundermeshchecking")
    private Boolean noUnderMeshChecking = false;

    @ExtraCommandLineArgument("noundermeshkilling")
    private Boolean noUnderMeshKilling = false;

    @ExtraCommandLineArgument("SecureSendArKPayload")
    private Boolean creatureUploadIssueProtection = false;

    @ExtraCommandLineArgument("UseSecureSpawnRules")
    private Boolean secureItemDinoSpawnRules = false;

    @ExtraCommandLineArgument("UseItemDupeCheck")
    private Boolean additionalDupeProtection = false;

    @ExtraCommandLineArgument("ForceRespawnDinos")
    private Boolean forceRespawnDinos = false;

    @ExtraCommandLineArgument("StasisKeepControllers")
    private Boolean stasisKeepControllers = false;

    @ExtraCommandLineArgument("structurememopts")
    private Boolean structureMemoryOptimizations = false;

    @ExtraCommandLineArgument("UseStructureStasisGrid")
    private Boolean useStructureStasisGrid = false;

    @ExtraCommandLineArgument("servergamelogincludetribelogs")
    private Boolean serverGameLogIncludeTribeLogs = false;

    @ExtraCommandLineArgument("ServerRCONOutputTribeLogs")
    private Boolean serverRCONOutputTribeLogs = false;

    @ExtraCommandLineArgument("NotifyAdminCommandsInChat")
    private Boolean adminLogsToAdminChat = false;

    @ExtraCommandLineArgument("ServerPlatform")
    private String serverPlatform = "ALL";

    //cluster / transfers
    @ExtraCommandLineArgument("clusterid")
    private String clusterId = null;

    @ExtraCommandLineArgument("ClusterDirOverride")
    private String clusterDirOverride = null;

    @ExtraCommandLineArgument("NoTransferFromFiltering")
    private Boolean noTransferFromFiltering = false;

    @ExtraCommandLineArgument("DisableCustomFoldersInTributeInventories")
    private Boolean disableCustomFoldersInTributeInventories = false;

    @ExtraCommandLineArgument("DisableRailgunPVP")
    private Boolean disableRailgunPVP = false;

    //needed by Epic/crossplay clients to connect
    @ExtraCommandLineArgument("PublicIPForEpic")
    private String publicIPForEpic = null;

    //mods
    @ExtraCommandLineArgument("passivemods")
    private String passiveModIds = "";

    @ExtraCommandLineArgument("TotalConversionMod")
    private String totalConversionMod = null;

    //networking
    /** IP to bind to, written as ?MultiHome=ip plus -MULTIHOME */
    private String multiHomeIp = null;

    @ExtraCommandLineArgument("UseVivox")
    private Boolean useVivox = false;

    @ExtraCommandLineArgument("MaxConnectionsPerIP")
    private Integer maxConnectionsPerIP = null;

    @ExtraCommandLineArgument("ServerAllowAnsel")
    private Boolean serverAllowAnsel = false;

    @ExtraCommandLineArgument("webalarm")
    private Boolean webAlarm = false;

    @ExtraCommandLineArgument("exclusivejoin")
    private Boolean exclusiveJoin = false;

    //gameplay
    @ExtraCommandLineArgument("NoWildBabies")
    private Boolean noWildBabies = false;

    @ExtraCommandLineArgument("ForceAllowCaveFlyers")
    private Boolean forceAllowCaveFlyers = false;

    @ExtraCommandLineArgument("imprintlimit") @IgnoreIfEqual(type = Integer.class, value = "100")
    private Integer imprintLimit = 100;

    @ExtraCommandLineArgument("AllowFlyerSpeedLeveling")
    private Boolean allowFlyerSpeedLevelingFlag = false;

    @ExtraCommandLineArgument("UseTameEffectivenessClamp")
    private Boolean useTameEffectivenessClamp = false;

    //performance
    @ExtraCommandLineArgument("GBUsageToForceRestart") @IgnoreIfEqual(type = Integer.class, value = "35")
    private Integer gbUsageToForceRestart = 35;

    @ExtraCommandLineArgument("AlwaysTickDedicatedSkeletalMeshes")
    private Boolean alwaysTickDedicatedSkeletalMeshes = false;

    @ExtraCommandLineArgument("disabledinonetrangescaling")
    private Boolean disableDinoNetRangeScaling = false;

    @ExtraCommandLineArgument("UseServerNetSpeedCheck")
    private Boolean useServerNetSpeedCheck = false;

    //saves
    /** ?AltSaveDirectoryName=, used for clusters sharing the same install */
    private String altSaveDirectoryName = null;

    @ExtraCommandLineArgument("newsaveformat")
    private Boolean newSaveFormat = false;

    @ExtraCommandLineArgument("usestore")
    private Boolean useStore = false;

    @ExtraCommandLineArgument("converttostore")
    private Boolean convertToStore = false;

    @ExtraCommandLineArgument("MinimumTimeBetweenInventoryRetrieval") @IgnoreIfEqual(type = Integer.class, value = "3600")
    private Integer minimumTimeBetweenInventoryRetrieval = 3600;

    //events and cosmetics
    @ExtraCommandLineArgument("DisableCustomCosmetics")
    private Boolean disableCustomCosmetics = false;

    @ExtraCommandLineArgument("DoCustomCosmeticValidation")
    private Boolean doCustomCosmeticValidation = false;

    @ExtraCommandLineArgument("ServerUseEventColors")
    private Boolean serverUseEventColors = false;

    @ExtraCommandLineArgument("EasterColors")
    private Boolean easterColors = false;

    /** ?EventColorsChanceOverride=0..1 */
    private Double eventColorsChanceOverride = null;

    @ExtraCommandLineArgument("NewYearEvent")
    private Boolean newYearEvent = false;

    /** ?NewYear1UTC= / ?NewYear2UTC=, unix timestamps of the fireworks */
    private String newYear1UTC = null;
    private String newYear2UTC = null;

    //region options added for the 1.0 release (wiki audit)
    @ExtraCommandLineArgument("ActiveEvent")
    private String activeEvent = null;
    @ExtraCommandLineArgument("CustomNotificationURL")
    private String customNotificationUrl = null;
    @ExtraCommandLineArgument("CustomAdminCommandTrackingURL")
    private String customAdminCommandTrackingUrl = null;
    @ExtraCommandLineArgument("CustomMerticsURL")
    private String customMetricsUrl = null;
    @ExtraCommandLineArgument("ServerIP")
    private String serverIp = null;
    @ExtraCommandLineArgument("NitradoQueryPort")
    private Integer nitradoQueryPort = null;
    @ExtraCommandLineArgument("DormancyNetMultiplier")
    private Double dormancyNetMultiplier = null;
    @ExtraCommandLineArgument("StructureDestructionTag")
    private String structureDestructionTag = null;
    @ExtraCommandLineArgument("disableCharacterTracker")
    private Boolean disableCharacterTracker = false;
    @ExtraCommandLineArgument("DisableDupeLogDeletes")
    private Boolean disableDupeLogDeletes = false;
    @ExtraCommandLineArgument("ForceDupeLog")
    private Boolean forceDupeLog = false;
    @ExtraCommandLineArgument("ignoredupeditems")
    private Boolean ignoreDupedItems = false;
    @ExtraCommandLineArgument("EnableVictoryCoreDupeCheck")
    private Boolean enableVictoryCoreDupeCheck = false;
    @ExtraCommandLineArgument("EnableSteelShield")
    private Boolean enableSteelShield = false;
    @ExtraCommandLineArgument("pauseonddos")
    private Boolean pauseOnDDoS = false;
    @ExtraCommandLineArgument("BattlEyeServerRecheck")
    private Boolean battlEyeServerRecheck = false;
    @ExtraCommandLineArgument("AllowChatSpam")
    private Boolean allowChatSpam = false;
    @ExtraCommandLineArgument("EnableOfficialOnlyVersioningCode")
    private Boolean enableOfficialOnlyVersioningCode = false;
    @ExtraCommandLineArgument("NoAI")
    private Boolean noAI = false;
    @ExtraCommandLineArgument("NoDinosExceptForcedSpawn")
    private Boolean noDinosExceptForcedSpawn = false;
    @ExtraCommandLineArgument("NoDinosExceptStreamingSpawn")
    private Boolean noDinosExceptStreamingSpawn = false;
    @ExtraCommandLineArgument("NoDinosExceptManualSpawn")
    private Boolean noDinosExceptManualSpawn = false;
    @ExtraCommandLineArgument("NoDinosExceptWaterSpawn")
    private Boolean noDinosExceptWaterSpawn = false;
    @ExtraCommandLineArgument("UnstasisDinoObstructionCheck")
    private Boolean unstasisDinoObstructionCheck = false;
    @ExtraCommandLineArgument("ForceIgnoreSingleplayerSpawnRangeCheck")
    private Boolean forceIgnoreSingleplayerSpawnRangeCheck = false;
    @ExtraCommandLineArgument("nofishloot")
    private Boolean noFishLoot = false;
    @ExtraCommandLineArgument("ClearOldItems")
    private Boolean clearOldItems = false;
    @ExtraCommandLineArgument("NoBiomeWalls")
    private Boolean noBiomeWalls = false;
    @ExtraCommandLineArgument("pveallowtribewar")
    private Boolean pveAllowTribeWar = false;
    @ExtraCommandLineArgument("pvedisallowtribewar")
    private Boolean pveDisallowTribeWar = false;
    @ExtraCommandLineArgument("PVPDisablePenetratingHits")
    private Boolean pvpDisablePenetratingHits = false;
    @ExtraCommandLineArgument("vday")
    private Boolean vday = false;
    @ExtraCommandLineArgument("noperfthreads")
    private Boolean noPerfThreads = false;
    @ExtraCommandLineArgument("forceuseperfthreads")
    private Boolean forceUsePerfThreads = false;
    @ExtraCommandLineArgument("onethread")
    private Boolean oneThread = false;
    @ExtraCommandLineArgument("norhithread")
    private Boolean noRhiThread = false;
    @ExtraCommandLineArgument("lowmemory")
    private Boolean lowMemory = false;
    @ExtraCommandLineArgument("nomemorybias")
    private Boolean noMemoryBias = false;
    @ExtraCommandLineArgument("nodormancythrottling")
    private Boolean noDormancyThrottling = false;
    @ExtraCommandLineArgument("dedihibernation")
    private Boolean dediHibernation = false;
    @ExtraCommandLineArgument("PreventHibernation")
    private Boolean preventHibernation = false;
    @ExtraCommandLineArgument("forcedisablemeshchecking")
    private Boolean forceDisableMeshChecking = false;
    @ExtraCommandLineArgument("nosound")
    private Boolean noSound = false;
    @ExtraCommandLineArgument("nomansky")
    private Boolean noManSky = false;
    @ExtraCommandLineArgument("vulkan")
    private Boolean vulkan = false;
    @ExtraCommandLineArgument("LANPLAY")
    private Boolean lanPlay = false;
    @ExtraCommandLineArgument("inlinesaveload")
    private Boolean inlineSaveLoad = false;
    @ExtraCommandLineArgument("noninlinesaveload")
    private Boolean noInlineSaveLoad = false;
    @ExtraCommandLineArgument("oldsaveformat")
    private Boolean oldSaveFormat = false;
    @ExtraCommandLineArgument("usecache")
    private Boolean useCache = false;
    @ExtraCommandLineArgument("BackupTransferPlayerDatas")
    private Boolean backupTransferPlayerDatas = false;
    @ExtraCommandLineArgument("ReloadedForBackup")
    private Boolean reloadedForBackup = false;
    @ExtraCommandLineArgument("PreventTotalConversionSaveDir")
    private Boolean preventTotalConversionSaveDir = false;
    @ExtraCommandLineArgument("parseservertojson")
    private Boolean parseServerToJson = false;

    /** ?MapPlayerLocation=, false hides the player position on the map; null leaves the game default */
    private Boolean mapPlayerLocation = null;
    //endregion


    private String additionalServerArgs = "";

    @JsonIgnore
    public String[] getCommand() {
        List<String> mainArgs = new ArrayList<>();

        mainArgs.add(map);
        mainArgs.add("listen");

        //name and password
        if (!serverName.isEmpty()) mainArgs.add("SessionName=" + serverName);

        if (!StringUtils.isEmpty(serverPassword)) mainArgs.add("ServerPassword=" + serverPassword);
        if (!StringUtils.isEmpty(serverSpectatorPassword)) mainArgs.add("SpectatorPassword=" + serverSpectatorPassword);

        //networking
        if (serverQueryPort != 0) mainArgs.add("QueryPort=" + serverQueryPort);

        //TODO: move RCON config to the ini file?
        if (rconEnabled) {
            mainArgs.add("RCONEnabled=True");
            mainArgs.add("RCONPort=" + rconPort);
            mainArgs.add("RCONServerGameLogBuffer=" + rconServerLogBuffer);
        }

        if (!StringUtils.isBlank(multiHomeIp)) mainArgs.add("MultiHome=" + multiHomeIp.trim());
        if (mapPlayerLocation != null) mainArgs.add("MapPlayerLocation=" + mapPlayerLocation);
        if (!StringUtils.isBlank(altSaveDirectoryName)) mainArgs.add("AltSaveDirectoryName=" + altSaveDirectoryName.trim());
        if (eventColorsChanceOverride != null) mainArgs.add("EventColorsChanceOverride=" + eventColorsChanceOverride);
        if (Boolean.TRUE.equals(newYearEvent)) {
            if (!StringUtils.isBlank(newYear1UTC)) mainArgs.add("NewYear1UTC=" + newYear1UTC.trim());
            if (!StringUtils.isBlank(newYear2UTC)) mainArgs.add("NewYear2UTC=" + newYear2UTC.trim());
        }

        //on ASA the admin password must be the LAST "?" argument
        if (!StringUtils.isEmpty(serverAdminPassword)) mainArgs.add("ServerAdminPassword=" + serverAdminPassword);


        //extra separate args
        List<String> extraArgs = new ArrayList<>();

        //on ASA the port must be passed with -port, ?Port= is ignored (defaults to 7777)
        if (serverPort != 0) extraArgs.add("-port=" + serverPort);

        if (!StringUtils.isBlank(multiHomeIp)) extraArgs.add("-MULTIHOME");

        //flags that are required for some GameUserSettings.ini values to take effect
        var serverSettings = gameUserSettingsINI.getServerSettings();
        if (serverSettings != null) {
            if (!StringUtils.isEmpty(serverSettings.getCustomDynamicConfigUrl())) extraArgs.add("-UseDynamicConfig");
            var autoDestroyMultiplier = serverSettings.getAutoDestroyOldStructuresMultiplier();
            if (autoDestroyMultiplier != null && autoDestroyMultiplier > 0) extraArgs.add("-AutoDestroyStructures");
        }

        var extraArgsFields = Arrays.stream(this.getClass().getDeclaredFields())
                .filter(it -> it.isAnnotationPresent(ExtraCommandLineArgument.class))
                .toList();

        for (var field : extraArgsFields) {
            var annotation = field.getAnnotation(ExtraCommandLineArgument.class);
            try {
                var argument = annotation.value().startsWith("-") ? annotation.value() : "-" + annotation.value();
                var value = field.get(this);

                //check if there's an ignoreIf annotation
                var ignoreIf = field.getAnnotation(IgnoreIfEqual.class);
                if(ignoreIf != null){
                    var ignoreIfValue = ignoreIf.value();
                    var realValue = field.get(this);

                    var ignore = false;

                    ignore = realValue != null && Objects.equals(ignoreIfValue, realValue.toString());

                    if(ignore) continue;
                }

                // if the field is null or empty, skip it
                if (value == null || value.toString().isEmpty()) continue;

                if(value instanceof Boolean){
                    if(annotation.invertBoolean()) {
                        value = !(Boolean) value;
                    }
                    if((Boolean) value){
                        extraArgs.add(argument);
                    }
                }else{
                    extraArgs.add(argument + "=" + value.toString());
                }

            } catch (IllegalAccessException e) {
                log.error("Error while getting value of field: " + field.getName(), e);
            }
        }

        //user provided extra args, split on whitespace while keeping "quoted values" together
        if (!StringUtils.isBlank(additionalServerArgs)) {
            var matcher = java.util.regex.Pattern.compile("[^\\s\"]*\"[^\"]*\"[^\\s\"]*|\\S+").matcher(additionalServerArgs);
            while (matcher.find()) extraArgs.add(matcher.group());
        }

        List<String> finalCommand = new ArrayList<>();
        finalCommand.add(
                getServerPath()
                        .resolve("ShooterGame/Binaries/Win64/ArkAscendedServer.exe")
                        .toAbsolutePath()
                        .toString()
        );
        finalCommand.add(String.join("?", mainArgs));
        finalCommand.addAll(extraArgs);

        return finalCommand.toArray(new String[0]);
    }

}
