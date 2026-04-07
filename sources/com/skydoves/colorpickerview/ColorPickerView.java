package com.skydoves.colorpickerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.skydoves.colorpickerview.flag.FlagMode;
import com.skydoves.colorpickerview.flag.FlagView;
import com.skydoves.colorpickerview.listeners.ColorEnvelopeListener;
import com.skydoves.colorpickerview.listeners.ColorListener;
import com.skydoves.colorpickerview.listeners.ColorPickerViewListener;
import com.skydoves.colorpickerview.preference.ColorPickerPreferenceManager;
import com.skydoves.colorpickerview.sliders.AlphaSlideBar;
import com.skydoves.colorpickerview.sliders.BrightnessSlideBar;

public class ColorPickerView extends FrameLayout implements LifecycleObserver {
    private boolean VISIBLE_FLAG = false;
    private ActionMode actionMode = ActionMode.ALWAYS;
    private AlphaSlideBar alphaSlideBar;
    private BrightnessSlideBar brightnessSlider;
    public ColorPickerViewListener colorListener;
    private long debounceDuration = 0;
    private final Handler debounceHandler = new Handler();
    private FlagView flagView;
    private float flag_alpha = 1.0f;
    private boolean flag_isFlipAble = true;
    private ImageView palette;
    private Drawable paletteDrawable;
    private final ColorPickerPreferenceManager preferenceManager = ColorPickerPreferenceManager.getInstance(getContext());
    private String preferenceName;
    private int selectedColor;
    private Point selectedPoint;
    private int selectedPureColor;
    private ImageView selector;
    private Drawable selectorDrawable;
    private int selectorSize = 0;
    private float selector_alpha = 1.0f;

    public ColorPickerView(Context context) {
        super(context);
    }

