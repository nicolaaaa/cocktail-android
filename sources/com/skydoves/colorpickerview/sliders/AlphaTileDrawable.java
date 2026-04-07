package com.skydoves.colorpickerview.sliders;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

public class AlphaTileDrawable extends Drawable {
    private Paint paint = new Paint(1);
    private int tileEvenColor;
    private int tileOddColor;
    private int tileSize;

    public AlphaTileDrawable() {
        Builder builder = new Builder();
        this.tileSize = builder.tileSize;
        this.tileOddColor = builder.tileOddColor;
        this.tileEvenColor = builder.tileEvenColor;
        drawTiles();
    }

    public AlphaTileDrawable(Builder builder) {
        this.tileSize = builder.tileSize;
        this.tileOddColor = builder.tileOddColor;
        this.tileEvenColor = builder.tileEvenColor;
        drawTiles();
    }

    private void drawTiles() {
        Bitmap bitmap = Bitmap.createBitmap(this.tileSize * 2, this.tileSize * 2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Rect rect = new Rect(0, 0, this.tileSize, this.tileSize);
        Paint bitmapPaint = new Paint(1);
        bitmapPaint.setStyle(Paint.Style.FILL);
        bitmapPaint.setColor(this.tileOddColor);
        drawTile(canvas, rect, bitmapPaint, 0, 0);
        drawTile(canvas, rect, bitmapPaint, this.tileSize, this.tileSize);
        bitmapPaint.setColor(this.tileEvenColor);
        drawTile(canvas, rect, bitmapPaint, -this.tileSize, 0);
        drawTile(canvas, rect, bitmapPaint, this.tileSize, -this.tileSize);
        this.paint.setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT));
    }

    private void drawTile(Canvas canvas, Rect rect, Paint bitmapPaint, int dx, int dy) {
        rect.offset(dx, dy);
        canvas.drawRect(rect, bitmapPaint);
    }

    public void draw(Canvas canvas) {
        canvas.drawPaint(this.paint);
    }

    public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    public int getOpacity() {
        return -1;
    }

    public static class Builder {
        /* access modifiers changed from: private */
        public int tileEvenColor = -3421237;
        /* access modifiers changed from: private */
        public int tileOddColor = -1;
        /* access modifiers changed from: private */
        public int tileSize = 25;

        public int getTileSize() {
            return this.tileSize;
        }

        public Builder setTileSize(int tileSize2) {
            this.tileSize = tileSize2;
            return this;
        }

        public int getTileOddColor() {
            return this.tileOddColor;
        }

        public Builder setTileOddColor(int color) {
            this.tileOddColor = color;
            return this;
        }

        public int getTileEvenColor() {
            return this.tileEvenColor;
        }

        public Builder setTileEvenColor(int color) {
            this.tileEvenColor = color;
            return this;
        }

        public AlphaTileDrawable build() {
            return new AlphaTileDrawable(this);
        }
    }
}
