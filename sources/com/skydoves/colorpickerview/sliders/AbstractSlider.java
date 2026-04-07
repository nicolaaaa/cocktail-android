package com.skydoves.colorpickerview.sliders;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.skydoves.colorpickerview.ActionMode;
import com.skydoves.colorpickerview.ColorPickerView;

abstract class AbstractSlider extends FrameLayout {
    protected int borderColor = ViewCompat.MEASURED_STATE_MASK;
    protected Paint borderPaint;
    protected int borderSize = 2;
    protected int color = -1;
    protected Paint colorPaint;
    public ColorPickerView colorPickerView;
    protected String preferenceName;
    protected int selectedX = 0;
    protected ImageView selector;
    protected Drawable selectorDrawable;
    protected float selectorPosition = 1.0f;

    public abstract int assembleColor();

    /* access modifiers changed from: protected */
    public abstract void getAttrs(AttributeSet attributeSet);

    public abstract void onInflateFinished();

    /* access modifiers changed from: protected */
    public abstract void updatePaint(Paint paint);

    public AbstractSlider(Context context) {
        super(context);
        onCreate();
    }

    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.selector.setVisibility(enabled ? 0 : 4);
        setClickable(enabled);
    }

    public AbstractSlider(Context context, AttributeSet attrs) {
        super(context, attrs);
        getAttrs(attrs);
        onCreate();
    }

    public AbstractSlider(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        getAttrs(attrs);
        onCreate();
    }

    public AbstractSlider(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        getAttrs(attrs);
        onCreate();
    }

    private void onCreate() {
        this.colorPaint = new Paint(1);
        this.borderPaint = new Paint(1);
        this.borderPaint.setStyle(Paint.Style.STROKE);
        this.borderPaint.setStrokeWidth((float) this.borderSize);
        this.borderPaint.setColor(this.borderColor);
        setBackgroundColor(-1);
        this.selector = new ImageView(getContext());
        if (this.selectorDrawable != null) {
            setSelectorDrawable(this.selectorDrawable);
        }
        initializeSelector();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = (float) getMeasuredWidth();
        float height = (float) getMeasuredHeight();
        Canvas canvas2 = canvas;
        canvas2.drawRect(0.0f, 0.0f, width, height, this.colorPaint);
        canvas2.drawRect(0.0f, 0.0f, width, height, this.borderPaint);
    }

    public void notifyColor() {
        this.color = this.colorPickerView.getPureColor();
        updatePaint(this.colorPaint);
        invalidate();
    }

    public boolean onTouchEvent(MotionEvent event) {
        if (!isEnabled() || this.colorPickerView == null) {
            return false;
        }
        switch (event.getActionMasked()) {
            case 0:
            case 1:
            case 2:
                this.selector.setPressed(true);
                onTouchReceived(event);
                return true;
            default:
                this.selector.setPressed(false);
                return false;
        }
    }

    private void onTouchReceived(MotionEvent event) {
        float eventX = event.getX();
        float left = (float) this.selector.getMeasuredWidth();
        float right = (float) (getMeasuredWidth() - this.selector.getMeasuredWidth());
        if (eventX < left) {
            eventX = left;
        }
        if (eventX > right) {
            eventX = right;
        }
        this.selectorPosition = (eventX - left) / (right - left);
        if (this.selectorPosition > 1.0f) {
            this.selectorPosition = 1.0f;
        }
        this.selectedX = (int) getBoundaryX((float) new Point((int) event.getX(), (int) event.getY()).x);
        this.selector.setX((float) this.selectedX);
        if (this.colorPickerView.getActionMode() != ActionMode.LAST) {
            this.colorPickerView.fireColorListener(assembleColor(), true);
        } else if (event.getAction() == 1) {
            this.colorPickerView.fireColorListener(assembleColor(), true);
        }
        if (this.colorPickerView.getFlagView() != null) {
            this.colorPickerView.getFlagView().receiveOnTouchEvent(event);
        }
        int maxPos = getMeasuredWidth() - this.selector.getMeasuredWidth();
        if (this.selector.getX() >= ((float) maxPos)) {
            this.selector.setX((float) maxPos);
        }
        if (this.selector.getX() <= 0.0f) {
            this.selector.setX(0.0f);
        }
    }

    public void updateSelectorX(int x) {
        float left = (float) this.selector.getMeasuredWidth();
        this.selectorPosition = (((float) x) - left) / (((float) (getMeasuredWidth() - this.selector.getMeasuredWidth())) - left);
        if (this.selectorPosition > 1.0f) {
            this.selectorPosition = 1.0f;
        }
        this.selectedX = (int) getBoundaryX((float) x);
        this.selector.setX((float) this.selectedX);
        this.colorPickerView.fireColorListener(assembleColor(), false);
    }

    public void setSelectorPosition(float selectorPosition2) {
        this.selectorPosition = Math.min(selectorPosition2, 1.0f);
        this.selectedX = (int) getBoundaryX(((((float) getMeasuredWidth()) * selectorPosition2) - ((float) getSelectorSize())) - ((float) getBorderHalfSize()));
        this.selector.setX((float) this.selectedX);
    }

    public void setSelectorByHalfSelectorPosition(float selectorPosition2) {
        this.selectorPosition = Math.min(selectorPosition2, 1.0f);
        this.selectedX = (int) getBoundaryX(((((float) getMeasuredWidth()) * selectorPosition2) - (((float) getSelectorSize()) * 0.5f)) - ((float) getBorderHalfSize()));
        this.selector.setX((float) this.selectedX);
    }

    private float getBoundaryX(float x) {
        int maxPos = getMeasuredWidth() - this.selector.getMeasuredWidth();
        if (x >= ((float) maxPos)) {
            return (float) maxPos;
        }
        if (x <= ((float) getSelectorSize())) {
            return 0.0f;
        }
        return x - ((float) getSelectorSize());
    }

    /* access modifiers changed from: protected */
    public int getSelectorSize() {
        return this.selector.getMeasuredWidth();
    }

    /* access modifiers changed from: protected */
    public int getBorderHalfSize() {
        return (int) (((float) this.borderSize) * 0.5f);
    }

    private void initializeSelector() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                AbstractSlider.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                AbstractSlider.this.onInflateFinished();
            }
        });
    }

    public void setSelectorDrawable(Drawable drawable) {
        removeView(this.selector);
        this.selectorDrawable = drawable;
        this.selector.setImageDrawable(drawable);
        FrameLayout.LayoutParams thumbParams = new FrameLayout.LayoutParams(-2, -2);
        thumbParams.gravity = 16;
        addView(this.selector, thumbParams);
    }

    public void setSelectorDrawableRes(int resource) {
        setSelectorDrawable(ResourcesCompat.getDrawable(getContext().getResources(), resource, (Resources.Theme) null));
    }

    public void setBorderColor(int color2) {
        this.borderColor = color2;
        this.borderPaint.setColor(color2);
        invalidate();
    }

    public void setBorderColorRes(int resource) {
        setBorderColor(ContextCompat.getColor(getContext(), resource));
    }

    public void setBorderSize(int borderSize2) {
        this.borderSize = borderSize2;
        this.borderPaint.setStrokeWidth((float) borderSize2);
        invalidate();
    }

    public void setBorderSizeRes(int resource) {
        setBorderSize((int) getContext().getResources().getDimension(resource));
    }

    public int getColor() {
        return this.color;
    }

    public void attachColorPickerView(ColorPickerView colorPickerView2) {
        this.colorPickerView = colorPickerView2;
    }

    /* access modifiers changed from: protected */
    public float getSelectorPosition() {
        return this.selectorPosition;
    }

    public int getSelectedX() {
        return this.selectedX;
    }

    public String getPreferenceName() {
        return this.preferenceName;
    }

    public void setPreferenceName(String preferenceName2) {
        this.preferenceName = preferenceName2;
    }
}
