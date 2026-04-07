package com.example.myapplication;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/example/myapplication/TestActivity;", "Lcom/example/myapplication/BaseActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setupNumberPicker", "root", "Landroid/widget/LinearLayout;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: TestActivity.kt */
public final class TestActivity extends BaseActivity {
    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.test);
        View findViewById = findViewById(R.id.main_linear_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        LinearLayout mainLinearLayout = (LinearLayout) findViewById;
        applyModeBackground(mainLinearLayout);
        View findViewById2 = findViewById(R.id.btn_back);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        ((MaterialButton) findViewById2).setOnClickListener(new TestActivity$$ExternalSyntheticLambda0(this));
        ((TextView) findViewById(R.id.appbar_title)).setText("Pumpen Test");
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (((float) displayMetrics.widthPixels) / displayMetrics.density < 600.0f) {
            mainLinearLayout.setPadding(4, 4, 4, 4);
        } else {
            mainLinearLayout.setPadding(24, 24, 24, 24);
        }
        LinearLayout picker1 = (LinearLayout) findViewById(R.id.number_picker_1);
        LinearLayout picker2 = (LinearLayout) findViewById(R.id.number_picker_2);
        LinearLayout picker3 = (LinearLayout) findViewById(R.id.number_picker_3);
        LinearLayout picker4 = (LinearLayout) findViewById(R.id.number_picker_4);
        LinearLayout picker5 = (LinearLayout) findViewById(R.id.number_picker_5);
        LinearLayout picker6 = (LinearLayout) findViewById(R.id.number_picker_6);
        Intrinsics.checkNotNull(picker1);
        setupNumberPicker(picker1);
        Intrinsics.checkNotNull(picker2);
        setupNumberPicker(picker2);
        Intrinsics.checkNotNull(picker3);
        setupNumberPicker(picker3);
        Intrinsics.checkNotNull(picker4);
        setupNumberPicker(picker4);
        Intrinsics.checkNotNull(picker5);
        setupNumberPicker(picker5);
        Intrinsics.checkNotNull(picker6);
        setupNumberPicker(picker6);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$0(TestActivity this$0, View it) {
        this$0.finish();
    }

    public final void setupNumberPicker(LinearLayout root) {
        Intrinsics.checkNotNullParameter(root, "root");
        TextView tvValue = (TextView) root.findViewById(R.id.tv_value);
        ((Button) root.findViewById(R.id.btn_increase)).setOnClickListener(new TestActivity$$ExternalSyntheticLambda1(tvValue));
        ((Button) root.findViewById(R.id.btn_decrease)).setOnClickListener(new TestActivity$$ExternalSyntheticLambda2(tvValue));
    }

    /* access modifiers changed from: private */
    public static final void setupNumberPicker$lambda$1(TextView $tvValue, View it) {
        $tvValue.setText(String.valueOf(Integer.parseInt($tvValue.getText().toString()) + 1));
    }

    /* access modifiers changed from: private */
    public static final void setupNumberPicker$lambda$2(TextView $tvValue, View it) {
        int current = Integer.parseInt($tvValue.getText().toString());
        if (current > 0) {
            $tvValue.setText(String.valueOf(current - 1));
        }
    }
}
