.class public final Lcom/example/myapplication/databinding/AppBarBinding;
.super Ljava/lang/Object;
.source "AppBarBinding.java"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final appbarTitle:Landroid/widget/TextView;

.field public final btnBack:Lcom/google/android/material/button/MaterialButton;

.field private final rootView:Lcom/google/android/material/appbar/AppBarLayout;


# direct methods
.method private constructor <init>(Lcom/google/android/material/appbar/AppBarLayout;Landroid/widget/TextView;Lcom/google/android/material/button/MaterialButton;)V
    .locals 0
    .param p1, "rootView"    # Lcom/google/android/material/appbar/AppBarLayout;
    .param p2, "appbarTitle"    # Landroid/widget/TextView;
    .param p3, "btnBack"    # Lcom/google/android/material/button/MaterialButton;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "rootView",
            "appbarTitle",
            "btnBack"
        }
    .end annotation

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    iput-object p1, p0, Lcom/example/myapplication/databinding/AppBarBinding;->rootView:Lcom/google/android/material/appbar/AppBarLayout;

    .line 32
    iput-object p2, p0, Lcom/example/myapplication/databinding/AppBarBinding;->appbarTitle:Landroid/widget/TextView;

    .line 33
    iput-object p3, p0, Lcom/example/myapplication/databinding/AppBarBinding;->btnBack:Lcom/google/android/material/button/MaterialButton;

    .line 34
    return-void
.end method

.method public static bind(Landroid/view/View;)Lcom/example/myapplication/databinding/AppBarBinding;
    .locals 5
    .param p0, "rootView"    # Landroid/view/View;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rootView"
        }
    .end annotation

    .line 63
    sget v0, Lcom/example/myapplication/R$id;->appbar_title:I

    .line 64
    .local v0, "id":I
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    .line 65
    .local v1, "appbarTitle":Landroid/widget/TextView;
    if-eqz v1, :cond_1

    .line 69
    sget v0, Lcom/example/myapplication/R$id;->btn_back:I

    .line 70
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Lcom/google/android/material/button/MaterialButton;

    .line 71
    .local v2, "btnBack":Lcom/google/android/material/button/MaterialButton;
    if-eqz v2, :cond_0

    .line 75
    new-instance v3, Lcom/example/myapplication/databinding/AppBarBinding;

    move-object v4, p0

    check-cast v4, Lcom/google/android/material/appbar/AppBarLayout;

    invoke-direct {v3, v4, v1, v2}, Lcom/example/myapplication/databinding/AppBarBinding;-><init>(Lcom/google/android/material/appbar/AppBarLayout;Landroid/widget/TextView;Lcom/google/android/material/button/MaterialButton;)V

    return-object v3

    .line 72
    :cond_0
    goto :goto_0

    .line 66
    .end local v2    # "btnBack":Lcom/google/android/material/button/MaterialButton;
    :cond_1
    nop

    .line 77
    .end local v1    # "appbarTitle":Landroid/widget/TextView;
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v1

    .line 78
    .local v1, "missingId":Ljava/lang/String;
    new-instance v2, Ljava/lang/NullPointerException;

    const-string v3, "Missing required view with ID: "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public static inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/AppBarBinding;
    .locals 2
    .param p0, "inflater"    # Landroid/view/LayoutInflater;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "inflater"
        }
    .end annotation

    .line 44
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/example/myapplication/databinding/AppBarBinding;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/AppBarBinding;

    move-result-object v0

    return-object v0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/AppBarBinding;
    .locals 2
    .param p0, "inflater"    # Landroid/view/LayoutInflater;
    .param p1, "parent"    # Landroid/view/ViewGroup;
    .param p2, "attachToParent"    # Z
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "inflater",
            "parent",
            "attachToParent"
        }
    .end annotation

    .line 50
    sget v0, Lcom/example/myapplication/R$layout;->app_bar:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 51
    .local v0, "root":Landroid/view/View;
    if-eqz p2, :cond_0

    .line 52
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 54
    :cond_0
    invoke-static {v0}, Lcom/example/myapplication/databinding/AppBarBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/AppBarBinding;

    move-result-object v1

    return-object v1
.end method


# virtual methods
.method public bridge synthetic getRoot()Landroid/view/View;
    .locals 1

    .line 19
    invoke-virtual {p0}, Lcom/example/myapplication/databinding/AppBarBinding;->getRoot()Lcom/google/android/material/appbar/AppBarLayout;

    move-result-object v0

    return-object v0
.end method

.method public getRoot()Lcom/google/android/material/appbar/AppBarLayout;
    .locals 1

    .line 39
    iget-object v0, p0, Lcom/example/myapplication/databinding/AppBarBinding;->rootView:Lcom/google/android/material/appbar/AppBarLayout;

    return-object v0
.end method
