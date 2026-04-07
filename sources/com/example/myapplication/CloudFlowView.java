package com.example.myapplication;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/example/myapplication/CloudFlowView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "colors", "Lcom/example/myapplication/LoadingColors;", "<init>", "(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;)V", "paint", "Landroid/graphics/Paint;", "random", "Lkotlin/random/Random$Default;", "clouds", "", "Lcom/example/myapplication/CloudFlowView$FogCloud;", "animator", "Landroid/animation/ValueAnimator;", "createCloud", "startAtBottom", "", "startAnimation", "", "stopAnimation", "updateClouds", "onDraw", "canvas", "Landroid/graphics/Canvas;", "FogCloud", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: loadingDialog.kt */
public final class CloudFlowView extends View {
    private ValueAnimator animator;
    private final List<FogCloud> clouds = new ArrayList();
    private final LoadingColors colors;
    private final Paint paint = new Paint(1);
    private final Random.Default random = Random.Default;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CloudFlowView(Context context, LoadingColors colors2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colors2, "colors");
        this.colors = colors2;
        for (int i = 0; i < 5; i++) {
            int i2 = i;
            this.clouds.add(createCloud(true));
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\tHÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006-"}, d2 = {"Lcom/example/myapplication/CloudFlowView$FogCloud;", "", "centerX", "", "y", "width", "height", "speed", "alpha", "", "phase", "<init>", "(FFFFFIF)V", "getCenterX", "()F", "setCenterX", "(F)V", "getY", "setY", "getWidth", "setWidth", "getHeight", "setHeight", "getSpeed", "setSpeed", "getAlpha", "()I", "setAlpha", "(I)V", "getPhase", "setPhase", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    /* compiled from: loadingDialog.kt */
    private static final class FogCloud {
        private int alpha;
        private float centerX;
        private float height;
        private float phase;
        private float speed;
        private float width;
        private float y;

        public static /* synthetic */ FogCloud copy$default(FogCloud fogCloud, float f, float f2, float f3, float f4, float f5, int i, float f6, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                f = fogCloud.centerX;
            }
            if ((i2 & 2) != 0) {
                f2 = fogCloud.y;
            }
            if ((i2 & 4) != 0) {
                f3 = fogCloud.width;
            }
            if ((i2 & 8) != 0) {
                f4 = fogCloud.height;
            }
            if ((i2 & 16) != 0) {
                f5 = fogCloud.speed;
            }
            if ((i2 & 32) != 0) {
                i = fogCloud.alpha;
            }
            if ((i2 & 64) != 0) {
                f6 = fogCloud.phase;
            }
            int i3 = i;
            float f7 = f6;
            float f8 = f4;
            float f9 = f5;
            return fogCloud.copy(f, f2, f3, f8, f9, i3, f7);
        }

        public final float component1() {
            return this.centerX;
        }

        public final float component2() {
            return this.y;
        }

        public final float component3() {
            return this.width;
        }

        public final float component4() {
            return this.height;
        }

        public final float component5() {
            return this.speed;
        }

        public final int component6() {
            return this.alpha;
        }

        public final float component7() {
            return this.phase;
        }

        public final FogCloud copy(float f, float f2, float f3, float f4, float f5, int i, float f6) {
            return new FogCloud(f, f2, f3, f4, f5, i, f6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FogCloud)) {
                return false;
            }
            FogCloud fogCloud = (FogCloud) obj;
            return Float.compare(this.centerX, fogCloud.centerX) == 0 && Float.compare(this.y, fogCloud.y) == 0 && Float.compare(this.width, fogCloud.width) == 0 && Float.compare(this.height, fogCloud.height) == 0 && Float.compare(this.speed, fogCloud.speed) == 0 && this.alpha == fogCloud.alpha && Float.compare(this.phase, fogCloud.phase) == 0;
        }

