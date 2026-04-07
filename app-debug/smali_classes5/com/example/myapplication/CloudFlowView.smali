.class public final Lcom/example/myapplication/CloudFlowView;
.super Landroid/view/View;
.source "loadingDialog.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/example/myapplication/CloudFlowView$FogCloud;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nloadingDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 loadingDialog.kt\ncom/example/myapplication/CloudFlowView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,572:1\n1#2:573\n1872#3,3:574\n1863#3,2:577\n*S KotlinDebug\n*F\n+ 1 loadingDialog.kt\ncom/example/myapplication/CloudFlowView\n*L\n316#1:574,3\n331#1:577,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0008\u0010\u0017\u001a\u00020\u0015H\u0002J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/example/myapplication/CloudFlowView;",
        "Landroid/view/View;",
        "context",
        "Landroid/content/Context;",
        "colors",
        "Lcom/example/myapplication/LoadingColors;",
        "<init>",
        "(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;)V",
        "paint",
        "Landroid/graphics/Paint;",
        "random",
        "Lkotlin/random/Random$Default;",
        "clouds",
        "",
        "Lcom/example/myapplication/CloudFlowView$FogCloud;",
        "animator",
        "Landroid/animation/ValueAnimator;",
        "createCloud",
        "startAtBottom",
        "",
        "startAnimation",
        "",
        "stopAnimation",
        "updateClouds",
        "onDraw",
        "canvas",
        "Landroid/graphics/Canvas;",
        "FogCloud",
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
.field private animator:Landroid/animation/ValueAnimator;

.field private final clouds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/myapplication/CloudFlowView$FogCloud;",
            ">;"
        }
    .end annotation
.end field

.field private final colors:Lcom/example/myapplication/LoadingColors;

.field private final paint:Landroid/graphics/Paint;

.field private final random:Lkotlin/random/Random$Default;


