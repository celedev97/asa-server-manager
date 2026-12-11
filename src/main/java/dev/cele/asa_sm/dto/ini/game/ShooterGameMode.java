package dev.cele.asa_sm.dto.ini.game;

import dev.cele.asa_sm.dto.ini.IniExtraMap;
import dev.cele.asa_sm.dto.ini.IniSection;
import dev.cele.asa_sm.dto.ini.IniValue;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

/*
Attribute index table
This table shows relationships between each stats attribute and its coded index

Index	Stats
0	 Health
1	 Stamina /  Charge Capacity
2	 Torpidity
3	 Oxygen /  Charge Regeneration
4	 Food
5	 Water
6	Temperature
7	 Weight
8	 Melee Damage /  Charge Emission Range
9	 Movement Speed /  Maewing's Nursing effectiveness
10	 Fortitude
11	 Crafting Speed

MutagenLevelBoost[<Stat_ID>]=<integer>
MutagenLevelBoost_Bred[<Stat_ID>]=<integer>

PlayerBaseStatMultipliers[<attribute>]=<multiplier>
* */


@IniSection("/Script/ShooterGame.ShooterGameMode")
@Getter @Setter
public class ShooterGameMode {

    //MutagenLevelBoost default values: 5, 5, 0, 0, 0, 0, 0, 5, 5, 0, 0, 0
    @IniValue("MutagenLevelBoost[0]")
    private Integer mutagenLevelBoostHealth = 5;

    @IniValue("MutagenLevelBoost[1]")
    private Integer mutagenLevelBoostStamina = 5;

    @IniValue("MutagenLevelBoost[2]")
    private Integer mutagenLevelBoostTorpidity = 0;

    @IniValue("MutagenLevelBoost[3]")
    private Integer mutagenLevelBoostOxygen = 0;

    @IniValue("MutagenLevelBoost[4]")
    private Integer mutagenLevelBoostFood = 0;

    @IniValue("MutagenLevelBoost[5]")
    private Integer mutagenLevelBoostWater = 0;

@IniValue("MutagenLevelBoost[6]")
    private Integer mutagenLevelBoostTemperature = 0;

    @IniValue("MutagenLevelBoost[7]")
    private Integer mutagenLevelBoostWeight = 5;

    @IniValue("MutagenLevelBoost[8]")
    private Integer mutagenLevelBoostMeleeDamage = 5;

    @IniValue("MutagenLevelBoost[9]")
    private Integer mutagenLevelBoostMovementSpeed = 0;

    @IniValue("MutagenLevelBoost[10]")
    private Integer mutagenLevelBoostFortitude = 0;

    @IniValue("MutagenLevelBoost[11]")
    private Integer mutagenLevelBoostCraftingSpeed = 0;

    //MutagenLevelBoost_Bred default values: 1, 1, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0
    @IniValue("MutagenLevelBoost_Bred[0]")
    private Integer mutagenLevelBoostBredHealth = 1;

    @IniValue("MutagenLevelBoost_Bred[1]")
    private Integer mutagenLevelBoostBredStamina = 1;

    @IniValue("MutagenLevelBoost_Bred[2]")
    private Integer mutagenLevelBoostBredTorpidity = 0;

    @IniValue("MutagenLevelBoost_Bred[3]")
    private Integer mutagenLevelBoostBredOxygen = 0;

    @IniValue("MutagenLevelBoost_Bred[4]")
    private Integer mutagenLevelBoostBredFood = 0;

    @IniValue("MutagenLevelBoost_Bred[5]")
    private Integer mutagenLevelBoostBredWater = 0;

    @IniValue("MutagenLevelBoost_Bred[6]")
    private Integer mutagenLevelBoostBredTemperature = 0;

    @IniValue("MutagenLevelBoost_Bred[7]")
    private Integer mutagenLevelBoostBredWeight = 1;

    @IniValue("MutagenLevelBoost_Bred[8]")
    private Integer mutagenLevelBoostBredMeleeDamage = 1;

