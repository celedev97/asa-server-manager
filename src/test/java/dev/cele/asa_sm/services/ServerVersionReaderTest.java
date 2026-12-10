package dev.cele.asa_sm.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ServerVersionReaderTest {

    @TempDir
    Path server;

    private void write(Path file, String text, Charset charset, byte... bom) throws IOException {
        Files.createDirectories(file.getParent());
        var bytes = text.getBytes(charset);
        var all = new byte[bom.length + bytes.length];
        System.arraycopy(bom, 0, all, 0, bom.length);
        System.arraycopy(bytes, 0, all, bom.length, bytes.length);
        Files.write(file, all);
    }

    private void manifest(String buildId) throws IOException {
        write(ServerVersionReader.appManifest(server), """
                "AppState"
                {
                	"appid"		"2430930"
                	"name"		"ARK Survival Ascended Dedicated Server"
                	"buildid"		"%s"
                	"LastOwner"		"0"
                }
                """.formatted(buildId), StandardCharsets.UTF_8);
    }

    private static final String LOG = """
            [2026.12.10-21.00.00:000][  0]Log file open, 12/10/26 22:00:00
            [2026.12.10-21.00.01:000][  0]LogInit: Build: ++UE5+Release-5.5-CL-0
            [2026.12.10-21.00.05:000][  0]ARK Version: 82.21
            [2026.12.10-21.00.06:000][  0]Server: "My server" has successfully started!
            """;

    @Test
    void nothingInstalled() {
        assertEquals(Optional.empty(), ServerVersionReader.readBuildId(server));
        assertEquals(Optional.empty(), ServerVersionReader.readGameVersion(server));
        assertEquals("?", ServerVersionReader.describe(server));
    }

    @Test
    void buildIdOnlyBeforeTheFirstStart() throws IOException {
        manifest("16345622");
        assertEquals(Optional.of("16345622"), ServerVersionReader.readBuildId(server));
        assertEquals("build 16345622", ServerVersionReader.describe(server));
    }

    @Test
    void gameVersionAndBuildId() throws IOException {
        manifest("16345622");
        write(ServerVersionReader.serverLog(server), LOG, StandardCharsets.UTF_8);
        assertEquals(Optional.of("82.21"), ServerVersionReader.readGameVersion(server));
        assertEquals("82.21 (build 16345622)", ServerVersionReader.describe(server));
    }

    @Test
    void utf8LogWithBom() throws IOException {
        write(ServerVersionReader.serverLog(server), LOG, StandardCharsets.UTF_8, (byte) 0xEF, (byte) 0xBB, (byte) 0xBF);
        assertEquals(Optional.of("82.21"), ServerVersionReader.readGameVersion(server));
    }

    @Test
    void utf16Log() throws IOException {
        write(ServerVersionReader.serverLog(server), LOG, StandardCharsets.UTF_16LE, (byte) 0xFF, (byte) 0xFE);
        assertEquals(Optional.of("82.21"), ServerVersionReader.readGameVersion(server));
    }

    @Test
    void versionWithTrailingText() throws IOException {
        write(ServerVersionReader.serverLog(server), "[x][  0]ARK Version: v83.10 (Shipping)\n", StandardCharsets.UTF_8);
        assertEquals(Optional.of("83.10"), ServerVersionReader.readGameVersion(server));
    }
}
