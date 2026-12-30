package org.mantra.reader.ui.navigation;

import org.mantra.domain.data.PreferenceKey;
import static org.mantra.reader.ui.navigation.RouteKey.*;

public final class ShellStateCodec {
    public static String history(ShellState s) {
        StringBuilder out = new StringBuilder("v1");
        for (ShellState.Memory m : s.media) {
            out.append(m.favorites ? ":1:" : ":0:").append(m.category == null ? "-" : m.category)
               .append(':').append(m.library).append(':').append(m.discovery);
        }
        return out.toString();
    }

    private static ShellState.Anchor anchor(String raw) {
        String[] parts = raw.split(",");
        return new ShellState.Anchor(parts[0],parts[1],Integer.parseInt(parts[2]));
    }

    static void restoreHistory(ShellState s, String raw) {
        if (!PreferenceKey.HISTORY.accepts(raw)) return;
        String[] parts = raw.split(":");
        int i = 1;
        for (ShellState.Memory m : s.media) {
            m.favorites = parts[i++].equals("1");
            m.category = parts[i].equals("-") ? null : parts[i];
            i++;
            m.library = anchor(parts[i++]);
            m.discovery = anchor(parts[i++]);
        }
    }

    // A root plus one transient destination. Never accept intent extras as saved state.
    public static String save(ShellState s) {
        return "1/ordinary/" + s.medium() + "/" + s.root + "/" + s.top() + "/" + history(s);
    }

    public static void restore(ShellState s, String raw) {
        if (raw == null || raw.length() > 720) return;
        String[] p = raw.split("/",-1);
        if (p.length != 6 || !"1".equals(p[0]) || !"ordinary".equals(p[1])
                || !s.medium().equals(p[2]) || !PreferenceKey.HISTORY.accepts(p[5])) return;
        try {
            RouteKey root = valueOf(p[3]), top = valueOf(p[4]);
            if (!root.root() || !(top == root || top == MENU || top == ABOUT || top == SETTINGS || top == SEARCH)) return;
            restoreHistory(s,p[5]);
            s.root = root;
            s.child = top == root ? null : top;
            s.searchScope = s.medium();
        } catch (IllegalArgumentException ignored) {
            // Old or unknown destination. Keep the ordinary entry.
        }
    }
}
