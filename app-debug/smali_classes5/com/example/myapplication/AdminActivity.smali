.class public final Lcom/example/myapplication/AdminActivity;
.super Lcom/example/myapplication/BaseActivity;
.source "AdminActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\u0008\u0010\u0008\u001a\u0004\u0018\u00010\tH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/example/myapplication/AdminActivity;",
        "Lcom/example/myapplication/BaseActivity;",
        "<init>",
        "()V",
        "binding",
        "Lcom/example/myapplication/databinding/AdminLayoutBinding;",
        "onCreate",
        "",
        "savedInstanceState",
        "Landroid/os/Bundle;",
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
.field private binding:Lcom/example/myapplication/databinding/AdminLayoutBinding;


# direct methods
.method public static synthetic $r8$lambda$WVeHKjBEMNcfumfng-SMA8JBlHc(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/AdminActivity;->onCreate$lambda$2(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$WcKQgiKX__M5tjOqxYq5e9qxqmg(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/AdminActivity;->onCreate$lambda$3(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$jxLebmwt7ud3Uqx9-CrZVjoWLwk(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/AdminActivity;->onCreate$lambda$0(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$kngsx-qyFyWCLXbjUB-NLIVw8lk(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/AdminActivity;->onCreate$lambda$1(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 8
    invoke-direct {p0}, Lcom/example/myapplication/BaseActivity;-><init>()V

    return-void
.end method

.method private static final onCreate$lambda$0(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V
    .locals 3
    .param p0, "this$0"    # Lcom/example/myapplication/AdminActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 23
    new-instance v0, Landroid/content/Intent;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    const-class v2, Lcom/example/myapplication/NewRecipeActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 24
    .local v0, "intent":Landroid/content/Intent;
    invoke-virtual {p0, v0}, Lcom/example/myapplication/AdminActivity;->startActivity(Landroid/content/Intent;)V

    .line 25
    return-void
.end method

.method private static final onCreate$lambda$1(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V
    .locals 3
    .param p0, "this$0"    # Lcom/example/myapplication/AdminActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 28
    new-instance v0, Landroid/content/Intent;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    const-class v2, Lcom/example/myapplication/TestActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 29
    .local v0, "intent":Landroid/content/Intent;
    invoke-virtual {p0, v0}, Lcom/example/myapplication/AdminActivity;->startActivity(Landroid/content/Intent;)V

    .line 30
    return-void
.end method

.method private static final onCreate$lambda$2(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V
    .locals 3
    .param p0, "this$0"    # Lcom/example/myapplication/AdminActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 33
    new-instance v0, Landroid/content/Intent;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    const-class v2, Lcom/example/myapplication/MainActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 34
    .local v0, "intent":Landroid/content/Intent;
    invoke-virtual {p0, v0}, Lcom/example/myapplication/AdminActivity;->startActivity(Landroid/content/Intent;)V

    .line 35
    return-void
.end method

.method private static final onCreate$lambda$3(Lcom/example/myapplication/AdminActivity;Landroid/view/View;)V
    .locals 3
    .param p0, "this$0"    # Lcom/example/myapplication/AdminActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 38
    new-instance v0, Landroid/content/Intent;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    const-class v2, Lcom/example/myapplication/LayoutActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 39
    .local v0, "intent":Landroid/content/Intent;
    invoke-virtual {p0, v0}, Lcom/example/myapplication/AdminActivity;->startActivity(Landroid/content/Intent;)V

    .line 40
    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 5
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 14
    invoke-super {p0, p1}, Lcom/example/myapplication/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 15
    invoke-virtual {p0}, Lcom/example/myapplication/AdminActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    invoke-static {v0}, Lcom/example/myapplication/databinding/AdminLayoutBinding;->inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/AdminLayoutBinding;

    move-result-object v0

    iput-object v0, p0, Lcom/example/myapplication/AdminActivity;->binding:Lcom/example/myapplication/databinding/AdminLayoutBinding;

    .line 16
    iget-object v0, p0, Lcom/example/myapplication/AdminActivity;->binding:Lcom/example/myapplication/databinding/AdminLayoutBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    invoke-virtual {v0}, Lcom/example/myapplication/databinding/AdminLayoutBinding;->getRoot()Landroidx/constraintlayout/widget/ConstraintLayout;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {p0, v0}, Lcom/example/myapplication/AdminActivity;->setContentView(Landroid/view/View;)V

    .line 18
    iget-object v0, p0, Lcom/example/myapplication/AdminActivity;->binding:Lcom/example/myapplication/databinding/AdminLayoutBinding;

    if-nez v0, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_1
    invoke-virtual {v0}, Lcom/example/myapplication/databinding/AdminLayoutBinding;->getRoot()Landroidx/constraintlayout/widget/ConstraintLayout;

    move-result-object v0

    const-string v3, "getRoot(...)"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .local v0, "rootLayout":Landroidx/constraintlayout/widget/ConstraintLayout;
    move-object v3, v0

    check-cast v3, Landroid/view/ViewGroup;

    invoke-virtual {p0, v3}, Lcom/example/myapplication/AdminActivity;->applyModeBackground(Landroid/view/ViewGroup;)V

    .line 22
    iget-object v3, p0, Lcom/example/myapplication/AdminActivity;->binding:Lcom/example/myapplication/databinding/AdminLayoutBinding;

    if-nez v3, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v1

    :cond_2
    iget-object v3, v3, Lcom/example/myapplication/databinding/AdminLayoutBinding;->btnNewRecipe:Lcom/google/android/material/button/MaterialButton;

    new-instance v4, Lcom/example/myapplication/AdminActivity$$ExternalSyntheticLambda0;

    invoke-direct {v4, p0}, Lcom/example/myapplication/AdminActivity$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/AdminActivity;)V

    invoke-virtual {v3, v4}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    iget-object v3, p0, Lcom/example/myapplication/AdminActivity;->binding:Lcom/example/myapplication/databinding/AdminLayoutBinding;

    if-nez v3, :cond_3

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v1

    :cond_3
    iget-object v3, v3, Lcom/example/myapplication/databinding/AdminLayoutBinding;->btnTesting:Lcom/google/android/material/button/MaterialButton;

    new-instance v4, Lcom/example/myapplication/AdminActivity$$ExternalSyntheticLambda1;

    invoke-direct {v4, p0}, Lcom/example/myapplication/AdminActivity$$ExternalSyntheticLambda1;-><init>(Lcom/example/myapplication/AdminActivity;)V

    invoke-virtual {v3, v4}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 32
    iget-object v3, p0, Lcom/example/myapplication/AdminActivity;->binding:Lcom/example/myapplication/databinding/AdminLayoutBinding;

    if-nez v3, :cond_4

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v1

    :cond_4
    iget-object v3, v3, Lcom/example/myapplication/databinding/AdminLayoutBinding;->btnUserMode:Lcom/google/android/material/button/MaterialButton;

    new-instance v4, Lcom/example/myapplication/AdminActivity$$ExternalSyntheticLambda2;

    invoke-direct {v4, p0}, Lcom/example/myapplication/AdminActivity$$ExternalSyntheticLambda2;-><init>(Lcom/example/myapplication/AdminActivity;)V

    invoke-virtual {v3, v4}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 37
    iget-object v3, p0, Lcom/example/myapplication/AdminActivity;->binding:Lcom/example/myapplication/databinding/AdminLayoutBinding;

    if-nez v3, :cond_5

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    move-object v1, v3

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/AdminLayoutBinding;->btnLayout:Lcom/google/android/material/button/MaterialButton;

    new-instance v2, Lcom/example/myapplication/AdminActivity$$ExternalSyntheticLambda3;

    invoke-direct {v2, p0}, Lcom/example/myapplication/AdminActivity$$ExternalSyntheticLambda3;-><init>(Lcom/example/myapplication/AdminActivity;)V

    invoke-virtual {v1, v2}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    return-void
.end method
