package com.skydoves.colorpickerview.sliders;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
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

public class AlphaSlideBar extends AbstractSlider {
    private Bitmap backgroundBitmap;
    private final AlphaTileDrawable drawable = new AlphaTileDrawable();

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

    public /* bridge */ /* synthetic */ void setSelectorDrawable(Drawable drawable2) {
        super.setSelectorDrawable(drawable2);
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

    public AlphaSlideBar(Context context) {
        super(context);
    }

    public AlphaSlideBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public AlphaSlideBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public AlphaSlideBar(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    /* access modifiers changed from: protected */
    public void getAttrs(AttributeSet attrs) {
        int resourceId;
        TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.AlphaSlideBar);
        try {
            if (a.hasValue(R.styleable.AlphaSlideBar_selector_AlphaSlideBar) && (resourceId = a.getResourceId(R.styleable.AlphaSlideBar_selector_AlphaSlideBar, -1)) != -1) {
                this.selectorDrawable = AppCompatResources.getDrawable(getContext(), resourceId);
            }
            if (a.hasValue(R.styleable.AlphaSlideBar_borderColor_AlphaSlideBar)) {
                this.borderColor = a.getColor(R.styleable.AlphaSlideBar_borderColor_AlphaSlideBar, this.borderColor);
            }
            if (a.hasValue(R.styleable.AlphaSlideBar_borderSize_AlphaSlideBar)) {
                this.borderSize = a.getInt(R.styleable.AlphaSlideBar_borderSize_AlphaSlideBar, this.borderSize);
            }
        } finally {
            a.recycle();
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        if (width > 0 && height > 0) {
            this.backgroundBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas backgroundCanvas = new Canvas(this.backgroundBitmap);
            this.drawable.setBounds(0, 0, backgroundCanvas.getWidth(), backgroundCanvas.getHeight());
            this.drawable.draw(backgroundCanvas);
        }
    }

    public void updatePaint(Paint colorPaint) {
        float[] hsv = new float[3];
        Color.colorToHSV(getColor(), hsv);
        colorPaint.setShader(new LinearGradient(0.0f, 0.0f, (float) getMeasuredWidth(), (float) getMeasuredHeight(), Color.HSVToColor(0, hsv), Color.HSVToColor(255, hsv), Shader.TileMode.CLAMP));
    }

    public void onInflateFinished() {
        int defaultPosition = getMeasuredWidth();
        if (getPreferenceName() != null) {
            updateSelectorX(ColorPickerPreferenceManager.getInstance(getContext()).getAlphaSliderPosition(getPreferenceName(), defaultPosition) + getSelectorSize());
        } else {
            this.selector.setX((float) defaultPosition);
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        canvas.drawBitmap(this.backgroundBitmap, 0.0f, 0.0f, (Paint) null);
        super.onDraw(canvas);
    }

    public int assembleColor() {
        float[] hsv = new float[3];
        Color.colorToHSV(getColor(), hsv);
        return Color.HSVToColor((int) (this.selectorPosition * 255.0f), hsv);
    }
}
