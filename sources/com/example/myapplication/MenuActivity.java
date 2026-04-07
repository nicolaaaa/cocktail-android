package com.example.myapplication;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.data.AppDatabase;
import com.example.myapplication.databinding.MenuBinding;
import com.google.android.material.button.MaterialButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/example/myapplication/MenuActivity;", "Lcom/example/myapplication/BaseActivity;", "<init>", "()V", "binding", "Lcom/example/myapplication/databinding/MenuBinding;", "adapter", "Lcom/example/myapplication/RecipeAdapter;", "db", "Lcom/example/myapplication/data/AppDatabase;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "loadRecipes", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: MenuActivity.kt */
public final class MenuActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public RecipeAdapter adapter;
    private MenuBinding binding;
    /* access modifiers changed from: private */
    public AppDatabase db;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = MenuBinding.inflate(getLayoutInflater());
        MenuBinding menuBinding = this.binding;
        RecipeAdapter recipeAdapter = null;
        if (menuBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            menuBinding = null;
        }
        setContentView((View) menuBinding.getRoot());
        RecyclerView mainLinearLayout = (RecyclerView) findViewById(R.id.recipe_list);
        Intrinsics.checkNotNull(mainLinearLayout);
        applyModeBackground(mainLinearLayout);
        this.db = AppDatabase.Companion.getDatabase(this);
        View findViewById = findViewById(R.id.btn_back);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        ((MaterialButton) findViewById).setOnClickListener(new MenuActivity$$ExternalSyntheticLambda0(this));
        ((TextView) findViewById(R.id.appbar_title)).setText("Menü");
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (((float) displayMetrics.widthPixels) / displayMetrics.density < 600.0f) {
            mainLinearLayout.setPadding(2, 2, 2, 2);
        } else {
            mainLinearLayout.setPadding(16, 16, 16, 16);
        }
        this.adapter = new RecipeAdapter(new MenuActivity$$ExternalSyntheticLambda1(this));
        MenuBinding menuBinding2 = this.binding;
        if (menuBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            menuBinding2 = null;
        }
        menuBinding2.recipeList.setLayoutManager(new LinearLayoutManager(this));
        MenuBinding menuBinding3 = this.binding;
        if (menuBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            menuBinding3 = null;
        }
        RecyclerView recyclerView = menuBinding3.recipeList;
        RecipeAdapter recipeAdapter2 = this.adapter;
        if (recipeAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            recipeAdapter = recipeAdapter2;
        }
        recyclerView.setAdapter(recipeAdapter);
        loadRecipes();
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$0(MenuActivity this$0, View it) {
        this$0.finish();
    }

    /* access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(MenuActivity this$0) {
        this$0.loadRecipes();
        return Unit.INSTANCE;
    }

    private final void loadRecipes() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new MenuActivity$loadRecipes$1(this, (Continuation<? super MenuActivity$loadRecipes$1>) null), 3, (Object) null);
    }
}
