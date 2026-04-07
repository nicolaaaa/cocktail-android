.class public final Lcom/example/myapplication/MenuActivity;
.super Lcom/example/myapplication/BaseActivity;
.source "MenuActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH\u0014J\u0008\u0010\u000e\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/example/myapplication/MenuActivity;",
        "Lcom/example/myapplication/BaseActivity;",
        "<init>",
        "()V",
        "binding",
        "Lcom/example/myapplication/databinding/MenuBinding;",
        "adapter",
        "Lcom/example/myapplication/RecipeAdapter;",
        "db",
        "Lcom/example/myapplication/data/AppDatabase;",
        "onCreate",
        "",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "loadRecipes",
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
.field private adapter:Lcom/example/myapplication/RecipeAdapter;

.field private binding:Lcom/example/myapplication/databinding/MenuBinding;

.field private db:Lcom/example/myapplication/data/AppDatabase;


# direct methods
.method public static synthetic $r8$lambda$He1_sX92_5iWwUABNCYJTR9xR-I(Lcom/example/myapplication/MenuActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/MenuActivity;->onCreate$lambda$0(Lcom/example/myapplication/MenuActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$kPjkfKJFW7zMCXlhVsxjAK2Nl4k(Lcom/example/myapplication/MenuActivity;)Lkotlin/Unit;
    .locals 0

    invoke-static {p0}, Lcom/example/myapplication/MenuActivity;->onCreate$lambda$1(Lcom/example/myapplication/MenuActivity;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public constructor <init>()V
    .locals 0

    .line 17
    invoke-direct {p0}, Lcom/example/myapplication/BaseActivity;-><init>()V

    return-void
.end method

.method public static final synthetic access$getAdapter$p(Lcom/example/myapplication/MenuActivity;)Lcom/example/myapplication/RecipeAdapter;
    .locals 1
    .param p0, "$this"    # Lcom/example/myapplication/MenuActivity;

    .line 17
    iget-object v0, p0, Lcom/example/myapplication/MenuActivity;->adapter:Lcom/example/myapplication/RecipeAdapter;

    return-object v0
.end method

.method public static final synthetic access$getDb$p(Lcom/example/myapplication/MenuActivity;)Lcom/example/myapplication/data/AppDatabase;
    .locals 1
    .param p0, "$this"    # Lcom/example/myapplication/MenuActivity;

    .line 17
    iget-object v0, p0, Lcom/example/myapplication/MenuActivity;->db:Lcom/example/myapplication/data/AppDatabase;

    return-object v0
.end method

.method private final loadRecipes()V
    .locals 7

    .line 73
    move-object v0, p0

    check-cast v0, Landroidx/lifecycle/LifecycleOwner;

    invoke-static {v0}, Landroidx/lifecycle/LifecycleOwnerKt;->getLifecycleScope(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleCoroutineScope;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lkotlinx/coroutines/CoroutineScope;

    new-instance v0, Lcom/example/myapplication/MenuActivity$loadRecipes$1;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, Lcom/example/myapplication/MenuActivity$loadRecipes$1;-><init>(Lcom/example/myapplication/MenuActivity;Lkotlin/coroutines/Continuation;)V

    move-object v4, v0

    check-cast v4, Lkotlin/jvm/functions/Function2;

    const/4 v5, 0x3

    const/4 v6, 0x0

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    .line 77
    return-void
.end method

.method private static final onCreate$lambda$0(Lcom/example/myapplication/MenuActivity;Landroid/view/View;)V
    .locals 0
    .param p0, "this$0"    # Lcom/example/myapplication/MenuActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 38
    invoke-virtual {p0}, Lcom/example/myapplication/MenuActivity;->finish()V

    .line 39
    return-void
.end method

.method private static final onCreate$lambda$1(Lcom/example/myapplication/MenuActivity;)Lkotlin/Unit;
    .locals 1
    .param p0, "this$0"    # Lcom/example/myapplication/MenuActivity;

    .line 61
    invoke-direct {p0}, Lcom/example/myapplication/MenuActivity;->loadRecipes()V

    .line 62
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 10
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 25
    invoke-super {p0, p1}, Lcom/example/myapplication/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 26
    invoke-virtual {p0}, Lcom/example/myapplication/MenuActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    invoke-static {v0}, Lcom/example/myapplication/databinding/MenuBinding;->inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/MenuBinding;

    move-result-object v0

    iput-object v0, p0, Lcom/example/myapplication/MenuActivity;->binding:Lcom/example/myapplication/databinding/MenuBinding;

    .line 27
    iget-object v0, p0, Lcom/example/myapplication/MenuActivity;->binding:Lcom/example/myapplication/databinding/MenuBinding;

    const-string v1, "binding"

    const/4 v2, 0x0

    if-nez v0, :cond_0

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v2

    :cond_0
    invoke-virtual {v0}, Lcom/example/myapplication/databinding/MenuBinding;->getRoot()Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {p0, v0}, Lcom/example/myapplication/MenuActivity;->setContentView(Landroid/view/View;)V

    .line 29
    sget v0, Lcom/example/myapplication/R$id;->recipe_list:I

    invoke-virtual {p0, v0}, Lcom/example/myapplication/MenuActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .local v0, "mainLinearLayout":Landroidx/recyclerview/widget/RecyclerView;
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v3, v0

    check-cast v3, Landroid/view/ViewGroup;

    invoke-virtual {p0, v3}, Lcom/example/myapplication/MenuActivity;->applyModeBackground(Landroid/view/ViewGroup;)V

    .line 32
    sget-object v3, Lcom/example/myapplication/data/AppDatabase;->Companion:Lcom/example/myapplication/data/AppDatabase$Companion;

    move-object v4, p0

    check-cast v4, Landroid/content/Context;

    invoke-virtual {v3, v4}, Lcom/example/myapplication/data/AppDatabase$Companion;->getDatabase(Landroid/content/Context;)Lcom/example/myapplication/data/AppDatabase;

    move-result-object v3

    iput-object v3, p0, Lcom/example/myapplication/MenuActivity;->db:Lcom/example/myapplication/data/AppDatabase;

    .line 35
    sget v3, Lcom/example/myapplication/R$id;->btn_back:I

    invoke-virtual {p0, v3}, Lcom/example/myapplication/MenuActivity;->findViewById(I)Landroid/view/View;

    move-result-object v3

    const-string v4, "findViewById(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    .line 36
    .local v3, "backButton":Lcom/google/android/material/button/MaterialButton;
    new-instance v4, Lcom/example/myapplication/MenuActivity$$ExternalSyntheticLambda0;

    invoke-direct {v4, p0}, Lcom/example/myapplication/MenuActivity$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/MenuActivity;)V

    invoke-virtual {v3, v4}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 40
    sget v4, Lcom/example/myapplication/R$id;->appbar_title:I

    invoke-virtual {p0, v4}, Lcom/example/myapplication/MenuActivity;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/TextView;

    .line 41
    .local v4, "appbarTitle":Landroid/widget/TextView;
    const-string v5, "Men\u00fc"

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    invoke-virtual {p0}, Lcom/example/myapplication/MenuActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v5

    .line 46
    .local v5, "displayMetrics":Landroid/util/DisplayMetrics;
    iget v6, v5, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float v6, v6

    iget v7, v5, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v6, v7

    .line 48
    .local v6, "screenWidthDp":F
    const/high16 v7, 0x44160000    # 600.0f

    cmpg-float v7, v6, v7

    if-gez v7, :cond_1

    .line 50
    const/4 v7, 0x2

    invoke-virtual {v0, v7, v7, v7, v7}, Landroidx/recyclerview/widget/RecyclerView;->setPadding(IIII)V

    goto :goto_0

    .line 54
    :cond_1
    const/16 v7, 0x10

    invoke-virtual {v0, v7, v7, v7, v7}, Landroidx/recyclerview/widget/RecyclerView;->setPadding(IIII)V

    .line 58
    :goto_0
    new-instance v7, Lcom/example/myapplication/RecipeAdapter;

    new-instance v8, Lcom/example/myapplication/MenuActivity$$ExternalSyntheticLambda1;

    invoke-direct {v8, p0}, Lcom/example/myapplication/MenuActivity$$ExternalSyntheticLambda1;-><init>(Lcom/example/myapplication/MenuActivity;)V

    invoke-direct {v7, v8}, Lcom/example/myapplication/RecipeAdapter;-><init>(Lkotlin/jvm/functions/Function0;)V

    iput-object v7, p0, Lcom/example/myapplication/MenuActivity;->adapter:Lcom/example/myapplication/RecipeAdapter;

    .line 65
    iget-object v7, p0, Lcom/example/myapplication/MenuActivity;->binding:Lcom/example/myapplication/databinding/MenuBinding;

    if-nez v7, :cond_2

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v7, v2

    :cond_2
    iget-object v7, v7, Lcom/example/myapplication/databinding/MenuBinding;->recipeList:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v8, Landroidx/recyclerview/widget/LinearLayoutManager;

    move-object v9, p0

    check-cast v9, Landroid/content/Context;

    invoke-direct {v8, v9}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    check-cast v8, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    invoke-virtual {v7, v8}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 66
    iget-object v7, p0, Lcom/example/myapplication/MenuActivity;->binding:Lcom/example/myapplication/databinding/MenuBinding;

    if-nez v7, :cond_3

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v7, v2

    :cond_3
    iget-object v1, v7, Lcom/example/myapplication/databinding/MenuBinding;->recipeList:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v7, p0, Lcom/example/myapplication/MenuActivity;->adapter:Lcom/example/myapplication/RecipeAdapter;

    if-nez v7, :cond_4

    const-string v7, "adapter"

    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    move-object v2, v7

    :goto_1
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView$Adapter;

    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 69
    invoke-direct {p0}, Lcom/example/myapplication/MenuActivity;->loadRecipes()V

    .line 70
    return-void
.end method
