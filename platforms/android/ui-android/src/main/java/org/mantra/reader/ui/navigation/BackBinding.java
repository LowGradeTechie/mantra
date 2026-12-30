package org.mantra.reader.ui.navigation;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.window.*;

public final class BackBinding {
    interface Motion { boolean enabled(); }
    private final Activity activity;
    private Object callback;
    private final View surface;
    private final Motion motion;
    private final Runnable commit;
    public BackBinding(Activity activity,Runnable commit,View surface,Motion motion) {
        this.activity=activity;
        this.surface=surface;
        this.motion=motion;
        this.commit=commit;
    }
    public void demand(boolean active) {
        if (Build.VERSION.SDK_INT < 33 || active == (callback!=null)) return;
        OnBackInvokedDispatcher dispatcher=activity.getOnBackInvokedDispatcher();
        if (active) {
            OnBackInvokedCallback cb=Build.VERSION.SDK_INT>=34 ? animated() : commit::run;
            callback=cb;
            dispatcher.registerOnBackInvokedCallback(OnBackInvokedDispatcher.PRIORITY_DEFAULT,cb);
        } else {
            surface.setTranslationX(0);
            dispatcher.unregisterOnBackInvokedCallback((OnBackInvokedCallback)callback);
            callback=null;
        }
    }
    @android.annotation.TargetApi(34)
    private OnBackInvokedCallback animated() {
        return new OnBackAnimationCallback() {
            private View focus;
            private boolean moving;
            @Override public void onBackStarted(BackEvent event) {
                focus=activity.getCurrentFocus();
                moving=motion.enabled();
            }
            @Override public void onBackProgressed(BackEvent event) {
                if (moving) {
                    float direction=event.getSwipeEdge()==BackEvent.EDGE_LEFT ? 1 : -1;
                    surface.setTranslationX(direction*event.getProgress()*surface.getWidth()*.04f);
                }
            }
            @Override public void onBackCancelled() {
                surface.setTranslationX(0);
                if (focus!=null && focus.isAttachedToWindow()) focus.requestFocus();
                focus=null;
            }
            @Override public void onBackInvoked() { surface.setTranslationX(0); focus=null; commit.run(); }
        };
    }
}