    @IniValue("MutagenLevelBoost_Bred[9]")
    private Integer mutagenLevelBoostBredMovementSpeed = 0;

    @IniValue("MutagenLevelBoost_Bred[10]")
    private Integer mutagenLevelBoostBredFortitude = 0;

    @IniValue("MutagenLevelBoost_Bred[11]")
    private Integer mutagenLevelBoostBredCraftingSpeed = 0;

    //region Player Stats
    //PlayerBaseStatMultipliers, default values: all 1.0
    @IniValue("PlayerBaseStatMultipliers[0]")
    private Double playerBaseStatMultipliersHealth = 1.0;

    @IniValue("PlayerBaseStatMultipliers[1]")
    private Double playerBaseStatMultipliersStamina = 1.0;

    @IniValue("PlayerBaseStatMultipliers[2]")
    private Double playerBaseStatMultipliersTorpidity = 1.0;

    @IniValue("PlayerBaseStatMultipliers[3]")
    private Double playerBaseStatMultipliersOxygen = 1.0;

    @IniValue("PlayerBaseStatMultipliers[4]")
    private Double playerBaseStatMultipliersFood = 1.0;

    @IniValue("PlayerBaseStatMultipliers[5]")
    private Double playerBaseStatMultipliersWater = 1.0;

    @IniValue("PlayerBaseStatMultipliers[6]")
    private Double playerBaseStatMultipliersTemperature = 1.0;

    @IniValue("PlayerBaseStatMultipliers[7]")
    private Double playerBaseStatMultipliersWeight = 1.0;

    @IniValue("PlayerBaseStatMultipliers[8]")
    private Double playerBaseStatMultipliersMeleeDamage = 1.0;

    @IniValue("PlayerBaseStatMultipliers[9]")
    private Double playerBaseStatMultipliersMovementSpeed = 1.0;

    @IniValue("PlayerBaseStatMultipliers[10]")
    private Double playerBaseStatMultipliersFortitude = 1.0;

    @IniValue("PlayerBaseStatMultipliers[11]")
    private Double playerBaseStatMultipliersCraftingSpeed = 1.0;

    //PerLevelStatsMultiplier_Player, default values: all 1.0
    @IniValue("PerLevelStatsMultiplier_Player[0]")
    private Double perLevelStatsMultiplierPlayerHealth = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[1]")
    private Double perLevelStatsMultiplierPlayerStamina = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[2]")
    private Double perLevelStatsMultiplierPlayerTorpidity = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[3]")
    private Double perLevelStatsMultiplierPlayerOxygen = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[4]")
    private Double perLevelStatsMultiplierPlayerFood = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[5]")
    private Double perLevelStatsMultiplierPlayerWater = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[6]")
    private Double perLevelStatsMultiplierPlayerTemperature = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[7]")
    private Double perLevelStatsMultiplierPlayerWeight = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[8]")
    private Double perLevelStatsMultiplierPlayerMeleeDamage = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[9]")
    private Double perLevelStatsMultiplierPlayerMovementSpeed = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[10]")
    private Double perLevelStatsMultiplierPlayerFortitude = 1.0;

    @IniValue("PerLevelStatsMultiplier_Player[11]")
    private Double perLevelStatsMultiplierPlayerCraftingSpeed = 1.0;

    //endregion

    //region Dino stats
    //PerLevelStatsMultiplier_DinoWild, default all 1
    @IniValue("PerLevelStatsMultiplier_DinoWild[0]")
    private Double perLevelStatsMultiplierDinoWildHealth = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[1]")
    private Double perLevelStatsMultiplierDinoWildStamina = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[2]")
    private Double perLevelStatsMultiplierDinoWildTorpidity = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[3]")
    private Double perLevelStatsMultiplierDinoWildOxygen = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[4]")
    private Double perLevelStatsMultiplierDinoWildFood = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[5]")
    private Double perLevelStatsMultiplierDinoWildWater = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[6]")
    private Double perLevelStatsMultiplierDinoWildTemperature = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[7]")
    private Double perLevelStatsMultiplierDinoWildWeight = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[8]")
    private Double perLevelStatsMultiplierDinoWildMeleeDamage = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[9]")
    private Double perLevelStatsMultiplierDinoWildMovementSpeed = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[10]")
    private Double perLevelStatsMultiplierDinoWildFortitude = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoWild[11]")
    private Double perLevelStatsMultiplierDinoWildCraftingSpeed = 1.0;


