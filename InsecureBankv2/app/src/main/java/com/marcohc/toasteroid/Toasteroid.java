package com.marcohc.toasteroid;

import android.content.Context;
import android.widget.Toast;

/**
 * Stand-in for com.github.marcohc:Toasteroid:2.1.4, which is no longer published on any
 * Maven repository (JitPack, JCenter, Maven Central). Keeps the same API, backed by a plain Toast.
 */
public final class Toasteroid {
    public static final int LENGTH_SHORT = Toast.LENGTH_SHORT;
    public static final int LENGTH_LONG = Toast.LENGTH_LONG;

    public enum STYLES { SUCCESS, ERROR, WARNING, INFO, DELETE }

    private Toasteroid() {}

    public static void show(Context context, String message, STYLES style, int duration) {
        Toast.makeText(context, message, duration).show();
    }
}
