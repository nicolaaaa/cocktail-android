package com.skydoves.colorpickerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.skydoves.colorpickerview.sliders.AlphaTileDrawable;

public class AlphaTileView extends View {
    private Bitmap backgroundBitmap;
    private final AlphaTileDrawable.Builder builder = new AlphaTileDrawable.Builder();
    private Paint colorPaint;

    public AlphaTileView(Context context) {
        super(context);
        onCreate();
    }

    public AlphaTileView(Context context, AttributeSet attrs) {
        super(context, attrs);
        onCreate();
        getAttrs(attrs);
    }

    public AlphaTileView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        onCreate();
        getAttrs(attrs);
    }

    public AlphaTileView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        onCreate();
        getAttrs(attrs);
    }

    private void onCreate() {
        this.colorPaint = new Paint(1);
        setBackgroundColor(-1);
    }

    private void getAttrs(AttributeSet attrs) {
        TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.AlphaTileView);
        try {
            if (a.hasValue(R.styleable.AlphaTileView_tileSize)) {
                this.builder.setTileSize(a.getInt(R.styleable.AlphaTileView_tileSize, this.builder.getTileSize()));
            }
            if (a.hasValue(R.styleable.AlphaTileView_tileOddColor)) {
                this.builder.setTileOddColor(a.getInt(R.styleable.AlphaTileView_tileOddColor, this.builder.getTileOddColor()));
            }
            if (a.hasValue(R.styleable.AlphaTileView_tileEvenColor)) {
                this.builder.setTileEvenColor(a.getInt(R.styleable.AlphaTileView_tileEvenColor, this.builder.getTileEvenColor()));
            }
        } finally {
            a.recycle();
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        AlphaTileDrawable drawable = this.builder.build();
        this.backgroundBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        if (this.backgroundBitmap != null && !this.backgroundBitmap.isRecycled()) {
            Canvas backgroundCanvas = new Canvas(this.backgroundBitmap);
            drawable.setBounds(0, 0, backgroundCanvas.getWidth(), backgroundCanvas.getHeight());
            drawable.draw(backgroundCanvas);
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.backgroundBitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawRect(0.0f, 0.0f, (float) getMeasuredWidth(), (float) getMeasuredHeight(), this.colorPaint);
    }

    public void setPaintColor(int color) {
        this.colorPaint.setColor(color);
        invalidate();
    }

    public void setBackgroundColor(int color) {
        setPaintColor(color);
    }
}
