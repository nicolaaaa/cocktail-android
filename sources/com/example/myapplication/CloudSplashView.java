package com.example.myapplication;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/example/myapplication/CloudSplashView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "colors", "Lcom/example/myapplication/LoadingColors;", "<init>", "(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;)V", "paint", "Landroid/graphics/Paint;", "animationProgress", "", "animator", "Landroid/animation/ValueAnimator;", "startAnimation", "", "stopAnimation", "onDraw", "canvas", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: loadingDialog.kt */
public final class CloudSplashView extends View {
    private float animationProgress;
    private ValueAnimator animator;
    private final LoadingColors colors;
    private final Paint paint = new Paint(1);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CloudSplashView(Context context, LoadingColors colors2) {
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
        valueAnimator.addUpdateListener(new CloudSplashView$$ExternalSyntheticLambda0(this));
        valueAnimator.start();
        this.animator = ofFloat;
    }

    /* access modifiers changed from: private */
    public static final void startAnimation$lambda$1$lambda$0(CloudSplashView this$0, ValueAnimator it) {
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

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float centerX = ((float) getWidth()) / 2.0f;
        float centerY = ((float) getHeight()) / 2.0f;
        float radius = this.animationProgress * 400.0f;
        int opacity = RangesKt.coerceIn((int) (((float) 255) * (((float) 1) - this.animationProgress)), 0, 255);
        this.paint.setAlpha(opacity);
        this.paint.setColor(this.colors.getMainCloud());
        canvas.drawCircle(centerX, centerY - 50.0f, radius * 0.6f, this.paint);
        canvas.drawCircle(centerX - 100.0f, centerY - 30.0f, radius * 0.5f, this.paint);
        canvas.drawCircle(centerX + 100.0f, centerY - 30.0f, 0.5f * radius, this.paint);
        canvas.drawCircle(centerX, 50.0f + centerY, 0.55f * radius, this.paint);
        this.paint.setColor(this.colors.getSecondaryCloud());
        canvas.drawCircle(centerX - 150.0f, centerY - 100.0f, radius * 0.3f, this.paint);
        canvas.drawCircle(150.0f + centerX, centerY - 100.0f, 0.3f * radius, this.paint);
        canvas.drawCircle(centerX - 120.0f, centerY + 120.0f, radius * 0.35f, this.paint);
        canvas.drawCircle(centerX + 120.0f, 120.0f + centerY, 0.35f * radius, this.paint);
        this.paint.setColor(this.colors.getAccent());
        this.paint.setAlpha((int) (((float) opacity) * 0.6f));
        for (int i = 0; i < 5; i++) {
            double angle = (((double) ((((float) i) * 72.0f) + (this.animationProgress * 360.0f))) * 3.141592653589793d) / ((double) 180);
            canvas.drawCircle((radius * 0.8f * ((float) Math.cos(angle))) + centerX, (0.8f * radius * ((float) Math.sin(angle))) + centerY, 0.25f * radius, this.paint);
        }
    }
}
