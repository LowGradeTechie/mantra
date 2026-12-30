package org.mantra.reader.app;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

final class Phase01DeviceCases {
    private final Instrumentation runner;
    private final Context app;

    Phase01DeviceCases(Instrumentation runner) {
        this.runner = runner;
        app = runner.getTargetContext();
    }

    private static long bytes(File path) {
        if (!path.isDirectory()) return path.length();
        long total = 0;
        File[] children = path.listFiles();
        if (children == null) throw new AssertionError(path);
        for (File child : children) total += bytes(child);
        return total;
    }

    private static TextView find(View root, String text) {
        if (root instanceof TextView && text.contentEquals(((TextView) root).getText()))
            return (TextView) root;
        if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) {
                TextView match = find(group.getChildAt(i), text);
                if (match != null) return match;
            }
        }
        return null;
    }

    void run(String suite, Bundle result) throws Exception {
        result.putBoolean("is64", android.os.Process.is64Bit());
        result.putLong("codeCacheBytes", bytes(app.getCodeCacheDir()));
        File marker = new File(app.getFilesDir(), "phase01.marker");
        switch (suite) {
            case "seed":
                if (!marker.createNewFile()) throw new AssertionError("Not clean");
                return;
            case "verify":
                if (!marker.isFile()) throw new AssertionError("Marker lost");
                return;
            case "smoke": break;
            default: throw new IllegalArgumentException(suite);
        }
        PackageManager pm = app.getPackageManager();
        PackageInfo info = pm.getPackageInfo(app.getPackageName(), PackageManager.GET_ACTIVITIES |
            PackageManager.GET_SERVICES | PackageManager.GET_PROVIDERS | PackageManager.GET_RECEIVERS);
        if (info.activities.length != 1 || !info.activities[0].exported ||
            info.providers != null || info.services != null || info.receivers != null ||
            app.checkSelfPermission("android.permission.INTERNET") == PackageManager.PERMISSION_GRANTED)
            throw new AssertionError("Unexpected manifest");
        Intent launch = pm.getLaunchIntentForPackage(app.getPackageName());
        Activity activity = runner.startActivitySync(launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        runner.waitForIdleSync();
        for (int i=0;i<200;i++) {
            java.util.concurrent.atomic.AtomicBoolean ready = new java.util.concurrent.atomic.AtomicBoolean();
            runner.runOnMainSync(() -> ready.set(find(activity.getWindow().getDecorView(),"Library") != null));
            if (ready.get()) break;
            android.os.SystemClock.sleep(50);
        }
        runner.waitForIdleSync();
        AtomicReference<Throwable> error = new AtomicReference<>();
        runner.runOnMainSync(() -> {
            try {
                View root = activity.getWindow().getDecorView();
                if (find(root, "Library") == null) throw new AssertionError("Title");
                for (String label : new String[]{"Comics", "Novels", "Comics"}) {
                    RadioButton button = (RadioButton) find(root, label);
                    if (!button.isShown() || !button.isEnabled() || !button.isFocusable())
                        throw new AssertionError(label);
                    button.performClick();
                    String empty = "No " + label.toLowerCase(java.util.Locale.ROOT) + " in your library";
                    if (!button.isChecked() || !find(root, empty).isShown()) throw new AssertionError(empty);
                }
            } catch (Throwable problem) {
                error.set(problem);
            } finally {
                activity.finish();
            }
        });
        if (error.get() != null) throw new AssertionError(error.get());
    }
}
