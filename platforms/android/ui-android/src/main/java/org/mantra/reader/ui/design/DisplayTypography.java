package org.mantra.reader.ui.design;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import org.mantra.reader.ui.R;

public final class DisplayTypography {
    private static volatile Typeface display;

    public static void load(Context app) {
        if (display == null) {
            try { display = ResourcesCompat.getFont(app,R.font.mantra_display_bold); }
            catch (RuntimeException unavailable) { /* Keep system bold. */ }
        }
    }

    public static void heading(TextView view) {
        Typeface face = display;
        // Only fixed display labels. Reject the whole line on any unsupported cluster.
        String text = view.getText().toString();
        android.graphics.Paint paint = new android.graphics.Paint(view.getPaint());
        paint.setTypeface(face);
        for (int i=0; face != null && i<text.length(); i++) {
            char c = text.charAt(i);
            if (!(c < 0x250 || c >= 0x300 && c <= 0x52f || c >= 0x1e00 && c <= 0x1eff)
                    || !paint.hasGlyph(String.valueOf(c))) face = null;
        }
        view.setTypeface(face == null ? Typeface.DEFAULT_BOLD : face);
        view.setLetterSpacing(-.025f);
        view.setTextSize(26);
        view.setMinHeight(Math.max(view.getLineHeight(),view.getPaint().getFontMetricsInt(null)));
        androidx.core.view.ViewCompat.setAccessibilityHeading(view,true);
    }
}
