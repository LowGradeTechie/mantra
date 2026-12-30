package org.mantra.reader.app;

enum ProcessRole {
    INERT, LIBRARY, EVALUATOR, CODEC;

    static ProcessRole enter(String component) {
        return "org.mantra.reader.app.MainActivity".equals(component) ? LIBRARY : INERT;
    }
}
