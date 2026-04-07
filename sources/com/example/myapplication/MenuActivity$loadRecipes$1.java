package com.example.myapplication;

import com.example.myapplication.data.AppDatabase;
import java.util.List;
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
@DebugMetadata(c = "com.example.myapplication.MenuActivity$loadRecipes$1", f = "MenuActivity.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: MenuActivity.kt */
final class MenuActivity$loadRecipes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MenuActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MenuActivity$loadRecipes$1(MenuActivity menuActivity, Continuation<? super MenuActivity$loadRecipes$1> continuation) {
        super(2, continuation);
        this.this$0 = menuActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MenuActivity$loadRecipes$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MenuActivity$loadRecipes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        RecipeAdapter recipeAdapter = null;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AppDatabase access$getDb$p = this.this$0.db;
                if (access$getDb$p == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("db");
                    access$getDb$p = null;
                }
                this.label = 1;
                Object allRecipes = access$getDb$p.recipeDao().getAllRecipes(this);
                if (allRecipes != coroutine_suspended) {
                    Object obj = $result;
                    $result = allRecipes;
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
        List recipes = (List) $result;
        RecipeAdapter access$getAdapter$p = this.this$0.adapter;
        if (access$getAdapter$p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            recipeAdapter = access$getAdapter$p;
        }
        recipeAdapter.submitList(recipes);
        return Unit.INSTANCE;
    }
}
