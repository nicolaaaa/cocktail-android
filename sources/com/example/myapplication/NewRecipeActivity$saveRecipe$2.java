package com.example.myapplication;

import android.util.Log;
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
@DebugMetadata(c = "com.example.myapplication.NewRecipeActivity$saveRecipe$2", f = "NewRecipeActivity.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: NewRecipeActivity.kt */
final class NewRecipeActivity$saveRecipe$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Recipe $recipe;
    int label;
    final /* synthetic */ NewRecipeActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NewRecipeActivity$saveRecipe$2(NewRecipeActivity newRecipeActivity, Recipe recipe, Continuation<? super NewRecipeActivity$saveRecipe$2> continuation) {
        super(2, continuation);
        this.this$0 = newRecipeActivity;
        this.$recipe = recipe;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewRecipeActivity$saveRecipe$2(this.this$0, this.$recipe, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NewRecipeActivity$saveRecipe$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                if (access$getDb$p.recipeDao().insert(this.$recipe, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Log.d("RecipeDebug", "Saved recipe: " + this.$recipe);
        Toast.makeText(this.this$0, "Rezept gespeichert!", 0).show();
        this.this$0.finish();
        return Unit.INSTANCE;
    }
}