    public ColorPickerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        getAttrs(attrs);
        onCreate();
    }

    public ColorPickerView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        getAttrs(attrs);
        onCreate();
    }

    public ColorPickerView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        getAttrs(attrs);
        onCreate();
    }

    private void getAttrs(AttributeSet attrs) {
        int resourceId;
        TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.ColorPickerView);
        try {
            if (a.hasValue(R.styleable.ColorPickerView_palette)) {
                this.paletteDrawable = a.getDrawable(R.styleable.ColorPickerView_palette);
            }
            if (a.hasValue(R.styleable.ColorPickerView_selector) && (resourceId = a.getResourceId(R.styleable.ColorPickerView_selector, -1)) != -1) {
                this.selectorDrawable = AppCompatResources.getDrawable(getContext(), resourceId);
            }
            if (a.hasValue(R.styleable.ColorPickerView_selector_alpha)) {
                this.selector_alpha = a.getFloat(R.styleable.ColorPickerView_selector_alpha, this.selector_alpha);
            }
            if (a.hasValue(R.styleable.ColorPickerView_selector_size)) {
                this.selectorSize = a.getDimensionPixelSize(R.styleable.ColorPickerView_selector_size, this.selectorSize);
            }
            if (a.hasValue(R.styleable.ColorPickerView_flag_alpha)) {
                this.flag_alpha = a.getFloat(R.styleable.ColorPickerView_flag_alpha, this.flag_alpha);
            }
            if (a.hasValue(R.styleable.ColorPickerView_flag_isFlipAble)) {
                this.flag_isFlipAble = a.getBoolean(R.styleable.ColorPickerView_flag_isFlipAble, this.flag_isFlipAble);
            }
            if (a.hasValue(R.styleable.ColorPickerView_actionMode)) {
                int actionMode2 = a.getInteger(R.styleable.ColorPickerView_actionMode, 0);
                if (actionMode2 == 0) {
                    this.actionMode = ActionMode.ALWAYS;
                } else if (actionMode2 == 1) {
                    this.actionMode = ActionMode.LAST;
                }
            }
            if (a.hasValue(R.styleable.ColorPickerView_debounceDuration)) {
                this.debounceDuration = (long) a.getInteger(R.styleable.ColorPickerView_debounceDuration, (int) this.debounceDuration);
            }
            if (a.hasValue(R.styleable.ColorPickerView_preferenceName)) {
                this.preferenceName = a.getString(R.styleable.ColorPickerView_preferenceName);
            }
            if (a.hasValue(R.styleable.ColorPickerView_initialColor)) {
                setInitialColor(a.getColor(R.styleable.ColorPickerView_initialColor, -1));
            }
        } finally {
            a.recycle();
        }
    }

    private void onCreate() {
        setPadding(0, 0, 0, 0);
        this.palette = new ImageView(getContext());
        if (this.paletteDrawable != null) {
            this.palette.setImageDrawable(this.paletteDrawable);
        }
        FrameLayout.LayoutParams paletteParam = new FrameLayout.LayoutParams(-1, -1);
        paletteParam.gravity = 17;
        addView(this.palette, paletteParam);
        this.selector = new ImageView(getContext());
        if (this.selectorDrawable != null) {
            this.selector.setImageDrawable(this.selectorDrawable);
        } else {
            this.selector.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.wheel));
        }
        FrameLayout.LayoutParams selectorParam = new FrameLayout.LayoutParams(-2, -2);
        if (this.selectorSize != 0) {
            selectorParam.width = SizeUtils.dp2Px(getContext(), this.selectorSize);
            selectorParam.height = SizeUtils.dp2Px(getContext(), this.selectorSize);
        }
        selectorParam.gravity = 17;
        addView(this.selector, selectorParam);
        this.selector.setAlpha(this.selector_alpha);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                ColorPickerView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ColorPickerView.this.onFinishInflated();
            }
        });
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        if (this.palette.getDrawable() == null) {
            this.palette.setImageDrawable(new ColorHsvPalette(getResources(), Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)));
        }
    }

    /* access modifiers changed from: private */
    public void onFinishInflated() {
        if (getParent() != null && (getParent() instanceof ViewGroup)) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
        if (getPreferenceName() != null) {
            this.preferenceManager.restoreColorPickerData(this);
            int persisted = this.preferenceManager.getColor(getPreferenceName(), -1);
            if ((this.palette.getDrawable() instanceof ColorHsvPalette) && persisted != -1) {
                post(new ColorPickerView$$ExternalSyntheticLambda2(this, persisted));
                return;
            }
            return;
        }
        selectCenter();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: lambda$onFinishInflated$0$com-skydoves-colorpickerview-ColorPickerView  reason: not valid java name */
    public /* synthetic */ void m612lambda$onFinishInflated$0$comskydovescolorpickerviewColorPickerView(int persisted) {
        try {
            selectByHsvColor(persisted);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreateByBuilder(Builder builder) {
        setLayoutParams(new FrameLayout.LayoutParams(SizeUtils.dp2Px(getContext(), builder.width), SizeUtils.dp2Px(getContext(), builder.height)));
        this.paletteDrawable = builder.paletteDrawable;
        this.selectorDrawable = builder.selectorDrawable;
        this.selector_alpha = builder.selector_alpha;
        this.flag_alpha = builder.flag_alpha;
        this.selectorSize = builder.selectorSize;
        this.debounceDuration = (long) builder.debounceDuration;
        onCreate();
        if (builder.colorPickerViewListener != null) {
            setColorListener(builder.colorPickerViewListener);
        }
        if (builder.alphaSlideBar != null) {
            attachAlphaSlider(builder.alphaSlideBar);
        }
        if (builder.brightnessSlider != null) {
            attachBrightnessSlider(builder.brightnessSlider);
        }
        if (builder.actionMode != null) {
            this.actionMode = builder.actionMode;
        }
        if (builder.flagView != null) {
            setFlagView(builder.flagView);
        }
        if (builder.preferenceName != null) {
            setPreferenceName(builder.preferenceName);
        }
        if (builder.initialColor != 0) {
            setInitialColor(builder.initialColor);
        }
        if (builder.lifecycleOwner != null) {
            setLifecycleOwner(builder.lifecycleOwner);
        }
    }

    public boolean onTouchEvent(MotionEvent event) {
        if (!isEnabled()) {
            return false;
        }
        switch (event.getActionMasked()) {
            case 0:
            case 1:
            case 2:
                if (getFlagView() != null) {
                    getFlagView().receiveOnTouchEvent(event);
                }
                this.selector.setPressed(true);
                return onTouchReceived(event);
            default:
                this.selector.setPressed(false);
                return false;
        }
    }

    private boolean onTouchReceived(MotionEvent event) {
        Point snapPoint = PointMapper.getColorPoint(this, new Point((int) event.getX(), (int) event.getY()));
        int pixelColor = getColorFromBitmap((float) snapPoint.x, (float) snapPoint.y);
        this.selectedPureColor = pixelColor;
        this.selectedColor = pixelColor;
        this.selectedPoint = PointMapper.getColorPoint(this, new Point(snapPoint.x, snapPoint.y));
        setCoordinate(snapPoint.x, snapPoint.y);
        if (this.actionMode == ActionMode.LAST) {
            notifyToFlagView(this.selectedPoint);
            if (event.getAction() == 1) {
                notifyColorChanged();
            }
        } else {
            notifyColorChanged();
        }
        return true;
    }

    public boolean isHuePalette() {
        return this.palette.getDrawable() != null && (this.palette.getDrawable() instanceof ColorHsvPalette);
    }

    private void notifyColorChanged() {
        this.debounceHandler.removeCallbacksAndMessages((Object) null);
        this.debounceHandler.postDelayed(new ColorPickerView$$ExternalSyntheticLambda1(this), this.debounceDuration);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: lambda$notifyColorChanged$1$com-skydoves-colorpickerview-ColorPickerView  reason: not valid java name */
    public /* synthetic */ void m611lambda$notifyColorChanged$1$comskydovescolorpickerviewColorPickerView() {
        fireColorListener(getColor(), true);
        notifyToFlagView(this.selectedPoint);
    }

    /* access modifiers changed from: protected */
    public int getColorFromBitmap(float x, float y) {
        Matrix invertMatrix = new Matrix();
        this.palette.getImageMatrix().invert(invertMatrix);
        float[] mappedPoints = {x, y};
        invertMatrix.mapPoints(mappedPoints);
        if (this.palette.getDrawable() == null || !(this.palette.getDrawable() instanceof BitmapDrawable) || mappedPoints[0] < 0.0f || mappedPoints[1] < 0.0f || mappedPoints[0] >= ((float) this.palette.getDrawable().getIntrinsicWidth()) || mappedPoints[1] >= ((float) this.palette.getDrawable().getIntrinsicHeight())) {
            return 0;
        }
        invalidate();
        if (this.palette.getDrawable() instanceof ColorHsvPalette) {
            float x2 = x - (((float) getWidth()) * 0.5f);
            float y2 = y - (((float) getHeight()) * 0.5f);
            double r = Math.sqrt((double) ((x2 * x2) + (y2 * y2)));
            float[] hsv = {0.0f, 0.0f, 1.0f};
            hsv[0] = ((float) ((Math.atan2((double) y2, (double) (-x2)) / 3.141592653589793d) * 180.0d)) + 180.0f;
            hsv[1] = Math.max(0.0f, Math.min(1.0f, (float) (r / ((double) (((float) Math.min(getWidth(), getHeight())) * 0.5f)))));
            return Color.HSVToColor(hsv);
        }
        Rect rect = this.palette.getDrawable().getBounds();
        float scaleX = mappedPoints[0] / ((float) rect.width());
        float scaleY = mappedPoints[1] / ((float) rect.height());
        return ((BitmapDrawable) this.palette.getDrawable()).getBitmap().getPixel((int) (((float) ((BitmapDrawable) this.palette.getDrawable()).getBitmap().getWidth()) * scaleX), (int) (((float) ((BitmapDrawable) this.palette.getDrawable()).getBitmap().getHeight()) * scaleY));
    }

    public void setColorListener(ColorPickerViewListener colorListener2) {
        this.colorListener = colorListener2;
    }

    public void fireColorListener(int color, boolean fromUser) {
        if (this.colorListener != null) {
            this.selectedColor = color;
            if (getAlphaSlideBar() != null) {
                getAlphaSlideBar().notifyColor();
                this.selectedColor = getAlphaSlideBar().assembleColor();
            }
            if (getBrightnessSlider() != null) {
                getBrightnessSlider().notifyColor();
                this.selectedColor = getBrightnessSlider().assembleColor();
            }
            if (this.colorListener instanceof ColorListener) {
                ((ColorListener) this.colorListener).onColorSelected(this.selectedColor, fromUser);
            } else if (this.colorListener instanceof ColorEnvelopeListener) {
                ((ColorEnvelopeListener) this.colorListener).onColorSelected(new ColorEnvelope(this.selectedColor), fromUser);
            }
            if (this.flagView != null) {
                this.flagView.onRefresh(getColorEnvelope());
                invalidate();
            }
            if (this.VISIBLE_FLAG) {
                this.VISIBLE_FLAG = false;
                if (this.selector != null) {
                    this.selector.setAlpha(this.selector_alpha);
                }
                if (this.flagView != null) {
                    this.flagView.setAlpha(this.flag_alpha);
                }
            }
        }
    }

    private void notifyToSlideBars() {
        if (this.alphaSlideBar != null) {
            this.alphaSlideBar.notifyColor();
        }
        if (this.brightnessSlider != null) {
            this.brightnessSlider.notifyColor();
            if (this.brightnessSlider.assembleColor() != -1) {
                this.selectedColor = this.brightnessSlider.assembleColor();
            } else if (this.alphaSlideBar != null) {
                this.selectedColor = this.alphaSlideBar.assembleColor();
            }
        }
    }

    private void notifyToFlagView(Point point) {
        Point centerPoint = getCenterPoint(point.x, point.y);
        if (this.flagView != null) {
            if (this.flagView.getFlagMode() == FlagMode.ALWAYS) {
                this.flagView.visible();
            }
            int posX = (centerPoint.x - (this.flagView.getWidth() / 2)) + (this.selector.getWidth() / 2);
            if (!this.flagView.isFlipAble()) {
                this.flagView.setRotation(0.0f);
                this.flagView.setX((float) posX);
                this.flagView.setY((float) (centerPoint.y - this.flagView.getHeight()));
            } else if (centerPoint.y - this.flagView.getHeight() > 0) {
                this.flagView.setRotation(0.0f);
                this.flagView.setX((float) posX);
                this.flagView.setY((float) (centerPoint.y - this.flagView.getHeight()));
            } else {
                this.flagView.setRotation(180.0f);
                this.flagView.setX((float) posX);
                this.flagView.setY(((float) (centerPoint.y + this.flagView.getHeight())) - (((float) this.selector.getHeight()) * 0.5f));
            }
            this.flagView.onRefresh(getColorEnvelope());
            if (posX < 0) {
                this.flagView.setX(0.0f);
            }
            if (this.flagView.getMeasuredWidth() + posX > getMeasuredWidth()) {
                this.flagView.setX((float) (getMeasuredWidth() - this.flagView.getMeasuredWidth()));
            }
        }
    }

    public int getColor() {
        return this.selectedColor;
    }

    public float getAlpha() {
        return ((float) Color.alpha(getColor())) / 255.0f;
    }

    public int getPureColor() {
        return this.selectedPureColor;
    }

    public void setPureColor(int color) {
        this.selectedPureColor = color;
    }

    public ColorEnvelope getColorEnvelope() {
        return new ColorEnvelope(getColor());
    }

    public FlagView getFlagView() {
        return this.flagView;
    }

    public void setFlagView(FlagView flagView2) {
        flagView2.gone();
        addView(flagView2);
        this.flagView = flagView2;
        flagView2.setAlpha(this.flag_alpha);
        flagView2.setFlipAble(this.flag_isFlipAble);
    }

    public long getDebounceDuration() {
        return this.debounceDuration;
    }

    public void setDebounceDuration(long debounceDuration2) {
        this.debounceDuration = debounceDuration2;
    }

    private Point getCenterPoint(int x, int y) {
        return new Point(x - (this.selector.getMeasuredWidth() / 2), y - (this.selector.getMeasuredHeight() / 2));
    }

    public ImageView getSelector() {
        return this.selector;
    }

    public float getSelectorX() {
        return this.selector.getX() - (((float) this.selector.getMeasuredWidth()) * 0.5f);
    }

    public float getSelectorY() {
        return this.selector.getY() - (((float) this.selector.getMeasuredHeight()) * 0.5f);
    }

    public Point getSelectedPoint() {
        return this.selectedPoint;
    }

    public void setSelectorPoint(int x, int y) {
        Point mappedPoint = PointMapper.getColorPoint(this, new Point(x, y));
        int color = getColorFromBitmap((float) mappedPoint.x, (float) mappedPoint.y);
        this.selectedPureColor = color;
        this.selectedColor = color;
        this.selectedPoint = new Point(mappedPoint.x, mappedPoint.y);
        setCoordinate(mappedPoint.x, mappedPoint.y);
        fireColorListener(getColor(), false);
        notifyToFlagView(this.selectedPoint);
    }

    public void moveSelectorPoint(int x, int y, int color) {
        this.selectedPureColor = color;
        this.selectedColor = color;
        this.selectedPoint = new Point(x, y);
        setCoordinate(x, y);
        fireColorListener(getColor(), false);
        notifyToFlagView(this.selectedPoint);
    }

    public void setCoordinate(int x, int y) {
        this.selector.setX(((float) x) - (((float) this.selector.getMeasuredWidth()) * 0.5f));
        this.selector.setY(((float) y) - (((float) this.selector.getMeasuredHeight()) * 0.5f));
    }

    public void setInitialColor(int color) {
        if (getPreferenceName() == null || (getPreferenceName() != null && this.preferenceManager.getColor(getPreferenceName(), -1) == -1)) {
            post(new ColorPickerView$$ExternalSyntheticLambda0(this, color));
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: lambda$setInitialColor$2$com-skydoves-colorpickerview-ColorPickerView  reason: not valid java name */
    public /* synthetic */ void m613lambda$setInitialColor$2$comskydovescolorpickerviewColorPickerView(int color) {
        try {
            selectByHsvColor(color);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    public void setInitialColorRes(int colorRes) {
        setInitialColor(ContextCompat.getColor(getContext(), colorRes));
    }

    public void selectByHsvColor(int color) throws IllegalAccessException {
        if (this.palette.getDrawable() instanceof ColorHsvPalette) {
            float[] hsv = new float[3];
            Color.colorToHSV(color, hsv);
            float centerX = ((float) getWidth()) * 0.5f;
            float centerY = ((float) getHeight()) * 0.5f;
            float radius = hsv[1] * Math.min(centerX, centerY);
            Point mappedPoint = PointMapper.getColorPoint(this, new Point((int) ((((double) radius) * Math.cos(Math.toRadians((double) hsv[0]))) + ((double) centerX)), (int) ((((double) (-radius)) * Math.sin(Math.toRadians((double) hsv[0]))) + ((double) centerY))));
            this.selectedPureColor = color;
            this.selectedColor = color;
            this.selectedPoint = new Point(mappedPoint.x, mappedPoint.y);
            if (getAlphaSlideBar() != null) {
                getAlphaSlideBar().setSelectorByHalfSelectorPosition(getAlpha());
            }
            if (getBrightnessSlider() != null) {
                getBrightnessSlider().setSelectorByHalfSelectorPosition(hsv[2]);
            }
            setCoordinate(mappedPoint.x, mappedPoint.y);
            fireColorListener(getColor(), false);
            notifyToFlagView(this.selectedPoint);
            return;
        }
        throw new IllegalAccessException("selectByHsvColor(@ColorInt int color) can be called only when the palette is an instance of ColorHsvPalette. Use setHsvPaletteDrawable();");
    }

    public void selectByHsvColorRes(int resource) throws IllegalAccessException {
        selectByHsvColor(ContextCompat.getColor(getContext(), resource));
    }

    public void setHsvPaletteDrawable() {
        setPaletteDrawable(new ColorHsvPalette(getResources(), Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888)));
    }

    public void setPaletteDrawable(Drawable drawable) {
        removeView(this.palette);
        this.palette = new ImageView(getContext());
        this.paletteDrawable = drawable;
        this.palette.setImageDrawable(this.paletteDrawable);
        addView(this.palette);
        removeView(this.selector);
        addView(this.selector);
        this.selectedPureColor = -1;
        notifyToSlideBars();
        if (this.flagView != null) {
            removeView(this.flagView);
            addView(this.flagView);
        }
        if (!this.VISIBLE_FLAG) {
            this.VISIBLE_FLAG = true;
            if (this.selector != null) {
                this.selector_alpha = this.selector.getAlpha();
                this.selector.setAlpha(0.0f);
            }
            if (this.flagView != null) {
                this.flag_alpha = this.flagView.getAlpha();
                this.flagView.setAlpha(0.0f);
            }
        }
    }

    public void setSelectorDrawable(Drawable drawable) {
        this.selector.setImageDrawable(drawable);
    }

    public void selectCenter() {
        setSelectorPoint(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
    }

    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.selector.setVisibility(enabled ? 0 : 4);
        if (getAlphaSlideBar() != null) {
            getAlphaSlideBar().setEnabled(enabled);
        }
        if (getBrightnessSlider() != null) {
            getBrightnessSlider().setEnabled(enabled);
        }
        if (enabled) {
            this.palette.clearColorFilter();
        } else {
            this.palette.setColorFilter(Color.argb(70, 255, 255, 255));
        }
    }

    public ActionMode getActionMode() {
        return this.actionMode;
    }

    public void setActionMode(ActionMode actionMode2) {
        this.actionMode = actionMode2;
    }

    public AlphaSlideBar getAlphaSlideBar() {
        return this.alphaSlideBar;
    }

    public void attachAlphaSlider(AlphaSlideBar alphaSlideBar2) {
        this.alphaSlideBar = alphaSlideBar2;
        alphaSlideBar2.attachColorPickerView(this);
        alphaSlideBar2.notifyColor();
        if (getPreferenceName() != null) {
            alphaSlideBar2.setPreferenceName(getPreferenceName());
        }
    }

    public BrightnessSlideBar getBrightnessSlider() {
        return this.brightnessSlider;
    }

    public void attachBrightnessSlider(BrightnessSlideBar brightnessSlider2) {
        this.brightnessSlider = brightnessSlider2;
        brightnessSlider2.attachColorPickerView(this);
        brightnessSlider2.notifyColor();
        if (getPreferenceName() != null) {
            brightnessSlider2.setPreferenceName(getPreferenceName());
        }
    }

    public String getPreferenceName() {
        return this.preferenceName;
    }

    public void setPreferenceName(String preferenceName2) {
        this.preferenceName = preferenceName2;
        if (this.alphaSlideBar != null) {
            this.alphaSlideBar.setPreferenceName(preferenceName2);
        }
        if (this.brightnessSlider != null) {
            this.brightnessSlider.setPreferenceName(preferenceName2);
        }
    }

    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public void removeLifecycleOwner(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.preferenceManager.saveColorPickerData(this);
    }

    public static class Builder {
        /* access modifiers changed from: private */
        public ActionMode actionMode = ActionMode.ALWAYS;
        /* access modifiers changed from: private */
        public AlphaSlideBar alphaSlideBar;
        /* access modifiers changed from: private */
        public BrightnessSlideBar brightnessSlider;
        /* access modifiers changed from: private */
        public ColorPickerViewListener colorPickerViewListener;
        private final Context context;
        /* access modifiers changed from: private */
        public int debounceDuration = 0;
        /* access modifiers changed from: private */
        public FlagView flagView;
        /* access modifiers changed from: private */
        public float flag_alpha = 1.0f;
        private boolean flag_isFlipAble = false;
        /* access modifiers changed from: private */
        @Dp
        public int height = -1;
        /* access modifiers changed from: private */
        public int initialColor = 0;
        /* access modifiers changed from: private */
        public LifecycleOwner lifecycleOwner;
        /* access modifiers changed from: private */
        public Drawable paletteDrawable;
        /* access modifiers changed from: private */
        public String preferenceName;
        /* access modifiers changed from: private */
        public Drawable selectorDrawable;
        /* access modifiers changed from: private */
        @Dp
        public int selectorSize = 0;
        /* access modifiers changed from: private */
        public float selector_alpha = 1.0f;
        /* access modifiers changed from: private */
        @Dp
        public int width = -1;

        public Builder(Context context2) {
            this.context = context2;
        }

        public Builder setColorListener(ColorPickerViewListener colorPickerViewListener2) {
            this.colorPickerViewListener = colorPickerViewListener2;
            return this;
        }

        public Builder setDebounceDuration(int debounceDuration2) {
            this.debounceDuration = debounceDuration2;
            return this;
        }

        public Builder setPaletteDrawable(Drawable palette) {
            this.paletteDrawable = palette;
            return this;
        }

        public Builder setSelectorDrawable(Drawable selector) {
            this.selectorDrawable = selector;
            return this;
        }

        public Builder setFlagView(FlagView flagView2) {
            this.flagView = flagView2;
            return this;
        }

        public Builder setAlphaSlideBar(AlphaSlideBar alphaSlideBar2) {
            this.alphaSlideBar = alphaSlideBar2;
            return this;
        }

        public Builder setBrightnessSlideBar(BrightnessSlideBar brightnessSlideBar) {
            this.brightnessSlider = brightnessSlideBar;
            return this;
        }

        public Builder setActionMode(ActionMode actionMode2) {
            this.actionMode = actionMode2;
            return this;
        }

        public Builder setSelectorAlpha(float alpha) {
            this.selector_alpha = alpha;
            return this;
        }

        public Builder setFlagAlpha(float alpha) {
            this.flag_alpha = alpha;
            return this;
        }

        public Builder setFlagIsFlipAble(boolean isFlipAble) {
            this.flag_isFlipAble = isFlipAble;
            return this;
        }

        public Builder setSelectorSize(@Dp int size) {
            this.selectorSize = size;
            return this;
        }

        public Builder setWidth(@Dp int width2) {
            this.width = width2;
            return this;
        }

        public Builder setHeight(@Dp int height2) {
            this.height = height2;
            return this;
        }

        public Builder setInitialColor(int initialColor2) {
            this.initialColor = initialColor2;
            return this;
        }

        public Builder setInitialColorRes(int initialColorRes) {
            this.initialColor = ContextCompat.getColor(this.context, initialColorRes);
            return this;
        }

        public Builder setPreferenceName(String preferenceName2) {
            this.preferenceName = preferenceName2;
            return this;
        }

        public Builder setLifecycleOwner(LifecycleOwner lifecycleOwner2) {
            this.lifecycleOwner = lifecycleOwner2;
            return this;
        }

        public ColorPickerView build() {
            ColorPickerView colorPickerView = new ColorPickerView(this.context);
            colorPickerView.onCreateByBuilder(this);
            return colorPickerView;
        }
    }
}
