package com.local.minimal;

import android.content.Context;
import android.content.res.Resources;

import java.util.Locale;

/**
 * The language of the launcher: Indonesian or English. Follows the phone (Indonesian if
 * the phone is, English otherwise) until one is chosen in Launcher settings. Both texts
 * stand side by side in the code, so a translation cannot be forgotten.
 */
final class Lang {
    static final String AUTO = "", ENGLISH = "en", INDONESIAN = "id";
    private static final String KEY = "language";
    private static boolean indonesian;

    private Lang() {}

    /** The text in the current language. */
    static String t(String english, String indonesianText) {
        return indonesian ? indonesianText : english;
    }

    static boolean isIndonesian() {
        return indonesian;
    }

    /** AUTO, ENGLISH or INDONESIAN. */
    static String choice(Context c) {
        return c.getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE).getString(KEY, AUTO);
    }

    static void choose(Context c, String choice) {
        c.getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE).edit().putString(KEY, choice).apply();
        apply(c);
    }

    /**
     * Sets the language for the process, dates and clocks included. The phone's region is
     * kept, so the week still starts on the same day. Android resets the default locale
     * on a configuration change: call again then.
     */
    static void apply(Context c) {
        Locale phone = Resources.getSystem().getConfiguration().getLocales().get(0);
        boolean phoneIndonesian = isIndonesian(phone);
        String choice = choice(c);
        indonesian = choice.equals(AUTO) ? phoneIndonesian : choice.equals(INDONESIAN);
        String language = indonesian ? INDONESIAN : ENGLISH;
        boolean same = indonesian ? phoneIndonesian : phone.getLanguage().equals(ENGLISH);
        Locale.setDefault(same ? phone : new Locale.Builder()
            .setLanguageTag(phone.toLanguageTag()).setLanguage(language).setScript("").build());
    }

    /** Java used the old code "in" for Indonesian before version 17. */
    private static boolean isIndonesian(Locale l) {
        return l.getLanguage().equals("in") || l.getLanguage().equals("id");
    }
}
