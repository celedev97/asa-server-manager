package dev.cele.asa_sm.dto.curseforge;

import lombok.Data;

import java.util.List;

/** Response of the CurseForge "search mods" endpoint. */
@Data
public class ModSearchResultDto {
    private List<ModDto> data;
    private Pagination pagination;

    @Data
    public static class Pagination {
        private Integer index;
        private Integer pageSize;
        private Integer resultCount;
        private Integer totalCount;
    }
}
