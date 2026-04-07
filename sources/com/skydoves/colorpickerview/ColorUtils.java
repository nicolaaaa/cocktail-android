package com.skydoves.colorpickerview;

import android.graphics.Color;
import java.util.Locale;

class ColorUtils {
    ColorUtils() {
    }

    public static String getHexCode(int color) {
        return String.format(Locale.getDefault(), "%02X%02X%02X%02X", new Object[]{Integer.valueOf(Color.alpha(color)), Integer.valueOf(Color.red(color)), Integer.valueOf(Color.green(color)), Integer.valueOf(Color.blue(color))});
    }

    public static int[] getColorARGB(int color) {
        return new int[]{Color.alpha(color), Color.red(color), Color.green(color), Color.blue(color)};
    }
}
