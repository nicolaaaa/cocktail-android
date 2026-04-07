package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.example.myapplication.databinding.DesignBinding;
import com.google.android.material.button.MaterialButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/example/myapplication/LayoutActivity;", "Lcom/example/myapplication/BaseActivity;", "<init>", "()V", "binding", "Lcom/example/myapplication/databinding/DesignBinding;", "preferencesManager", "Lcom/example/myapplication/PreferencesManager;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: LayoutActivity.kt */
public final class LayoutActivity extends BaseActivity {
    private DesignBinding binding;
    private PreferencesManager preferencesManager;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = DesignBinding.inflate(getLayoutInflater());
        DesignBinding designBinding = this.binding;
        if (designBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            designBinding = null;
        }
        setContentView((View) designBinding.getRoot());
        View findViewById = findViewById(R.id.main_linear_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        applyModeBackground((LinearLayout) findViewById);
        this.preferencesManager = new PreferencesManager(this);
        View findViewById2 = findViewById(R.id.btn_back);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        ((MaterialButton) findViewById2).setOnClickListener(new LayoutActivity$$ExternalSyntheticLambda0(this));
        View findViewById3 = findViewById(R.id.btn_hula);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        View findViewById4 = findViewById(R.id.btn_zauber);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        ((MaterialButton) findViewById3).setOnClickListener(new LayoutActivity$$ExternalSyntheticLambda1(this));
        ((MaterialButton) findViewById4).setOnClickListener(new LayoutActivity$$ExternalSyntheticLambda2(this));
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$0(LayoutActivity this$0, View it) {
        this$0.finish();
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$1(LayoutActivity this$0, View it) {
        PreferencesManager preferencesManager2 = this$0.preferencesManager;
        if (preferencesManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferencesManager");
            preferencesManager2 = null;
        }
        preferencesManager2.setSelectedMode(PreferencesManager.MODE_HULA);
        this$0.startActivity(new Intent(this$0, AdminActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$2(LayoutActivity this$0, View it) {
        PreferencesManager preferencesManager2 = this$0.preferencesManager;
        if (preferencesManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferencesManager");
            preferencesManager2 = null;
        }
        preferencesManager2.setSelectedMode(PreferencesManager.MODE_ZAUBER);
        this$0.startActivity(new Intent(this$0, AdminActivity.class));
    }
}
