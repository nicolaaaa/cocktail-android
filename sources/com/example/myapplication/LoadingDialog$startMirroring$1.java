package com.example.myapplication;

import android.view.View;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/example/myapplication/LoadingDialog$startMirroring$1", "Ljava/lang/Runnable;", "run", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: loadingDialog.kt */
public final class LoadingDialog$startMirroring$1 implements Runnable {
    final /* synthetic */ View $view;
    final /* synthetic */ LoadingDialog this$0;

    LoadingDialog$startMirroring$1(View $view2, LoadingDialog $receiver) {
        this.$view = $view2;
        this.this$0 = $receiver;
    }

    public void run() {
        View view = this.$view;
        float f = 1.0f;
        if (this.$view.getScaleX() == 1.0f) {
            f = -1.0f;
        }
        view.setScaleX(f);
        this.this$0.handler.postDelayed(this, 1500);
    }
}
