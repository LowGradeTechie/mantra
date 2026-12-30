package org.mantra.reader.ui.navigation;

import org.mantra.domain.data.PreferenceKey;
import org.mantra.domain.data.ScopeCapability;
import static org.mantra.reader.ui.navigation.RouteKey.*;
import static org.mantra.domain.data.PreferenceKey.*;

public final class ShellRouter {
    public final ShellState state;
    public PreferenceKey pending;
    public String proposed;

    public ShellRouter(ShellState state) { this.state = state; }

    public boolean open(RouteKey route) {
        if (RouteRegistry.capability(route, ScopeCapability.Kind.ORDINARY) != RouteRegistry.Capability.READY
                || state.top() == route) return false;
        if (route.root()) state.root = route;
        state.child = route.root() ? null : route;
        if (route == SEARCH) state.searchScope = state.medium();
        return true;
    }

    public boolean ownsBack() { return state.child != null || state.root == DISCOVERY; }
    public boolean back() { return ownsBack() && open(state.child == null ? LIBRARY : state.root); }

    public boolean begin(PreferenceKey k, String value) {
        if (pending != null || !k.accepts(value) || value.equals(state.values.get(k))) return false;
        pending = k;
        proposed = value;
        return true;
    }

    public void finish(boolean committed) {
        if (pending == null) return;
        if (committed) {
            if (pending == HISTORY) ShellStateCodec.restoreHistory(state,proposed);
            else state.values.put(pending,proposed);
            if (pending == MEDIA) open(LIBRARY);
        }
        pending = null;
        proposed = null;
    }

    public boolean select(boolean favorites, String category) {
        if (pending != null || state.top() != LIBRARY || !COMICS.accepts(category)) return false;
        ShellState.Memory m = state.current();
        if (favorites == m.favorites && category.equals(state.category())) return false;
        String old = ShellStateCodec.history(state);
        m.favorites = favorites;
        m.category = category;
        String next = ShellStateCodec.history(state);
        ShellStateCodec.restoreHistory(state,old);
        return begin(HISTORY,next);
    }
}
