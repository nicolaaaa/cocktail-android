.class public final Lcom/example/myapplication/CloudSplashView;
.super Landroid/view/View;
.source "loadingDialog.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000c\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/example/myapplication/CloudSplashView;",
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
        "animator",
        "Landroid/animation/ValueAnimator;",
        "startAnimation",
        "",
        "stopAnimation",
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


# direct methods
.method public static synthetic $r8$lambda$VcHV_uvz1yZPlxs9BAp7qXLHo4I(Lcom/example/myapplication/CloudSplashView;Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/CloudSplashView;->startAnimation$lambda$1$lambda$0(Lcom/example/myapplication/CloudSplashView;Landroid/animation/ValueAnimator;)V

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

    .line 203
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 202
    iput-object p2, p0, Lcom/example/myapplication/CloudSplashView;->colors:Lcom/example/myapplication/LoadingColors;

    .line 205
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    .line 200
    return-void
.end method

.method private static final startAnimation$lambda$1$lambda$0(Lcom/example/myapplication/CloudSplashView;Landroid/animation/ValueAnimator;)V
    .locals 2
    .param p0, "this$0"    # Lcom/example/myapplication/CloudSplashView;
    .param p1, "it"    # Landroid/animation/ValueAnimator;

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type kotlin.Float"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    iput v0, p0, Lcom/example/myapplication/CloudSplashView;->animationProgress:F

    .line 216
    invoke-virtual {p0}, Lcom/example/myapplication/CloudSplashView;->invalidate()V

    .line 217
    return-void
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 14
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 229
    invoke-virtual {p0}, Lcom/example/myapplication/CloudSplashView;->getWidth()I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    .line 230
    .local v0, "centerX":F
    invoke-virtual {p0}, Lcom/example/myapplication/CloudSplashView;->getHeight()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v2, v1

    .line 231
    .local v2, "centerY":F
    const/high16 v1, 0x43c80000    # 400.0f

    .line 233
    .local v1, "maxRadius":F
    iget v3, p0, Lcom/example/myapplication/CloudSplashView;->animationProgress:F

    mul-float/2addr v3, v1

    .line 234
    .local v3, "radius":F
    const/16 v4, 0xff

    int-to-float v5, v4

    const/4 v6, 0x1

    int-to-float v6, v6

    iget v7, p0, Lcom/example/myapplication/CloudSplashView;->animationProgress:F

    sub-float/2addr v6, v7

    mul-float/2addr v5, v6

    float-to-int v5, v5

    const/4 v6, 0x0

    invoke-static {v5, v6, v4}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v4

    .line 236
    .local v4, "opacity":I
    iget-object v5, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 239
    iget-object v5, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    iget-object v6, p0, Lcom/example/myapplication/CloudSplashView;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v6}, Lcom/example/myapplication/LoadingColors;->getMainCloud()I

    move-result v6

    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 240
    const/high16 v5, 0x42480000    # 50.0f

    sub-float v6, v2, v5

    const v7, 0x3f19999a    # 0.6f

    mul-float v8, v3, v7

    iget-object v9, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v6, v8, v9}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 241
    const/high16 v6, 0x42c80000    # 100.0f

    sub-float v8, v0, v6

    const/high16 v9, 0x41f00000    # 30.0f

    sub-float v10, v2, v9

    const/high16 v11, 0x3f000000    # 0.5f

    mul-float v12, v3, v11

    iget-object v13, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v8, v10, v12, v13}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 242
    add-float v8, v0, v6

    sub-float v9, v2, v9

    mul-float/2addr v11, v3

    iget-object v10, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v8, v9, v11, v10}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 243
    add-float/2addr v5, v2

    const v8, 0x3f0ccccd    # 0.55f

    mul-float/2addr v8, v3

    iget-object v9, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v5, v8, v9}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 246
    iget-object v5, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    iget-object v8, p0, Lcom/example/myapplication/CloudSplashView;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v8}, Lcom/example/myapplication/LoadingColors;->getSecondaryCloud()I

    move-result v8

    invoke-virtual {v5, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 247
    const/high16 v5, 0x43160000    # 150.0f

    sub-float v8, v0, v5

    sub-float v9, v2, v6

    const v10, 0x3e99999a    # 0.3f

    mul-float v11, v3, v10

    iget-object v12, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v8, v9, v11, v12}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 248
    add-float/2addr v5, v0

    sub-float v6, v2, v6

    mul-float/2addr v10, v3

    iget-object v8, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v5, v6, v10, v8}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 249
    const/high16 v5, 0x42f00000    # 120.0f

    sub-float v6, v0, v5

    add-float v8, v2, v5

    const v9, 0x3eb33333    # 0.35f

    mul-float v10, v3, v9

    iget-object v11, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v6, v8, v10, v11}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 250
    add-float v6, v0, v5

    add-float/2addr v5, v2

    mul-float/2addr v9, v3

    iget-object v8, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v6, v5, v9, v8}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 253
    iget-object v5, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    iget-object v6, p0, Lcom/example/myapplication/CloudSplashView;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v6}, Lcom/example/myapplication/LoadingColors;->getAccent()I

    move-result v6

    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 254
    iget-object v5, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    int-to-float v6, v4

    mul-float/2addr v6, v7

    float-to-int v6, v6

    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 255
    const/4 v5, 0x0

    .local v5, "i":I
    :goto_0
    const/4 v6, 0x5

    if-ge v5, v6, :cond_0

    .line 256
    int-to-float v6, v5

    const/high16 v7, 0x42900000    # 72.0f

    mul-float/2addr v6, v7

    iget v7, p0, Lcom/example/myapplication/CloudSplashView;->animationProgress:F

    const/high16 v8, 0x43b40000    # 360.0f

    mul-float/2addr v7, v8

    add-float/2addr v6, v7

    float-to-double v6, v6

    const-wide v8, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v6, v8

    const/16 v8, 0xb4

    int-to-double v8, v8

    div-double/2addr v6, v8

    .line 257
    .local v6, "angle":D
    const v8, 0x3f4ccccd    # 0.8f

    mul-float v9, v3, v8

    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    move-result-wide v10

    double-to-float v10, v10

    mul-float/2addr v9, v10

    add-float/2addr v9, v0

    .line 258
    .local v9, "x":F
    mul-float/2addr v8, v3

    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v10

    double-to-float v10, v10

    mul-float/2addr v8, v10

    add-float/2addr v8, v2

    .line 259
    .local v8, "y":F
    const/high16 v10, 0x3e800000    # 0.25f

    mul-float/2addr v10, v3

    iget-object v11, p0, Lcom/example/myapplication/CloudSplashView;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v9, v8, v10, v11}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 255
    .end local v6    # "angle":D
    .end local v8    # "y":F
    .end local v9    # "x":F
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    .line 261
    .end local v5    # "i":I
    :cond_0
    return-void
