package com.example.myapplication;

import android.content.Context;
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
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.example.myapplication.RecipeAdapter$RecipeViewHolder$deleteRecipe$1", f = "RecipeAdapter.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: RecipeAdapter.kt */
final class RecipeAdapter$RecipeViewHolder$deleteRecipe$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Recipe $recipe;
    int label;
    final /* synthetic */ RecipeAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RecipeAdapter$RecipeViewHolder$deleteRecipe$1(Context context, Recipe recipe, RecipeAdapter recipeAdapter, Continuation<? super RecipeAdapter$RecipeViewHolder$deleteRecipe$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$recipe = recipe;
        this.this$0 = recipeAdapter;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecipeAdapter$RecipeViewHolder$deleteRecipe$1(this.$context, this.$recipe, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecipeAdapter$RecipeViewHolder$deleteRecipe$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (AppDatabase.Companion.getDatabase(this.$context).recipeDao().delete(this.$recipe, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.onDeleteSuccess.invoke();
        return Unit.INSTANCE;
    }
}
