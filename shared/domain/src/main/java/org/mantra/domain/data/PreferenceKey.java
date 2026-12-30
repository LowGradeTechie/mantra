package org.mantra.domain.data;

import java.util.Arrays;

public enum PreferenceKey {
    MEDIA("ui.media", "comics", "novels"),
    HANDEDNESS("ui.handedness", "system", "left", "right"),
    MOTION("ui.motion", "system", "standard", "reduced"),
    COMICS("library.default_category.comics"),
    NOVELS("library.default_category.novels");

    public final String key;
    private final String[] values;
    PreferenceKey(String key, String... values) {
        this.key = key;
        this.values = values.length > 0 ? values :
            new String[]{"plan_to_read", "reading", "on_hold", "completed", "dropped"};
    }
    public boolean accepts(String value) { return Arrays.asList(values).contains(value); }
}