.end method

.method public final startAnimation()V
    .locals 5

    .line 210
    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    move-object v1, v0

    .local v1, "$this$startAnimation_u24lambda_u241\\1":Landroid/animation/ValueAnimator;
    const/4 v2, 0x0

    .line 211
    .local v2, "$i$a$-apply-CloudSplashView$startAnimation$1\\1\\210\\0":I
    const-wide/16 v3, 0x7d0

    invoke-virtual {v1, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 212
    const/4 v3, -0x1

    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 213
    new-instance v3, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {v3}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    check-cast v3, Landroid/animation/TimeInterpolator;

    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 214
    new-instance v3, Lcom/example/myapplication/CloudSplashView$$ExternalSyntheticLambda0;

    invoke-direct {v3, p0}, Lcom/example/myapplication/CloudSplashView$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/CloudSplashView;)V

    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 218
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 219
    nop

    .line 210
    .end local v1    # "$this$startAnimation_u24lambda_u241\\1":Landroid/animation/ValueAnimator;
    .end local v2    # "$i$a$-apply-CloudSplashView$startAnimation$1\\1\\210\\0":I
    iput-object v0, p0, Lcom/example/myapplication/CloudSplashView;->animator:Landroid/animation/ValueAnimator;

    .line 220
    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final stopAnimation()V
    .locals 1

    .line 223
    iget-object v0, p0, Lcom/example/myapplication/CloudSplashView;->animator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 224
    :cond_0
    return-void
.end method
