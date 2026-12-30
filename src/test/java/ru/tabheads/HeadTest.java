package ru.tabheads;

import java.net.URI;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HeadTest {
    private static final String HASH = "ab".repeat(32);

    @ParameterizedTest
    @ValueSource(strings = {"http", "https"})
    void rendersTexture(String scheme) throws Exception {
        var url = URI.create(scheme + "://textures.minecraft.net/texture/" + HASH).toURL();
        assertEquals("<head_texture:" + HASH + "> ", Head.render(url, "Alex"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"textures.minecraft.net.invalid/texture/", "textures.minecraft.net/other/",
            "textures.minecraft.net/texture/00", "textures.minecraft.net/texture/z"})
    void rejectsInvalidTexture(String path) throws Exception {
        assertEquals("<head:Alex> ", Head.render(URI.create("https://" + path + HASH).toURL(), "Alex"));
    }

    @Test
    void fallsBackToName() {
        assertEquals("<head:Steve_1> ", Head.render(null, "Steve_1"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "<red>", "abcdefghijklmnopq", "nick name"})
    void rejectsInvalidName(String name) {
        assertEquals("", Head.render(null, name));
    }
}
