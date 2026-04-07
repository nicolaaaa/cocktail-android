package com.example.myapplication;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011JP\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0002JH\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/example/myapplication/CloudSpreadView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "colors", "Lcom/example/myapplication/LoadingColors;", "<init>", "(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;)V", "paint", "Landroid/graphics/Paint;", "animationProgress", "", "random", "Lkotlin/random/Random$Default;", "animator", "Landroid/animation/ValueAnimator;", "startAnimation", "", "stopAnimation", "getTopLinePoints", "", "Landroid/graphics/PointF;", "centerX", "centerY", "width", "topHeight", "waveCount", "waveAmp", "falloff", "steps", "", "createCloudPath", "Landroid/graphics/Path;", "bottomHeight", "onDraw", "canvas", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: loadingDialog.kt */
public final class CloudSpreadView extends View {
    private float animationProgress;
    private ValueAnimator animator;
    private final LoadingColors colors;
    private final Paint paint = new Paint(1);
    private final Random.Default random = Random.Default;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CloudSpreadView(Context context, LoadingColors colors2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colors2, "colors");
        this.colors = colors2;
    }

    public final void startAnimation() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ValueAnimator valueAnimator = ofFloat;
        valueAnimator.setDuration(2000);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.addUpdateListener(new CloudSpreadView$$ExternalSyntheticLambda0(this));
        valueAnimator.start();
        this.animator = ofFloat;
    }

    /* access modifiers changed from: private */
    public static final void startAnimation$lambda$1$lambda$0(CloudSpreadView this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.animationProgress = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    public final void stopAnimation() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    static /* synthetic */ List getTopLinePoints$default(CloudSpreadView cloudSpreadView, float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, int i2, Object obj) {
        return cloudSpreadView.getTopLinePoints(f, f2, f3, f4, f5, f6, f7, (i2 & 128) != 0 ? 300 : i);
    }

    private final List<PointF> getTopLinePoints(float centerX, float centerY, float width, float topHeight, float waveCount, float waveAmp, float falloff, int steps) {
        float amplitudeFactor;
        float f;
        int i = steps;
        List points = new ArrayList();
        float dynamicHeight = 100.0f;
        int i2 = 0;
        if (0 <= i) {
            while (true) {
                float progress = ((float) i2) / ((float) i);
                if (progress < falloff) {
                    amplitudeFactor = progress / falloff;
                } else {
                    float f2 = (float) 1;
                    if (progress > f2 - falloff) {
                        amplitudeFactor = (f2 - progress) / falloff;
                    } else {
                        amplitudeFactor = 1.0f;
                    }
                }
                float waveOffset = ((float) Math.sin((double) (progress * waveCount * 3.1415927f))) * waveAmp * amplitudeFactor * (topHeight / 2.5f);
                float heightDiff = (topHeight - 100.0f) / (((float) i) / 2.0f);
                if (i2 < i / 2) {
                    f = dynamicHeight + heightDiff;
                } else {
                    f = dynamicHeight - heightDiff;
                }
                dynamicHeight = f;
                float f3 = (float) 2;
                points.add(new PointF((centerX - (width / f3)) + (progress * width), (centerY - (dynamicHeight / f3)) + waveOffset));
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        return points;
    }

    private final Path createCloudPath(float centerX, float centerY, float width, float topHeight, float bottomHeight, float waveCount, float waveAmp, float falloff) {
        Path path = new Path();
        List topPoints = getTopLinePoints$default(this, centerX, centerY, width, topHeight, waveCount, waveAmp, falloff, 0, 128, (Object) null);
        path.moveTo(((PointF) topPoints.get(0)).x, ((PointF) topPoints.get(0)).y);
        int size = topPoints.size();
        for (int i = 1; i < size; i++) {
            path.lineTo(((PointF) topPoints.get(i)).x, ((PointF) topPoints.get(i)).y);
        }
        List bottomPoints = getTopLinePoints$default(this, centerX, centerY, width, bottomHeight, waveCount, waveAmp, falloff, 0, 128, (Object) null);
        int i2 = bottomPoints.size();
        while (true) {
            i2--;
            if (-1 < i2) {
                path.lineTo(((PointF) bottomPoints.get(i2)).x, ((PointF) bottomPoints.get(i2)).y);
            } else {
                path.close();
                return path;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        super.onDraw(canvas);
        float centerX = ((float) getWidth()) / 2.0f;
        float centerY = ((float) getHeight()) / 2.0f;
        float screenWidth = (float) getWidth();
        this.paint.setAlpha(RangesKt.coerceIn((int) (((float) 255) * (((float) 1) - this.animationProgress)), 0, 255));
        this.paint.setColor(this.colors.getMainCloud());
        float mainCloudWidth = this.animationProgress * 0.66f * screenWidth;
        float centerX2 = centerX;
        float f = mainCloudWidth;
        canvas2.drawPath(createCloudPath(centerX, centerY - 50.0f, mainCloudWidth, 220.0f * this.animationProgress, this.animationProgress * 90.0f, 5.0f, 0.6f, 0.8f), this.paint);
        this.paint.setColor(this.colors.getSecondaryCloud());
        float leftCloudWidth = 0.7f * screenWidth * this.animationProgress;
        Path leftCloudPath = createCloudPath(centerX2 - 100.0f, centerY + 120.0f, leftCloudWidth, this.animationProgress * 150.0f, this.animationProgress * 90.0f, 5.0f, 0.6f, 0.77f);
        float f2 = leftCloudWidth;
        canvas2.drawPath(leftCloudPath, this.paint);
        this.paint.setColor(this.colors.getAccent());
        float rightCloudWidth = this.animationProgress * 0.5f * screenWidth;
        Path path = leftCloudPath;
        Path rightCloudPath = createCloudPath(centerX2 + 100.0f, centerY - 120.0f, rightCloudWidth, this.animationProgress * 90.0f, this.animationProgress * 150.0f, 5.0f, 0.6f, 0.6f);
        float f3 = rightCloudWidth;
        canvas2.drawPath(rightCloudPath, this.paint);
        this.paint.setColor(this.colors.getAccent());
        float bottomLeftWidth = this.animationProgress * 0.8f * screenWidth;
        Path path2 = rightCloudPath;
        Path bottomLeftPath = createCloudPath(centerX2 - 140.0f, centerY + 100.0f, bottomLeftWidth, this.animationProgress * 75.0f, this.animationProgress * 120.0f, 5.0f, 0.6f, 0.7f);
        float f4 = bottomLeftWidth;
        canvas2.drawPath(bottomLeftPath, this.paint);
        this.paint.setColor(this.colors.getSecondaryCloud());
        Path path3 = bottomLeftPath;
        float f5 = centerX2 + 140.0f;
        float f6 = centerY + 100.0f;
        canvas2.drawPath(createCloudPath(f5, f6, this.animationProgress * 0.6f * screenWidth, this.animationProgress * 75.0f, this.animationProgress * 120.0f, 5.0f, 0.6f, 0.6f), this.paint);
    }
}
