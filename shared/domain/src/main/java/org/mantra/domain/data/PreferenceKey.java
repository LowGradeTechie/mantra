package org.mantra.domain.data;

import java.util.Arrays;

public enum PreferenceKey {
    MEDIA("ui.media", "comics", "novels"),
    HANDEDNESS("ui.handedness", "system", "left", "right"),
    MOTION("ui.motion", "system", "standard", "reduced"),
    COMICS("library.default_category.comics"),
    NOVELS("library.default_category.novels"),
    THEME("local.theme", "system", "light", "dark"),
    NAVIGATION("local.navigation", "conventional", "wheels"),
    INK("local.ink", "off", "on"),
    EFFECTS("local.low_effects", "off", "on"),
    SAVER("local.data_saver", "off", "on"),
    HISTORY("local.roots", "v1");

    public final String key;
    private final String[] values;
    PreferenceKey(String key, String... values) {
        this.key = key;
        this.values = values.length > 0 ? values :
            new String[]{"plan_to_read", "reading", "on_hold", "completed", "dropped"};
    }
    public boolean portable() { return !key.startsWith("local."); }
    public String[] choices() { return values.clone(); }
    public boolean accepts(String value) {
        if (this != HISTORY) return Arrays.asList(values).contains(value);
        return value != null && value.length() <= 640 && value.matches(
            "v1(:[01]:(reading|plan_to_read|completed|on_hold|dropped|-)(:[a-zA-Z0-9_-]{1,64},[a-zA-Z0-9_-]{1,64},-?[0-9]{1,5}){2}){2}");
    }
}
