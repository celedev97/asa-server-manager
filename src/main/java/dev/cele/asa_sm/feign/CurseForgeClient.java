package dev.cele.asa_sm.feign;

import dev.cele.asa_sm.dto.curseforge.DataDto;
import dev.cele.asa_sm.dto.curseforge.GetModFilesRequestBody;
import dev.cele.asa_sm.dto.curseforge.ModDto;
import dev.cele.asa_sm.dto.curseforge.ModSearchResultDto;
import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "curseforge", url = "https://api.curseforge.com/v1", configuration = CurseForgeFeignClientConfiguration.class)
public interface CurseForgeClient {

    @GetMapping("/mods/{modId}")
    DataDto<ModDto> getModById(@PathVariable Integer modId);


    @PostMapping("/mods")
    DataDto<List<ModDto>> getModsByIds(@RequestBody GetModFilesRequestBody getModFilesRequestBody);

    @GetMapping("/mods/search")
    ModSearchResultDto searchMods(@RequestParam("gameId") int gameId,
                                  @RequestParam("searchFilter") String searchFilter,
                                  @RequestParam("sortField") int sortField,
                                  @RequestParam("sortOrder") String sortOrder,
                                  @RequestParam("pageSize") int pageSize,
                                  @RequestParam("index") int index);

    default DataDto<List<ModDto>> getModsByIds(List<Integer> modIds) {
        return getModsByIds(new GetModFilesRequestBody(modIds));
    }


}

class CurseForgeFeignClientConfiguration {
    @Value("${curseforge.api.token}")
    private String originalToken;

    @Bean
    public RequestInterceptor requestInterceptor() {
        var token = originalToken.chars()
                .map(c -> ((c >= 'a' && c <= 'm') || (c >= 'A' && c <= 'M')) ? c + 13 : (((c >= 'n' && c <= 'z') || (c >= 'N' && c <= 'Z')) ? c - 13 : c))
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();

        return requestTemplate -> {
            requestTemplate.header("x-api-key", token);
        };
    }
}
