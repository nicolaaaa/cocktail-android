package com.example.myapplication;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0004¨\u0006\u000b"}, d2 = {"Lcom/example/myapplication/BaseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "applyModeBackground", "rootLayout", "Landroid/view/ViewGroup;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: BaseActivity.kt */
public class BaseActivity extends AppCompatActivity {
    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRequestedOrientation(0);
    }

    /* access modifiers changed from: protected */
    public final void applyModeBackground(ViewGroup rootLayout) {
        int backgroundDrawable;
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        if (new PreferencesManager(this).isZauberMode()) {
            backgroundDrawable = R.drawable.star_bg;
        } else {
            backgroundDrawable = R.drawable.wood_bg;
        }
        rootLayout.setBackgroundResource(backgroundDrawable);
    }
}
