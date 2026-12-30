package org.mantra.reader.app;

import android.app.Activity;
import android.app.Instrumentation;
import android.os.Bundle;
import android.util.Log;

public final class PhaseInstrumentation extends Instrumentation {
    private String suite;
    @Override public void onCreate(Bundle args) {
        super.onCreate(args);
        suite = args.getString("suite", "smoke");
        start();
    }

    @Override public void onStart() {
        Bundle status = new Bundle();
        status.putString("class", (suite.startsWith("p04.") ? Phase04DeviceCases.class : suite.startsWith("p03.") ? Phase03DeviceCases.class : suite.startsWith("p02.") ? Phase02DeviceCases.class : Phase01DeviceCases.class).getName());
        status.putString("test", suite);
        status.putInt("current", 1);
        status.putInt("numtests", 1);
        sendStatus(1, status);
        try {
            if (suite.startsWith("p04.")) new Phase04DeviceCases(this).run(suite.substring(4),status);
            else if (suite.startsWith("p03.")) new Phase03DeviceCases(this).run(suite.substring(4),status); else if (suite.startsWith("p02.")) new Phase02DeviceCases(this).run(suite.substring(4),status);
            else new Phase01DeviceCases(this).run(suite, status);
            sendStatus(0, status);
            finish(Activity.RESULT_OK, status);
        } catch (Throwable failure) {
            status.putString("stack", Log.getStackTraceString(failure));
            sendStatus(-2, status);
            finish(Activity.RESULT_CANCELED, status);
        }
    }
}

