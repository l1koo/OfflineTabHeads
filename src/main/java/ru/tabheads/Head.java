package ru.tabheads;

import java.net.URL;
import java.util.regex.Pattern;

final class Head {
    private static final Pattern PATH = Pattern.compile("/texture/[a-fA-F0-9]{40,64}");
    private static final Pattern NAME = Pattern.compile("[a-zA-Z0-9_]{1,16}");
    static String render(URL skin, String name) {
        if (skin != null && "textures.minecraft.net".equalsIgnoreCase(skin.getHost())
                && PATH.matcher(skin.getPath()).matches()) {
            return "<head_texture:" + skin.getPath().substring(9) + "> ";
        }
        return NAME.matcher(name).matches() ? "<head:" + name + "> " : "";
    }
}