    //PerLevelStatsMultiplier_DinoTamed default: 0.2 health, 0.17 damage, all the others 1
    @IniValue("PerLevelStatsMultiplier_DinoTamed[0]")
    private Double perLevelStatsMultiplierDinoTamedHealth = 0.2;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[1]")
    private Double perLevelStatsMultiplierDinoTamedStamina = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[2]")
    private Double perLevelStatsMultiplierDinoTamedTorpidity = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[3]")
    private Double perLevelStatsMultiplierDinoTamedOxygen = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[4]")
    private Double perLevelStatsMultiplierDinoTamedFood = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[5]")
    private Double perLevelStatsMultiplierDinoTamedWater = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[6]")
    private Double perLevelStatsMultiplierDinoTamedTemperature = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[7]")
    private Double perLevelStatsMultiplierDinoTamedWeight = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[8]")
    private Double perLevelStatsMultiplierDinoTamedMeleeDamage = 0.17;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[9]")
    private Double perLevelStatsMultiplierDinoTamedMovementSpeed = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[10]")
    private Double perLevelStatsMultiplierDinoTamedFortitude = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed[11]")
    private Double perLevelStatsMultiplierDinoTamedCraftingSpeed = 1.0;

    //PerLevelStatsMultiplier_DinoTamed_Add: 0.14 health, 0.14 damage, all the others 1
    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[0]")
    private Double perLevelStatsMultiplierDinoTamedAddHealth = 0.14;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[1]")
    private Double perLevelStatsMultiplierDinoTamedAddStamina = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[2]")
    private Double perLevelStatsMultiplierDinoTamedAddTorpidity = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[3]")
    private Double perLevelStatsMultiplierDinoTamedAddOxygen = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[4]")
    private Double perLevelStatsMultiplierDinoTamedAddFood = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[5]")
    private Double perLevelStatsMultiplierDinoTamedAddWater = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[6]")
    private Double perLevelStatsMultiplierDinoTamedAddTemperature = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[7]")
    private Double perLevelStatsMultiplierDinoTamedAddWeight = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[8]")
    private Double perLevelStatsMultiplierDinoTamedAddMeleeDamage = 0.14;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[9]")
    private Double perLevelStatsMultiplierDinoTamedAddMovementSpeed = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[10]")
    private Double perLevelStatsMultiplierDinoTamedAddFortitude = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Add[11]")
    private Double perLevelStatsMultiplierDinoTamedAddCraftingSpeed = 1.0;

    //PerLevelStatsMultiplier_DinoTamed_Affinity: 0.44 health, 0.44 damage, all the others 1
    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[0]")
    private Double perLevelStatsMultiplierDinoTamedAffinityHealth = 0.44;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[1]")
    private Double perLevelStatsMultiplierDinoTamedAffinityStamina = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[2]")
    private Double perLevelStatsMultiplierDinoTamedAffinityTorpidity = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[3]")
    private Double perLevelStatsMultiplierDinoTamedAffinityOxygen = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[4]")
    private Double perLevelStatsMultiplierDinoTamedAffinityFood = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[5]")
    private Double perLevelStatsMultiplierDinoTamedAffinityWater = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[6]")
    private Double perLevelStatsMultiplierDinoTamedAffinityTemperature = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[7]")
    private Double perLevelStatsMultiplierDinoTamedAffinityWeight = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[8]")
    private Double perLevelStatsMultiplierDinoTamedAffinityMeleeDamage = 0.44;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[9]")
    private Double perLevelStatsMultiplierDinoTamedAffinityMovementSpeed = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[10]")
    private Double perLevelStatsMultiplierDinoTamedAffinityFortitude = 1.0;

