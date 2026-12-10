package dev.cele.asa_sm.feign;

import dev.cele.asa_sm.dto.github.Release;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "github", url = "https://api.github.com")
public interface GithubClient {

    @GetMapping("/repos/{owner}/{repo}/releases/latest")
    Release getLatestRelease(@PathVariable String owner, @PathVariable String repo);

    /** Most recent releases first, including pre-releases (that /releases/latest skips). */
    @GetMapping("/repos/{owner}/{repo}/releases")
    Release[] getReleases(@PathVariable String owner, @PathVariable String repo, @RequestParam("per_page") int perPage);

}
