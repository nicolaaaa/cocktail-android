package com.example.myapplication;

import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/example/myapplication/LoadingDialog$startDrawableSwap$1", "Ljava/lang/Runnable;", "run", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: loadingDialog.kt */
public final class LoadingDialog$startDrawableSwap$1 implements Runnable {
    final /* synthetic */ AppCompatImageView $imageView;
    final /* synthetic */ Ref.BooleanRef $showingPrimary;
    final /* synthetic */ LoadingDialog this$0;

    LoadingDialog$startDrawableSwap$1(AppCompatImageView $imageView2, Ref.BooleanRef $showingPrimary2, LoadingDialog $receiver) {
        this.$imageView = $imageView2;
        this.$showingPrimary = $showingPrimary2;
        this.this$0 = $receiver;
    }

    public void run() {
        this.$imageView.setImageResource(this.$showingPrimary.element ? this.this$0.centerDrawableResAlt : this.this$0.centerDrawableRes);
        this.$showingPrimary.element = !this.$showingPrimary.element;
        this.this$0.handler.postDelayed(this, 500);
    }
}