    @IniValue("PerLevelStatsMultiplier_DinoTamed_Affinity[11]")
    private Double perLevelStatsMultiplierDinoTamedAffinityCraftingSpeed = 1.0;
    //endregion

    //region Player / Rules (keys from ark.wiki.gg Server_configuration, Game.ini section)
    @IniValue("PlayerHarvestingDamageMultiplier")
    private Double playerHarvestingDamageMultiplier = 1.0;
    @IniValue("MaxFallSpeedMultiplier")
    private Double maxFallSpeedMultiplier = 1.0;
    @IniValue("CraftingSkillBonusMultiplier")
    private Double craftingSkillBonusMultiplier = 1.0;
    @IniValue("SupplyCrateLootQualityMultiplier")
    private Double supplyCrateLootQualityMultiplier = 1.0;
    @IniValue("FishingLootQualityMultiplier")
    private Double fishingLootQualityMultiplier = 1.0;
    @IniValue("FuelConsumptionIntervalMultiplier")
    private Double fuelConsumptionIntervalMultiplier = 1.0;
    @IniValue("GlobalPoweredBatteryDurabilityDecreasePerSecond")
    private Double globalPoweredBatteryDurabilityDecreasePerSecond = 3.0;
    @IniValue("LimitNonPlayerDroppedItemsCount")
    private Integer limitNonPlayerDroppedItemsCount = 0;
    @IniValue("LimitNonPlayerDroppedItemsRange")
    private Integer limitNonPlayerDroppedItemsRange = 0;
    @IniValue("DestroyTamesOverLevelClamp")
    private Integer destroyTamesOverLevelClamp = 0;

    @IniValue("bShowCreativeMode")
    private Boolean showCreativeMode = false;
    @IniValue("bDisableFriendlyFire")
    private Boolean disableFriendlyFire = false;
    @IniValue("bPvEDisableFriendlyFire")
    private Boolean pveDisableFriendlyFire = false;
    @IniValue("bDisableLootCrates")
    private Boolean disableLootCrates = false;
    @IniValue("bUseCorpseLocator")
    private Boolean useCorpseLocator = true;
    @IniValue("bAllowUnlimitedRespecs")
    private Boolean allowUnlimitedRespecs = false;
    @IniValue("bAllowPlatformSaddleMultiFloors")
    private Boolean allowPlatformSaddleMultiFloors = false;
    @IniValue("bUseSingleplayerSettings")
    private Boolean useSingleplayerSettings = false;

    //custom recipes
    @IniValue("bAllowCustomRecipes")
    private Boolean allowCustomRecipes = true;
    @IniValue("CustomRecipeEffectivenessMultiplier")
    private Double customRecipeEffectivenessMultiplier = 1.0;
    @IniValue("CustomRecipeSkillMultiplier")
    private Double customRecipeSkillMultiplier = 1.0;

    //PvP respawn interval
    @IniValue("bIncreasePvPRespawnInterval")
    private Boolean increasePvPRespawnInterval = true;
    @IniValue("IncreasePvPRespawnIntervalCheckPeriod")
    private Double increasePvPRespawnIntervalCheckPeriod = 300.0;
    @IniValue("IncreasePvPRespawnIntervalMultiplier")
    private Double increasePvPRespawnIntervalMultiplier = 2.0;
    @IniValue("IncreasePvPRespawnIntervalBaseAmount")
    private Double increasePvPRespawnIntervalBaseAmount = 60.0;

    //PvP offline
    @IniValue("PreventOfflinePvPConnectionInvincibleInterval")
    private Double preventOfflinePvPConnectionInvincibleInterval = 5.0;

    //PvE schedule (hours of the day, 0-24 decimals)
    @IniValue("bAutoPvETimer")
    private Boolean autoPvETimer = false;
    @IniValue("bAutoPvEUseSystemTime")
    private Boolean autoPvEUseSystemTime = false;
    @IniValue("AutoPvEStartTimeSeconds") //0..86400
    private Double autoPvEStartTimeSeconds = 0.0;
    @IniValue("AutoPvEStopTimeSeconds") //0..86400
    private Double autoPvEStopTimeSeconds = 0.0;

