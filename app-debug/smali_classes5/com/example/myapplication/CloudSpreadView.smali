.class public final Lcom/example/myapplication/CloudSpreadView;
.super Landroid/view/View;
.source "loadingDialog.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011JP\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001eH\u0002JH\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"
    }
    d2 = {
        "Lcom/example/myapplication/CloudSpreadView;",
        "Landroid/view/View;",
        "context",
        "Landroid/content/Context;",
        "colors",
        "Lcom/example/myapplication/LoadingColors;",
        "<init>",
        "(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;)V",
        "paint",
        "Landroid/graphics/Paint;",
        "animationProgress",
        "",
        "random",
        "Lkotlin/random/Random$Default;",
        "animator",
        "Landroid/animation/ValueAnimator;",
        "startAnimation",
        "",
        "stopAnimation",
        "getTopLinePoints",
        "",
        "Landroid/graphics/PointF;",
        "centerX",
        "centerY",
        "width",
        "topHeight",
        "waveCount",
        "waveAmp",
        "falloff",
        "steps",
        "",
        "createCloudPath",
        "Landroid/graphics/Path;",
        "bottomHeight",
        "onDraw",
        "canvas",
        "Landroid/graphics/Canvas;",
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
.field private animationProgress:F

.field private animator:Landroid/animation/ValueAnimator;

.field private final colors:Lcom/example/myapplication/LoadingColors;

.field private final paint:Landroid/graphics/Paint;

.field private final random:Lkotlin/random/Random$Default;


# direct methods
.method public static synthetic $r8$lambda$nqfl0xn-IQUm_yM_jH-J_qiIZhQ(Lcom/example/myapplication/CloudSpreadView;Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/CloudSpreadView;->startAnimation$lambda$1$lambda$0(Lcom/example/myapplication/CloudSpreadView;Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "colors"    # Lcom/example/myapplication/LoadingColors;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "colors"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 372
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 371
    iput-object p2, p0, Lcom/example/myapplication/CloudSpreadView;->colors:Lcom/example/myapplication/LoadingColors;

    .line 374
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    .line 376
    sget-object v0, Lkotlin/random/Random;->Default:Lkotlin/random/Random$Default;

    iput-object v0, p0, Lcom/example/myapplication/CloudSpreadView;->random:Lkotlin/random/Random$Default;

    .line 369
    return-void
.end method

.method private final createCloudPath(FFFFFFFF)Landroid/graphics/Path;
    .locals 21
    .param p1, "centerX"    # F
    .param p2, "centerY"    # F
    .param p3, "width"    # F
    .param p4, "topHeight"    # F
    .param p5, "bottomHeight"    # F
    .param p6, "waveCount"    # F
    .param p7, "waveAmp"    # F
    .param p8, "falloff"    # F

    .line 451
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 454
    .local v0, "path":Landroid/graphics/Path;
    const/16 v10, 0x80

    const/4 v11, 0x0

    const/4 v9, 0x0

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p6

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-static/range {v1 .. v11}, Lcom/example/myapplication/CloudSpreadView;->getTopLinePoints$default(Lcom/example/myapplication/CloudSpreadView;FFFFFFFIILjava/lang/Object;)Ljava/util/List;

    move-result-object v9

    .line 457
    .local v9, "topPoints":Ljava/util/List;
    const/4 v1, 0x0

    invoke-interface {v9, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/PointF;

    iget v2, v2, Landroid/graphics/PointF;->x:F

    invoke-interface {v9, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/PointF;

    iget v1, v1, Landroid/graphics/PointF;->y:F

    invoke-virtual {v0, v2, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 458
    const/4 v1, 0x1

    .local v1, "i":I
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v2

    :goto_0
    if-ge v1, v2, :cond_0

    .line 459
    invoke-interface {v9, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/graphics/PointF;

    iget v3, v3, Landroid/graphics/PointF;->x:F

    invoke-interface {v9, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/PointF;

    iget v4, v4, Landroid/graphics/PointF;->y:F

    invoke-virtual {v0, v3, v4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 458
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 463
    .end local v1    # "i":I
    :cond_0
    const/16 v19, 0x80

    const/16 v20, 0x0

    const/16 v18, 0x0

    move-object/from16 v10, p0

    move/from16 v11, p1

    move/from16 v12, p2

    move/from16 v13, p3

    move/from16 v14, p5

    move/from16 v15, p6

    move/from16 v16, p7

    move/from16 v17, p8

    invoke-static/range {v10 .. v20}, Lcom/example/myapplication/CloudSpreadView;->getTopLinePoints$default(Lcom/example/myapplication/CloudSpreadView;FFFFFFFIILjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 466
    .local v1, "bottomPoints":Ljava/util/List;
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    .local v2, "i":I
    :goto_1
    const/4 v3, -0x1

    if-ge v3, v2, :cond_1

    .line 467
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/graphics/PointF;

    iget v3, v3, Landroid/graphics/PointF;->x:F

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/PointF;

    iget v4, v4, Landroid/graphics/PointF;->y:F

    invoke-virtual {v0, v3, v4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 466
    add-int/lit8 v2, v2, -0x1

    goto :goto_1

    .line 471
    .end local v2    # "i":I
    :cond_1
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 473
    return-object v0
.end method

.method private final getTopLinePoints(FFFFFFFI)Ljava/util/List;
    .locals 11
    .param p1, "centerX"    # F
    .param p2, "centerY"    # F
    .param p3, "width"    # F
    .param p4, "topHeight"    # F
    .param p5, "waveCount"    # F
    .param p6, "waveAmp"    # F
    .param p7, "falloff"    # F
    .param p8, "steps"    # I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FFFFFFFI)",
            "Ljava/util/List<",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation

    .line 407
    move/from16 v0, p8

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    check-cast v1, Ljava/util/List;

    .line 408
    .local v1, "points":Ljava/util/List;
    const/high16 v2, 0x42c80000    # 100.0f

    .line 410
    .local v2, "dynamicHeight":F
    const/4 v3, 0x0

    .local v3, "i":I
    if-gt v3, v0, :cond_3

    .line 411
    :goto_0
    int-to-float v4, v3

    int-to-float v5, v0

    div-float/2addr v4, v5

    .line 414
    .local v4, "progress":F
    nop

    .line 415
    cmpg-float v5, v4, p7

    if-gez v5, :cond_0

    div-float v5, v4, p7

    goto :goto_1

    .line 416
    :cond_0
    const/4 v5, 0x1

    int-to-float v5, v5

    sub-float v6, v5, p7

    cmpl-float v6, v4, v6

    if-lez v6, :cond_1

    sub-float/2addr v5, v4

    div-float v5, v5, p7

    goto :goto_1

    .line 417
    :cond_1
    const/high16 v5, 0x3f800000    # 1.0f

    .line 414
    :goto_1
    nop

    .line 421
    .local v5, "amplitudeFactor":F
    mul-float v6, v4, p5

    const v7, 0x40490fdb    # (float)Math.PI

    mul-float/2addr v6, v7

    float-to-double v6, v6

    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v6

    double-to-float v6, v6

    mul-float v6, v6, p6

    mul-float/2addr v6, v5

    const/high16 v7, 0x40200000    # 2.5f

    div-float v7, p4, v7

    mul-float/2addr v6, v7

    .line 424
    .local v6, "waveOffset":F
    const/high16 v7, 0x42c80000    # 100.0f

    sub-float v7, p4, v7

    int-to-float v8, v0

    const/high16 v9, 0x40000000    # 2.0f

    div-float/2addr v8, v9

    div-float/2addr v7, v8

    .line 425
    .local v7, "heightDiff":F
    div-int/lit8 v8, v0, 0x2

    if-ge v3, v8, :cond_2

    .line 426
    add-float v8, v2, v7

    goto :goto_2

    .line 428
    :cond_2
    sub-float v8, v2, v7

    .line 425
    :goto_2
    move v2, v8

    .line 431
    const/4 v8, 0x2

    int-to-float v8, v8

    div-float v9, p3, v8

    sub-float v9, p1, v9

    mul-float v10, v4, p3

    add-float/2addr v9, v10

    .line 432
    .local v9, "x":F
    div-float v8, v2, v8

    sub-float v8, p2, v8

    add-float/2addr v8, v6

    .line 434
    .local v8, "y":F
    new-instance v10, Landroid/graphics/PointF;

    invoke-direct {v10, v9, v8}, Landroid/graphics/PointF;-><init>(FF)V

    invoke-interface {v1, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 410
    .end local v4    # "progress":F
    .end local v5    # "amplitudeFactor":F
    .end local v6    # "waveOffset":F
    .end local v7    # "heightDiff":F
    .end local v8    # "y":F
    .end local v9    # "x":F
    if-eq v3, v0, :cond_3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 437
    .end local v3    # "i":I
    :cond_3
    return-object v1
.end method

.method static synthetic getTopLinePoints$default(Lcom/example/myapplication/CloudSpreadView;FFFFFFFIILjava/lang/Object;)Ljava/util/List;
    .locals 10

    .line 397
    move/from16 v0, p9

    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_0

    .line 405
    const/16 v0, 0x12c

    move v9, v0

    goto :goto_0

    .line 397
    :cond_0
    move/from16 v9, p8

    :goto_0
    move-object v1, p0

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    move v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    invoke-direct/range {v1 .. v9}, Lcom/example/myapplication/CloudSpreadView;->getTopLinePoints(FFFFFFFI)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private static final startAnimation$lambda$1$lambda$0(Lcom/example/myapplication/CloudSpreadView;Landroid/animation/ValueAnimator;)V
    .locals 2
    .param p0, "this$0"    # Lcom/example/myapplication/CloudSpreadView;
    .param p1, "it"    # Landroid/animation/ValueAnimator;

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 386
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type kotlin.Float"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    iput v0, p0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    .line 387
    invoke-virtual {p0}, Lcom/example/myapplication/CloudSpreadView;->invalidate()V

    .line 388
    return-void
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 26
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    move-object/from16 v0, p0

    move-object/from16 v9, p1

    const-string v1, "canvas"

    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 477
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 479
    invoke-virtual {v0}, Lcom/example/myapplication/CloudSpreadView;->getWidth()I

    move-result v1

    int-to-float v1, v1

    const/high16 v2, 0x40000000    # 2.0f

    div-float/2addr v1, v2

    .line 480
    .local v1, "centerX":F
    invoke-virtual {v0}, Lcom/example/myapplication/CloudSpreadView;->getHeight()I

    move-result v3

    int-to-float v3, v3

    div-float v10, v3, v2

    .line 481
    .local v10, "centerY":F
    invoke-virtual {v0}, Lcom/example/myapplication/CloudSpreadView;->getWidth()I

    move-result v2

    int-to-float v11, v2

    .line 483
    .local v11, "screenWidth":F
    const/16 v2, 0xff

    int-to-float v3, v2

    const/4 v4, 0x1

    int-to-float v4, v4

    iget v5, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    sub-float/2addr v4, v5

    mul-float/2addr v3, v4

    float-to-int v3, v3

    const/4 v4, 0x0

    invoke-static {v3, v4, v2}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v12

    .line 485
    .local v12, "opacity":I
    iget-object v2, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    invoke-virtual {v2, v12}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 488
    iget-object v2, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    iget-object v3, v0, Lcom/example/myapplication/CloudSpreadView;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v3}, Lcom/example/myapplication/LoadingColors;->getMainCloud()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 489
    const v2, 0x3f28f5c3    # 0.66f

    mul-float/2addr v2, v11

    iget v3, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float/2addr v3, v2

    .line 490
    .local v3, "mainCloudWidth":F
    nop

    .line 491
    nop

    .line 492
    const/high16 v2, 0x42480000    # 50.0f

    sub-float v2, v10, v2

    .line 493
    nop

    .line 494
    const/high16 v4, 0x435c0000    # 220.0f

    iget v5, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float/2addr v4, v5

    .line 495
    iget v5, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    const/high16 v13, 0x42b40000    # 90.0f

    mul-float/2addr v5, v13

    .line 496
    nop

    .line 497
    nop

    .line 498
    nop

    .line 490
    const/high16 v6, 0x40a00000    # 5.0f

    const v7, 0x3f19999a    # 0.6f

    const v8, 0x3f4ccccd    # 0.8f

    invoke-direct/range {v0 .. v8}, Lcom/example/myapplication/CloudSpreadView;->createCloudPath(FFFFFFFF)Landroid/graphics/Path;

    move-result-object v14

    .line 500
    move v15, v1

    move/from16 v16, v3

    .end local v1    # "centerX":F
    .end local v3    # "mainCloudWidth":F
    .local v14, "mainCloudPath":Landroid/graphics/Path;
    .local v15, "centerX":F
    .local v16, "mainCloudWidth":F
    iget-object v1, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    invoke-virtual {v9, v14, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 503
    iget-object v1, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    iget-object v2, v0, Lcom/example/myapplication/CloudSpreadView;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v2}, Lcom/example/myapplication/LoadingColors;->getSecondaryCloud()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 504
    const v1, 0x3f333333    # 0.7f

    mul-float/2addr v1, v11

    iget v2, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float v3, v1, v2

    .line 505
    .local v3, "leftCloudWidth":F
    nop

    .line 506
    const/high16 v17, 0x42c80000    # 100.0f

    sub-float v1, v15, v17

    .line 507
    const/high16 v18, 0x42f00000    # 120.0f

    add-float v2, v10, v18

    .line 508
    nop

    .line 509
    iget v4, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    const/high16 v19, 0x43160000    # 150.0f

    mul-float v4, v4, v19

    .line 510
    iget v5, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float/2addr v5, v13

    .line 511
    nop

    .line 512
    nop

    .line 513
    nop

    .line 505
    const v8, 0x3f451eb8    # 0.77f

    invoke-direct/range {v0 .. v8}, Lcom/example/myapplication/CloudSpreadView;->createCloudPath(FFFFFFFF)Landroid/graphics/Path;

    move-result-object v1

    .line 515
    move/from16 v20, v3

    .end local v3    # "leftCloudWidth":F
    .local v1, "leftCloudPath":Landroid/graphics/Path;
    .local v20, "leftCloudWidth":F
    iget-object v2, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    invoke-virtual {v9, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 519
    iget-object v2, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    iget-object v3, v0, Lcom/example/myapplication/CloudSpreadView;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v3}, Lcom/example/myapplication/LoadingColors;->getAccent()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 522
    const/high16 v2, 0x3f000000    # 0.5f

    mul-float/2addr v2, v11

    iget v3, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float/2addr v3, v2

    .line 523
    .local v3, "rightCloudWidth":F
    nop

    .line 524
    move-object v2, v1

    .end local v1    # "leftCloudPath":Landroid/graphics/Path;
    .local v2, "leftCloudPath":Landroid/graphics/Path;
    add-float v1, v15, v17

    .line 525
    move-object v4, v2

    .end local v2    # "leftCloudPath":Landroid/graphics/Path;
    .local v4, "leftCloudPath":Landroid/graphics/Path;
    sub-float v2, v10, v18

    .line 526
    nop

    .line 527
    iget v5, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float/2addr v5, v13

    .line 528
    iget v6, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float v6, v6, v19

    .line 529
    nop

    .line 530
    nop

    .line 531
    nop

    .line 523
    move-object v7, v4

    move v4, v5

    move v5, v6

    .end local v4    # "leftCloudPath":Landroid/graphics/Path;
    .local v7, "leftCloudPath":Landroid/graphics/Path;
    const/high16 v6, 0x40a00000    # 5.0f

    move-object v8, v7

    .end local v7    # "leftCloudPath":Landroid/graphics/Path;
    .local v8, "leftCloudPath":Landroid/graphics/Path;
    const v7, 0x3f19999a    # 0.6f

    move-object v13, v8

    .end local v8    # "leftCloudPath":Landroid/graphics/Path;
    .local v13, "leftCloudPath":Landroid/graphics/Path;
    const v8, 0x3f19999a    # 0.6f

    invoke-direct/range {v0 .. v8}, Lcom/example/myapplication/CloudSpreadView;->createCloudPath(FFFFFFFF)Landroid/graphics/Path;

    move-result-object v1

    .line 533
    move/from16 v19, v3

    .end local v3    # "rightCloudWidth":F
    .local v1, "rightCloudPath":Landroid/graphics/Path;
    .local v19, "rightCloudWidth":F
    iget-object v2, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    invoke-virtual {v9, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 536
    iget-object v2, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    iget-object v3, v0, Lcom/example/myapplication/CloudSpreadView;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v3}, Lcom/example/myapplication/LoadingColors;->getAccent()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 539
    const v2, 0x3f4ccccd    # 0.8f

    mul-float/2addr v2, v11

    iget v3, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float/2addr v3, v2

    .line 540
    .local v3, "bottomLeftWidth":F
    nop

    .line 541
    const/high16 v21, 0x430c0000    # 140.0f

    move-object v2, v1

    .end local v1    # "rightCloudPath":Landroid/graphics/Path;
    .local v2, "rightCloudPath":Landroid/graphics/Path;
    sub-float v1, v15, v21

    .line 542
    move-object v4, v2

    .end local v2    # "rightCloudPath":Landroid/graphics/Path;
    .local v4, "rightCloudPath":Landroid/graphics/Path;
    add-float v2, v10, v17

    .line 543
    nop

    .line 544
    iget v5, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    const/high16 v22, 0x42960000    # 75.0f

    mul-float v5, v5, v22

    .line 545
    iget v6, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float v6, v6, v18

    .line 546
    nop

    .line 547
    nop

    .line 548
    nop

    .line 540
    move-object v7, v4

    move v4, v5

    move v5, v6

    .end local v4    # "rightCloudPath":Landroid/graphics/Path;
    .local v7, "rightCloudPath":Landroid/graphics/Path;
    const/high16 v6, 0x40a00000    # 5.0f

    move-object v8, v7

    .end local v7    # "rightCloudPath":Landroid/graphics/Path;
    .local v8, "rightCloudPath":Landroid/graphics/Path;
    const v7, 0x3f19999a    # 0.6f

    move-object/from16 v23, v8

    .end local v8    # "rightCloudPath":Landroid/graphics/Path;
    .local v23, "rightCloudPath":Landroid/graphics/Path;
    const v8, 0x3f333333    # 0.7f

    invoke-direct/range {v0 .. v8}, Lcom/example/myapplication/CloudSpreadView;->createCloudPath(FFFFFFFF)Landroid/graphics/Path;

    move-result-object v1

    .line 550
    move/from16 v24, v3

    .end local v3    # "bottomLeftWidth":F
    .local v1, "bottomLeftPath":Landroid/graphics/Path;
    .local v24, "bottomLeftWidth":F
    iget-object v2, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    invoke-virtual {v9, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 552
    iget-object v2, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    iget-object v3, v0, Lcom/example/myapplication/CloudSpreadView;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v3}, Lcom/example/myapplication/LoadingColors;->getSecondaryCloud()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 555
    const v2, 0x3f19999a    # 0.6f

    mul-float/2addr v2, v11

    iget v3, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float/2addr v3, v2

    .line 556
    .local v3, "bottomRightWidth":F
    nop

    .line 557
    add-float v2, v15, v21

    .line 558
    add-float v17, v10, v17

    .line 559
    nop

    .line 560
    iget v4, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float v4, v4, v22

    .line 561
    iget v5, v0, Lcom/example/myapplication/CloudSpreadView;->animationProgress:F

    mul-float v5, v5, v18

    .line 562
    nop

    .line 563
    nop

    .line 564
    nop

    .line 556
    const v8, 0x3f19999a    # 0.6f

    move/from16 v25, v17

    move-object/from16 v17, v1

    move v1, v2

    move/from16 v2, v25

    .end local v1    # "bottomLeftPath":Landroid/graphics/Path;
    .local v17, "bottomLeftPath":Landroid/graphics/Path;
    invoke-direct/range {v0 .. v8}, Lcom/example/myapplication/CloudSpreadView;->createCloudPath(FFFFFFFF)Landroid/graphics/Path;

    move-result-object v1

    .line 566
    .local v1, "bottomRightPath":Landroid/graphics/Path;
    iget-object v2, v0, Lcom/example/myapplication/CloudSpreadView;->paint:Landroid/graphics/Paint;

    invoke-virtual {v9, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 567
    return-void
.end method

.method public final startAnimation()V
    .locals 5

    .line 381
    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    move-object v1, v0

    .local v1, "$this$startAnimation_u24lambda_u241\\1":Landroid/animation/ValueAnimator;
    const/4 v2, 0x0

    .line 382
    .local v2, "$i$a$-apply-CloudSpreadView$startAnimation$1\\1\\381\\0":I
    const-wide/16 v3, 0x7d0

    invoke-virtual {v1, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 383
    const/4 v3, -0x1

    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 384
    new-instance v3, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {v3}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    check-cast v3, Landroid/animation/TimeInterpolator;

    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 385
    new-instance v3, Lcom/example/myapplication/CloudSpreadView$$ExternalSyntheticLambda0;

    invoke-direct {v3, p0}, Lcom/example/myapplication/CloudSpreadView$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/CloudSpreadView;)V

    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 389
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 390
    nop

    .line 381
    .end local v1    # "$this$startAnimation_u24lambda_u241\\1":Landroid/animation/ValueAnimator;
    .end local v2    # "$i$a$-apply-CloudSpreadView$startAnimation$1\\1\\381\\0":I
    iput-object v0, p0, Lcom/example/myapplication/CloudSpreadView;->animator:Landroid/animation/ValueAnimator;

    .line 391
    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final stopAnimation()V
    .locals 1

    .line 394
    iget-object v0, p0, Lcom/example/myapplication/CloudSpreadView;->animator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 395
    :cond_0
    return-void
.end method
