package com.skydoves.colorpickerview;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.BitmapDrawable;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;

public class ColorHsvPalette extends BitmapDrawable {
    private final Paint huePaint = new Paint(1);
    private final Paint saturationPaint = new Paint(1);

    public ColorHsvPalette(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    public void draw(Canvas canvas) {
        int width = getBounds().width();
        int height = getBounds().height();
        float centerX = ((float) width) * 0.5f;
        float centerY = ((float) height) * 0.5f;
        float radius = ((float) Math.min(width, height)) * 0.5f;
        this.huePaint.setShader(new SweepGradient(centerX, centerY, new int[]{SupportMenu.CATEGORY_MASK, -65281, -16776961, -16711681, -16711936, InputDeviceCompat.SOURCE_ANY, SupportMenu.CATEGORY_MASK}, new float[]{0.0f, 0.166f, 0.333f, 0.499f, 0.666f, 0.833f, 0.999f}));
        this.saturationPaint.setShader(new RadialGradient(centerX, centerY, radius, -1, 16777215, Shader.TileMode.CLAMP));
        canvas.drawCircle(centerX, centerY, radius, this.huePaint);
        canvas.drawCircle(centerX, centerY, radius, this.saturationPaint);
    }

    public void setAlpha(int alpha) {
        this.huePaint.setAlpha(alpha);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.huePaint.setColorFilter(colorFilter);
    }

    public int getOpacity() {
        return -1;
    }
}
