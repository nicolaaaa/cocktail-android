.class public Lcom/example/myapplication/BaseActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "BaseActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0004\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/example/myapplication/BaseActivity;",
        "Landroidx/appcompat/app/AppCompatActivity;",
        "<init>",
        "()V",
        "onCreate",
        "",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "applyModeBackground",
        "rootLayout",
        "Landroid/view/ViewGroup;",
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
.method public constructor <init>()V
    .locals 0

    .line 8
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    return-void
.end method


# virtual methods
.method protected final applyModeBackground(Landroid/view/ViewGroup;)V
    .locals 2
    .param p1, "rootLayout"    # Landroid/view/ViewGroup;

    const-string v0, "rootLayout"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    new-instance v0, Lcom/example/myapplication/PreferencesManager;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/example/myapplication/PreferencesManager;-><init>(Landroid/content/Context;)V

    .line 17
    .local v0, "preferencesManager":Lcom/example/myapplication/PreferencesManager;
    invoke-virtual {v0}, Lcom/example/myapplication/PreferencesManager;->isZauberMode()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 18
    sget v1, Lcom/example/myapplication/R$drawable;->star_bg:I

    goto :goto_0

    .line 20
    :cond_0
    sget v1, Lcom/example/myapplication/R$drawable;->wood_bg:I

    .line 17
    :goto_0
    nop

    .line 23
    .local v1, "backgroundDrawable":I
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->setBackgroundResource(I)V

    .line 24
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 10
    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->onCreate(Landroid/os/Bundle;)V

    .line 11
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/example/myapplication/BaseActivity;->setRequestedOrientation(I)V

    .line 13
    return-void
.end method
