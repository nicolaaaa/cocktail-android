package com.example.myapplication.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH§@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/example/myapplication/data/RecipeDao;", "", "insert", "", "recipe", "Lcom/example/myapplication/data/Recipe;", "(Lcom/example/myapplication/data/Recipe;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "delete", "getAllRecipes", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecipeById", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: RecipeDao.kt */
public interface RecipeDao {
    Object delete(Recipe recipe, Continuation<? super Unit> continuation);

    Object getAllRecipes(Continuation<? super List<Recipe>> continuation);

    Object getRecipeById(int i, Continuation<? super Recipe> continuation);

    Object insert(Recipe recipe, Continuation<? super Unit> continuation);

    Object update(Recipe recipe, Continuation<? super Unit> continuation);
}
