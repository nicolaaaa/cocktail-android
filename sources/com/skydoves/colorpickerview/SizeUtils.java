package com.skydoves.colorpickerview;

import android.content.Context;

class SizeUtils {
    SizeUtils() {
    }

    protected static int dp2Px(Context context, int dp) {
        return (int) ((((float) dp) * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
