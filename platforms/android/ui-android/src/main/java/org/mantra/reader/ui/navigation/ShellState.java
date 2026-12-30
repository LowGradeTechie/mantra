package org.mantra.reader.ui.navigation;

import java.util.EnumMap;
import java.util.Map;
import java.util.SortedMap;
import org.mantra.domain.data.PreferenceKey;
import static org.mantra.domain.data.PreferenceKey.*;

public final class ShellState {
    public final EnumMap<PreferenceKey,String> values = new EnumMap<>(PreferenceKey.class);
    public RouteKey root = RouteKey.LIBRARY;
    public RouteKey child;
    public String searchScope;
    public final Memory[] media = {new Memory(), new Memory()};

    public ShellState(Map<PreferenceKey,String> stored) {
        for (PreferenceKey k : PreferenceKey.values()) {
            String v = stored.get(k);
            if (k != HISTORY) values.put(k,k.accepts(v) ? v :
                    (k == COMICS || k == NOVELS ? "reading" : k.choices()[0]));
        }
        ShellStateCodec.restoreHistory(this,stored.get(HISTORY));
    }

    public static final class Memory {
        public boolean favorites;
        public String category;
        public Anchor library = new Anchor("heading","0",0);
        public Anchor discovery = new Anchor("heading","0",0);
    }

    public static final class Anchor {
        public final String key, order;
        public final int offset;
        public Anchor(String key, String order, int offset) {
            this.key = key;
            this.order = order;
            this.offset = offset;
        }
        public String resolve(SortedMap<String,String> byOrder) {
            if (byOrder.containsValue(key)) return key;
            if (byOrder.isEmpty()) return "heading";
            SortedMap<String,String> next = byOrder.tailMap(order);
            return byOrder.get(next.isEmpty() ? byOrder.lastKey() : next.firstKey());
        }
        public String toString() { return key + "," + order + "," + offset; }
    }

    public String medium() { return values.get(MEDIA); }
    public Memory current() { return media["comics".equals(medium()) ? 0 : 1]; }
    public String category() {
        return current().category != null ? current().category :
                values.get(current() == media[0] ? COMICS : NOVELS);
    }
    public RouteKey top() { return child == null ? root : child; }
}