# direct methods
.method public static synthetic $r8$lambda$OYSv_udxlwZP8XcGrI3oq8cHWdc(Lcom/example/myapplication/CloudFlowView;Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/CloudFlowView;->startAnimation$lambda$2$lambda$1(Lcom/example/myapplication/CloudFlowView;Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;)V
    .locals 6
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "colors"    # Lcom/example/myapplication/LoadingColors;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "colors"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 266
    iput-object p2, p0, Lcom/example/myapplication/CloudFlowView;->colors:Lcom/example/myapplication/LoadingColors;

    .line 269
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/example/myapplication/CloudFlowView;->paint:Landroid/graphics/Paint;

    .line 270
    sget-object v0, Lkotlin/random/Random;->Default:Lkotlin/random/Random$Default;

    iput-object v0, p0, Lcom/example/myapplication/CloudFlowView;->random:Lkotlin/random/Random$Default;

    .line 271
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v0, Ljava/util/List;

    iput-object v0, p0, Lcom/example/myapplication/CloudFlowView;->clouds:Ljava/util/List;

    .line 284
    nop

    .line 285
    const/4 v0, 0x0

    :goto_0
    const/4 v2, 0x5

    if-ge v0, v2, :cond_0

    move v2, v0

    .line 573
    .local v2, "it\\1":I
    const/4 v3, 0x0

    .line 285
    .local v3, "$i$a$-repeat-CloudFlowView$1\\1\\285\\0":I
    iget-object v4, p0, Lcom/example/myapplication/CloudFlowView;->clouds:Ljava/util/List;

    invoke-direct {p0, v1}, Lcom/example/myapplication/CloudFlowView;->createCloud(Z)Lcom/example/myapplication/CloudFlowView$FogCloud;

    move-result-object v5

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .end local v2    # "it\\1":I
    .end local v3    # "$i$a$-repeat-CloudFlowView$1\\1\\285\\0":I
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 286
    :cond_0
    nop

    .line 264
    return-void
.end method

.method private final createCloud(Z)Lcom/example/myapplication/CloudFlowView$FogCloud;
    .locals 11
    .param p1, "startAtBottom"    # Z

    .line 291
    invoke-virtual {p0}, Lcom/example/myapplication/CloudFlowView;->getWidth()I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    iget-object v2, p0, Lcom/example/myapplication/CloudFlowView;->random:Lkotlin/random/Random$Default;

    const/16 v3, -0x32

    const/16 v4, 0x32

    invoke-virtual {v2, v3, v4}, Lkotlin/random/Random$Default;->nextInt(II)I

    move-result v2

    int-to-float v2, v2

    add-float v4, v0, v2

    .line 292
    .local v4, "centerX":F
    invoke-virtual {p0}, Lcom/example/myapplication/CloudFlowView;->getHeight()I

    move-result v0

    int-to-float v0, v0

    div-float/2addr v0, v1

    .line 293
    .local v0, "y":F
    iget-object v1, p0, Lcom/example/myapplication/CloudFlowView;->random:Lkotlin/random/Random$Default;

    invoke-virtual {v1}, Lkotlin/random/Random$Default;->nextFloat()F

    move-result v1

    const v2, 0x3e99999a    # 0.3f

    mul-float/2addr v1, v2

    const v2, 0x3e4ccccd    # 0.2f

    add-float v8, v1, v2

    .line 294
    .local v8, "speed":F
    iget-object v1, p0, Lcom/example/myapplication/CloudFlowView;->random:Lkotlin/random/Random$Default;

    const/16 v2, 0x28

    const/16 v3, 0x5a

    invoke-virtual {v1, v2, v3}, Lkotlin/random/Random$Default;->nextInt(II)I

    move-result v9

    .line 295
    .local v9, "alpha":I
    iget-object v1, p0, Lcom/example/myapplication/CloudFlowView;->random:Lkotlin/random/Random$Default;

    invoke-virtual {v1}, Lkotlin/random/Random$Default;->nextFloat()F

    move-result v1

    const/4 v2, 0x2

    int-to-float v2, v2

    mul-float/2addr v1, v2

    const v2, 0x40490fdb    # (float)Math.PI

    mul-float v10, v1, v2

    .line 296
    .local v10, "phase":F
    new-instance v3, Lcom/example/myapplication/CloudFlowView$FogCloud;

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/example/myapplication/CloudFlowView;->getHeight()I

    move-result v1

    int-to-float v1, v1

    move v5, v1

    goto :goto_0

    :cond_0
    move v5, v0

    :goto_0
    invoke-virtual {p0}, Lcom/example/myapplication/CloudFlowView;->getWidth()I

    move-result v1

    int-to-float v6, v1

    invoke-virtual {p0}, Lcom/example/myapplication/CloudFlowView;->getHeight()I

    move-result v1

    int-to-float v7, v1

    invoke-direct/range {v3 .. v10}, Lcom/example/myapplication/CloudFlowView$FogCloud;-><init>(FFFFFIF)V

    return-object v3
.end method

.method private static final startAnimation$lambda$2$lambda$1(Lcom/example/myapplication/CloudFlowView;Landroid/animation/ValueAnimator;)V
    .locals 1
    .param p0, "this$0"    # Lcom/example/myapplication/CloudFlowView;
    .param p1, "it"    # Landroid/animation/ValueAnimator;

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 304
    invoke-direct {p0}, Lcom/example/myapplication/CloudFlowView;->updateClouds()V

    .line 305
    invoke-virtual {p0}, Lcom/example/myapplication/CloudFlowView;->invalidate()V

    .line 306
    return-void
.end method

.method private final updateClouds()V
    .locals 12

    .line 316
    iget-object v0, p0, Lcom/example/myapplication/CloudFlowView;->clouds:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$forEachIndexed\\1":Ljava/lang/Iterable;
    const/4 v1, 0x0

    .line 574
    .local v1, "$i$f$forEachIndexed\\1\\316":I
    const/4 v2, 0x0

    .line 575
    .local v2, "index\\1":I
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .local v4, "item\\1":Ljava/lang/Object;
    add-int/lit8 v5, v2, 0x1

    .end local v2    # "index\\1":I
    .local v5, "index\\1":I
    if-gez v2, :cond_0

    invoke-static {}, Lkotlin/collections/CollectionsKt;->throwIndexOverflow()V

    :cond_0
    move-object v6, v4

    check-cast v6, Lcom/example/myapplication/CloudFlowView$FogCloud;

    .local v2, "index\\2":I
    .local v6, "cloud\\2":Lcom/example/myapplication/CloudFlowView$FogCloud;
    const/4 v7, 0x0

    .line 317
    .local v7, "$i$a$-forEachIndexed-CloudFlowView$updateClouds$1\\2\\575\\0":I
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getY()F

    move-result v8

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getSpeed()F

    move-result v9

    sub-float/2addr v8, v9

    invoke-virtual {v6, v8}, Lcom/example/myapplication/CloudFlowView$FogCloud;->setY(F)V

    .line 318
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getCenterX()F

    move-result v8

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getPhase()F

    move-result v9

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getY()F

    move-result v10

    const v11, 0x3ca3d70a    # 0.02f

    mul-float/2addr v10, v11

    add-float/2addr v9, v10

    float-to-double v9, v9

    invoke-static {v9, v10}, Ljava/lang/Math;->sin(D)D

    move-result-wide v9

    double-to-float v9, v9

    const/high16 v10, 0x3f000000    # 0.5f

    mul-float/2addr v9, v10

    add-float/2addr v8, v9

    invoke-virtual {v6, v8}, Lcom/example/myapplication/CloudFlowView$FogCloud;->setCenterX(F)V

    .line 319
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getY()F

    move-result v8

    invoke-virtual {p0}, Lcom/example/myapplication/CloudFlowView;->getHeight()I

    move-result v9

    int-to-float v9, v9

    div-float/2addr v8, v9

    const/high16 v9, 0x3f800000    # 1.0f

    sub-float/2addr v9, v8

    const/16 v8, 0x5a

    int-to-float v10, v8

    mul-float/2addr v9, v10

    float-to-int v9, v9

    const/4 v10, 0x0

    invoke-static {v9, v10, v8}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v8

    invoke-virtual {v6, v8}, Lcom/example/myapplication/CloudFlowView$FogCloud;->setAlpha(I)V

    .line 321
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getY()F

    move-result v8

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getHeight()F

    move-result v9

    add-float/2addr v8, v9

    const/4 v9, 0x0

    cmpg-float v8, v8, v9

    if-gez v8, :cond_1

    .line 322
    iget-object v8, p0, Lcom/example/myapplication/CloudFlowView;->clouds:Ljava/util/List;

    const/4 v9, 0x1

    invoke-direct {p0, v9}, Lcom/example/myapplication/CloudFlowView;->createCloud(Z)Lcom/example/myapplication/CloudFlowView$FogCloud;

    move-result-object v9

    invoke-interface {v8, v2, v9}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 323
    iget-object v8, p0, Lcom/example/myapplication/CloudFlowView;->clouds:Ljava/util/List;

    invoke-interface {v8, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/example/myapplication/CloudFlowView$FogCloud;

    invoke-virtual {p0}, Lcom/example/myapplication/CloudFlowView;->getHeight()I

    move-result v9

    int-to-float v9, v9

    const/high16 v10, 0x40000000    # 2.0f

    div-float/2addr v9, v10

    invoke-virtual {v8, v9}, Lcom/example/myapplication/CloudFlowView$FogCloud;->setY(F)V

    .line 324
    iget-object v8, p0, Lcom/example/myapplication/CloudFlowView;->clouds:Ljava/util/List;

    invoke-interface {v8, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/example/myapplication/CloudFlowView$FogCloud;

    invoke-virtual {p0}, Lcom/example/myapplication/CloudFlowView;->getWidth()I

    move-result v9

    int-to-float v9, v9

    div-float/2addr v9, v10

    invoke-virtual {v8, v9}, Lcom/example/myapplication/CloudFlowView$FogCloud;->setCenterX(F)V

    .line 326
    :cond_1
    nop

    .line 575
    .end local v2    # "index\\2":I
    .end local v6    # "cloud\\2":Lcom/example/myapplication/CloudFlowView$FogCloud;
    .end local v7    # "$i$a$-forEachIndexed-CloudFlowView$updateClouds$1\\2\\575\\0":I
    move v2, v5

    .end local v4    # "item\\1":Ljava/lang/Object;
    goto/16 :goto_0

    .line 576
    .end local v5    # "index\\1":I
    .local v2, "index\\1":I
    :cond_2
    nop

    .line 327
    .end local v0    # "$this$forEachIndexed\\1":Ljava/lang/Iterable;
    .end local v1    # "$i$f$forEachIndexed\\1\\316":I
    .end local v2    # "index\\1":I
    return-void
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 19
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "canvas"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 330
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 331
    iget-object v2, v0, Lcom/example/myapplication/CloudFlowView;->clouds:Ljava/util/List;

    check-cast v2, Ljava/lang/Iterable;

    .local v2, "$this$forEach\\1":Ljava/lang/Iterable;
    const/4 v3, 0x0

    .line 577
    .local v3, "$i$f$forEach\\1\\331":I
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .local v5, "element\\1":Ljava/lang/Object;
    move-object v6, v5

    check-cast v6, Lcom/example/myapplication/CloudFlowView$FogCloud;

    .local v6, "cloud\\2":Lcom/example/myapplication/CloudFlowView$FogCloud;
    const/4 v7, 0x0

    .line 332
    .local v7, "$i$a$-forEach-CloudFlowView$onDraw$1\\2\\577\\0":I
    iget-object v8, v0, Lcom/example/myapplication/CloudFlowView;->paint:Landroid/graphics/Paint;

    new-instance v9, Landroid/graphics/LinearGradient;

    .line 333
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getCenterX()F

    move-result v10

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getWidth()F

    move-result v11

    const/4 v12, 0x2

    int-to-float v12, v12

    div-float/2addr v11, v12

    sub-float/2addr v10, v11

    .line 334
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getY()F

    move-result v11

    .line 335
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getCenterX()F

    move-result v13

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getWidth()F

    move-result v14

    div-float/2addr v14, v12

    add-float/2addr v13, v14

    .line 336
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getY()F

    move-result v14

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getHeight()F

    move-result v15

    add-float/2addr v14, v15

    .line 337
    iget-object v15, v0, Lcom/example/myapplication/CloudFlowView;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v15}, Lcom/example/myapplication/LoadingColors;->getSecondaryCloud()I

    move-result v15

    .line 338
    move-object/from16 v17, v2

    .end local v2    # "$this$forEach\\1":Ljava/lang/Iterable;
    .local v17, "$this$forEach\\1":Ljava/lang/Iterable;
    iget-object v2, v0, Lcom/example/myapplication/CloudFlowView;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v2}, Lcom/example/myapplication/LoadingColors;->getMainCloud()I

    move-result v2

    .line 339
    sget-object v16, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 332
    move/from16 v18, v15

    move v15, v2

    move v2, v12

    move v12, v13

    move v13, v14

    move/from16 v14, v18

    invoke-direct/range {v9 .. v16}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    check-cast v9, Landroid/graphics/Shader;

    invoke-virtual {v8, v9}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 341
    iget-object v8, v0, Lcom/example/myapplication/CloudFlowView;->paint:Landroid/graphics/Paint;

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getAlpha()I

    move-result v9

    invoke-virtual {v8, v9}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 343
    new-instance v8, Landroid/graphics/Path;

    invoke-direct {v8}, Landroid/graphics/Path;-><init>()V

    .line 344
    .local v8, "path\\2":Landroid/graphics/Path;
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getCenterX()F

    move-result v9

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getWidth()F

    move-result v10

    div-float/2addr v10, v2

    sub-float/2addr v9, v10

    .line 345
    .local v9, "left\\2":F
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getCenterX()F

    move-result v10

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getWidth()F

    move-result v11

    div-float/2addr v11, v2

    add-float/2addr v10, v11

    .line 346
    .local v10, "right\\2":F
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getY()F

    move-result v2

    .line 347
    .local v2, "top\\2":F
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getY()F

    move-result v11

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getHeight()F

    move-result v12

    add-float/2addr v11, v12

    .line 350
    .local v11, "bottom\\2":F
    invoke-virtual {v8, v9, v11}, Landroid/graphics/Path;->moveTo(FF)V

    .line 351
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getWidth()F

    move-result v12

    const v13, 0x3e4ccccd    # 0.2f

    mul-float/2addr v12, v13

    add-float/2addr v12, v9

    invoke-virtual {v8, v12, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 352
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getCenterX()F

    move-result v12

    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getHeight()F

    move-result v14

    const v15, 0x3dcccccd    # 0.1f

    mul-float/2addr v14, v15

    add-float/2addr v14, v2

    invoke-virtual {v8, v12, v14}, Landroid/graphics/Path;->lineTo(FF)V

    .line 353
    invoke-virtual {v6}, Lcom/example/myapplication/CloudFlowView$FogCloud;->getWidth()F

    move-result v12

    mul-float/2addr v12, v13

    sub-float v12, v10, v12

    invoke-virtual {v8, v12, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 354
    invoke-virtual {v8, v10, v11}, Landroid/graphics/Path;->lineTo(FF)V

    .line 357
    invoke-virtual {v8}, Landroid/graphics/Path;->close()V

    .line 358
    iget-object v12, v0, Lcom/example/myapplication/CloudFlowView;->paint:Landroid/graphics/Paint;

    invoke-virtual {v1, v8, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 359
    nop

    .line 577
    .end local v2    # "top\\2":F
    .end local v6    # "cloud\\2":Lcom/example/myapplication/CloudFlowView$FogCloud;
    .end local v7    # "$i$a$-forEach-CloudFlowView$onDraw$1\\2\\577\\0":I
    .end local v8    # "path\\2":Landroid/graphics/Path;
    .end local v9    # "left\\2":F
    .end local v10    # "right\\2":F
    .end local v11    # "bottom\\2":F
    move-object/from16 v2, v17

    .end local v5    # "element\\1":Ljava/lang/Object;
    goto/16 :goto_0

    .line 578
    .end local v17    # "$this$forEach\\1":Ljava/lang/Iterable;
    .local v2, "$this$forEach\\1":Ljava/lang/Iterable;
    :cond_0
    move-object/from16 v17, v2

    .line 360
    .end local v2    # "$this$forEach\\1":Ljava/lang/Iterable;
    .end local v3    # "$i$f$forEach\\1\\331":I
    iget-object v2, v0, Lcom/example/myapplication/CloudFlowView;->paint:Landroid/graphics/Paint;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 361
    return-void
.end method

.method public final startAnimation()V
    .locals 5

    .line 300
    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    move-object v1, v0

    .local v1, "$this$startAnimation_u24lambda_u242\\1":Landroid/animation/ValueAnimator;
    const/4 v2, 0x0

    .line 301
    .local v2, "$i$a$-apply-CloudFlowView$startAnimation$1\\1\\300\\0":I
    const-wide/16 v3, 0x10

    invoke-virtual {v1, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 302
    const/4 v3, -0x1

    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 303
    new-instance v3, Lcom/example/myapplication/CloudFlowView$$ExternalSyntheticLambda0;

    invoke-direct {v3, p0}, Lcom/example/myapplication/CloudFlowView$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/CloudFlowView;)V

    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 307
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 308
    nop

    .line 300
    .end local v1    # "$this$startAnimation_u24lambda_u242\\1":Landroid/animation/ValueAnimator;
    .end local v2    # "$i$a$-apply-CloudFlowView$startAnimation$1\\1\\300\\0":I
    iput-object v0, p0, Lcom/example/myapplication/CloudFlowView;->animator:Landroid/animation/ValueAnimator;

    .line 309
    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final stopAnimation()V
    .locals 1

    .line 312
    iget-object v0, p0, Lcom/example/myapplication/CloudFlowView;->animator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 313
    :cond_0
    return-void
.end method
