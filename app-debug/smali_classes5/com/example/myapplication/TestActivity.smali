.class public final Lcom/example/myapplication/TestActivity;
.super Lcom/example/myapplication/BaseActivity;
.source "TestActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u000e\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/example/myapplication/TestActivity;",
        "Lcom/example/myapplication/BaseActivity;",
        "<init>",
        "()V",
        "onCreate",
        "",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "setupNumberPicker",
        "root",
        "Landroid/widget/LinearLayout;",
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


# direct methods
.method public static synthetic $r8$lambda$GK0d_uZXeh61sMcSUUbfrqCqry0(Landroid/widget/TextView;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/TestActivity;->setupNumberPicker$lambda$2(Landroid/widget/TextView;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$J83eiSCUvkM9EUQC2LOQqhVul5Y(Lcom/example/myapplication/TestActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/TestActivity;->onCreate$lambda$0(Lcom/example/myapplication/TestActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$YYdHirj2Q8LzRsE3FYmLHGNmxfc(Landroid/widget/TextView;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/TestActivity;->setupNumberPicker$lambda$1(Landroid/widget/TextView;Landroid/view/View;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 16
    invoke-direct {p0}, Lcom/example/myapplication/BaseActivity;-><init>()V

    return-void
.end method

.method private static final onCreate$lambda$0(Lcom/example/myapplication/TestActivity;Landroid/view/View;)V
    .locals 0
    .param p0, "this$0"    # Lcom/example/myapplication/TestActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 27
    invoke-virtual {p0}, Lcom/example/myapplication/TestActivity;->finish()V

    .line 28
    return-void
.end method

.method private static final setupNumberPicker$lambda$1(Landroid/widget/TextView;Landroid/view/View;)V
    .locals 2
    .param p0, "$tvValue"    # Landroid/widget/TextView;
    .param p1, "it"    # Landroid/view/View;

    .line 69
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    .line 70
    .local v0, "current":I
    add-int/lit8 v1, v0, 0x1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 71
    return-void
.end method

.method private static final setupNumberPicker$lambda$2(Landroid/widget/TextView;Landroid/view/View;)V
    .locals 2
    .param p0, "$tvValue"    # Landroid/widget/TextView;
    .param p1, "it"    # Landroid/view/View;

    .line 74
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    .line 75
    .local v0, "current":I
    if-lez v0, :cond_0

    add-int/lit8 v1, v0, -0x1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 76
    :cond_0
    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 11
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 18
    invoke-super {p0, p1}, Lcom/example/myapplication/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 19
    sget v0, Lcom/example/myapplication/R$layout;->test:I

    invoke-virtual {p0, v0}, Lcom/example/myapplication/TestActivity;->setContentView(I)V

    .line 21
    sget v0, Lcom/example/myapplication/R$id;->main_linear_layout:I

    invoke-virtual {p0, v0}, Lcom/example/myapplication/TestActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    const-string v1, "findViewById(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/widget/LinearLayout;

    .line 22
    .local v0, "mainLinearLayout":Landroid/widget/LinearLayout;
    move-object v2, v0

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {p0, v2}, Lcom/example/myapplication/TestActivity;->applyModeBackground(Landroid/view/ViewGroup;)V

    .line 24
    sget v2, Lcom/example/myapplication/R$id;->btn_back:I

    invoke-virtual {p0, v2}, Lcom/example/myapplication/TestActivity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v2

    check-cast v1, Lcom/google/android/material/button/MaterialButton;

    .line 25
    .local v1, "backButton":Lcom/google/android/material/button/MaterialButton;
    new-instance v2, Lcom/example/myapplication/TestActivity$$ExternalSyntheticLambda0;

    invoke-direct {v2, p0}, Lcom/example/myapplication/TestActivity$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/TestActivity;)V

    invoke-virtual {v1, v2}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    sget v2, Lcom/example/myapplication/R$id;->appbar_title:I

    invoke-virtual {p0, v2}, Lcom/example/myapplication/TestActivity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    .line 31
    .local v2, "appbarTitle":Landroid/widget/TextView;
    const-string v3, "Pumpen Test"

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 35
    invoke-virtual {p0}, Lcom/example/myapplication/TestActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    .line 36
    .local v3, "displayMetrics":Landroid/util/DisplayMetrics;
    iget v4, v3, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float v4, v4

    iget v5, v3, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v4, v5

    .line 38
    .local v4, "screenWidthDp":F
    const/high16 v5, 0x44160000    # 600.0f

    cmpg-float v5, v4, v5

    if-gez v5, :cond_0

    .line 40
    const/4 v5, 0x4

    invoke-virtual {v0, v5, v5, v5, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    goto :goto_0

    .line 43
    :cond_0
    const/16 v5, 0x18

    invoke-virtual {v0, v5, v5, v5, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 47
    :goto_0
    sget v5, Lcom/example/myapplication/R$id;->number_picker_1:I

    invoke-virtual {p0, v5}, Lcom/example/myapplication/TestActivity;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/LinearLayout;

    .line 48
    .local v5, "picker1":Landroid/widget/LinearLayout;
    sget v6, Lcom/example/myapplication/R$id;->number_picker_2:I

    invoke-virtual {p0, v6}, Lcom/example/myapplication/TestActivity;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/LinearLayout;

    .line 49
    .local v6, "picker2":Landroid/widget/LinearLayout;
    sget v7, Lcom/example/myapplication/R$id;->number_picker_3:I

    invoke-virtual {p0, v7}, Lcom/example/myapplication/TestActivity;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/LinearLayout;

    .line 50
    .local v7, "picker3":Landroid/widget/LinearLayout;
    sget v8, Lcom/example/myapplication/R$id;->number_picker_4:I

    invoke-virtual {p0, v8}, Lcom/example/myapplication/TestActivity;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Landroid/widget/LinearLayout;

    .line 51
    .local v8, "picker4":Landroid/widget/LinearLayout;
    sget v9, Lcom/example/myapplication/R$id;->number_picker_5:I

    invoke-virtual {p0, v9}, Lcom/example/myapplication/TestActivity;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Landroid/widget/LinearLayout;

    .line 52
    .local v9, "picker5":Landroid/widget/LinearLayout;
    sget v10, Lcom/example/myapplication/R$id;->number_picker_6:I

    invoke-virtual {p0, v10}, Lcom/example/myapplication/TestActivity;->findViewById(I)Landroid/view/View;

    move-result-object v10

    check-cast v10, Landroid/widget/LinearLayout;

    .line 54
    .local v10, "picker6":Landroid/widget/LinearLayout;
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p0, v5}, Lcom/example/myapplication/TestActivity;->setupNumberPicker(Landroid/widget/LinearLayout;)V

    .line 55
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p0, v6}, Lcom/example/myapplication/TestActivity;->setupNumberPicker(Landroid/widget/LinearLayout;)V

    .line 56
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p0, v7}, Lcom/example/myapplication/TestActivity;->setupNumberPicker(Landroid/widget/LinearLayout;)V

    .line 57
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p0, v8}, Lcom/example/myapplication/TestActivity;->setupNumberPicker(Landroid/widget/LinearLayout;)V

    .line 58
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p0, v9}, Lcom/example/myapplication/TestActivity;->setupNumberPicker(Landroid/widget/LinearLayout;)V

    .line 59
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p0, v10}, Lcom/example/myapplication/TestActivity;->setupNumberPicker(Landroid/widget/LinearLayout;)V

    .line 61
    return-void
.end method

.method public final setupNumberPicker(Landroid/widget/LinearLayout;)V
    .locals 4
    .param p1, "root"    # Landroid/widget/LinearLayout;

    const-string v0, "root"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    sget v0, Lcom/example/myapplication/R$id;->tv_value:I

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    .line 65
    .local v0, "tvValue":Landroid/widget/TextView;
    sget v1, Lcom/example/myapplication/R$id;->btn_increase:I

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    .line 66
    .local v1, "btnIncrease":Landroid/widget/Button;
    sget v2, Lcom/example/myapplication/R$id;->btn_decrease:I

    invoke-virtual {p1, v2}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    .line 68
    .local v2, "btnDecrease":Landroid/widget/Button;
    new-instance v3, Lcom/example/myapplication/TestActivity$$ExternalSyntheticLambda1;

    invoke-direct {v3, v0}, Lcom/example/myapplication/TestActivity$$ExternalSyntheticLambda1;-><init>(Landroid/widget/TextView;)V

    invoke-virtual {v1, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    new-instance v3, Lcom/example/myapplication/TestActivity$$ExternalSyntheticLambda2;

    invoke-direct {v3, v0}, Lcom/example/myapplication/TestActivity$$ExternalSyntheticLambda2;-><init>(Landroid/widget/TextView;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 77
    return-void
.end method
