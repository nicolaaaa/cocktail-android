package com.example.myapplication;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.example.myapplication.databinding.ActivityMainBinding;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J*\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000e"}, d2 = {"com/example/myapplication/MainActivity$onCreate$6", "Landroid/text/TextWatcher;", "beforeTextChanged", "", "s", "", "start", "", "count", "after", "onTextChanged", "before", "afterTextChanged", "Landroid/text/Editable;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: MainActivity.kt */
public final class MainActivity$onCreate$6 implements TextWatcher {
    final /* synthetic */ MainActivity this$0;

    MainActivity$onCreate$6(MainActivity $receiver) {
        this.this$0 = $receiver;
    }

    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    public void afterTextChanged(Editable s) {
        String inputText = String.valueOf(s);
        ActivityMainBinding activityMainBinding = null;
        if (inputText.length() > 0) {
            Integer recipeId = StringsKt.toIntOrNull(inputText);
            if (recipeId != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), (CoroutineContext) null, (CoroutineStart) null, new MainActivity$onCreate$6$afterTextChanged$1(this.this$0, recipeId, (Continuation<? super MainActivity$onCreate$6$afterTextChanged$1>) null), 3, (Object) null);
                return;
            }
            ActivityMainBinding access$getBinding$p = this.this$0.binding;
            if (access$getBinding$p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding = access$getBinding$p;
            }
            activityMainBinding.txtInputDisplay.setTextColor(SupportMenu.CATEGORY_MASK);
            this.this$0.clearRecipeDisplay();
            return;
        }
        ActivityMainBinding access$getBinding$p2 = this.this$0.binding;
        if (access$getBinding$p2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding = access$getBinding$p2;
        }
        activityMainBinding.txtInputDisplay.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.this$0.clearRecipeDisplay();
    }
}
