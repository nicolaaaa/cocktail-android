package com.example.myapplication;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.Key;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0017\u001a\u00020\u0013J\"\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u0006\u0010\u001c\u001a\u00020\u0013J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\u0013H\u0002J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/example/myapplication/LoadingDialog;", "", "context", "Landroid/content/Context;", "colors", "Lcom/example/myapplication/LoadingColors;", "centerDrawableRes", "", "centerDrawableResAlt", "<init>", "(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;II)V", "dialog", "Landroid/app/Dialog;", "handler", "Landroid/os/Handler;", "animationView", "Lcom/example/myapplication/CloudSpreadView;", "onDismissCallback", "Lkotlin/Function0;", "", "drawableSwapRunnable", "Ljava/lang/Runnable;", "mirrorRunnable", "show", "showForDuration", "durationMillis", "", "onComplete", "dismiss", "startDrawableSwap", "imageView", "Landroidx/appcompat/widget/AppCompatImageView;", "startMirroring", "view", "Landroid/view/View;", "stopCenterAnimations", "startDancingAnimation", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: loadingDialog.kt */
public final class LoadingDialog {
    private CloudSpreadView animationView;
    /* access modifiers changed from: private */
    public final int centerDrawableRes;
    /* access modifiers changed from: private */
    public final int centerDrawableResAlt;
    private final LoadingColors colors;
    private final Dialog dialog;
    private Runnable drawableSwapRunnable;
    /* access modifiers changed from: private */
    public final Handler handler;
    private Runnable mirrorRunnable;
    private Function0<Unit> onDismissCallback;

    public LoadingDialog(Context context, LoadingColors colors2, int centerDrawableRes2, int centerDrawableResAlt2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colors2, "colors");
        this.colors = colors2;
        this.centerDrawableRes = centerDrawableRes2;
        this.centerDrawableResAlt = centerDrawableResAlt2;
        this.dialog = new Dialog(context);
        this.handler = new Handler(Looper.getMainLooper());
        FrameLayout container = new FrameLayout(context);
        FrameLayout frameLayout = container;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(this.colors.getBackground());
        CloudSpreadView cloudSpreadView = new CloudSpreadView(context, this.colors);
        cloudSpreadView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.animationView = cloudSpreadView;
        container.addView(this.animationView);
        int i = this.centerDrawableRes;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        AppCompatImageView appCompatImageView2 = appCompatImageView;
        appCompatImageView2.setImageResource(i);
        appCompatImageView2.setLayoutParams(new FrameLayout.LayoutParams(620, 620, 17));
        container.addView(appCompatImageView);
        AppCompatImageView appCompatImageView3 = appCompatImageView;
        startDancingAnimation(appCompatImageView3);
        startDrawableSwap(appCompatImageView3);
        startMirroring(appCompatImageView3);
        TextView loadingText = new TextView(context);
        TextView textView = loadingText;
        textView.setText("Loading...");
        textView.setTextSize(16.0f);
        textView.setTextColor(this.colors.getTextColor());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        FrameLayout.LayoutParams layoutParams2 = layoutParams;
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = 100;
        textView.setLayoutParams(layoutParams);
        container.addView(loadingText);
        Dialog dialog2 = this.dialog;
        dialog2.setContentView(container);
        dialog2.setCancelable(false);
        dialog2.setCanceledOnTouchOutside(false);
        Window window = dialog2.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.addFlags(512);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LoadingDialog(Context context, LoadingColors loadingColors, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? new LoadingColors(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker) null) : loadingColors, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final void show() {
        this.dialog.show();
        CloudSpreadView cloudSpreadView = this.animationView;
        if (cloudSpreadView != null) {
            cloudSpreadView.startAnimation();
        }
    }

    public static /* synthetic */ void showForDuration$default(LoadingDialog loadingDialog, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 5000;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        loadingDialog.showForDuration(j, function0);
    }

    public final void showForDuration(long durationMillis, Function0<Unit> onComplete) {
        this.onDismissCallback = onComplete;
        show();
        this.handler.postDelayed(new LoadingDialog$$ExternalSyntheticLambda0(this), durationMillis);
    }

    /* access modifiers changed from: private */
    public static final void showForDuration$lambda$9(LoadingDialog this$0) {
        this$0.dismiss();
    }

    public final void dismiss() {
        if (this.dialog.isShowing()) {
            CloudSpreadView cloudSpreadView = this.animationView;
            if (cloudSpreadView != null) {
                cloudSpreadView.stopAnimation();
            }
            this.dialog.dismiss();
            Function0<Unit> function0 = this.onDismissCallback;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    private final void startDrawableSwap(AppCompatImageView imageView) {
        if (this.centerDrawableResAlt != 0) {
            Ref.BooleanRef showingPrimary = new Ref.BooleanRef();
            showingPrimary.element = true;
            this.drawableSwapRunnable = new LoadingDialog$startDrawableSwap$1(imageView, showingPrimary, this);
            Handler handler2 = this.handler;
            Runnable runnable = this.drawableSwapRunnable;
            Intrinsics.checkNotNull(runnable);
            handler2.postDelayed(runnable, 500);
        }
    }

    private final void startMirroring(View view) {
        this.mirrorRunnable = new LoadingDialog$startMirroring$1(view, this);
        Handler handler2 = this.handler;
        Runnable runnable = this.mirrorRunnable;
        Intrinsics.checkNotNull(runnable);
        handler2.postDelayed(runnable, 1500);
    }

    private final void stopCenterAnimations() {
        Runnable runnable = this.drawableSwapRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.mirrorRunnable;
        if (runnable2 != null) {
            this.handler.removeCallbacks(runnable2);
        }
    }

    private final void startDancingAnimation(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationY", new float[]{-15.0f, 15.0f});
        ofFloat.setDuration(1200);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.start();
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, Key.ROTATION, new float[]{-5.0f, 5.0f});
        ofFloat2.setDuration(1600);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.start();
    }
}
