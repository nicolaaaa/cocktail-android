package com.skydoves.colorpickerview.sliders;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.content.res.AppCompatResources;
import com.skydoves.colorpickerview.ColorPickerView;
import com.skydoves.colorpickerview.R;
import com.skydoves.colorpickerview.preference.ColorPickerPreferenceManager;

public class BrightnessSlideBar extends AbstractSlider {
    public /* bridge */ /* synthetic */ void attachColorPickerView(ColorPickerView colorPickerView) {
        super.attachColorPickerView(colorPickerView);
    }

    public /* bridge */ /* synthetic */ int getColor() {
        return super.getColor();
    }

    public /* bridge */ /* synthetic */ String getPreferenceName() {
        return super.getPreferenceName();
    }

    public /* bridge */ /* synthetic */ int getSelectedX() {
        return super.getSelectedX();
    }

    public /* bridge */ /* synthetic */ void notifyColor() {
        super.notifyColor();
    }

    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public /* bridge */ /* synthetic */ void setBorderColor(int i) {
        super.setBorderColor(i);
    }

    public /* bridge */ /* synthetic */ void setBorderColorRes(int i) {
        super.setBorderColorRes(i);
    }

    public /* bridge */ /* synthetic */ void setBorderSize(int i) {
        super.setBorderSize(i);
    }

    public /* bridge */ /* synthetic */ void setBorderSizeRes(int i) {
        super.setBorderSizeRes(i);
    }

    public /* bridge */ /* synthetic */ void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public /* bridge */ /* synthetic */ void setPreferenceName(String str) {
        super.setPreferenceName(str);
    }

    public /* bridge */ /* synthetic */ void setSelectorByHalfSelectorPosition(float f) {
        super.setSelectorByHalfSelectorPosition(f);
    }

    public /* bridge */ /* synthetic */ void setSelectorDrawable(Drawable drawable) {
        super.setSelectorDrawable(drawable);
    }

    public /* bridge */ /* synthetic */ void setSelectorDrawableRes(int i) {
        super.setSelectorDrawableRes(i);
    }

    public /* bridge */ /* synthetic */ void setSelectorPosition(float f) {
        super.setSelectorPosition(f);
    }

    public /* bridge */ /* synthetic */ void updateSelectorX(int i) {
        super.updateSelectorX(i);
    }

    public BrightnessSlideBar(Context context) {
        super(context);
    }

    public BrightnessSlideBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public BrightnessSlideBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public BrightnessSlideBar(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    /* access modifiers changed from: protected */
    public void getAttrs(AttributeSet attrs) {
        int resourceId;
        TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.BrightnessSlideBar);
        try {
            if (a.hasValue(R.styleable.BrightnessSlideBar_selector_BrightnessSlider) && (resourceId = a.getResourceId(R.styleable.BrightnessSlideBar_selector_BrightnessSlider, -1)) != -1) {
                this.selectorDrawable = AppCompatResources.getDrawable(getContext(), resourceId);
            }
            if (a.hasValue(R.styleable.BrightnessSlideBar_borderColor_BrightnessSlider)) {
                this.borderColor = a.getColor(R.styleable.BrightnessSlideBar_borderColor_BrightnessSlider, this.borderColor);
            }
            if (a.hasValue(R.styleable.BrightnessSlideBar_borderSize_BrightnessSlider)) {
                this.borderSize = a.getInt(R.styleable.BrightnessSlideBar_borderSize_BrightnessSlider, this.borderSize);
            }
        } finally {
            a.recycle();
        }
    }

    /* access modifiers changed from: protected */
    public void updatePaint(Paint colorPaint) {
        float[] hsv = new float[3];
        Color.colorToHSV(getColor(), hsv);
        hsv[2] = 0.0f;
        int startColor = Color.HSVToColor(hsv);
        hsv[2] = 1.0f;
        colorPaint.setShader(new LinearGradient(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), startColor, Color.HSVToColor(hsv), Shader.TileMode.CLAMP));
    }

    public void onInflateFinished() {
        int defaultPosition = getMeasuredWidth();
        if (getPreferenceName() != null) {
            updateSelectorX(ColorPickerPreferenceManager.getInstance(getContext()).getBrightnessSliderPosition(getPreferenceName(), defaultPosition) + getSelectorSize());
        } else {
            this.selector.setX((float) defaultPosition);
        }
    }

    public int assembleColor() {
        float[] hsv = new float[3];
        Color.colorToHSV(getColor(), hsv);
        hsv[2] = this.selectorPosition;
        if (this.colorPickerView == null || this.colorPickerView.getAlphaSlideBar() == null) {
            return Color.HSVToColor(hsv);
        }
        return Color.HSVToColor((int) (this.colorPickerView.getAlphaSlideBar().getSelectorPosition() * 255.0f), hsv);
    }
}
