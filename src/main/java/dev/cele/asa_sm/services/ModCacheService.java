package dev.cele.asa_sm.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.cele.asa_sm.Const;
import dev.cele.asa_sm.dto.curseforge.ModDto;
import dev.cele.asa_sm.dto.curseforge.ModSearchResultDto;
import dev.cele.asa_sm.feign.CurseForgeClient;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
@Slf4j
public class ModCacheService {

    /** CurseForge game id of ARK: Survival Ascended */
    public static final int ASA_GAME_ID = 83374;

    /** CurseForge sort fields (ModsSearchSortField) */
    public enum SortField {
        POPULARITY("Popularity", 2),
        LAST_UPDATED("Last updated", 3),
        NAME("Name", 4),
        TOTAL_DOWNLOADS("Total downloads", 6),
        FEATURED("Featured", 1);

        public final String label;
        public final int id;

        SortField(String label, int id) {
            this.label = label;
            this.id = id;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private final CurseForgeClient curseForgeClient;
    private final ObjectMapper objectMapper;

    @PostConstruct
    public void init() {
        try {
            Files.createDirectories(Const.MOD_CACHE_DIR);
        } catch (IOException e) {
            log.error("Can't create the mod cache directory", e);
        }
    }

    public static List<Integer> parseIds(String modIds) {
        if (modIds == null) return List.of();
        return Stream.of(modIds.split(","))
                .map(String::trim)
                .filter(id -> id.matches("\\d+"))
                .map(Integer::valueOf)
                .toList();
    }

    /**
     * Details of the given mods, in the same order as the ids. Fresh ones come from the cache, the others from
     * CurseForge. A mod that CurseForge doesn't know anymore is returned as a placeholder with only id and name.
     *
     * @throws RuntimeException if CurseForge can't be reached or rejects the request
     */
    public List<ModDto> getMods(String modIds) {
        var requested = parseIds(modIds);

        var missing = new ArrayList<Integer>();
        for (var id : requested) {
            if (readFresh(id) == null && !missing.contains(id)) missing.add(id);
        }

        if (!missing.isEmpty()) {
            var response = curseForgeClient.getModsByIds(missing);
            if (response != null && response.getData() != null) response.getData().forEach(this::store);
        }

        return requested.stream().map(id -> {
            var mod = readFresh(id);
            if (mod != null) return mod;
            var unknown = new ModDto();
            unknown.setId(id);
            unknown.setName("Unknown mod (" + id + ")");
            unknown.setSummary("CurseForge returned no data for this id.");
            return unknown;
        }).toList();
    }

    /**
     * @throws RuntimeException if CurseForge can't be reached or rejects the request
     */
    public ModSearchResultDto search(String text, SortField sortField, int pageSize, int index) {
        var result = curseForgeClient.searchMods(ASA_GAME_ID, text == null ? "" : text.trim(), sortField.id,
                sortField == SortField.NAME ? "asc" : "desc", pageSize, index);
        if (result.getData() != null) result.getData().forEach(this::store);
        return result;
    }

    private void store(ModDto mod) {
        try {
            mod.setDateCached(LocalDate.now());
            objectMapper.writeValue(Const.MOD_CACHE_DIR.resolve(mod.getId() + ".json").toFile(), mod);
        } catch (IOException e) {
            log.warn("Can't cache mod {}", mod.getId(), e);
        }
    }

    /** the cached mod, or null if there is none or it is older than a week */
    private ModDto readFresh(int id) {
        var file = Const.MOD_CACHE_DIR.resolve(id + ".json").toFile();
        if (!file.isFile()) return null;
        try {
            var mod = objectMapper.readValue(file, ModDto.class);
            if (mod.getDateCached() == null || mod.getDateCached().plus(1, ChronoUnit.WEEKS).isBefore(LocalDate.now())) return null;
            return mod;
        } catch (IOException e) {
            return null;
        }
    }
}
