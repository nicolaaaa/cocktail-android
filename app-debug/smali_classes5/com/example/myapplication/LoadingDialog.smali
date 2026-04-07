.class public final Lcom/example/myapplication/LoadingDialog;
.super Ljava/lang/Object;
.source "loadingDialog.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nloadingDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 loadingDialog.kt\ncom/example/myapplication/LoadingDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,572:1\n1#2:573\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0006\u0010\u0017\u001a\u00020\u0013J\"\u0010\u0018\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u001a2\u0010\u0008\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u0006\u0010\u001c\u001a\u00020\u0013J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"H\u0002J\u0008\u0010#\u001a\u00020\u0013H\u0002J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u000cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"
    }
    d2 = {
        "Lcom/example/myapplication/LoadingDialog;",
        "",
        "context",
        "Landroid/content/Context;",
        "colors",
        "Lcom/example/myapplication/LoadingColors;",
        "centerDrawableRes",
        "",
        "centerDrawableResAlt",
        "<init>",
        "(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;II)V",
        "dialog",
        "Landroid/app/Dialog;",
        "handler",
        "Landroid/os/Handler;",
        "animationView",
        "Lcom/example/myapplication/CloudSpreadView;",
        "onDismissCallback",
        "Lkotlin/Function0;",
        "",
        "drawableSwapRunnable",
        "Ljava/lang/Runnable;",
        "mirrorRunnable",
        "show",
        "showForDuration",
        "durationMillis",
        "",
        "onComplete",
        "dismiss",
        "startDrawableSwap",
        "imageView",
        "Landroidx/appcompat/widget/AppCompatImageView;",
        "startMirroring",
        "view",
        "Landroid/view/View;",
        "stopCenterAnimations",
        "startDancingAnimation",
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
.field private animationView:Lcom/example/myapplication/CloudSpreadView;

.field private final centerDrawableRes:I

.field private final centerDrawableResAlt:I

.field private final colors:Lcom/example/myapplication/LoadingColors;

.field private final dialog:Landroid/app/Dialog;

.field private drawableSwapRunnable:Ljava/lang/Runnable;

.field private final handler:Landroid/os/Handler;

.field private mirrorRunnable:Ljava/lang/Runnable;

.field private onDismissCallback:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$MD93jWcuPMTxUWgUALRhHoKMBDQ(Lcom/example/myapplication/LoadingDialog;)V
    .locals 0

    invoke-static {p0}, Lcom/example/myapplication/LoadingDialog;->showForDuration$lambda$9(Lcom/example/myapplication/LoadingDialog;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;II)V
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "colors"    # Lcom/example/myapplication/LoadingColors;
    .param p3, "centerDrawableRes"    # I
    .param p4, "centerDrawableResAlt"    # I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "colors"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    iput-object p2, p0, Lcom/example/myapplication/LoadingDialog;->colors:Lcom/example/myapplication/LoadingColors;

    .line 42
    iput p3, p0, Lcom/example/myapplication/LoadingDialog;->centerDrawableRes:I

    .line 43
    iput p4, p0, Lcom/example/myapplication/LoadingDialog;->centerDrawableResAlt:I

    .line 46
    new-instance v0, Landroid/app/Dialog;

    invoke-direct {v0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/myapplication/LoadingDialog;->dialog:Landroid/app/Dialog;

    .line 47
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/example/myapplication/LoadingDialog;->handler:Landroid/os/Handler;

    .line 53
    nop

    .line 54
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    move-object v1, v0

    .local v1, "$this$_init__u24lambda_u240\\1":Landroid/widget/FrameLayout;
    const/4 v2, 0x0

    .line 55
    .local v2, "$i$a$-apply-LoadingDialog$container$1\\1\\54\\0":I
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 56
    nop

    .line 57
    nop

    .line 55
    const/4 v4, -0x1

    invoke-direct {v3, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    check-cast v3, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v1, v3}, Landroid/widget/FrameLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 59
    iget-object v3, p0, Lcom/example/myapplication/LoadingDialog;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v3}, Lcom/example/myapplication/LoadingColors;->getBackground()I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/widget/FrameLayout;->setBackgroundColor(I)V

    .line 60
    nop

    .line 54
    .end local v1    # "$this$_init__u24lambda_u240\\1":Landroid/widget/FrameLayout;
    .end local v2    # "$i$a$-apply-LoadingDialog$container$1\\1\\54\\0":I
    nop

    .line 63
    .local v0, "container":Landroid/widget/FrameLayout;
    new-instance v1, Lcom/example/myapplication/CloudSpreadView;

    iget-object v2, p0, Lcom/example/myapplication/LoadingDialog;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-direct {v1, p1, v2}, Lcom/example/myapplication/CloudSpreadView;-><init>(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;)V

    move-object v2, v1

    .local v2, "$this$_init__u24lambda_u241\\2":Lcom/example/myapplication/CloudSpreadView;
    const/4 v3, 0x0

    .line 64
    .local v3, "$i$a$-apply-LoadingDialog$1\\2\\63\\0":I
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    .line 65
    nop

    .line 66
    nop

    .line 64
    invoke-direct {v5, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    check-cast v5, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v2, v5}, Lcom/example/myapplication/CloudSpreadView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 68
    nop

    .line 63
    .end local v2    # "$this$_init__u24lambda_u241\\2":Lcom/example/myapplication/CloudSpreadView;
    .end local v3    # "$i$a$-apply-LoadingDialog$1\\2\\63\\0":I
    iput-object v1, p0, Lcom/example/myapplication/LoadingDialog;->animationView:Lcom/example/myapplication/CloudSpreadView;

    .line 71
    iget-object v1, p0, Lcom/example/myapplication/LoadingDialog;->animationView:Lcom/example/myapplication/CloudSpreadView;

    check-cast v1, Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 74
    iget v1, p0, Lcom/example/myapplication/LoadingDialog;->centerDrawableRes:I

    .local v1, "resId\\3":I
    const/4 v2, 0x0

    .line 75
    .local v2, "$i$a$-let-LoadingDialog$2\\3\\74\\0":I
    new-instance v3, Landroidx/appcompat/widget/AppCompatImageView;

    invoke-direct {v3, p1}, Landroidx/appcompat/widget/AppCompatImageView;-><init>(Landroid/content/Context;)V

    move-object v5, v3

    .local v5, "$this$lambda_u244_u24lambda_u242\\4":Landroidx/appcompat/widget/AppCompatImageView;
    const/4 v6, 0x0

    .line 76
    .local v6, "$i$a$-apply-LoadingDialog$2$centerImage$1\\4\\75\\3":I
    invoke-virtual {v5, v1}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 77
    new-instance v7, Landroid/widget/FrameLayout$LayoutParams;

    .line 78
    nop

    .line 79
    nop

    .line 80
    nop

    .line 77
    const/16 v8, 0x26c

    const/16 v9, 0x11

    invoke-direct {v7, v8, v8, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    check-cast v7, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v5, v7}, Landroidx/appcompat/widget/AppCompatImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 82
    nop

    .line 75
    .end local v5    # "$this$lambda_u244_u24lambda_u242\\4":Landroidx/appcompat/widget/AppCompatImageView;
    .end local v6    # "$i$a$-apply-LoadingDialog$2$centerImage$1\\4\\75\\3":I
    nop

    .line 83
    .local v3, "centerImage\\3":Landroidx/appcompat/widget/AppCompatImageView;
    move-object v5, v3

    check-cast v5, Landroid/view/View;

    invoke-virtual {v0, v5}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 84
    move-object v5, v3

    .local v5, "it\\5":Landroidx/appcompat/widget/AppCompatImageView;
    const/4 v6, 0x0

    .line 85
    .local v6, "$i$a$-let-LoadingDialog$2$1\\5\\84\\3":I
    move-object v7, v5

    check-cast v7, Landroid/view/View;

    invoke-direct {p0, v7}, Lcom/example/myapplication/LoadingDialog;->startDancingAnimation(Landroid/view/View;)V

    .line 86
    invoke-direct {p0, v5}, Lcom/example/myapplication/LoadingDialog;->startDrawableSwap(Landroidx/appcompat/widget/AppCompatImageView;)V

    .line 87
    move-object v7, v5

    check-cast v7, Landroid/view/View;

    invoke-direct {p0, v7}, Lcom/example/myapplication/LoadingDialog;->startMirroring(Landroid/view/View;)V

    .line 88
    nop

    .line 84
    .end local v5    # "it\\5":Landroidx/appcompat/widget/AppCompatImageView;
    .end local v6    # "$i$a$-let-LoadingDialog$2$1\\5\\84\\3":I
    nop

    .line 89
    nop

    .line 74
    .end local v1    # "resId\\3":I
    .end local v2    # "$i$a$-let-LoadingDialog$2\\3\\74\\0":I
    .end local v3    # "centerImage\\3":Landroidx/appcompat/widget/AppCompatImageView;
    nop

    .line 92
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    move-object v2, v1

    .local v2, "$this$_init__u24lambda_u246\\6":Landroid/widget/TextView;
    const/4 v3, 0x0

    .line 93
    .local v3, "$i$a$-apply-LoadingDialog$loadingText$1\\6\\92\\0":I
    const-string v5, "Loading..."

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 94
    const/high16 v5, 0x41800000    # 16.0f

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 95
    iget-object v5, p0, Lcom/example/myapplication/LoadingDialog;->colors:Lcom/example/myapplication/LoadingColors;

    invoke-virtual {v5}, Lcom/example/myapplication/LoadingColors;->getTextColor()I

    move-result v5

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 96
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    .line 97
    nop

    .line 98
    nop

    .line 96
    const/4 v6, -0x2

    invoke-direct {v5, v6, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 99
    move-object v6, v5

    .local v6, "$this$lambda_u246_u24lambda_u245\\7":Landroid/widget/FrameLayout$LayoutParams;
    const/4 v7, 0x0

    .line 100
    .local v7, "$i$a$-apply-LoadingDialog$loadingText$1$1\\7\\99\\6":I
    const/16 v8, 0x51

    iput v8, v6, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 101
    const/16 v8, 0x64

    iput v8, v6, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 102
    nop

    .line 99
    .end local v6    # "$this$lambda_u246_u24lambda_u245\\7":Landroid/widget/FrameLayout$LayoutParams;
    .end local v7    # "$i$a$-apply-LoadingDialog$loadingText$1$1\\7\\99\\6":I
    check-cast v5, Landroid/view/ViewGroup$LayoutParams;

    .line 96
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 103
    nop

    .line 92
    .end local v2    # "$this$_init__u24lambda_u246\\6":Landroid/widget/TextView;
    .end local v3    # "$i$a$-apply-LoadingDialog$loadingText$1\\6\\92\\0":I
    nop

    .line 104
    .local v1, "loadingText":Landroid/widget/TextView;
    move-object v2, v1

    check-cast v2, Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 106
    iget-object v2, p0, Lcom/example/myapplication/LoadingDialog;->dialog:Landroid/app/Dialog;

    .local v2, "$this$_init__u24lambda_u248\\8":Landroid/app/Dialog;
    const/4 v3, 0x0

    .line 107
    .local v3, "$i$a$-apply-LoadingDialog$3\\8\\106\\0":I
    move-object v5, v0

    check-cast v5, Landroid/view/View;

    invoke-virtual {v2, v5}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 108
    const/4 v5, 0x0

    invoke-virtual {v2, v5}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 109
    invoke-virtual {v2, v5}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 110
    invoke-virtual {v2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v6

    if-eqz v6, :cond_0

    .local v6, "$this$lambda_u248_u24lambda_u247\\9":Landroid/view/Window;
    const/4 v7, 0x0

    .line 111
    .local v7, "$i$a$-apply-LoadingDialog$3$1\\9\\110\\8":I
    nop

    .line 112
    nop

    .line 113
    nop

    .line 111
    invoke-virtual {v6, v4, v4}, Landroid/view/Window;->setLayout(II)V

    .line 115
    new-instance v4, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v4, v5}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    check-cast v4, Landroid/graphics/drawable/Drawable;

    invoke-virtual {v6, v4}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 116
    const/16 v4, 0x200

    invoke-virtual {v6, v4}, Landroid/view/Window;->addFlags(I)V

    .line 117
    nop

    .line 110
    .end local v6    # "$this$lambda_u248_u24lambda_u247\\9":Landroid/view/Window;
    .end local v7    # "$i$a$-apply-LoadingDialog$3$1\\9\\110\\8":I
    nop

    .line 118
    :cond_0
    nop

    .line 106
    .end local v2    # "$this$_init__u24lambda_u248\\8":Landroid/app/Dialog;
    .end local v3    # "$i$a$-apply-LoadingDialog$3\\8\\106\\0":I
    nop

    .line 119
    .end local v0    # "container":Landroid/widget/FrameLayout;
    .end local v1    # "loadingText":Landroid/widget/TextView;
    nop

    .line 39
    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 8

    .line 39
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 41
    new-instance v0, Lcom/example/myapplication/LoadingColors;

    const/16 v6, 0x1f

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v7}, Lcom/example/myapplication/LoadingColors;-><init>(IIIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object p2, v0

    .line 39
    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    .line 42
    move p3, v0

    .line 39
    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    .line 43
    move p4, v0

    .line 39
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/example/myapplication/LoadingDialog;-><init>(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;II)V

    .line 44
    return-void
.end method

.method public static final synthetic access$getCenterDrawableRes$p(Lcom/example/myapplication/LoadingDialog;)I
    .locals 1
    .param p0, "$this"    # Lcom/example/myapplication/LoadingDialog;

    .line 39
    iget v0, p0, Lcom/example/myapplication/LoadingDialog;->centerDrawableRes:I

    return v0
.end method

.method public static final synthetic access$getCenterDrawableResAlt$p(Lcom/example/myapplication/LoadingDialog;)I
    .locals 1
    .param p0, "$this"    # Lcom/example/myapplication/LoadingDialog;

    .line 39
    iget v0, p0, Lcom/example/myapplication/LoadingDialog;->centerDrawableResAlt:I

    return v0
.end method

.method public static final synthetic access$getHandler$p(Lcom/example/myapplication/LoadingDialog;)Landroid/os/Handler;
    .locals 1
    .param p0, "$this"    # Lcom/example/myapplication/LoadingDialog;

    .line 39
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->handler:Landroid/os/Handler;

    return-object v0
.end method

.method public static synthetic showForDuration$default(Lcom/example/myapplication/LoadingDialog;JLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
    .locals 0

    .line 126
    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    const-wide/16 p1, 0x1388

    :cond_0
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/example/myapplication/LoadingDialog;->showForDuration(JLkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method private static final showForDuration$lambda$9(Lcom/example/myapplication/LoadingDialog;)V
    .locals 0
    .param p0, "this$0"    # Lcom/example/myapplication/LoadingDialog;

    .line 129
    invoke-virtual {p0}, Lcom/example/myapplication/LoadingDialog;->dismiss()V

    return-void
.end method

.method private final startDancingAnimation(Landroid/view/View;)V
    .locals 6
    .param p1, "view"    # Landroid/view/View;

    .line 177
    const/4 v0, 0x2

    new-array v1, v0, [F

    fill-array-data v1, :array_0

    const-string v2, "translationY"

    invoke-static {p1, v2, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    move-result-object v1

    .local v1, "$this$startDancingAnimation_u24lambda_u2412\\1":Landroid/animation/ObjectAnimator;
    const/4 v2, 0x0

    .line 178
    .local v2, "$i$a$-apply-LoadingDialog$startDancingAnimation$1\\1\\177\\0":I
    const-wide/16 v3, 0x4b0

    invoke-virtual {v1, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 179
    invoke-virtual {v1, v0}, Landroid/animation/ObjectAnimator;->setRepeatMode(I)V

    .line 180
    const/4 v3, -0x1

    invoke-virtual {v1, v3}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 181
    new-instance v4, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {v4}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    check-cast v4, Landroid/animation/TimeInterpolator;

    invoke-virtual {v1, v4}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 182
    invoke-virtual {v1}, Landroid/animation/ObjectAnimator;->start()V

    .line 183
    nop

    .line 177
    .end local v1    # "$this$startDancingAnimation_u24lambda_u2412\\1":Landroid/animation/ObjectAnimator;
    .end local v2    # "$i$a$-apply-LoadingDialog$startDancingAnimation$1\\1\\177\\0":I
    nop

    .line 185
    new-array v1, v0, [F

    fill-array-data v1, :array_1

    const-string v2, "rotation"

    invoke-static {p1, v2, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    move-result-object v1

    .local v1, "$this$startDancingAnimation_u24lambda_u2413\\2":Landroid/animation/ObjectAnimator;
    const/4 v2, 0x0

    .line 186
    .local v2, "$i$a$-apply-LoadingDialog$startDancingAnimation$2\\2\\185\\0":I
    const-wide/16 v4, 0x640

    invoke-virtual {v1, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 187
    invoke-virtual {v1, v0}, Landroid/animation/ObjectAnimator;->setRepeatMode(I)V

    .line 188
    invoke-virtual {v1, v3}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 189
    new-instance v0, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    check-cast v0, Landroid/animation/TimeInterpolator;

    invoke-virtual {v1, v0}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 190
    invoke-virtual {v1}, Landroid/animation/ObjectAnimator;->start()V

    .line 191
    nop

    .line 185
    .end local v1    # "$this$startDancingAnimation_u24lambda_u2413\\2":Landroid/animation/ObjectAnimator;
    .end local v2    # "$i$a$-apply-LoadingDialog$startDancingAnimation$2\\2\\185\\0":I
    nop

    .line 192
    return-void

    nop

    :array_0
    .array-data 4
        -0x3e900000    # -15.0f
        0x41700000    # 15.0f
    .end array-data

    :array_1
    .array-data 4
        -0x3f600000    # -5.0f
        0x40a00000    # 5.0f
    .end array-data
.end method

.method private final startDrawableSwap(Landroidx/appcompat/widget/AppCompatImageView;)V
    .locals 5
    .param p1, "imageView"    # Landroidx/appcompat/widget/AppCompatImageView;

    .line 145
    iget v0, p0, Lcom/example/myapplication/LoadingDialog;->centerDrawableResAlt:I

    if-nez v0, :cond_0

    return-void

    .line 147
    :cond_0
    new-instance v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .local v0, "showingPrimary":Lkotlin/jvm/internal/Ref$BooleanRef;
    const/4 v1, 0x1

    iput-boolean v1, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 149
    new-instance v1, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;

    invoke-direct {v1, p1, v0, p0}, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;-><init>(Landroidx/appcompat/widget/AppCompatImageView;Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/example/myapplication/LoadingDialog;)V

    check-cast v1, Ljava/lang/Runnable;

    iput-object v1, p0, Lcom/example/myapplication/LoadingDialog;->drawableSwapRunnable:Ljava/lang/Runnable;

    .line 158
    iget-object v1, p0, Lcom/example/myapplication/LoadingDialog;->handler:Landroid/os/Handler;

    iget-object v2, p0, Lcom/example/myapplication/LoadingDialog;->drawableSwapRunnable:Ljava/lang/Runnable;

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const-wide/16 v3, 0x1f4

    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 159
    return-void
.end method

.method private final startMirroring(Landroid/view/View;)V
    .locals 4
    .param p1, "view"    # Landroid/view/View;

    .line 162
    new-instance v0, Lcom/example/myapplication/LoadingDialog$startMirroring$1;

    invoke-direct {v0, p1, p0}, Lcom/example/myapplication/LoadingDialog$startMirroring$1;-><init>(Landroid/view/View;Lcom/example/myapplication/LoadingDialog;)V

    check-cast v0, Ljava/lang/Runnable;

    iput-object v0, p0, Lcom/example/myapplication/LoadingDialog;->mirrorRunnable:Ljava/lang/Runnable;

    .line 168
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->handler:Landroid/os/Handler;

    iget-object v1, p0, Lcom/example/myapplication/LoadingDialog;->mirrorRunnable:Ljava/lang/Runnable;

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const-wide/16 v2, 0x5dc

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 169
    return-void
.end method

.method private final stopCenterAnimations()V
    .locals 3

    .line 172
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->drawableSwapRunnable:Ljava/lang/Runnable;

    if-eqz v0, :cond_0

    .line 573
    .local v0, "it\\1":Ljava/lang/Runnable;
    const/4 v1, 0x0

    .line 172
    .local v1, "$i$a$-let-LoadingDialog$stopCenterAnimations$1\\1\\172\\0":I
    iget-object v2, p0, Lcom/example/myapplication/LoadingDialog;->handler:Landroid/os/Handler;

    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 173
    .end local v0    # "it\\1":Ljava/lang/Runnable;
    .end local v1    # "$i$a$-let-LoadingDialog$stopCenterAnimations$1\\1\\172\\0":I
    :cond_0
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->mirrorRunnable:Ljava/lang/Runnable;

    if-eqz v0, :cond_1

    .line 573
    .local v0, "it\\2":Ljava/lang/Runnable;
    const/4 v1, 0x0

    .line 173
    .local v1, "$i$a$-let-LoadingDialog$stopCenterAnimations$2\\2\\173\\0":I
    iget-object v2, p0, Lcom/example/myapplication/LoadingDialog;->handler:Landroid/os/Handler;

    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 174
    .end local v0    # "it\\2":Ljava/lang/Runnable;
    .end local v1    # "$i$a$-let-LoadingDialog$stopCenterAnimations$2\\2\\173\\0":I
    :cond_1
    return-void
.end method


# virtual methods
.method public final dismiss()V
    .locals 1

    .line 133
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->dialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 134
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->animationView:Lcom/example/myapplication/CloudSpreadView;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/example/myapplication/CloudSpreadView;->stopAnimation()V

    .line 135
    :cond_0
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->dialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 136
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->onDismissCallback:Lkotlin/jvm/functions/Function0;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 138
    :cond_1
    return-void
.end method

.method public final show()V
    .locals 1

    .line 122
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->dialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 123
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->animationView:Lcom/example/myapplication/CloudSpreadView;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/example/myapplication/CloudSpreadView;->startAnimation()V

    .line 124
    :cond_0
    return-void
.end method

.method public final showForDuration(JLkotlin/jvm/functions/Function0;)V
    .locals 2
    .param p1, "durationMillis"    # J
    .param p3, "onComplete"    # Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 127
    iput-object p3, p0, Lcom/example/myapplication/LoadingDialog;->onDismissCallback:Lkotlin/jvm/functions/Function0;

    .line 128
    invoke-virtual {p0}, Lcom/example/myapplication/LoadingDialog;->show()V

    .line 129
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog;->handler:Landroid/os/Handler;

    new-instance v1, Lcom/example/myapplication/LoadingDialog$$ExternalSyntheticLambda0;

    invoke-direct {v1, p0}, Lcom/example/myapplication/LoadingDialog$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/LoadingDialog;)V

    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 130
    return-void
.end method