    //tribes
    @IniValue("MaxNumberOfPlayersInTribe")
    private Integer maxNumberOfPlayersInTribe = 0;
    @IniValue("TribeSlotReuseCooldown")
    private Double tribeSlotReuseCooldown = 0.0;
    @IniValue("MaxAlliancesPerTribe")
    private Integer maxAlliancesPerTribe = 10;
    @IniValue("MaxTribesPerAlliance")
    private Integer maxTribesPerAlliance = 10;
    @IniValue("bPvEAllowTribeWar")
    private Boolean pveAllowTribeWar = true;
    @IniValue("bPvEAllowTribeWarCancel")
    private Boolean pveAllowTribeWarCancel = false;
    //endregion

    //region Item stat clamps (null = not clamped, not written)
    //index table: 0 Generic Quality, 1 Armor, 2 Max Durability, 3 Weapon Damage Percent, 4 Weapon Clip Ammo,
    //5 Hypothermal Insulation, 6 Weight, 7 Hyperthermal Insulation
    @IniValue("ItemStatClamps[0]")
    private Integer itemStatClampsGenericQuality = null;

    @IniValue("ItemStatClamps[1]")
    private Integer itemStatClampsArmor = null;

    @IniValue("ItemStatClamps[2]")
    private Integer itemStatClampsMaxDurability = null;

    @IniValue("ItemStatClamps[3]")
    private Integer itemStatClampsWeaponDamagePercent = null;

    @IniValue("ItemStatClamps[4]")
    private Integer itemStatClampsWeaponClipAmmo = null;

    @IniValue("ItemStatClamps[5]")
    private Integer itemStatClampsHypoInsulation = null;

    @IniValue("ItemStatClamps[6]")
    private Integer itemStatClampsWeight = null;

    @IniValue("ItemStatClamps[7]")
    private Integer itemStatClampsHyperInsulation = null;

    //endregion


