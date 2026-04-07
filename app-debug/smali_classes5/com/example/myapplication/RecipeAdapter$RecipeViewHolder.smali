.class public final Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;
.super Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
.source "RecipeAdapter.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/myapplication/RecipeAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "RecipeViewHolder"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000e\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u000c\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;",
        "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;",
        "binding",
        "Lcom/example/myapplication/databinding/ItemRecipeBinding;",
        "<init>",
        "(Lcom/example/myapplication/RecipeAdapter;Lcom/example/myapplication/databinding/ItemRecipeBinding;)V",
        "getBinding",
        "()Lcom/example/myapplication/databinding/ItemRecipeBinding;",
        "bind",
        "",
        "recipe",
        "Lcom/example/myapplication/data/Recipe;",
        "deleteRecipe",
        "getDrawableId",
        "",
        "name",
        "",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

.field final synthetic this$0:Lcom/example/myapplication/RecipeAdapter;


# direct methods
.method public static synthetic $r8$lambda$NvdxiO3g0i5O5LqDlyikYxJ7qGU(Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;Lcom/example/myapplication/data/Recipe;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->bind$lambda$0(Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;Lcom/example/myapplication/data/Recipe;Landroid/view/View;)V

    return-void
.end method

.method public constructor <init>(Lcom/example/myapplication/RecipeAdapter;Lcom/example/myapplication/databinding/ItemRecipeBinding;)V
    .locals 1
    .param p1, "this$0"    # Lcom/example/myapplication/RecipeAdapter;
    .param p2, "binding"    # Lcom/example/myapplication/databinding/ItemRecipeBinding;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/example/myapplication/databinding/ItemRecipeBinding;",
            ")V"
        }
    .end annotation

    const-string v0, "binding"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    iput-object p1, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->this$0:Lcom/example/myapplication/RecipeAdapter;

    .line 25
    invoke-virtual {p2}, Lcom/example/myapplication/databinding/ItemRecipeBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-direct {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;-><init>(Landroid/view/View;)V

    .line 24
    iput-object p2, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    return-void
.end method

.method private static final bind$lambda$0(Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;Lcom/example/myapplication/data/Recipe;Landroid/view/View;)V
    .locals 0
    .param p0, "this$0"    # Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;
    .param p1, "$recipe"    # Lcom/example/myapplication/data/Recipe;
    .param p2, "it"    # Landroid/view/View;

    .line 72
    invoke-direct {p0, p1}, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->deleteRecipe(Lcom/example/myapplication/data/Recipe;)V

    .line 73
    return-void
.end method

.method private final deleteRecipe(Lcom/example/myapplication/data/Recipe;)V
    .locals 8
    .param p1, "recipe"    # Lcom/example/myapplication/data/Recipe;

    .line 77
    iget-object v0, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->itemView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 79
    .local v0, "context":Landroid/content/Context;
    instance-of v1, v0, Landroidx/lifecycle/LifecycleOwner;

    if-eqz v1, :cond_0

    .line 80
    move-object v1, v0

    check-cast v1, Landroidx/lifecycle/LifecycleOwner;

    invoke-static {v1}, Landroidx/lifecycle/LifecycleOwnerKt;->getLifecycleScope(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleCoroutineScope;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lkotlinx/coroutines/CoroutineScope;

    new-instance v1, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder$deleteRecipe$1;

    iget-object v3, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->this$0:Lcom/example/myapplication/RecipeAdapter;

    const/4 v4, 0x0

    invoke-direct {v1, v0, p1, v3, v4}, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder$deleteRecipe$1;-><init>(Landroid/content/Context;Lcom/example/myapplication/data/Recipe;Lcom/example/myapplication/RecipeAdapter;Lkotlin/coroutines/Continuation;)V

    move-object v5, v1

    check-cast v5, Lkotlin/jvm/functions/Function2;

    const/4 v6, 0x3

    const/4 v7, 0x0

    const/4 v3, 0x0

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    .line 86
    :cond_0
    return-void
.end method

.method private final getDrawableId(Ljava/lang/String;)I
    .locals 4
    .param p1, "name"    # Ljava/lang/String;

    .line 89
    iget-object v0, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->itemView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 90
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "toLowerCase(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    nop

    .line 92
    iget-object v2, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->itemView:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 89
    const-string v3, "drawable"

    invoke-virtual {v0, v1, v3, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    return v0
.end method


# virtual methods
.method public final bind(Lcom/example/myapplication/data/Recipe;)V
    .locals 6
    .param p1, "recipe"    # Lcom/example/myapplication/data/Recipe;

    const-string v0, "recipe"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    iget-object v0, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v0, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvRecipeName:Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getName()Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 30
    iget-object v0, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v0, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvRecipeId:Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getId()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getGlassImage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "_inside"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "drink_inside"

    :cond_0
    invoke-direct {p0, v0}, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->getDrawableId(Ljava/lang/String;)I

    move-result v0

    .line 35
    .local v0, "glassInsideId":I
    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getGlassImage()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "_outline"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    const-string v1, "drink_outline"

    :cond_1
    invoke-direct {p0, v1}, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->getDrawableId(Ljava/lang/String;)I

    move-result v1

    .line 42
    .local v1, "glassOutlineId":I
    nop

    .line 39
    iget-object v2, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->itemView:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    .line 40
    nop

    .line 41
    nop

    .line 38
    const/4 v3, 0x0

    invoke-static {v2, v0, v3}, Landroidx/core/content/res/ResourcesCompat;->getDrawable(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    .line 42
    if-eqz v2, :cond_2

    .line 38
    nop

    .line 42
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    .line 38
    :cond_2
    nop

    .line 44
    .local v3, "glassInsideDrawable":Landroid/graphics/drawable/Drawable;
    if-eqz v3, :cond_4

    .line 46
    nop

    .line 47
    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getColor()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_3

    const-string v2, "#FFFFFF"

    :cond_3
    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v2

    .line 45
    invoke-static {v3, v2}, Landroidx/core/graphics/drawable/DrawableCompat;->setTint(Landroid/graphics/drawable/Drawable;I)V

    .line 49
    iget-object v2, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v2, v2, Lcom/example/myapplication/databinding/ItemRecipeBinding;->ivGlass:Landroid/widget/ImageView;

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    .line 51
    :cond_4
    iget-object v2, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v2, v2, Lcom/example/myapplication/databinding/ItemRecipeBinding;->ivGlass:Landroid/widget/ImageView;

    invoke-virtual {v2, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 55
    :goto_0
    iget-object v2, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v2, v2, Lcom/example/myapplication/databinding/ItemRecipeBinding;->ivGlassOutline:Landroid/widget/ImageView;

    invoke-virtual {v2, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 58
    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getFruitImage()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_5

    const-string v2, "mango"

    :cond_5
    invoke-direct {p0, v2}, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->getDrawableId(Ljava/lang/String;)I

    move-result v2

    .line 59
    .local v2, "fruitDrawableId":I
    iget-object v4, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v4, v4, Lcom/example/myapplication/databinding/ItemRecipeBinding;->ivFruit:Landroid/widget/ImageView;

    invoke-virtual {v4, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 63
    iget-object v4, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v4, v4, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump1:Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getPump1()I

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    iget-object v4, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v4, v4, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump2:Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getPump2()I

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    iget-object v4, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v4, v4, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump3:Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getPump3()I

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 66
    iget-object v4, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v4, v4, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump4:Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getPump4()I

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 67
    iget-object v4, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v4, v4, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump5:Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getPump5()I

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 68
    iget-object v4, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v4, v4, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump6:Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getPump6()I

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 71
    iget-object v4, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    iget-object v4, v4, Lcom/example/myapplication/databinding/ItemRecipeBinding;->btnDeleteRecipe:Landroid/widget/Button;

    new-instance v5, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder$$ExternalSyntheticLambda0;

    invoke-direct {v5, p0, p1}, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;Lcom/example/myapplication/data/Recipe;)V

    invoke-virtual {v4, v5}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    return-void
.end method

.method public final getBinding()Lcom/example/myapplication/databinding/ItemRecipeBinding;
    .locals 1

    .line 24
    iget-object v0, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->binding:Lcom/example/myapplication/databinding/ItemRecipeBinding;

    return-object v0
.end method
