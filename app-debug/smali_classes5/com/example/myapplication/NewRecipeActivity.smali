.class public final Lcom/example/myapplication/NewRecipeActivity;
.super Lcom/example/myapplication/BaseActivity;
.source "NewRecipeActivity.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNewRecipeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRecipeActivity.kt\ncom/example/myapplication/NewRecipeActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,352:1\n1863#2,2:353\n1872#2,3:355\n1863#2,2:358\n1872#2,3:364\n13409#3,2:360\n13409#3,2:362\n*S KotlinDebug\n*F\n+ 1 NewRecipeActivity.kt\ncom/example/myapplication/NewRecipeActivity\n*L\n64#1:353,2\n75#1:355,3\n218#1:358,2\n326#1:364,3\n259#1:360,2\n271#1:362,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J)\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00140\u0016\"\u00020\u0014H\u0002\u00a2\u0006\u0002\u0010\u0017J)\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00140\u0016\"\u00020\u0014H\u0002\u00a2\u0006\u0002\u0010\u0017J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0008\u0010\u001c\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/example/myapplication/NewRecipeActivity;",
        "Lcom/example/myapplication/BaseActivity;",
        "<init>",
        "()V",
        "db",
        "Lcom/example/myapplication/data/AppDatabase;",
        "binding",
        "Lcom/example/myapplication/databinding/NewRecipeBinding;",
        "selectedGlass",
        "",
        "selectedColorHex",
        "selectedFruit",
        "pumpValues",
        "",
        "onCreate",
        "",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "updateGlassSelection",
        "selected",
        "Landroid/view/View;",
        "others",
        "",
        "(Landroid/view/View;[Landroid/view/View;)V",
        "updateFruitSelection",
        "setupNumberPicker",
        "root",
        "Landroid/widget/LinearLayout;",
        "saveRecipe",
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
.field private binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

.field private db:Lcom/example/myapplication/data/AppDatabase;

