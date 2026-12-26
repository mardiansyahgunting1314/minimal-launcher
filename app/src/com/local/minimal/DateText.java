package com.local.minimal;

import android.content.Context;
import android.widget.TextClock;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Today's date, "Sunday, 13 December", kept current by TextClock. TextClock itself writes
 * in the phone's language; this one uses the launcher's.
 */
final class DateText extends TextClock {
    DateText(Context c) {
        super(c);
    }

    @Override
    public void setText(CharSequence phoneText, BufferType type) {
        super.setText(new SimpleDateFormat("EEEE, d MMMM", Lang.locale()).format(new Date()), type);
    }
}