    //region options added from the wiki (null = not written, the game uses the default in the comment)
    //dinos, breeding and taming
    @IniValue("bAllowUnclaimDinos") //true
    private Boolean allowUnclaimDinos = null;
    @IniValue("bAllowFlyerSpeedLeveling") //false, on ASA also needs bAllowSpeedLeveling
    private Boolean allowFlyerSpeedLeveling = null;
    @IniValue("bAllowSpeedLeveling") //false
    private Boolean allowSpeedLeveling = null;
    @IniValue("bDisableDinoBreeding") //false
    private Boolean disableDinoBreeding = null;
    @IniValue("bDisableDinoRiding") //false
    private Boolean disableDinoRiding = null;
    @IniValue("bDisableDinoTaming") //false
    private Boolean disableDinoTaming = null;
    @IniValue("bUseDinoLevelUpAnimations") //true
    private Boolean useDinoLevelUpAnimations = null;
    @IniValue("bUseTameLimitForStructuresOnly") //false
    private Boolean useTameLimitForStructuresOnly = null;
    @IniValue("bFlyerPlatformAllowUnalignedDinoBasing") //false
    private Boolean flyerPlatformAllowUnalignedDinoBasing = null;
    @IniValue("bPassiveDefensesDamageRiderlessDinos") //false
    private Boolean passiveDefensesDamageRiderlessDinos = null;
    @IniValue("BabyCuddleGracePeriodMultiplier") //1.0
    private Double babyCuddleGracePeriodMultiplier = null;
    @IniValue("BabyCuddleIntervalMultiplier") //1.0
    private Double babyCuddleIntervalMultiplier = null;
    @IniValue("BabyCuddleLoseImprintQualitySpeedMultiplier") //1.0
    private Double babyCuddleLoseImprintQualitySpeedMultiplier = null;
    @IniValue("BabyFoodConsumptionSpeedMultiplier") //1.0
    private Double babyFoodConsumptionSpeedMultiplier = null;
    @IniValue("BabyImprintAmountMultiplier") //1.0
    private Double babyImprintAmountMultiplier = null;
    @IniValue("BabyImprintingStatScaleMultiplier") //1.0
    private Double babyImprintingStatScaleMultiplier = null;
    @IniValue("BabyMatureSpeedMultiplier") //1.0
    private Double babyMatureSpeedMultiplier = null;
    @IniValue("EggHatchSpeedMultiplier") //1.0
    private Double eggHatchSpeedMultiplier = null;
    @IniValue("LayEggIntervalMultiplier") //1.0
    private Double layEggIntervalMultiplier = null;
    @IniValue("MatingIntervalMultiplier") //1.0
    private Double matingIntervalMultiplier = null;
    @IniValue("MatingSpeedMultiplier") //1.0
    private Double matingSpeedMultiplier = null;
    @IniValue("PassiveTameIntervalMultiplier") //1.0
    private Double passiveTameIntervalMultiplier = null;
    @IniValue("PoopIntervalMultiplier") //1.0
    private Double poopIntervalMultiplier = null;
    @IniValue("HairGrowthSpeedMultiplier") //1.0
    private Double hairGrowthSpeedMultiplier = null;
    @IniValue("DinoHarvestingDamageMultiplier") //3.2
    private Double dinoHarvestingDamageMultiplier = null;
    @IniValue("DinoTurretDamageMultiplier") //1.0
    private Double dinoTurretDamageMultiplier = null;
    @IniValue("TamedDinoCharacterFoodDrainMultiplier") //1.0
    private Double tamedDinoCharacterFoodDrainMultiplier = null;
    @IniValue("TamedDinoTorporDrainMultiplier") //1.0
    private Double tamedDinoTorporDrainMultiplier = null;
    @IniValue("WildDinoCharacterFoodDrainMultiplier") //1.0
    private Double wildDinoCharacterFoodDrainMultiplier = null;
    @IniValue("WildDinoTorporDrainMultiplier") //1.0
    private Double wildDinoTorporDrainMultiplier = null;
    //environment, XP and items
    @IniValue("BaseTemperatureMultiplier") //1.0
    private Double baseTemperatureMultiplier = null;
    @IniValue("CropDecaySpeedMultiplier") //1.0
    private Double cropDecaySpeedMultiplier = null;
    @IniValue("CropGrowthSpeedMultiplier") //1.0
    private Double cropGrowthSpeedMultiplier = null;
    @IniValue("GlobalCorpseDecompositionTimeMultiplier") //1.0
    private Double globalCorpseDecompositionTimeMultiplier = null;
    @IniValue("GlobalItemDecompositionTimeMultiplier") //1.0
    private Double globalItemDecompositionTimeMultiplier = null;
    @IniValue("GlobalSpoilingTimeMultiplier") //1.0
    private Double globalSpoilingTimeMultiplier = null;
    @IniValue("ResourceNoReplenishRadiusPlayers") //1.0
    private Double resourceNoReplenishRadiusPlayers = null;
    @IniValue("ResourceNoReplenishRadiusStructures") //1.0
    private Double resourceNoReplenishRadiusStructures = null;
    @IniValue("GenericXPMultiplier") //1.0
    private Double genericXPMultiplier = null;
    @IniValue("CraftXPMultiplier") //1.0
    private Double craftXPMultiplier = null;
    @IniValue("HarvestXPMultiplier") //1.0
    private Double harvestXPMultiplier = null;
    @IniValue("KillXPMultiplier") //1.0
    private Double killXPMultiplier = null;
    @IniValue("SpecialXPMultiplier") //1.0
    private Double specialXPMultiplier = null;
    @IniValue("bDisablePhotoMode") //false
    private Boolean disablePhotoMode = null;
    @IniValue("PhotoModeRangeLimit") //3000
    private Double photoModeRangeLimit = null;
    @IniValue("bAutoUnlockAllEngrams") //false
    private Boolean autoUnlockAllEngrams = null;
    @IniValue("bOnlyAllowSpecifiedEngrams") //false
    private Boolean onlyAllowSpecifiedEngrams = null;
    @IniValue("MaxTribeLogs") //400
    private Integer maxTribeLogs = null;
    //structures
    @IniValue("bDisableStructurePlacementCollision") //false
    private Boolean disableStructurePlacementCollision = null;
    @IniValue("bIgnoreStructuresPreventionVolumes") //false
    private Boolean ignoreStructuresPreventionVolumes = null;
    @IniValue("bLimitTurretsInRange") //true
    private Boolean limitTurretsInRange = null;
    @IniValue("bHardLimitTurretsInRange") //false
    private Boolean hardLimitTurretsInRange = null;
    @IniValue("LimitTurretsNum") //100
    private Integer limitTurretsNum = null;
    @IniValue("LimitTurretsRange") //10000
    private Double limitTurretsRange = null;
    @IniValue("LimitGeneratorsNum") //3
    private Integer limitGeneratorsNum = null;
    @IniValue("LimitGeneratorsRange") //15000
    private Double limitGeneratorsRange = null;
    @IniValue("FastDecayInterval") //43200 seconds
    private Integer fastDecayInterval = null;
    @IniValue("StructureDamageRepairCooldown") //180 seconds
    private Integer structureDamageRepairCooldown = null;
    @IniValue("PvPZoneStructureDamageMultiplier") //6.0
    private Double pvpZoneStructureDamageMultiplier = null;
    @IniValue("TribeTowerBonusMultiplier") //2.0
    private Double tribeTowerBonusMultiplier = null;
    @IniValue("bDisableWirelessCrafting") //false
    private Boolean disableWirelessCrafting = null;
    @IniValue("WirelessCraftingRangeOverride") //3000
    private Double wirelessCraftingRangeOverride = null;
    //Genesis
    @IniValue("AdjustableMutagenSpawnDelayMultiplier") //1.0
    private Double adjustableMutagenSpawnDelayMultiplier = null;
    @IniValue("BaseHexagonRewardMultiplier") //1.0
    private Double baseHexagonRewardMultiplier = null;
    @IniValue("HexagonCostMultiplier") //1.0
    private Double hexagonCostMultiplier = null;
    @IniValue("bDisableHexagonStore") //false
    private Boolean disableHexagonStore = null;
    @IniValue("bHexStoreAllowOnlyEngramTradeOption") //false
    private Boolean hexStoreAllowOnlyEngramTradeOption = null;
    @IniValue("bDisableDefaultMapItemSets") //false
    private Boolean disableDefaultMapItemSets = null;
    @IniValue("bDisableGenesisMissions") //false
    private Boolean disableGenesisMissions = null;
    @IniValue("bDisableWorldBuffs") //false
    private Boolean disableWorldBuffs = null;
    @IniValue("bEnableWorldBuffScaling") //false
    private Boolean enableWorldBuffScaling = null;
    @IniValue("WorldBuffScalingEfficacy") //1.0
    private Double worldBuffScalingEfficacy = null;
    @IniValue("bGenesisUseStructuresPreventionVolumes") //false
    private Boolean genesisUseStructuresPreventionVolumes = null;
    //endregion

    //added for the 1.0 release (wiki audit)
    @IniValue("bDisableWirelessCraftingForDinos") //false
    private Boolean disableWirelessCraftingForDinos = null;
    @IniValue("bDisableWirelessCraftingForPlayers") //false
    private Boolean disableWirelessCraftingForPlayers = null;
    @IniValue("bDisableWirelessCraftingForStructures") //false
    private Boolean disableWirelessCraftingForStructures = null;
    @IniValue("OverrideMaxExperiencePointsDino")
    private Integer overrideMaxExperiencePointsDino = null;
    @IniValue("OverrideMaxExperiencePointsPlayer")
    private Integer overrideMaxExperiencePointsPlayer = null;

    //extra keys not modeled by this class, a key can have multiple values (e.g. Game.ini ConfigOverrideItemMaxQuantity)
    @IniExtraMap
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    Map<String, List<String>> extraIniMap;
}
