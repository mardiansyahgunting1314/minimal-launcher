package com.local.minimal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;

/**
 * The open-source apps this launcher is meant to be used with. Android does not let an
 * ordinary app install others silently, so the launcher shows which are missing and
 * opens their official download page; scripts/setup-device.sh installs them over adb.
 */
final class Essentials {
    static final class Item {
        final String name;
        private final String english, indonesian;
        final String packageName;
        final String url;
        Item(String name, String english, String indonesian, String packageName, String url) {
            this.name = name;
            this.english = english;
            this.indonesian = indonesian;
            this.packageName = packageName;
            this.url = url;
        }

        String description() {
            return Lang.t(english, indonesian);
        }
    }

    static final Item[] ITEMS = {
        new Item("Brave", "Private browser with built-in ad blocking",
            "Browser privat dengan pemblokir iklan",
            "com.brave.browser", "market://details?id=com.brave.browser"),
        new Item("F-Droid", "Catalogue of free and open-source apps",
            "Katalog aplikasi gratis dan open source",
            "org.fdroid.fdroid", "https://f-droid.org/"),
        new Item("FUTO Keyboard", "Offline keyboard with voice input",
            "Keyboard offline dengan input suara",
            "org.futo.inputmethod.latin", "https://keyboard.futo.org/"),
    };

    private Essentials() {}

    static boolean installed(Context c, Item item) {
        try {
            c.getPackageManager().getPackageInfo(item.packageName, 0);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    /** Opens the app if installed, otherwise its download page (store link, then the web). */
    static void open(Context c, Item item) {
        if (installed(c, item)) {
            Intent launch = c.getPackageManager().getLaunchIntentForPackage(item.packageName);
            if (launch != null) {
                c.startActivity(launch);
                return;
            }
        }
        Intent view = new Intent(Intent.ACTION_VIEW, Uri.parse(item.url))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            c.startActivity(view);
        } catch (android.content.ActivityNotFoundException e) {
            // No store app: fall back to the store's web page.
            c.startActivity(new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://play.google.com/store/apps/details?id=" + item.packageName))
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        }
    }
}
