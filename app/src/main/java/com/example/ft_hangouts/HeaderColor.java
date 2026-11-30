package com.example.ft_hangouts;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;

public final class HeaderColor {
    private static final String PREFS = "settings";
    private static final String KEY_COLOR = "header_color";

    private HeaderColor() {}

    public static void save(Context context, int color) {
        prefs(context).edit().putInt(KEY_COLOR, color).apply();
    }

    public static void apply(Activity activity) {
        View header = activity.findViewById(R.id.header);
        if (header == null)
            return;
        header.setBackgroundColor(prefs(activity).getInt(KEY_COLOR, Color.TRANSPARENT));
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
