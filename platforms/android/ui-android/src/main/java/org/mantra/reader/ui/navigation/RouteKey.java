package org.mantra.reader.ui.navigation;

public enum RouteKey {
    LIBRARY, DISCOVERY, MENU, SEARCH, SETTINGS, ABOUT,
    OFFICIAL_SOURCES, UPDATES, DOWNLOADS, STATISTICS, EXTENSIONS, LOCAL_FILES, INCOGNITO;

    public boolean root() { return this == LIBRARY || this == DISCOVERY; }
}
