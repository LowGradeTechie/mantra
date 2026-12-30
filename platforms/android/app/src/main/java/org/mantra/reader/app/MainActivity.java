package org.mantra.reader.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import org.mantra.reader.ui.navigation.ShellView;

public final class MainActivity extends Activity {
    private ShellView shell;
    private String restored;
    private boolean reported;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (ProcessRole.enter(getComponentName().getClassName()) != ProcessRole.LIBRARY) {
            finish();
            return;
        }
        restored = state == null ? null : state.getString("ordinary.shell");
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
        MantraApplication app=(MantraApplication)getApplication();
        app.loadShell(values -> runOnUiThread(() -> {
            if (request != route || isFinishing() || isDestroyed()) return;
            route++;
            waiting.removeCallbacks(failure);
            shell=new ShellView(this,values,restored,getString(R.string.app_name),getString(R.string.tagline),
                    (key,value,done)->app.write(key,value,ok->runOnUiThread(()->done.accept(ok))));
            setContentView(shell.window);
            shell.window.post(()->app.font(()->runOnUiThread(shell::fontReady)));
            ready = true;
            onWindowFocusChanged(hasWindowFocus());
        }), () -> runOnUiThread(failure));
    }

    // API 23–32 fallback. BackBinding registers platform dispatch at 33+ only on demand.
    @android.annotation.SuppressLint("GestureBackNavigation")
    @Override public void onBackPressed() {
        if (android.os.Build.VERSION.SDK_INT>=33 || shell==null || !shell.back()) super.onBackPressed();
    }

    @Override public boolean onKeyUp(int code,android.view.KeyEvent event) {
        if (code==android.view.KeyEvent.KEYCODE_ESCAPE && shell!=null && shell.back()) return true;
        return super.onKeyUp(code,event);
    }

    @Override protected void onResume() {
        super.onResume();
        if (shell!=null) shell.resume();
    }

    @Override protected void onPause() {
        if (shell!=null) shell.pause();
        super.onPause();
    }

    @Override public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        if (shell!=null && level>=TRIM_MEMORY_RUNNING_LOW) shell.pressure();
    }

    @Override protected void onDestroy() {
        route++;
        if (shell!=null) shell.destroy();
        super.onDestroy();
    }

    @Override protected void onSaveInstanceState(Bundle state) {
        state.putString("ordinary.shell",shell==null ? restored : shell.save());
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