        public int hashCode() {
            return (((((((((((Float.hashCode(this.centerX) * 31) + Float.hashCode(this.y)) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height)) * 31) + Float.hashCode(this.speed)) * 31) + Integer.hashCode(this.alpha)) * 31) + Float.hashCode(this.phase);
        }

        public String toString() {
            float f = this.centerX;
            float f2 = this.y;
            float f3 = this.width;
            float f4 = this.height;
            float f5 = this.speed;
            int i = this.alpha;
            return "FogCloud(centerX=" + f + ", y=" + f2 + ", width=" + f3 + ", height=" + f4 + ", speed=" + f5 + ", alpha=" + i + ", phase=" + this.phase + ")";
        }

        public FogCloud(float centerX2, float y2, float width2, float height2, float speed2, int alpha2, float phase2) {
            this.centerX = centerX2;
            this.y = y2;
            this.width = width2;
            this.height = height2;
            this.speed = speed2;
            this.alpha = alpha2;
            this.phase = phase2;
        }

        public final float getCenterX() {
            return this.centerX;
        }

        public final void setCenterX(float f) {
            this.centerX = f;
        }

        public final float getY() {
            return this.y;
        }

        public final void setY(float f) {
            this.y = f;
        }

        public final float getWidth() {
            return this.width;
        }

        public final void setWidth(float f) {
            this.width = f;
        }

        public final float getHeight() {
            return this.height;
        }

        public final void setHeight(float f) {
            this.height = f;
        }

        public final float getSpeed() {
            return this.speed;
        }

        public final void setSpeed(float f) {
            this.speed = f;
        }

        public final int getAlpha() {
            return this.alpha;
        }

        public final void setAlpha(int i) {
            this.alpha = i;
        }

        public final float getPhase() {
            return this.phase;
        }

        public final void setPhase(float f) {
            this.phase = f;
        }
    }

    private final FogCloud createCloud(boolean startAtBottom) {
        float centerX = (((float) getWidth()) / 2.0f) + ((float) this.random.nextInt(-50, 50));
        float y = ((float) getHeight()) / 2.0f;
        return new FogCloud(centerX, startAtBottom ? (float) getHeight() : y, (float) getWidth(), (float) getHeight(), (this.random.nextFloat() * 0.3f) + 0.2f, this.random.nextInt(40, 90), this.random.nextFloat() * ((float) 2) * 3.1415927f);
    }

    public final void startAnimation() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ValueAnimator valueAnimator = ofFloat;
        valueAnimator.setDuration(16);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new CloudFlowView$$ExternalSyntheticLambda0(this));
        valueAnimator.start();
        this.animator = ofFloat;
    }

    /* access modifiers changed from: private */
    public static final void startAnimation$lambda$2$lambda$1(CloudFlowView this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.updateClouds();
        this$0.invalidate();
    }

    public final void stopAnimation() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    private final void updateClouds() {
        int i = 0;
        for (Object next : this.clouds) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FogCloud fogCloud = (FogCloud) next;
            fogCloud.setY(fogCloud.getY() - fogCloud.getSpeed());
            fogCloud.setCenterX(fogCloud.getCenterX() + (((float) Math.sin((double) (fogCloud.getPhase() + (fogCloud.getY() * 0.02f)))) * 0.5f));
            fogCloud.setAlpha(RangesKt.coerceIn((int) ((1.0f - (fogCloud.getY() / ((float) getHeight()))) * ((float) 90)), 0, 90));
            if (fogCloud.getY() + fogCloud.getHeight() < 0.0f) {
                this.clouds.set(i, createCloud(true));
                this.clouds.get(i).setY(((float) getHeight()) / 2.0f);
                this.clouds.get(i).setCenterX(((float) getWidth()) / 2.0f);
            }
            i = i2;
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        super.onDraw(canvas);
        Iterable<FogCloud> iterable = this.clouds;
        for (FogCloud fogCloud : iterable) {
            Paint paint2 = this.paint;
            float f = (float) 2;
            float centerX = fogCloud.getCenterX() - (fogCloud.getWidth() / f);
            float y = fogCloud.getY();
            float centerX2 = fogCloud.getCenterX() + (fogCloud.getWidth() / f);
            float y2 = fogCloud.getY() + fogCloud.getHeight();
            int secondaryCloud = this.colors.getSecondaryCloud();
            Iterable iterable2 = iterable;
            int i = secondaryCloud;
            int mainCloud = this.colors.getMainCloud();
            float f2 = f;
            paint2.setShader(new LinearGradient(centerX, y, centerX2, y2, i, mainCloud, Shader.TileMode.CLAMP));
            this.paint.setAlpha(fogCloud.getAlpha());
            Path path = new Path();
            float centerX3 = fogCloud.getCenterX() - (fogCloud.getWidth() / f2);
            float centerX4 = fogCloud.getCenterX() + (fogCloud.getWidth() / f2);
            float y3 = fogCloud.getY();
            float y4 = fogCloud.getY() + fogCloud.getHeight();
            path.moveTo(centerX3, y4);
            path.lineTo((fogCloud.getWidth() * 0.2f) + centerX3, y3);
            path.lineTo(fogCloud.getCenterX(), (fogCloud.getHeight() * 0.1f) + y3);
            path.lineTo(centerX4 - (fogCloud.getWidth() * 0.2f), y3);
            path.lineTo(centerX4, y4);
            path.close();
            canvas2.drawPath(path, this.paint);
            iterable = iterable2;
        }
        Iterable iterable3 = iterable;
        this.paint.setShader((Shader) null);
    }
}
