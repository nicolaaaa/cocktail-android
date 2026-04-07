package com.example.myapplication;

import android.widget.Toast;
import com.example.myapplication.data.AppDatabase;
import com.example.myapplication.data.Recipe;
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
@DebugMetadata(c = "com.example.myapplication.MainActivity$onCreate$5$3", f = "MainActivity.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: MainActivity.kt */
final class MainActivity$onCreate$5$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $recipeId;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MainActivity$onCreate$5$3(MainActivity mainActivity, Integer num, Continuation<? super MainActivity$onCreate$5$3> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
        this.$recipeId = num;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$onCreate$5$3(this.this$0, this.$recipeId, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivity$onCreate$5$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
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
            Toast.makeText(this.this$0, "Recipe: " + recipe.getName(), 0).show();
        } else {
            Toast.makeText(this.this$0, "Recipe not found", 0).show();
        }
        return Unit.INSTANCE;
    }
}
