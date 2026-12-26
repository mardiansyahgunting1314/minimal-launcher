package com.local.minimal;

import android.app.Application;
import android.content.res.Configuration;

/** Applies the chosen language before any screen, service or screen saver starts. */
public final class LauncherApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        Lang.apply(this);
    }

    @Override
    public void onConfigurationChanged(Configuration cfg) {
        super.onConfigurationChanged(cfg);
        Lang.apply(this);
    }
}
