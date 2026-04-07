package com.example.myapplication;

import androidx.core.internal.view.SupportMenu;
import com.example.myapplication.data.AppDatabase;
import com.example.myapplication.data.Recipe;
import com.example.myapplication.databinding.ActivityMainBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.example.myapplication.MainActivity$onCreate$6$afterTextChanged$1", f = "MainActivity.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: MainActivity.kt */
final class MainActivity$onCreate$6$afterTextChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $recipeId;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MainActivity$onCreate$6$afterTextChanged$1(MainActivity mainActivity, Integer num, Continuation<? super MainActivity$onCreate$6$afterTextChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
        this.$recipeId = num;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$onCreate$6$afterTextChanged$1(this.this$0, this.$recipeId, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivity$onCreate$6$afterTextChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ActivityMainBinding activityMainBinding = null;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AppDatabase access$getDb$p = this.this$0.db;
                if (access$getDb$p == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("db");
                    access$getDb$p = null;
                }
                this.label = 1;
                Object recipeById = access$getDb$p.recipeDao().getRecipeById(this.$recipeId.intValue(), this);
                if (recipeById != coroutine_suspended) {
                    Object obj = $result;
                    $result = recipeById;
                    break;
                } else {
                    return coroutine_suspended;
                }
            case 1:
                ResultKt.throwOnFailure($result);
                Object obj2 = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Recipe recipe = (Recipe) $result;
        if (recipe != null) {
            ActivityMainBinding access$getBinding$p = this.this$0.binding;
            if (access$getBinding$p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding = access$getBinding$p;
            }
            activityMainBinding.txtInputDisplay.setTextColor(-16711936);
            this.this$0.displayRecipe(recipe);
        } else {
            ActivityMainBinding access$getBinding$p2 = this.this$0.binding;
            if (access$getBinding$p2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding = access$getBinding$p2;
            }
            activityMainBinding.txtInputDisplay.setTextColor(SupportMenu.CATEGORY_MASK);
            this.this$0.clearRecipeDisplay();
        }
        return Unit.INSTANCE;
    }
}
