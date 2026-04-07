.class public final Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;
.super Ljava/lang/Object;
.source "loadingDialog.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/myapplication/LoadingDialog;->startDrawableSwap(Landroidx/appcompat/widget/AppCompatImageView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0008\u0010\u0002\u001a\u00020\u0003H\u0016\u00a8\u0006\u0004"
    }
    d2 = {
        "com/example/myapplication/LoadingDialog$startDrawableSwap$1",
        "Ljava/lang/Runnable;",
        "run",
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
.field final synthetic $imageView:Landroidx/appcompat/widget/AppCompatImageView;

.field final synthetic $showingPrimary:Lkotlin/jvm/internal/Ref$BooleanRef;

.field final synthetic this$0:Lcom/example/myapplication/LoadingDialog;


# direct methods
.method constructor <init>(Landroidx/appcompat/widget/AppCompatImageView;Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/example/myapplication/LoadingDialog;)V
    .locals 0
    .param p1, "$imageView"    # Landroidx/appcompat/widget/AppCompatImageView;
    .param p2, "$showingPrimary"    # Lkotlin/jvm/internal/Ref$BooleanRef;
    .param p3, "$receiver"    # Lcom/example/myapplication/LoadingDialog;

    iput-object p1, p0, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;->$imageView:Landroidx/appcompat/widget/AppCompatImageView;

    iput-object p2, p0, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;->$showingPrimary:Lkotlin/jvm/internal/Ref$BooleanRef;

    iput-object p3, p0, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;->this$0:Lcom/example/myapplication/LoadingDialog;

    .line 149
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 151
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;->$imageView:Landroidx/appcompat/widget/AppCompatImageView;

    .line 152
    iget-object v1, p0, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;->$showingPrimary:Lkotlin/jvm/internal/Ref$BooleanRef;

    iget-boolean v1, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;->this$0:Lcom/example/myapplication/LoadingDialog;

    invoke-static {v1}, Lcom/example/myapplication/LoadingDialog;->access$getCenterDrawableResAlt$p(Lcom/example/myapplication/LoadingDialog;)I

    move-result v1

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;->this$0:Lcom/example/myapplication/LoadingDialog;

    invoke-static {v1}, Lcom/example/myapplication/LoadingDialog;->access$getCenterDrawableRes$p(Lcom/example/myapplication/LoadingDialog;)I

    move-result v1

    .line 151
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 154
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;->$showingPrimary:Lkotlin/jvm/internal/Ref$BooleanRef;

    iget-object v1, p0, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;->$showingPrimary:Lkotlin/jvm/internal/Ref$BooleanRef;

    iget-boolean v1, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    xor-int/lit8 v1, v1, 0x1

    iput-boolean v1, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 155
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog$startDrawableSwap$1;->this$0:Lcom/example/myapplication/LoadingDialog;

    invoke-static {v0}, Lcom/example/myapplication/LoadingDialog;->access$getHandler$p(Lcom/example/myapplication/LoadingDialog;)Landroid/os/Handler;

    move-result-object v0

    move-object v1, p0

    check-cast v1, Ljava/lang/Runnable;

    const-wide/16 v2, 0x1f4

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 156
    return-void
.end method
