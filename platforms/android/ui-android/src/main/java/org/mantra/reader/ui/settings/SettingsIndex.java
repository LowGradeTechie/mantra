package org.mantra.reader.ui.settings;

import java.util.Locale;
import org.mantra.domain.data.PreferenceKey;
import static org.mantra.domain.data.PreferenceKey.*;

public final class SettingsIndex {
    public static final PreferenceKey[] KEYS = {THEME,HANDEDNESS,NAVIGATION,COMICS,NOVELS,MOTION,INK,EFFECTS,SAVER};
    private static final String[] ALIASES = {"theme light dark system","left right placement",
        "wheels conventional controls","library reading status","library reading status",
        "animation reduced standard","monochrome static","performance graphics","metered network"};
    public static int section(int i) { return i < 5 ? 0 : 1; }
    public static boolean matches(int i,String label,String section,String query) {
        String text=(label+" "+section+" "+ALIASES[i]).toLowerCase(Locale.ROOT);
        for (String word : query.trim().toLowerCase(Locale.ROOT).split("\\s+"))
            if (!text.contains(word)) return false;
        return true;
    }
}
