.class public final Lcom/example/myapplication/LoadingDialog$startMirroring$1;
.super Ljava/lang/Object;
.source "loadingDialog.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/myapplication/LoadingDialog;->startMirroring(Landroid/view/View;)V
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
        "com/example/myapplication/LoadingDialog$startMirroring$1",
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
.field final synthetic $view:Landroid/view/View;

.field final synthetic this$0:Lcom/example/myapplication/LoadingDialog;


# direct methods
.method constructor <init>(Landroid/view/View;Lcom/example/myapplication/LoadingDialog;)V
    .locals 0
    .param p1, "$view"    # Landroid/view/View;
    .param p2, "$receiver"    # Lcom/example/myapplication/LoadingDialog;

    iput-object p1, p0, Lcom/example/myapplication/LoadingDialog$startMirroring$1;->$view:Landroid/view/View;

    iput-object p2, p0, Lcom/example/myapplication/LoadingDialog$startMirroring$1;->this$0:Lcom/example/myapplication/LoadingDialog;

    .line 162
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 164
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog$startMirroring$1;->$view:Landroid/view/View;

    iget-object v1, p0, Lcom/example/myapplication/LoadingDialog$startMirroring$1;->$view:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    move-result v1

    const/high16 v2, 0x3f800000    # 1.0f

    cmpg-float v1, v1, v2

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    const/high16 v2, -0x40800000    # -1.0f

    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setScaleX(F)V

    .line 165
    iget-object v0, p0, Lcom/example/myapplication/LoadingDialog$startMirroring$1;->this$0:Lcom/example/myapplication/LoadingDialog;

    invoke-static {v0}, Lcom/example/myapplication/LoadingDialog;->access$getHandler$p(Lcom/example/myapplication/LoadingDialog;)Landroid/os/Handler;

    move-result-object v0

    move-object v1, p0

    check-cast v1, Ljava/lang/Runnable;

    const-wide/16 v2, 0x5dc

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 166
    return-void
.end method
