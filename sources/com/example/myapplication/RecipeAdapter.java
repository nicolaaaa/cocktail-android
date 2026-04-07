package com.example.myapplication;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.data.Recipe;
import com.example.myapplication.databinding.ItemRecipeBinding;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0016B\u0017\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u001c\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u00052\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/example/myapplication/RecipeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;", "onDeleteSuccess", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "items", "", "Lcom/example/myapplication/data/Recipe;", "submitList", "list", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "RecipeViewHolder", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: RecipeAdapter.kt */
public final class RecipeAdapter extends RecyclerView.Adapter<RecipeViewHolder> {
    private List<Recipe> items;
    /* access modifiers changed from: private */
    public final Function0<Unit> onDeleteSuccess;

    public RecipeAdapter() {
        this((Function0) null, 1, (DefaultConstructorMarker) null);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ RecipeAdapter(kotlin.jvm.functions.Function0 r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
        /*
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L_0x0009
            com.example.myapplication.RecipeAdapter$$ExternalSyntheticLambda0 r1 = new com.example.myapplication.RecipeAdapter$$ExternalSyntheticLambda0
            r1.<init>()
        L_0x0009:
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.myapplication.RecipeAdapter.<init>(kotlin.jvm.functions.Function0, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* access modifiers changed from: private */
    public static final Unit _init_$lambda$0() {
        return Unit.INSTANCE;
    }

    public RecipeAdapter(Function0<Unit> onDeleteSuccess2) {
        Intrinsics.checkNotNullParameter(onDeleteSuccess2, "onDeleteSuccess");
        this.onDeleteSuccess = onDeleteSuccess2;
        this.items = CollectionsKt.emptyList();
    }

    public final void submitList(List<Recipe> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.items = list;
        notifyDataSetChanged();
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/example/myapplication/databinding/ItemRecipeBinding;", "<init>", "(Lcom/example/myapplication/RecipeAdapter;Lcom/example/myapplication/databinding/ItemRecipeBinding;)V", "getBinding", "()Lcom/example/myapplication/databinding/ItemRecipeBinding;", "bind", "", "recipe", "Lcom/example/myapplication/data/Recipe;", "deleteRecipe", "getDrawableId", "", "name", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    /* compiled from: RecipeAdapter.kt */
    public final class RecipeViewHolder extends RecyclerView.ViewHolder {
        private final ItemRecipeBinding binding;
        final /* synthetic */ RecipeAdapter this$0;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public RecipeViewHolder(RecipeAdapter this$02, ItemRecipeBinding binding2) {
            super(binding2.getRoot());
            Intrinsics.checkNotNullParameter(binding2, "binding");
            this.this$0 = this$02;
            this.binding = binding2;
        }

        public final ItemRecipeBinding getBinding() {
            return this.binding;
        }

        public final void bind(Recipe recipe) {
            Intrinsics.checkNotNullParameter(recipe, "recipe");
            this.binding.tvRecipeName.setText(recipe.getName());
            this.binding.tvRecipeId.setText(String.valueOf(recipe.getId()));
            String str = recipe.getGlassImage() + "_inside";
            if (str == null) {
                str = "drink_inside";
            }
            int glassInsideId = getDrawableId(str);
            String str2 = recipe.getGlassImage() + "_outline";
            if (str2 == null) {
                str2 = "drink_outline";
            }
            int glassOutlineId = getDrawableId(str2);
            Drawable glassInsideDrawable = null;
            Drawable drawable = ResourcesCompat.getDrawable(this.itemView.getContext().getResources(), glassInsideId, (Resources.Theme) null);
            if (drawable != null) {
                glassInsideDrawable = drawable.mutate();
            }
            if (glassInsideDrawable != null) {
                String color = recipe.getColor();
                if (color == null) {
                    color = "#FFFFFF";
                }
                DrawableCompat.setTint(glassInsideDrawable, Color.parseColor(color));
                this.binding.ivGlass.setImageDrawable(glassInsideDrawable);
            } else {
                this.binding.ivGlass.setImageResource(glassInsideId);
            }
            this.binding.ivGlassOutline.setImageResource(glassOutlineId);
            String fruitImage = recipe.getFruitImage();
            if (fruitImage == null) {
                fruitImage = "mango";
            }
            this.binding.ivFruit.setImageResource(getDrawableId(fruitImage));
            this.binding.tvPump1.setText(String.valueOf(recipe.getPump1()));
            this.binding.tvPump2.setText(String.valueOf(recipe.getPump2()));
            this.binding.tvPump3.setText(String.valueOf(recipe.getPump3()));
            this.binding.tvPump4.setText(String.valueOf(recipe.getPump4()));
            this.binding.tvPump5.setText(String.valueOf(recipe.getPump5()));
            this.binding.tvPump6.setText(String.valueOf(recipe.getPump6()));
            this.binding.btnDeleteRecipe.setOnClickListener(new RecipeAdapter$RecipeViewHolder$$ExternalSyntheticLambda0(this, recipe));
        }

        /* access modifiers changed from: private */
        public static final void bind$lambda$0(RecipeViewHolder this$02, Recipe $recipe, View it) {
            this$02.deleteRecipe($recipe);
        }

        private final void deleteRecipe(Recipe recipe) {
            Context context = this.itemView.getContext();
            if (context instanceof LifecycleOwner) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) context), (CoroutineContext) null, (CoroutineStart) null, new RecipeAdapter$RecipeViewHolder$deleteRecipe$1(context, recipe, this.this$0, (Continuation<? super RecipeAdapter$RecipeViewHolder$deleteRecipe$1>) null), 3, (Object) null);
            }
        }

        private final int getDrawableId(String name) {
            Resources resources = this.itemView.getContext().getResources();
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return resources.getIdentifier(lowerCase, "drawable", this.itemView.getContext().getPackageName());
        }
    }

    public RecipeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemRecipeBinding binding = ItemRecipeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(binding, "inflate(...)");
        return new RecipeViewHolder(this, binding);
    }

    public void onBindViewHolder(RecipeViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.items.get(position));
    }

    public int getItemCount() {
        return this.items.size();
    }
}
