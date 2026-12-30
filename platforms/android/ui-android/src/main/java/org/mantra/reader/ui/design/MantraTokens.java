package org.mantra.reader.ui.design;

import android.content.Context;
import android.content.res.Configuration;
import org.mantra.reader.ui.R;

public final class MantraTokens {
    public final Context context;
    public final int page, panel, raised, text, quiet, outline, accent, selection, focus;
    public final int row, target, gap, ring, radius;
    public final boolean ink;

    public MantraTokens(Context base, String theme, boolean ink) {
        Configuration config = new Configuration(base.getResources().getConfiguration());
        if (!theme.equals("system")) config.uiMode = (config.uiMode & ~Configuration.UI_MODE_NIGHT_MASK)
                | (theme.equals("dark") ? Configuration.UI_MODE_NIGHT_YES : Configuration.UI_MODE_NIGHT_NO);
        context = base.createConfigurationContext(config);
        this.ink = ink;
        page = context.getColor(R.color.surface_page);
        panel = context.getColor(R.color.surface_panel);
        text = context.getColor(R.color.text_primary);
        quiet = ink ? text : context.getColor(R.color.text_secondary);
        raised = context.getColor(R.color.surface_raised);
        outline = ink ? text : context.getColor(R.color.outline_control);
        accent = ink ? text : context.getColor(R.color.accent_ink);
        selection = ink ? raised : context.getColor(R.color.selection_bg);
        focus = ink ? text : context.getColor(R.color.focus_ring);
        row = dim(R.dimen.row);
        target = dim(R.dimen.target);
        gap = dim(R.dimen.gutter);
        ring = dim(R.dimen.ring);
        radius = dim(R.dimen.rounding);
    }
    private int dim(int id) { return context.getResources().getDimensionPixelSize(id); }
    public int dp(int value) { return Math.round(value*context.getResources().getDisplayMetrics().density); }
}
