package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.myapplication.databinding.AdminLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X.¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/example/myapplication/AdminActivity;", "Lcom/example/myapplication/BaseActivity;", "<init>", "()V", "binding", "Lcom/example/myapplication/databinding/AdminLayoutBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: AdminActivity.kt */
public final class AdminActivity extends BaseActivity {
    private AdminLayoutBinding binding;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = AdminLayoutBinding.inflate(getLayoutInflater());
        AdminLayoutBinding adminLayoutBinding = this.binding;
        AdminLayoutBinding adminLayoutBinding2 = null;
        if (adminLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            adminLayoutBinding = null;
        }
        setContentView((View) adminLayoutBinding.getRoot());
        AdminLayoutBinding adminLayoutBinding3 = this.binding;
        if (adminLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            adminLayoutBinding3 = null;
        }
        ConstraintLayout rootLayout = adminLayoutBinding3.getRoot();
        Intrinsics.checkNotNullExpressionValue(rootLayout, "getRoot(...)");
        applyModeBackground(rootLayout);
        AdminLayoutBinding adminLayoutBinding4 = this.binding;
        if (adminLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            adminLayoutBinding4 = null;
        }
        adminLayoutBinding4.btnNewRecipe.setOnClickListener(new AdminActivity$$ExternalSyntheticLambda0(this));
        AdminLayoutBinding adminLayoutBinding5 = this.binding;
        if (adminLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            adminLayoutBinding5 = null;
        }
        adminLayoutBinding5.btnTesting.setOnClickListener(new AdminActivity$$ExternalSyntheticLambda1(this));
        AdminLayoutBinding adminLayoutBinding6 = this.binding;
        if (adminLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            adminLayoutBinding6 = null;
        }
        adminLayoutBinding6.btnUserMode.setOnClickListener(new AdminActivity$$ExternalSyntheticLambda2(this));
        AdminLayoutBinding adminLayoutBinding7 = this.binding;
        if (adminLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            adminLayoutBinding2 = adminLayoutBinding7;
        }
        adminLayoutBinding2.btnLayout.setOnClickListener(new AdminActivity$$ExternalSyntheticLambda3(this));
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$0(AdminActivity this$0, View it) {
        this$0.startActivity(new Intent(this$0, NewRecipeActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$1(AdminActivity this$0, View it) {
        this$0.startActivity(new Intent(this$0, TestActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$2(AdminActivity this$0, View it) {
        this$0.startActivity(new Intent(this$0, MainActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$3(AdminActivity this$0, View it) {
        this$0.startActivity(new Intent(this$0, LayoutActivity.class));
    }
}
