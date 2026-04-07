.class public final Lcom/example/myapplication/LayoutActivity;
.super Lcom/example/myapplication/BaseActivity;
.source "LayoutActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u0008\u001a\u00020\t2\u0008\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/example/myapplication/LayoutActivity;",
        "Lcom/example/myapplication/BaseActivity;",
        "<init>",
        "()V",
        "binding",
        "Lcom/example/myapplication/databinding/DesignBinding;",
        "preferencesManager",
        "Lcom/example/myapplication/PreferencesManager;",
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
.field private binding:Lcom/example/myapplication/databinding/DesignBinding;

.field private preferencesManager:Lcom/example/myapplication/PreferencesManager;


# direct methods
.method public static synthetic $r8$lambda$F85ZFZ655TxFPt8XolivTOC34YA(Lcom/example/myapplication/LayoutActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/LayoutActivity;->onCreate$lambda$2(Lcom/example/myapplication/LayoutActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$Xc6C67i72N0bwzEfGjPQgOIn4cY(Lcom/example/myapplication/LayoutActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/LayoutActivity;->onCreate$lambda$1(Lcom/example/myapplication/LayoutActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$zXbErm2JSN8i8pO24Du2G74o4lk(Lcom/example/myapplication/LayoutActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/LayoutActivity;->onCreate$lambda$0(Lcom/example/myapplication/LayoutActivity;Landroid/view/View;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 11
    invoke-direct {p0}, Lcom/example/myapplication/BaseActivity;-><init>()V

    return-void
.end method

.method private static final onCreate$lambda$0(Lcom/example/myapplication/LayoutActivity;Landroid/view/View;)V
    .locals 0
    .param p0, "this$0"    # Lcom/example/myapplication/LayoutActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 27
    invoke-virtual {p0}, Lcom/example/myapplication/LayoutActivity;->finish()V

    .line 28
    return-void
.end method

.method private static final onCreate$lambda$1(Lcom/example/myapplication/LayoutActivity;Landroid/view/View;)V
    .locals 3
    .param p0, "this$0"    # Lcom/example/myapplication/LayoutActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 34
    iget-object v0, p0, Lcom/example/myapplication/LayoutActivity;->preferencesManager:Lcom/example/myapplication/PreferencesManager;

    if-nez v0, :cond_0

    const-string v0, "preferencesManager"

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    const-string v1, "hula"

    invoke-virtual {v0, v1}, Lcom/example/myapplication/PreferencesManager;->setSelectedMode(Ljava/lang/String;)V

    .line 36
    new-instance v0, Landroid/content/Intent;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    const-class v2, Lcom/example/myapplication/AdminActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, Lcom/example/myapplication/LayoutActivity;->startActivity(Landroid/content/Intent;)V

    .line 37
    return-void
.end method

.method private static final onCreate$lambda$2(Lcom/example/myapplication/LayoutActivity;Landroid/view/View;)V
    .locals 3
    .param p0, "this$0"    # Lcom/example/myapplication/LayoutActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 40
    iget-object v0, p0, Lcom/example/myapplication/LayoutActivity;->preferencesManager:Lcom/example/myapplication/PreferencesManager;

    if-nez v0, :cond_0

    const-string v0, "preferencesManager"

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    const-string v1, "zauber"

    invoke-virtual {v0, v1}, Lcom/example/myapplication/PreferencesManager;->setSelectedMode(Ljava/lang/String;)V

    .line 42
    new-instance v0, Landroid/content/Intent;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    const-class v2, Lcom/example/myapplication/AdminActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, Lcom/example/myapplication/LayoutActivity;->startActivity(Landroid/content/Intent;)V

    .line 43
    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 5
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 16
    invoke-super {p0, p1}, Lcom/example/myapplication/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 17
    invoke-virtual {p0}, Lcom/example/myapplication/LayoutActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    invoke-static {v0}, Lcom/example/myapplication/databinding/DesignBinding;->inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/DesignBinding;

    move-result-object v0

    iput-object v0, p0, Lcom/example/myapplication/LayoutActivity;->binding:Lcom/example/myapplication/databinding/DesignBinding;

    .line 18
    iget-object v0, p0, Lcom/example/myapplication/LayoutActivity;->binding:Lcom/example/myapplication/databinding/DesignBinding;

    if-nez v0, :cond_0

    const-string v0, "binding"

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    invoke-virtual {v0}, Lcom/example/myapplication/databinding/DesignBinding;->getRoot()Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {p0, v0}, Lcom/example/myapplication/LayoutActivity;->setContentView(Landroid/view/View;)V

    .line 20
    sget v0, Lcom/example/myapplication/R$id;->main_linear_layout:I

    invoke-virtual {p0, v0}, Lcom/example/myapplication/LayoutActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    const-string v1, "findViewById(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/widget/LinearLayout;

    .line 21
    .local v0, "rootLayout":Landroid/widget/LinearLayout;
    move-object v2, v0

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {p0, v2}, Lcom/example/myapplication/LayoutActivity;->applyModeBackground(Landroid/view/ViewGroup;)V

    .line 23
    new-instance v2, Lcom/example/myapplication/PreferencesManager;

    move-object v3, p0

    check-cast v3, Landroid/content/Context;

    invoke-direct {v2, v3}, Lcom/example/myapplication/PreferencesManager;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lcom/example/myapplication/LayoutActivity;->preferencesManager:Lcom/example/myapplication/PreferencesManager;

    .line 25
    sget v2, Lcom/example/myapplication/R$id;->btn_back:I

    invoke-virtual {p0, v2}, Lcom/example/myapplication/LayoutActivity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lcom/google/android/material/button/MaterialButton;

    .line 26
    .local v2, "backButton":Lcom/google/android/material/button/MaterialButton;
    new-instance v3, Lcom/example/myapplication/LayoutActivity$$ExternalSyntheticLambda0;

    invoke-direct {v3, p0}, Lcom/example/myapplication/LayoutActivity$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/LayoutActivity;)V

    invoke-virtual {v2, v3}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    sget v3, Lcom/example/myapplication/R$id;->btn_hula:I

    invoke-virtual {p0, v3}, Lcom/example/myapplication/LayoutActivity;->findViewById(I)Landroid/view/View;

    move-result-object v3

    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    .line 31
    .local v3, "btnHula":Lcom/google/android/material/button/MaterialButton;
    sget v4, Lcom/example/myapplication/R$id;->btn_zauber:I

    invoke-virtual {p0, v4}, Lcom/example/myapplication/LayoutActivity;->findViewById(I)Landroid/view/View;

    move-result-object v4

    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v4

    check-cast v1, Lcom/google/android/material/button/MaterialButton;

    .line 33
    .local v1, "btnZauber":Lcom/google/android/material/button/MaterialButton;
    new-instance v4, Lcom/example/myapplication/LayoutActivity$$ExternalSyntheticLambda1;

    invoke-direct {v4, p0}, Lcom/example/myapplication/LayoutActivity$$ExternalSyntheticLambda1;-><init>(Lcom/example/myapplication/LayoutActivity;)V

    invoke-virtual {v3, v4}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    new-instance v4, Lcom/example/myapplication/LayoutActivity$$ExternalSyntheticLambda2;

    invoke-direct {v4, p0}, Lcom/example/myapplication/LayoutActivity$$ExternalSyntheticLambda2;-><init>(Lcom/example/myapplication/LayoutActivity;)V

    invoke-virtual {v1, v4}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    return-void
.end method
