package org.mantra.reader.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;

public final class MainActivity extends Activity {
    private boolean novels;
    private boolean reported;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (ProcessRole.enter(getComponentName().getClassName()) != ProcessRole.LIBRARY) {
            finish();
            return;
        }
        novels = state != null && state.getBoolean("novels");
        open();
    }

    private int route;
    private boolean ready;

    private void open() {
        final int request = ++route;
        TextView waiting = new TextView(this);
        waiting.setText(R.string.opening);
        waiting.setGravity(android.view.Gravity.CENTER);
        setContentView(waiting);
        Runnable failure = () -> {
            if (request != route || isFinishing() || isDestroyed()) return;
            route++;
            android.widget.Button retry = new android.widget.Button(this);
            retry.setText(R.string.retry_storage);
            retry.setOnClickListener(v -> open());
            setContentView(retry);
        };
        waiting.postDelayed(failure,10000);
        ((MantraApplication)getApplication()).open(() -> runOnUiThread(() -> {
            if (request != route || isFinishing() || isDestroyed()) return;
            route++;
            waiting.removeCallbacks(failure);
            library();
            ready = true;
            onWindowFocusChanged(hasWindowFocus());
        }), () -> runOnUiThread(failure));
    }

    private void library() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFitsSystemWindows(true);
        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);
        int unit = Math.round(8 * getResources().getDisplayMetrics().density);
        body.setPadding(3 * unit, 4 * unit, 3 * unit, 4 * unit);
        scroll.addView(body);
        TextView title = new TextView(this);
        title.setText(R.string.library);
        title.setTextSize(30);
        title.setTextColor(0xff152e29);
        body.addView(title);
        RadioGroup media = new RadioGroup(this);
        media.setPadding(0, 2 * unit, 0, 2 * unit);
        for (int label : new int[]{R.string.comics, R.string.novels}) {
            RadioButton option = new RadioButton(this);
            option.setId(View.generateViewId());
            option.setText(label);
            option.setMinHeight(6 * unit);
            media.addView(option);
        }
        body.addView(media);
        TextView empty = new TextView(this);
        empty.setTextSize(18);
        empty.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        body.addView(empty);
        media.setOnCheckedChangeListener((group, id) -> {
            novels = id == group.getChildAt(1).getId();
            empty.setText(novels ? R.string.empty_novels : R.string.empty_comics);
        });
        media.check(media.getChildAt(novels ? 1 : 0).getId());
        setContentView(scroll);
    }

    @Override protected void onSaveInstanceState(Bundle state) {
        state.putBoolean("novels", novels);
        super.onSaveInstanceState(state);
    }

    @Override public void onWindowFocusChanged(boolean focused) {
        super.onWindowFocusChanged(focused);
        if (ready && focused && !reported) {
            View root = getWindow().getDecorView();
            root.postOnAnimation(() -> root.postOnAnimation(() -> {
                if (!reported && root.hasWindowFocus() && root.isShown() && root.isLaidOut()) {
                    reported = true;
                    reportFullyDrawn();
                }
            }));
        }
    }
}
