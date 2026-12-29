package io.github.samradh1718.desort.engine;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EngineConfigTest {

    @Test
    void shouldUseDefaultDataDirectory() {

        EngineConfig config = EngineConfig.defaults();

        assertEquals(
            Path.of("data"),
            config.getDataDirectory()
        );
    }

    @Test
    void shouldAcceptCustomDataDirectory() {

        EngineConfig config =
            new EngineConfig(Path.of("custom-data"));

        assertEquals(
            Path.of("custom-data"),
            config.getDataDirectory()
        );
    }

    @Test
    void shouldRejectNullDataDirectory() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new EngineConfig(null)
        );
    }

    @Test
    void shouldRejectBlankDataDirectory() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new EngineConfig(Path.of(""))
        );
    }
}