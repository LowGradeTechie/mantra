package org.mantra.reader.app;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import static org.mantra.reader.app.Phase01DeviceCases.find;

/** Assertions run on the instrumentation thread. Only view reads and actions use the main thread. */
final class Phase04DeviceCases {
    private final Instrumentation runner;
    Phase04DeviceCases(Instrumentation runner) { this.runner=runner; }

    private void await(Activity a,String label,boolean click,boolean checked) {
        long deadline=SystemClock.elapsedRealtime()+10000;
        while (SystemClock.elapsedRealtime()<deadline) {
            AtomicReference<String> failure=new AtomicReference<>();
            runner.runOnMainSync(()->{
                View root=a.getWindow().getDecorView();
                TextView v=find(root,label);
                if (v==null || !v.isShown() || !v.isLaidOut() || findVisible(root,"Saving…"))
                    failure.set("not ready");
                else if (checked && (!(v instanceof RadioButton) || !((RadioButton)v).isChecked()))
                    failure.set("unchecked");
                else if (click && (!v.isFocusable() || !v.isEnabled() || !v.performClick()))
                    failure.set("inaccessible");
            });
            if (failure.get()==null) return;
            SystemClock.sleep(25);
        }
        throw new AssertionError("Timed out awaiting "+label);
    }
    private static boolean findVisible(View root,String name) {
        View v=find(root,name);
        return v!=null && v.isShown();
    }
    private void tap(Activity a,String name) { await(a,name,true,false); }
    private void visible(Activity a,String name) { await(a,name,false,false); }
    void mediaSmoke(Activity a) {
        for (String label:new String[]{"Comics","Novels","Comics"}) {
            tap(a,label);
            await(a,label,false,true);
            tap(a,"Categories");
            visible(a,"No "+label.toLowerCase(java.util.Locale.ROOT)+" in your library");
        }
    }
    private static void targets(View v,int min) {
        if (v.getVisibility()!=View.VISIBLE) return;
        if (v.isClickable() && v.isEnabled() && (v.getWidth()<min || v.getHeight()<min))
            throw new AssertionError("Small target "+v);
        if (v instanceof ViewGroup) {
            ViewGroup group=(ViewGroup)v;
            for (int i=0;i<group.getChildCount();i++) targets(group.getChildAt(i),min);
        }
    }
    void run(String suite,Bundle result) throws Exception {
        Context app=runner.getTargetContext();
        JSONObject fixture;
        try (java.io.InputStream in=runner.getContext().getAssets().open("phase04/shell_cases.json");
             java.util.Scanner scanner=new java.util.Scanner(in,"UTF-8").useDelimiter("\\A")) {
            fixture=new JSONObject(scanner.next());
        }
        Activity a=runner.startActivitySync(app.getPackageManager().getLaunchIntentForPackage(
                app.getPackageName()).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        try {
            visible(a,"Library");
            result.putFloat("refreshHz",a.getWindowManager().getDefaultDisplay().getRefreshRate());
            result.putString("scope","ordinary");
            result.putFloat("fontScale",app.getResources().getConfiguration().fontScale);
            switch (suite) {
                case "Assets":
                    if (app.getPackageManager().getApplicationIcon(app.getPackageName())==null)
                        throw new AssertionError("Missing icon");
                    tap(a,"Open menu"); tap(a,"About");
                    visible(a,"Mantra"); visible(a,"Stories without boundaries.");
                    break;
                case "Layout":
                    tap(a,"Categories");
                    for (int i=0;i<fixture.getJSONArray("list").length();i++)
                        visible(a,fixture.getJSONArray("list").getString(i));
                    AtomicReference<Throwable> error=new AtomicReference<>();
                    runner.runOnMainSync(()->{
                        try { targets(a.findViewById(android.R.id.content),
                                Math.round(48*app.getResources().getDisplayMetrics().density)); }
                        catch (Throwable e) { error.set(e); }
                    });
                    if (error.get()!=null) throw new AssertionError(error.get());
                    break;
                case "Shell":
                    mediaSmoke(a);
                    tap(a,"Favorites"); tap(a,"Novels"); tap(a,"Comics");
                    visible(a,"No favorites yet"); tap(a,"Categories");
                    tap(a,"Discovery"); tap(a,"Search"); tap(a,"Both"); tap(a,"Back");
                    visible(a,"No sources available offline");
                    break;
                case "Settings":
                    tap(a,"Open menu"); tap(a,"Settings"); tap(a,"Handedness · System");
                    tap(a,"Left"); await(a,"Left",false,true);
                    tap(a,"System"); await(a,"System",false,true);
                    tap(a,"Back"); visible(a,"Handedness · System");
                    break;
                case "Frames":
                    long[] times=new long[fixture.getInt("frames")];
                    for (int i=0;i<times.length;i++) {
                        long start=SystemClock.elapsedRealtime();
                        tap(a,"Discovery"); visible(a,"No sources available offline");
                        tap(a,"Library"); visible(a,"Categories");
                        times[i]=SystemClock.elapsedRealtime()-start;
                    }
                    result.putString("roundTripHarnessMs",java.util.Arrays.toString(times));
                    break;
                default: throw new IllegalArgumentException(suite);
            }
        } finally { runner.runOnMainSync(a::finish); }
    }
}