.field private final pumpValues:[I

.field private selectedColorHex:Ljava/lang/String;

.field private selectedFruit:Ljava/lang/String;

.field private selectedGlass:Ljava/lang/String;


# direct methods
.method public static synthetic $r8$lambda$47aBagURoIsexuLPE6OS1MQik3E(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$9(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$7kPIWLw-GydJC_OApOfHS8WAguE(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$8(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$G4CC9M1WysHObaKDiPpOSNPtztA(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$0(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$Jn7BFiveLiroygxl-b63zgNffUI(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$6(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$KoD1zht3qMY8YCzw24jNaR2mRfM(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$11(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$OVV6VmrfDBpNn9ZVA81wCFLa2VU(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$7(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$TC_Znoc4fUN6mxEDshZ-lDfdWaU(Ljava/util/Set;Ljava/lang/String;Landroid/widget/TextView;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$19$lambda$17$lambda$16(Ljava/util/Set;Ljava/lang/String;Landroid/widget/TextView;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$WZ5CkXBYwmO4X6IJU8gCkxvilhI(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$13(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$XWc-GDgIc0h5SDJ_mS13pG060Us(Landroid/widget/TextView;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->setupNumberPicker$lambda$22(Landroid/widget/TextView;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$_KX9Icb1s114bbTDRQFZ1WoVw7Y(Landroid/graphics/drawable/LayerDrawable;Lcom/example/myapplication/NewRecipeActivity;IZ)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$4$lambda$3(Landroid/graphics/drawable/LayerDrawable;Lcom/example/myapplication/NewRecipeActivity;IZ)V

    return-void
.end method

.method public static synthetic $r8$lambda$aSpS8zdnO0JwGN1ax6mKPzF-L6E(Landroid/widget/TextView;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->setupNumberPicker$lambda$23(Landroid/widget/TextView;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$bCXGkFPOoVcxFhr5d1Nh5pvC1f4(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$10(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$gaU__rIbMg0wZMJ3C3tstFZ2XME(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$14(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$s6I4xo0pea0rkcl8uvs_54yUGKk(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$15(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$vtQL5eLjgBzRsK-H5XxajlSFiWs(Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$5(Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p0

    return p0
.end method

.method public static synthetic $r8$lambda$x2P9LHoPQJG7rE4fEcJLDlNXzEI(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/NewRecipeActivity;->onCreate$lambda$12(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 24
    invoke-direct {p0}, Lcom/example/myapplication/BaseActivity;-><init>()V

    .line 30
    const/4 v0, 0x6

    new-array v0, v0, [I

    iput-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->pumpValues:[I

    .line 24
    return-void
.end method

.method public static final synthetic access$getDb$p(Lcom/example/myapplication/NewRecipeActivity;)Lcom/example/myapplication/data/AppDatabase;
    .locals 1
    .param p0, "$this"    # Lcom/example/myapplication/NewRecipeActivity;

    .line 24
    iget-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->db:Lcom/example/myapplication/data/AppDatabase;

    return-object v0
.end method

.method private static final onCreate$lambda$0(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 49
    invoke-virtual {p0}, Lcom/example/myapplication/NewRecipeActivity;->finish()V

    .line 50
    return-void
.end method

.method private static final onCreate$lambda$10(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 6
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 150
    const-string v0, "orange"

    iput-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->selectedFruit:Ljava/lang/String;

    .line 151
    nop

    .line 152
    iget-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption2:Landroid/widget/ImageView;

    const-string v3, "fruitOption2"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/View;

    .line 153
    const/4 v3, 0x5

    new-array v3, v3, [Landroid/view/View;

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_1
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption1:Landroid/widget/ImageView;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 154
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_2
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption3:Landroid/widget/ImageView;

    const/4 v5, 0x1

    aput-object v4, v3, v5

    .line 153
    nop

    .line 155
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_3

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_3
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption4:Landroid/widget/ImageView;

    const/4 v5, 0x2

    aput-object v4, v3, v5

    .line 153
    nop

    .line 156
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_4

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_4
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption5:Landroid/widget/ImageView;

    const/4 v5, 0x3

    aput-object v4, v3, v5

    .line 153
    nop

    .line 157
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_5

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    move-object v1, v4

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption6:Landroid/widget/ImageView;

    const/4 v2, 0x4

    aput-object v1, v3, v2

    .line 153
    nop

    .line 151
    invoke-direct {p0, v0, v3}, Lcom/example/myapplication/NewRecipeActivity;->updateFruitSelection(Landroid/view/View;[Landroid/view/View;)V

    .line 159
    return-void
.end method

.method private static final onCreate$lambda$11(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 6
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 161
    const-string v0, "marakuja"

    iput-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->selectedFruit:Ljava/lang/String;

    .line 162
    nop

    .line 163
    iget-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption3:Landroid/widget/ImageView;

    const-string v3, "fruitOption3"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/View;

    .line 164
    const/4 v3, 0x5

    new-array v3, v3, [Landroid/view/View;

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_1
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption1:Landroid/widget/ImageView;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 165
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_2
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption2:Landroid/widget/ImageView;

    const/4 v5, 0x1

    aput-object v4, v3, v5

    .line 164
    nop

    .line 166
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_3

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_3
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption4:Landroid/widget/ImageView;

    const/4 v5, 0x2

    aput-object v4, v3, v5

    .line 164
    nop

    .line 167
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_4

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_4
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption5:Landroid/widget/ImageView;

    const/4 v5, 0x3

    aput-object v4, v3, v5

    .line 164
    nop

    .line 168
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_5

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    move-object v1, v4

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption6:Landroid/widget/ImageView;

    const/4 v2, 0x4

    aput-object v1, v3, v2

    .line 164
    nop

    .line 162
    invoke-direct {p0, v0, v3}, Lcom/example/myapplication/NewRecipeActivity;->updateFruitSelection(Landroid/view/View;[Landroid/view/View;)V

    .line 170
    return-void
.end method

.method private static final onCreate$lambda$12(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 6
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 172
    const-string v0, "pineapple"

    iput-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->selectedFruit:Ljava/lang/String;

    .line 173
    nop

    .line 174
    iget-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption4:Landroid/widget/ImageView;

    const-string v3, "fruitOption4"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/View;

    .line 175
    const/4 v3, 0x5

    new-array v3, v3, [Landroid/view/View;

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_1
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption1:Landroid/widget/ImageView;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 176
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_2
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption2:Landroid/widget/ImageView;

    const/4 v5, 0x1

    aput-object v4, v3, v5

    .line 175
    nop

    .line 177
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_3

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_3
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption3:Landroid/widget/ImageView;

    const/4 v5, 0x2

    aput-object v4, v3, v5

    .line 175
    nop

    .line 178
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_4

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_4
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption5:Landroid/widget/ImageView;

    const/4 v5, 0x3

    aput-object v4, v3, v5

    .line 175
    nop

    .line 179
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_5

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    move-object v1, v4

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption6:Landroid/widget/ImageView;

    const/4 v2, 0x4

    aput-object v1, v3, v2

    .line 175
    nop

    .line 173
    invoke-direct {p0, v0, v3}, Lcom/example/myapplication/NewRecipeActivity;->updateFruitSelection(Landroid/view/View;[Landroid/view/View;)V

    .line 181
    return-void
.end method

.method private static final onCreate$lambda$13(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 6
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 183
    const-string v0, "mint"

    iput-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->selectedFruit:Ljava/lang/String;

    .line 184
    nop

    .line 185
    iget-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption5:Landroid/widget/ImageView;

    const-string v3, "fruitOption5"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/View;

    .line 186
    const/4 v3, 0x5

    new-array v3, v3, [Landroid/view/View;

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_1
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption1:Landroid/widget/ImageView;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 187
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_2
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption2:Landroid/widget/ImageView;

    const/4 v5, 0x1

    aput-object v4, v3, v5

    .line 186
    nop

    .line 188
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_3

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_3
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption4:Landroid/widget/ImageView;

    const/4 v5, 0x2

    aput-object v4, v3, v5

    .line 186
    nop

    .line 189
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_4

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_4
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption6:Landroid/widget/ImageView;

    const/4 v5, 0x3

    aput-object v4, v3, v5

    .line 186
    nop

    .line 190
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_5

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    move-object v1, v4

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption3:Landroid/widget/ImageView;

    const/4 v2, 0x4

    aput-object v1, v3, v2

    .line 186
    nop

    .line 184
    invoke-direct {p0, v0, v3}, Lcom/example/myapplication/NewRecipeActivity;->updateFruitSelection(Landroid/view/View;[Landroid/view/View;)V

    .line 192
    return-void
.end method

.method private static final onCreate$lambda$14(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 6
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 194
    const-string v0, "lemon"

    iput-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->selectedFruit:Ljava/lang/String;

    .line 195
    nop

    .line 196
    iget-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption6:Landroid/widget/ImageView;

    const-string v3, "fruitOption6"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/View;

    .line 197
    const/4 v3, 0x5

    new-array v3, v3, [Landroid/view/View;

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_1
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption1:Landroid/widget/ImageView;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 198
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_2
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption2:Landroid/widget/ImageView;

    const/4 v5, 0x1

    aput-object v4, v3, v5

    .line 197
    nop

    .line 199
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_3

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_3
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption3:Landroid/widget/ImageView;

    const/4 v5, 0x2

    aput-object v4, v3, v5

    .line 197
    nop

    .line 200
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_4

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_4
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption4:Landroid/widget/ImageView;

    const/4 v5, 0x3

    aput-object v4, v3, v5

    .line 197
    nop

    .line 201
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_5

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    move-object v1, v4

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption5:Landroid/widget/ImageView;

    const/4 v2, 0x4

    aput-object v1, v3, v2

    .line 197
    nop

    .line 195
    invoke-direct {p0, v0, v3}, Lcom/example/myapplication/NewRecipeActivity;->updateFruitSelection(Landroid/view/View;[Landroid/view/View;)V

    .line 203
    return-void
.end method

.method private static final onCreate$lambda$15(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 0
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 206
    invoke-direct {p0}, Lcom/example/myapplication/NewRecipeActivity;->saveRecipe()V

    .line 207
    return-void
.end method

.method private static final onCreate$lambda$19$lambda$17$lambda$16(Ljava/util/Set;Ljava/lang/String;Landroid/widget/TextView;Landroid/view/View;)V
    .locals 1
    .param p0, "$selectedTags"    # Ljava/util/Set;
    .param p1, "$tag"    # Ljava/lang/String;
    .param p2, "$this_apply"    # Landroid/widget/TextView;
    .param p3, "it"    # Landroid/view/View;

    .line 229
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 230
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 231
    sget v0, Lcom/example/myapplication/R$drawable;->tag_chip_background:I

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setBackgroundResource(I)V

    .line 232
    const/high16 v0, -0x1000000

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_0

    .line 234
    :cond_0
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 235
    sget v0, Lcom/example/myapplication/R$drawable;->tag_chip_selected:I

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setBackgroundResource(I)V

    .line 236
    const/4 v0, -0x1

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 238
    :goto_0
    return-void
.end method

.method private static final onCreate$lambda$4$lambda$3(Landroid/graphics/drawable/LayerDrawable;Lcom/example/myapplication/NewRecipeActivity;IZ)V
    .locals 2
    .param p0, "$layerDrawable"    # Landroid/graphics/drawable/LayerDrawable;
    .param p1, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p2, "color"    # I

    .line 107
    const/4 p3, 0x1

    invoke-virtual {p0, p3}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 108
    .local v0, "innerLayer":Landroid/graphics/drawable/Drawable;
    :goto_0
    const/high16 v1, -0x1000000

    if-ne p2, v1, :cond_1

    .line 109
    if-eqz v0, :cond_2

    const-string v1, "#BBE28F"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    goto :goto_1

    .line 112
    :cond_1
    if-eqz v0, :cond_2

    invoke-virtual {v0, p2}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 114
    :cond_2
    :goto_1
    sget-object v1, Lkotlin/jvm/internal/StringCompanionObject;->INSTANCE:Lkotlin/jvm/internal/StringCompanionObject;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p3

    const-string v1, "#%08X"

    invoke-static {v1, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    const-string v1, "format(...)"

    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p3, p1, Lcom/example/myapplication/NewRecipeActivity;->selectedColorHex:Ljava/lang/String;

    .line 115
    return-void
.end method

.method private static final onCreate$lambda$5(Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0
    .param p0, "$colorPickerView"    # Lcom/skydoves/colorpickerview/ColorPickerView;
    .param p2, "event"    # Landroid/view/MotionEvent;

    .line 119
    invoke-virtual {p0, p2}, Lcom/skydoves/colorpickerview/ColorPickerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 120
    const/4 p1, 0x1

    return p1
.end method

.method private static final onCreate$lambda$6(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 6
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 125
    const-string v0, "drink"

    iput-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->selectedGlass:Ljava/lang/String;

    .line 126
    iget-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption1:Landroid/widget/ImageView;

    const-string v3, "imageOption1"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/View;

    const/4 v3, 0x2

    new-array v3, v3, [Landroid/view/View;

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_1
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption2:Landroid/widget/ImageView;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    move-object v1, v4

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption3:Landroid/widget/ImageView;

    const/4 v2, 0x1

    aput-object v1, v3, v2

    invoke-direct {p0, v0, v3}, Lcom/example/myapplication/NewRecipeActivity;->updateGlassSelection(Landroid/view/View;[Landroid/view/View;)V

    .line 127
    return-void
.end method

.method private static final onCreate$lambda$7(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 6
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 129
    const-string v0, "cocktail"

    iput-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->selectedGlass:Ljava/lang/String;

    .line 130
    iget-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption2:Landroid/widget/ImageView;

    const-string v3, "imageOption2"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/View;

    const/4 v3, 0x2

    new-array v3, v3, [Landroid/view/View;

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_1
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption1:Landroid/widget/ImageView;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    move-object v1, v4

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption3:Landroid/widget/ImageView;

    const/4 v2, 0x1

    aput-object v1, v3, v2

    invoke-direct {p0, v0, v3}, Lcom/example/myapplication/NewRecipeActivity;->updateGlassSelection(Landroid/view/View;[Landroid/view/View;)V

    .line 131
    return-void
.end method

.method private static final onCreate$lambda$8(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 6
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 133
    const-string v0, "spark"

    iput-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->selectedGlass:Ljava/lang/String;

    .line 134
    iget-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption3:Landroid/widget/ImageView;

    const-string v3, "imageOption3"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/View;

    const/4 v3, 0x2

    new-array v3, v3, [Landroid/view/View;

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_1
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption1:Landroid/widget/ImageView;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    move-object v1, v4

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption2:Landroid/widget/ImageView;

    const/4 v2, 0x1

    aput-object v1, v3, v2

    invoke-direct {p0, v0, v3}, Lcom/example/myapplication/NewRecipeActivity;->updateGlassSelection(Landroid/view/View;[Landroid/view/View;)V

    .line 135
    return-void
.end method

.method private static final onCreate$lambda$9(Lcom/example/myapplication/NewRecipeActivity;Landroid/view/View;)V
    .locals 6
    .param p0, "this$0"    # Lcom/example/myapplication/NewRecipeActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 139
    const-string v0, "mango"

    iput-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->selectedFruit:Ljava/lang/String;

    .line 140
    nop

    .line 141
    iget-object v0, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption1:Landroid/widget/ImageView;

    const-string v3, "fruitOption1"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/View;

    .line 142
    const/4 v3, 0x5

    new-array v3, v3, [Landroid/view/View;

    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_1
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption2:Landroid/widget/ImageView;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 143
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_2
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption3:Landroid/widget/ImageView;

    const/4 v5, 0x1

    aput-object v4, v3, v5

    .line 142
    nop

    .line 144
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_3

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_3
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption4:Landroid/widget/ImageView;

    const/4 v5, 0x2

    aput-object v4, v3, v5

    .line 142
    nop

    .line 145
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_4

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v1

    :cond_4
    iget-object v4, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption5:Landroid/widget/ImageView;

    const/4 v5, 0x3

    aput-object v4, v3, v5

    .line 142
    nop

    .line 146
    iget-object v4, p0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_5

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    move-object v1, v4

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption6:Landroid/widget/ImageView;

    const/4 v2, 0x4

    aput-object v1, v3, v2

    .line 142
    nop

    .line 140
    invoke-direct {p0, v0, v3}, Lcom/example/myapplication/NewRecipeActivity;->updateFruitSelection(Landroid/view/View;[Landroid/view/View;)V

    .line 148
    return-void
.end method

.method private final saveRecipe()V
    .locals 35

    .line 296
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const-string v2, "binding"

    const/4 v3, 0x0

    if-nez v1, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v1, v3

    :cond_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/NewRecipeBinding;->recipeNameInput:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-nez v1, :cond_1

    move v1, v4

    goto :goto_0

    :cond_1
    move v1, v5

    :goto_0
    if-eqz v1, :cond_2

    .line 297
    move-object v1, v0

    check-cast v1, Landroid/content/Context;

    const-string v2, "Bitte Rezeptnamen eingeben"

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v1, v2, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 298
    return-void

    .line 301
    :cond_2
    iget-object v1, v0, Lcom/example/myapplication/NewRecipeActivity;->selectedGlass:Ljava/lang/String;

    if-nez v1, :cond_3

    .line 302
    move-object v1, v0

    check-cast v1, Landroid/content/Context;

    const-string v2, "Bitte ein Glas ausw\u00e4hlen"

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v1, v2, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 303
    return-void

    .line 306
    :cond_3
    iget-object v1, v0, Lcom/example/myapplication/NewRecipeActivity;->selectedColorHex:Ljava/lang/String;

    if-nez v1, :cond_4

    .line 307
    move-object v1, v0

    check-cast v1, Landroid/content/Context;

    const-string v2, "Bitte eine Farbe ausw\u00e4hlen"

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v1, v2, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 308
    return-void

    .line 311
    :cond_4
    iget-object v1, v0, Lcom/example/myapplication/NewRecipeActivity;->selectedFruit:Ljava/lang/String;

    if-nez v1, :cond_5

    .line 312
    move-object v1, v0

    check-cast v1, Landroid/content/Context;

    const-string v2, "Bitte eine Frucht ausw\u00e4hlen"

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v1, v2, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 313
    return-void

    .line 318
    :cond_5
    const/4 v1, 0x6

    new-array v1, v1, [Landroid/widget/LinearLayout;

    iget-object v6, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v6, :cond_6

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v3

    :cond_6
    iget-object v6, v6, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker1:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v6}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v6

    aput-object v6, v1, v5

    .line 319
    iget-object v6, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v6, :cond_7

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v3

    :cond_7
    iget-object v6, v6, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker2:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v6}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v6

    aput-object v6, v1, v4

    .line 318
    nop

    .line 320
    iget-object v6, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v6, :cond_8

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v3

    :cond_8
    iget-object v6, v6, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker3:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v6}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v6

    const/4 v7, 0x2

    aput-object v6, v1, v7

    .line 318
    nop

    .line 321
    iget-object v6, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v6, :cond_9

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v3

    :cond_9
    iget-object v6, v6, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker4:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v6}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v6

    const/4 v8, 0x3

    aput-object v6, v1, v8

    .line 318
    nop

    .line 322
    iget-object v6, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v6, :cond_a

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v3

    :cond_a
    iget-object v6, v6, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker5:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v6}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v6

    const/4 v9, 0x4

    aput-object v6, v1, v9

    .line 318
    nop

    .line 323
    iget-object v6, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v6, :cond_b

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v3

    :cond_b
    iget-object v6, v6, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker6:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v6}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v6

    const/4 v10, 0x5

    aput-object v6, v1, v10

    .line 318
    nop

    .line 317
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 326
    .local v1, "numberPickers":Ljava/util/List;
    move-object v6, v1

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$forEachIndexed\\1":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 364
    .local v11, "$i$f$forEachIndexed\\1\\326":I
    const/4 v12, 0x0

    .line 365
    .local v12, "index\\1":I
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_1
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_e

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    .local v14, "item\\1":Ljava/lang/Object;
    add-int/lit8 v15, v12, 0x1

    .end local v12    # "index\\1":I
    .local v15, "index\\1":I
    if-gez v12, :cond_c

    invoke-static {}, Lkotlin/collections/CollectionsKt;->throwIndexOverflow()V

    :cond_c
    move/from16 v16, v4

    move-object v4, v14

    check-cast v4, Landroid/widget/LinearLayout;

    .local v4, "picker\\2":Landroid/widget/LinearLayout;
    .local v12, "index\\2":I
    const/16 v17, 0x0

    .line 327
    .local v17, "$i$a$-forEachIndexed-NewRecipeActivity$saveRecipe$1\\2\\365\\0":I
    move/from16 v18, v5

    sget v5, Lcom/example/myapplication/R$id;->tv_value:I

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    .line 328
    .local v5, "valueText\\2":Landroid/widget/TextView;
    move/from16 v19, v7

    iget-object v7, v0, Lcom/example/myapplication/NewRecipeActivity;->pumpValues:[I

    invoke-virtual {v5}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v20

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v20

    invoke-static/range {v20 .. v20}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v20

    if-eqz v20, :cond_d

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Integer;->intValue()I

    move-result v20

    goto :goto_2

    :cond_d
    move/from16 v20, v18

    :goto_2
    aput v20, v7, v12

    .line 329
    nop

    .line 365
    .end local v4    # "picker\\2":Landroid/widget/LinearLayout;
    .end local v5    # "valueText\\2":Landroid/widget/TextView;
    .end local v12    # "index\\2":I
    .end local v17    # "$i$a$-forEachIndexed-NewRecipeActivity$saveRecipe$1\\2\\365\\0":I
    move v12, v15

    move/from16 v4, v16

    move/from16 v5, v18

    move/from16 v7, v19

    .end local v14    # "item\\1":Ljava/lang/Object;
    goto :goto_1

    .line 366
    .end local v15    # "index\\1":I
    .local v12, "index\\1":I
    :cond_e
    move/from16 v16, v4

    move/from16 v18, v5

    move/from16 v19, v7

    .line 331
    .end local v6    # "$this$forEachIndexed\\1":Ljava/lang/Iterable;
    .end local v11    # "$i$f$forEachIndexed\\1\\326":I
    .end local v12    # "index\\1":I
    new-instance v21, Lcom/example/myapplication/data/Recipe;

    .line 332
    iget-object v4, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v4, :cond_f

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v3

    :cond_f
    iget-object v2, v4, Lcom/example/myapplication/databinding/NewRecipeBinding;->recipeNameInput:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v23

    .line 333
    iget-object v2, v0, Lcom/example/myapplication/NewRecipeActivity;->selectedGlass:Ljava/lang/String;

    const-string v4, ""

    if-nez v2, :cond_10

    move-object/from16 v24, v4

    goto :goto_3

    :cond_10
    move-object/from16 v24, v2

    .line 334
    :goto_3
    iget-object v2, v0, Lcom/example/myapplication/NewRecipeActivity;->selectedColorHex:Ljava/lang/String;

    if-nez v2, :cond_11

    move-object/from16 v25, v4

    goto :goto_4

    :cond_11
    move-object/from16 v25, v2

    .line 335
    :goto_4
    iget-object v2, v0, Lcom/example/myapplication/NewRecipeActivity;->selectedFruit:Ljava/lang/String;

    if-nez v2, :cond_12

    move-object/from16 v26, v4

    goto :goto_5

    :cond_12
    move-object/from16 v26, v2

    .line 336
    :goto_5
    iget-object v2, v0, Lcom/example/myapplication/NewRecipeActivity;->pumpValues:[I

    aget v27, v2, v18

    .line 337
    iget-object v2, v0, Lcom/example/myapplication/NewRecipeActivity;->pumpValues:[I

    aget v28, v2, v16

    .line 338
    iget-object v2, v0, Lcom/example/myapplication/NewRecipeActivity;->pumpValues:[I

    aget v29, v2, v19

    .line 339
    iget-object v2, v0, Lcom/example/myapplication/NewRecipeActivity;->pumpValues:[I

    aget v30, v2, v8

    .line 340
    iget-object v2, v0, Lcom/example/myapplication/NewRecipeActivity;->pumpValues:[I

    aget v31, v2, v9

    .line 341
    iget-object v2, v0, Lcom/example/myapplication/NewRecipeActivity;->pumpValues:[I

    aget v32, v2, v10

    .line 331
    const/16 v33, 0x1

    const/16 v34, 0x0

    const/16 v22, 0x0

    invoke-direct/range {v21 .. v34}, Lcom/example/myapplication/data/Recipe;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v2, v21

    .line 344
    .local v2, "recipe":Lcom/example/myapplication/data/Recipe;
    move-object v4, v0

    check-cast v4, Landroidx/lifecycle/LifecycleOwner;

    invoke-static {v4}, Landroidx/lifecycle/LifecycleOwnerKt;->getLifecycleScope(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleCoroutineScope;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Lkotlinx/coroutines/CoroutineScope;

    new-instance v4, Lcom/example/myapplication/NewRecipeActivity$saveRecipe$2;

    invoke-direct {v4, v0, v2, v3}, Lcom/example/myapplication/NewRecipeActivity$saveRecipe$2;-><init>(Lcom/example/myapplication/NewRecipeActivity;Lcom/example/myapplication/data/Recipe;Lkotlin/coroutines/Continuation;)V

    move-object v8, v4

    check-cast v8, Lkotlin/jvm/functions/Function2;

    const/4 v9, 0x3

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    .line 350
    return-void
.end method

.method private static final setupNumberPicker$lambda$22(Landroid/widget/TextView;Landroid/view/View;)V
    .locals 2
    .param p0, "$tvValue"    # Landroid/widget/TextView;
    .param p1, "it"    # Landroid/view/View;

    .line 284
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    .line 285
    .local v0, "current":I
    add-int/lit8 v1, v0, 0x1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 286
    return-void
.end method

.method private static final setupNumberPicker$lambda$23(Landroid/widget/TextView;Landroid/view/View;)V
    .locals 2
    .param p0, "$tvValue"    # Landroid/widget/TextView;
    .param p1, "it"    # Landroid/view/View;

    .line 289
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    .line 290
    .local v0, "current":I
    if-lez v0, :cond_0

    add-int/lit8 v1, v0, -0x1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 291
    :cond_0
    return-void
.end method

.method private final varargs updateFruitSelection(Landroid/view/View;[Landroid/view/View;)V
    .locals 9
    .param p1, "selected"    # Landroid/view/View;
    .param p2, "others"    # [Landroid/view/View;

    .line 267
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 268
    const v1, 0x3f8ccccd    # 1.1f

    invoke-virtual {p1, v1}, Landroid/view/View;->setScaleX(F)V

    .line 269
    invoke-virtual {p1, v1}, Landroid/view/View;->setScaleY(F)V

    .line 271
    move-object v1, p2

    .local v1, "$this$forEach\\1":[Ljava/lang/Object;
    const/4 v2, 0x0

    .line 362
    .local v2, "$i$f$forEach\\1\\271":I
    array-length v3, v1

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_0

    aget-object v5, v1, v4

    .local v5, "element\\1":Ljava/lang/Object;
    move-object v6, v5

    .local v6, "it\\2":Landroid/view/View;
    const/4 v7, 0x0

    .line 272
    .local v7, "$i$a$-forEach-NewRecipeActivity$updateFruitSelection$1\\2\\362\\0":I
    const/high16 v8, 0x3f000000    # 0.5f

    invoke-virtual {v6, v8}, Landroid/view/View;->setAlpha(F)V

    .line 273
    invoke-virtual {v6, v0}, Landroid/view/View;->setScaleX(F)V

    .line 274
    invoke-virtual {v6, v0}, Landroid/view/View;->setScaleY(F)V

    .line 275
    nop

    .line 362
    .end local v6    # "it\\2":Landroid/view/View;
    .end local v7    # "$i$a$-forEach-NewRecipeActivity$updateFruitSelection$1\\2\\362\\0":I
    nop

    .end local v5    # "element\\1":Ljava/lang/Object;
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 363
    :cond_0
    nop

    .line 276
    .end local v1    # "$this$forEach\\1":[Ljava/lang/Object;
    .end local v2    # "$i$f$forEach\\1\\271":I
    return-void
.end method

.method private final varargs updateGlassSelection(Landroid/view/View;[Landroid/view/View;)V
    .locals 9
    .param p1, "selected"    # Landroid/view/View;
    .param p2, "others"    # [Landroid/view/View;

    .line 255
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 256
    const v1, 0x3f8ccccd    # 1.1f

    invoke-virtual {p1, v1}, Landroid/view/View;->setScaleX(F)V

    .line 257
    invoke-virtual {p1, v1}, Landroid/view/View;->setScaleY(F)V

    .line 259
    move-object v1, p2

    .local v1, "$this$forEach\\1":[Ljava/lang/Object;
    const/4 v2, 0x0

    .line 360
    .local v2, "$i$f$forEach\\1\\259":I
    array-length v3, v1

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_0

    aget-object v5, v1, v4

    .local v5, "element\\1":Ljava/lang/Object;
    move-object v6, v5

    .local v6, "it\\2":Landroid/view/View;
    const/4 v7, 0x0

    .line 260
    .local v7, "$i$a$-forEach-NewRecipeActivity$updateGlassSelection$1\\2\\360\\0":I
    const/high16 v8, 0x3f000000    # 0.5f

    invoke-virtual {v6, v8}, Landroid/view/View;->setAlpha(F)V

    .line 261
    invoke-virtual {v6, v0}, Landroid/view/View;->setScaleX(F)V

    .line 262
    invoke-virtual {v6, v0}, Landroid/view/View;->setScaleY(F)V

    .line 263
    nop

    .line 360
    .end local v6    # "it\\2":Landroid/view/View;
    .end local v7    # "$i$a$-forEach-NewRecipeActivity$updateGlassSelection$1\\2\\360\\0":I
    nop

    .end local v5    # "element\\1":Ljava/lang/Object;
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 361
    :cond_0
    nop

    .line 264
    .end local v1    # "$this$forEach\\1":[Ljava/lang/Object;
    .end local v2    # "$i$f$forEach\\1\\259":I
    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 27
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 34
    move-object/from16 v0, p0

    invoke-super/range {p0 .. p1}, Lcom/example/myapplication/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 35
    sget v1, Lcom/example/myapplication/R$layout;->new_recipe:I

    invoke-virtual {v0, v1}, Lcom/example/myapplication/NewRecipeActivity;->setContentView(I)V

    .line 37
    invoke-virtual {v0}, Lcom/example/myapplication/NewRecipeActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    invoke-static {v1}, Lcom/example/myapplication/databinding/NewRecipeBinding;->inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/NewRecipeBinding;

    move-result-object v1

    iput-object v1, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    .line 38
    iget-object v1, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    const-string v2, "binding"

    const/4 v3, 0x0

    if-nez v1, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v1, v3

    :cond_0
    invoke-virtual {v1}, Lcom/example/myapplication/databinding/NewRecipeBinding;->getRoot()Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-virtual {v0, v1}, Lcom/example/myapplication/NewRecipeActivity;->setContentView(Landroid/view/View;)V

    .line 40
    sget v1, Lcom/example/myapplication/R$id;->main_linear_layout:I

    invoke-virtual {v0, v1}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    const-string v4, "findViewById(...)"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/widget/LinearLayout;

    .line 41
    .local v1, "rootLayout":Landroid/widget/LinearLayout;
    move-object v5, v1

    check-cast v5, Landroid/view/ViewGroup;

    invoke-virtual {v0, v5}, Lcom/example/myapplication/NewRecipeActivity;->applyModeBackground(Landroid/view/ViewGroup;)V

    .line 43
    sget-object v5, Lcom/example/myapplication/data/AppDatabase;->Companion:Lcom/example/myapplication/data/AppDatabase$Companion;

    move-object v6, v0

    check-cast v6, Landroid/content/Context;

    invoke-virtual {v5, v6}, Lcom/example/myapplication/data/AppDatabase$Companion;->getDatabase(Landroid/content/Context;)Lcom/example/myapplication/data/AppDatabase;

    move-result-object v5

    iput-object v5, v0, Lcom/example/myapplication/NewRecipeActivity;->db:Lcom/example/myapplication/data/AppDatabase;

    .line 45
    sget v5, Lcom/example/myapplication/R$id;->btn_back:I

    invoke-virtual {v0, v5}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v5

    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Lcom/google/android/material/button/MaterialButton;

    .line 46
    .local v5, "backButton":Lcom/google/android/material/button/MaterialButton;
    sget v6, Lcom/example/myapplication/R$id;->save_recipe_button:I

    invoke-virtual {v0, v6}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v6

    invoke-static {v6, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v4, v6

    check-cast v4, Lcom/google/android/material/button/MaterialButton;

    .line 48
    .local v4, "saveButton":Lcom/google/android/material/button/MaterialButton;
    new-instance v6, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda0;

    invoke-direct {v6, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v5, v6}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 52
    sget v6, Lcom/example/myapplication/R$id;->appbar_title:I

    invoke-virtual {v0, v6}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/TextView;

    .line 53
    .local v6, "appbarTitle":Landroid/widget/TextView;
    const-string v7, "Neues Rezept"

    check-cast v7, Ljava/lang/CharSequence;

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 56
    const/4 v7, 0x6

    new-array v8, v7, [Landroid/widget/LinearLayout;

    sget v9, Lcom/example/myapplication/R$id;->number_picker_1:I

    invoke-virtual {v0, v9}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v9

    const/4 v10, 0x0

    aput-object v9, v8, v10

    .line 57
    sget v9, Lcom/example/myapplication/R$id;->number_picker_2:I

    invoke-virtual {v0, v9}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v9

    const/4 v11, 0x1

    aput-object v9, v8, v11

    .line 56
    nop

    .line 58
    sget v9, Lcom/example/myapplication/R$id;->number_picker_3:I

    invoke-virtual {v0, v9}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v9

    const/4 v12, 0x2

    aput-object v9, v8, v12

    .line 56
    nop

    .line 59
    sget v9, Lcom/example/myapplication/R$id;->number_picker_4:I

    invoke-virtual {v0, v9}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v9

    const/4 v13, 0x3

    aput-object v9, v8, v13

    .line 56
    nop

    .line 60
    sget v9, Lcom/example/myapplication/R$id;->number_picker_5:I

    invoke-virtual {v0, v9}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v9

    const/4 v14, 0x4

    aput-object v9, v8, v14

    .line 56
    nop

    .line 61
    sget v9, Lcom/example/myapplication/R$id;->number_picker_6:I

    invoke-virtual {v0, v9}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v9

    const/4 v15, 0x5

    aput-object v9, v8, v15

    .line 56
    nop

    .line 55
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    .line 64
    .local v8, "pickers":Ljava/util/List;
    move-object v9, v8

    check-cast v9, Ljava/lang/Iterable;

    .local v9, "$this$forEach\\1":Ljava/lang/Iterable;
    const/16 v16, 0x0

    .line 353
    .local v16, "$i$f$forEach\\1\\64":I
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_0
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_1

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    move/from16 v19, v13

    .local v18, "element\\1":Ljava/lang/Object;
    move-object/from16 v13, v18

    check-cast v13, Landroid/widget/LinearLayout;

    .local v13, "it\\2":Landroid/widget/LinearLayout;
    const/16 v20, 0x0

    .line 64
    .local v20, "$i$a$-forEach-NewRecipeActivity$onCreate$2\\2\\353\\0":I
    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v0, v13}, Lcom/example/myapplication/NewRecipeActivity;->setupNumberPicker(Landroid/widget/LinearLayout;)V

    .line 353
    .end local v13    # "it\\2":Landroid/widget/LinearLayout;
    .end local v20    # "$i$a$-forEach-NewRecipeActivity$onCreate$2\\2\\353\\0":I
    move/from16 v13, v19

    .end local v18    # "element\\1":Ljava/lang/Object;
    goto :goto_0

    .line 354
    :cond_1
    move/from16 v19, v13

    .line 67
    .end local v9    # "$this$forEach\\1":Ljava/lang/Iterable;
    .end local v16    # "$i$f$forEach\\1\\64":I
    new-array v9, v7, [Landroid/widget/LinearLayout;

    iget-object v13, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v13, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v13, v3

    :cond_2
    iget-object v13, v13, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker1:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v13}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v13

    aput-object v13, v9, v10

    .line 68
    iget-object v13, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v13, :cond_3

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v13, v3

    :cond_3
    iget-object v13, v13, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker2:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v13}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v13

    aput-object v13, v9, v11

    .line 67
    nop

    .line 69
    iget-object v13, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v13, :cond_4

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v13, v3

    :cond_4
    iget-object v13, v13, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker3:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v13}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v13

    aput-object v13, v9, v12

    .line 67
    nop

    .line 70
    iget-object v13, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v13, :cond_5

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v13, v3

    :cond_5
    iget-object v13, v13, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker4:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v13}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v13

    aput-object v13, v9, v19

    .line 67
    nop

    .line 71
    iget-object v13, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v13, :cond_6

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v13, v3

    :cond_6
    iget-object v13, v13, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker5:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v13}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v13

    aput-object v13, v9, v14

    .line 67
    nop

    .line 72
    iget-object v13, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v13, :cond_7

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v13, v3

    :cond_7
    iget-object v13, v13, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker6:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    invoke-virtual {v13}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v13

    aput-object v13, v9, v15

    .line 67
    nop

    .line 66
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    .line 75
    .local v9, "numberPickers":Ljava/util/List;
    move-object v13, v9

    check-cast v13, Ljava/lang/Iterable;

    .local v13, "$this$forEachIndexed\\3":Ljava/lang/Iterable;
    const/16 v16, 0x0

    .line 355
    .local v16, "$i$f$forEachIndexed\\3\\75":I
    const/16 v17, 0x0

    .line 356
    .local v17, "index\\3":I
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :goto_1
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_a

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    .local v20, "item\\3":Ljava/lang/Object;
    add-int/lit8 v21, v17, 0x1

    .end local v17    # "index\\3":I
    .local v21, "index\\3":I
    if-gez v17, :cond_8

    invoke-static {}, Lkotlin/collections/CollectionsKt;->throwIndexOverflow()V

    :cond_8
    move/from16 v22, v7

    move-object/from16 v7, v20

    check-cast v7, Landroid/widget/LinearLayout;

    .local v7, "picker\\4":Landroid/widget/LinearLayout;
    .local v17, "index\\4":I
    const/16 v23, 0x0

    .line 76
    .local v23, "$i$a$-forEachIndexed-NewRecipeActivity$onCreate$3\\4\\356\\0":I
    move/from16 v24, v15

    sget v15, Lcom/example/myapplication/R$id;->tv_value:I

    invoke-virtual {v7, v15}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v15

    check-cast v15, Landroid/widget/TextView;

    .line 77
    .local v15, "valueText\\4":Landroid/widget/TextView;
    move/from16 v25, v14

    iget-object v14, v0, Lcom/example/myapplication/NewRecipeActivity;->pumpValues:[I

    invoke-virtual {v15}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v26

    invoke-virtual/range {v26 .. v26}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v26

    invoke-static/range {v26 .. v26}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v26

    if-eqz v26, :cond_9

    invoke-virtual/range {v26 .. v26}, Ljava/lang/Integer;->intValue()I

    move-result v26

    goto :goto_2

    :cond_9
    move/from16 v26, v10

    :goto_2
    aput v26, v14, v17

    .line 78
    nop

    .line 356
    .end local v7    # "picker\\4":Landroid/widget/LinearLayout;
    .end local v15    # "valueText\\4":Landroid/widget/TextView;
    .end local v17    # "index\\4":I
    .end local v23    # "$i$a$-forEachIndexed-NewRecipeActivity$onCreate$3\\4\\356\\0":I
    move/from16 v17, v21

    move/from16 v7, v22

    move/from16 v15, v24

    move/from16 v14, v25

    .end local v20    # "item\\3":Ljava/lang/Object;
    goto :goto_1

    .line 357
    .end local v21    # "index\\3":I
    .local v17, "index\\3":I
    :cond_a
    move/from16 v22, v7

    move/from16 v25, v14

    move/from16 v24, v15

    .line 80
    .end local v13    # "$this$forEachIndexed\\3":Ljava/lang/Iterable;
    .end local v16    # "$i$f$forEachIndexed\\3\\75":I
    .end local v17    # "index\\3":I
    sget v7, Lcom/example/myapplication/R$id;->colorPickerView:I

    invoke-virtual {v0, v7}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Lcom/skydoves/colorpickerview/ColorPickerView;

    .line 81
    .local v7, "colorPickerView":Lcom/skydoves/colorpickerview/ColorPickerView;
    sget v13, Lcom/example/myapplication/R$id;->color_preview:I

    invoke-virtual {v0, v13}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v13

    .line 84
    .local v13, "colorPreview":Landroid/view/View;
    new-instance v14, Landroid/graphics/drawable/LayerDrawable;

    .line 86
    new-array v15, v12, [Landroid/graphics/drawable/Drawable;

    move/from16 v16, v12

    invoke-virtual {v0}, Lcom/example/myapplication/NewRecipeActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    move/from16 v17, v11

    sget v11, Lcom/example/myapplication/R$drawable;->color_circle:I

    invoke-static {v12, v11, v3}, Landroidx/core/content/res/ResourcesCompat;->getDrawable(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v11

    aput-object v11, v15, v10

    .line 88
    nop

    .line 87
    invoke-virtual {v0}, Lcom/example/myapplication/NewRecipeActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    sget v12, Lcom/example/myapplication/R$drawable;->color_circle:I

    invoke-static {v11, v12, v3}, Landroidx/core/content/res/ResourcesCompat;->getDrawable(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v11

    .line 88
    if-eqz v11, :cond_b

    .line 87
    nop

    .line 88
    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v11

    goto :goto_3

    :cond_b
    move-object v11, v3

    :goto_3
    aput-object v11, v15, v17

    .line 86
    nop

    .line 84
    invoke-direct {v14, v15}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 93
    .local v14, "layerDrawable":Landroid/graphics/drawable/LayerDrawable;
    invoke-virtual {v14, v10}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v11

    const/high16 v12, -0x1000000

    if-eqz v11, :cond_c

    invoke-virtual {v11, v12}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 96
    :cond_c
    move/from16 v11, v17

    invoke-virtual {v14, v11}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v15

    const v11, -0xffff01

    if-eqz v15, :cond_d

    invoke-virtual {v15, v11}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 98
    :cond_d
    move-object v15, v14

    check-cast v15, Landroid/graphics/drawable/Drawable;

    invoke-virtual {v13, v15}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 100
    move-object v15, v7

    .local v15, "$this$onCreate_u24lambda_u244\\5":Lcom/skydoves/colorpickerview/ColorPickerView;
    const/16 v18, 0x0

    .line 101
    .local v18, "$i$a$-apply-NewRecipeActivity$onCreate$4\\5\\100\\0":I
    move/from16 v20, v10

    invoke-virtual {v15}, Lcom/skydoves/colorpickerview/ColorPickerView;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    sget v12, Lcom/example/myapplication/R$drawable;->palette:I

    invoke-static {v10, v12, v3}, Landroidx/core/content/res/ResourcesCompat;->getDrawable(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v10

    invoke-virtual {v15, v10}, Lcom/skydoves/colorpickerview/ColorPickerView;->setPaletteDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 102
    move-object v12, v4

    .end local v4    # "saveButton":Lcom/google/android/material/button/MaterialButton;
    .local v12, "saveButton":Lcom/google/android/material/button/MaterialButton;
    const-wide/16 v3, 0x64

    invoke-virtual {v15, v3, v4}, Lcom/skydoves/colorpickerview/ColorPickerView;->setDebounceDuration(J)V

    .line 103
    invoke-virtual {v15, v11}, Lcom/skydoves/colorpickerview/ColorPickerView;->setInitialColor(I)V

    .line 105
    new-instance v3, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda11;

    invoke-direct {v3, v14, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda11;-><init>(Landroid/graphics/drawable/LayerDrawable;Lcom/example/myapplication/NewRecipeActivity;)V

    check-cast v3, Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

    invoke-virtual {v15, v3}, Lcom/skydoves/colorpickerview/ColorPickerView;->setColorListener(Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;)V

    .line 116
    nop

    .line 100
    .end local v15    # "$this$onCreate_u24lambda_u244\\5":Lcom/skydoves/colorpickerview/ColorPickerView;
    .end local v18    # "$i$a$-apply-NewRecipeActivity$onCreate$4\\5\\100\\0":I
    nop

    .line 118
    new-instance v3, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda12;

    invoke-direct {v3, v7}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda12;-><init>(Lcom/skydoves/colorpickerview/ColorPickerView;)V

    invoke-virtual {v7, v3}, Lcom/skydoves/colorpickerview/ColorPickerView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 124
    iget-object v3, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v3, :cond_e

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_e
    iget-object v3, v3, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption1:Landroid/widget/ImageView;

    new-instance v4, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda13;

    invoke-direct {v4, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda13;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    iget-object v3, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v3, :cond_f

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_f
    iget-object v3, v3, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption2:Landroid/widget/ImageView;

    new-instance v4, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda14;

    invoke-direct {v4, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda14;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 132
    iget-object v3, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v3, :cond_10

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_10
    iget-object v3, v3, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption3:Landroid/widget/ImageView;

    new-instance v4, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda15;

    invoke-direct {v4, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda15;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 138
    iget-object v3, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v3, :cond_11

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_11
    iget-object v3, v3, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption1:Landroid/widget/ImageView;

    new-instance v4, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda1;

    invoke-direct {v4, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda1;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 149
    iget-object v3, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v3, :cond_12

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_12
    iget-object v3, v3, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption2:Landroid/widget/ImageView;

    new-instance v4, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda2;

    invoke-direct {v4, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda2;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 160
    iget-object v3, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v3, :cond_13

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_13
    iget-object v3, v3, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption3:Landroid/widget/ImageView;

    new-instance v4, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda3;

    invoke-direct {v4, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda3;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 171
    iget-object v3, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v3, :cond_14

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_14
    iget-object v3, v3, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption4:Landroid/widget/ImageView;

    new-instance v4, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda4;

    invoke-direct {v4, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda4;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 182
    iget-object v3, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v3, :cond_15

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_15
    iget-object v3, v3, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption5:Landroid/widget/ImageView;

    new-instance v4, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda7;

    invoke-direct {v4, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda7;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 193
    iget-object v3, v0, Lcom/example/myapplication/NewRecipeActivity;->binding:Lcom/example/myapplication/databinding/NewRecipeBinding;

    if-nez v3, :cond_16

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_16
    iget-object v2, v3, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption6:Landroid/widget/ImageView;

    new-instance v3, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda8;

    invoke-direct {v3, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda8;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 205
    new-instance v2, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda9;

    invoke-direct {v2, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda9;-><init>(Lcom/example/myapplication/NewRecipeActivity;)V

    invoke-virtual {v12, v2}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 210
    const/16 v2, 0xf

    new-array v2, v2, [Ljava/lang/String;

    const-string v3, "Fruity"

    aput-object v3, v2, v20

    const-string v3, "Sour"

    const/16 v17, 0x1

    aput-object v3, v2, v17

    const-string v3, "Sweet"

    aput-object v3, v2, v16

    const-string v3, "Bitter"

    aput-object v3, v2, v19

    const-string v3, "Spicy"

    aput-object v3, v2, v25

    .line 211
    const-string v3, "Creamy"

    aput-object v3, v2, v24

    .line 210
    nop

    .line 211
    const-string v3, "Tropical"

    aput-object v3, v2, v22

    .line 210
    nop

    .line 211
    const-string v3, "Citrus"

    const/4 v4, 0x7

    aput-object v3, v2, v4

    .line 210
    nop

    .line 211
    const-string v3, "Herbal"

    const/16 v4, 0x8

    aput-object v3, v2, v4

    .line 210
    nop

    .line 211
    const-string v3, "Smooth"

    const/16 v10, 0x9

    aput-object v3, v2, v10

    .line 210
    nop

    .line 212
    const-string v3, "Strong"

    const/16 v10, 0xa

    aput-object v3, v2, v10

    .line 210
    nop

    .line 212
    const-string v3, "Refreshing"

    const/16 v10, 0xb

    aput-object v3, v2, v10

    .line 210
    nop

    .line 212
    const-string v3, "Classic"

    const/16 v10, 0xc

    aput-object v3, v2, v10

    .line 210
    nop

    .line 212
    const-string v3, "Modern"

    const/16 v11, 0xd

    aput-object v3, v2, v11

    .line 210
    nop

    .line 212
    const-string v3, "Exotic"

    const/16 v11, 0xe

    aput-object v3, v2, v11

    .line 210
    nop

    .line 209
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    .line 215
    .local v2, "tagsList":Ljava/util/List;
    sget v3, Lcom/example/myapplication/R$id;->tags_container:I

    invoke-virtual {v0, v3}, Lcom/example/myapplication/NewRecipeActivity;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Lcom/google/android/flexbox/FlexboxLayout;

    .line 216
    .local v3, "tagsContainer":Lcom/google/android/flexbox/FlexboxLayout;
    new-instance v11, Ljava/util/LinkedHashSet;

    invoke-direct {v11}, Ljava/util/LinkedHashSet;-><init>()V

    check-cast v11, Ljava/util/Set;

    .line 218
    .local v11, "selectedTags":Ljava/util/Set;
    move-object v15, v2

    check-cast v15, Ljava/lang/Iterable;

    .local v15, "$this$forEach\\6":Ljava/lang/Iterable;
    const/16 v16, 0x0

    .line 358
    .local v16, "$i$f$forEach\\6\\218":I
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :goto_4
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_17

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v19

    .local v19, "element\\6":Ljava/lang/Object;
    move-object/from16 v4, v19

    check-cast v4, Ljava/lang/String;

    .local v4, "tag\\7":Ljava/lang/String;
    const/16 v22, 0x0

    .line 219
    .local v22, "$i$a$-forEach-NewRecipeActivity$onCreate$16\\7\\358\\0":I
    new-instance v10, Landroid/widget/TextView;

    move-object/from16 v0, p0

    check-cast v0, Landroid/content/Context;

    invoke-direct {v10, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    move-object v0, v10

    .local v0, "$this$onCreate_u24lambda_u2419_u24lambda_u2417\\8":Landroid/widget/TextView;
    const/16 v24, 0x0

    .line 220
    .local v24, "$i$a$-apply-NewRecipeActivity$onCreate$16$chipView$1\\8\\219\\7":I
    move-object/from16 v26, v1

    .end local v1    # "rootLayout":Landroid/widget/LinearLayout;
    .local v26, "rootLayout":Landroid/widget/LinearLayout;
    move-object v1, v4

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 221
    const/high16 v1, 0x41400000    # 12.0f

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 222
    const/high16 v1, -0x1000000

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 223
    sget v1, Lcom/example/myapplication/R$drawable;->tag_chip_background:I

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBackgroundResource(I)V

    .line 224
    move-object/from16 v20, v2

    const/16 v1, 0xc

    const/16 v2, 0x8

    .end local v2    # "tagsList":Ljava/util/List;
    .local v20, "tagsList":Ljava/util/List;
    invoke-virtual {v0, v1, v2, v1, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 225
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setClickable(Z)V

    .line 226
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setFocusable(Z)V

    .line 228
    new-instance v1, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda10;

    invoke-direct {v1, v11, v4, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda10;-><init>(Ljava/util/Set;Ljava/lang/String;Landroid/widget/TextView;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 239
    nop

    .line 219
    .end local v0    # "$this$onCreate_u24lambda_u2419_u24lambda_u2417\\8":Landroid/widget/TextView;
    .end local v24    # "$i$a$-apply-NewRecipeActivity$onCreate$16$chipView$1\\8\\219\\7":I
    nop

    .line 241
    .local v10, "chipView\\7":Landroid/widget/TextView;
    new-instance v0, Lcom/google/android/flexbox/FlexboxLayout$LayoutParams;

    .line 242
    nop

    .line 243
    nop

    .line 241
    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Lcom/google/android/flexbox/FlexboxLayout$LayoutParams;-><init>(II)V

    .line 244
    move-object v1, v0

    .local v1, "$this$onCreate_u24lambda_u2419_u24lambda_u2418\\9":Lcom/google/android/flexbox/FlexboxLayout$LayoutParams;
    const/16 v24, 0x0

    .line 245
    .local v24, "$i$a$-apply-NewRecipeActivity$onCreate$16$params$1\\9\\244\\7":I
    move/from16 v2, v25

    invoke-virtual {v1, v2, v2, v2, v2}, Lcom/google/android/flexbox/FlexboxLayout$LayoutParams;->setMargins(IIII)V

    .line 246
    nop

    .line 244
    .end local v1    # "$this$onCreate_u24lambda_u2419_u24lambda_u2418\\9":Lcom/google/android/flexbox/FlexboxLayout$LayoutParams;
    .end local v24    # "$i$a$-apply-NewRecipeActivity$onCreate$16$params$1\\9\\244\\7":I
    nop

    .line 241
    nop

    .line 248
    .local v0, "params\\7":Lcom/google/android/flexbox/FlexboxLayout$LayoutParams;
    move-object v1, v10

    check-cast v1, Landroid/view/View;

    move-object v2, v0

    check-cast v2, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v3, v1, v2}, Lcom/google/android/flexbox/FlexboxLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 249
    nop

    .line 358
    .end local v0    # "params\\7":Lcom/google/android/flexbox/FlexboxLayout$LayoutParams;
    .end local v4    # "tag\\7":Ljava/lang/String;
    .end local v10    # "chipView\\7":Landroid/widget/TextView;
    .end local v22    # "$i$a$-forEach-NewRecipeActivity$onCreate$16\\7\\358\\0":I
    move-object/from16 v0, p0

    move-object/from16 v2, v20

    move-object/from16 v1, v26

    const/16 v4, 0x8

    const/16 v10, 0xc

    const/16 v25, 0x4

    .end local v19    # "element\\6":Ljava/lang/Object;
    goto :goto_4

    .line 359
    .end local v20    # "tagsList":Ljava/util/List;
    .end local v26    # "rootLayout":Landroid/widget/LinearLayout;
    .local v1, "rootLayout":Landroid/widget/LinearLayout;
    .restart local v2    # "tagsList":Ljava/util/List;
    :cond_17
    move-object/from16 v26, v1

    .line 251
    .end local v1    # "rootLayout":Landroid/widget/LinearLayout;
    .end local v15    # "$this$forEach\\6":Ljava/lang/Iterable;
    .end local v16    # "$i$f$forEach\\6\\218":I
    .restart local v26    # "rootLayout":Landroid/widget/LinearLayout;
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Selected tags: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 252
    return-void
.end method

.method public final setupNumberPicker(Landroid/widget/LinearLayout;)V
    .locals 4
    .param p1, "root"    # Landroid/widget/LinearLayout;

    const-string v0, "root"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 279
    sget v0, Lcom/example/myapplication/R$id;->tv_value:I

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    .line 280
    .local v0, "tvValue":Landroid/widget/TextView;
    sget v1, Lcom/example/myapplication/R$id;->btn_increase:I

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    .line 281
    .local v1, "btnIncrease":Landroid/widget/Button;
    sget v2, Lcom/example/myapplication/R$id;->btn_decrease:I

    invoke-virtual {p1, v2}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    .line 283
    .local v2, "btnDecrease":Landroid/widget/Button;
    new-instance v3, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda5;

    invoke-direct {v3, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda5;-><init>(Landroid/widget/TextView;)V

    invoke-virtual {v1, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 288
    new-instance v3, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda6;

    invoke-direct {v3, v0}, Lcom/example/myapplication/NewRecipeActivity$$ExternalSyntheticLambda6;-><init>(Landroid/widget/TextView;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 292
    return-void
.end method
