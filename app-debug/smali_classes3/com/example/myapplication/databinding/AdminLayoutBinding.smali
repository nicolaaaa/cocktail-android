.class public final Lcom/example/myapplication/databinding/AdminLayoutBinding;
.super Ljava/lang/Object;
.source "AdminLayoutBinding.java"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final btnLayout:Lcom/google/android/material/button/MaterialButton;

.field public final btnNewRecipe:Lcom/google/android/material/button/MaterialButton;

.field public final btnSettings:Lcom/google/android/material/button/MaterialButton;

.field public final btnTesting:Lcom/google/android/material/button/MaterialButton;

.field public final btnUserMode:Lcom/google/android/material/button/MaterialButton;

.field public final menuContainer:Landroid/widget/LinearLayout;

.field private final rootView:Landroidx/constraintlayout/widget/ConstraintLayout;


# direct methods
.method private constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Landroid/widget/LinearLayout;)V
    .locals 0
    .param p1, "rootView"    # Landroidx/constraintlayout/widget/ConstraintLayout;
    .param p2, "btnLayout"    # Lcom/google/android/material/button/MaterialButton;
    .param p3, "btnNewRecipe"    # Lcom/google/android/material/button/MaterialButton;
    .param p4, "btnSettings"    # Lcom/google/android/material/button/MaterialButton;
    .param p5, "btnTesting"    # Lcom/google/android/material/button/MaterialButton;
    .param p6, "btnUserMode"    # Lcom/google/android/material/button/MaterialButton;
    .param p7, "menuContainer"    # Landroid/widget/LinearLayout;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "rootView",
            "btnLayout",
            "btnNewRecipe",
            "btnSettings",
            "btnTesting",
            "btnUserMode",
            "menuContainer"
        }
    .end annotation

    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    iput-object p1, p0, Lcom/example/myapplication/databinding/AdminLayoutBinding;->rootView:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 46
    iput-object p2, p0, Lcom/example/myapplication/databinding/AdminLayoutBinding;->btnLayout:Lcom/google/android/material/button/MaterialButton;

    .line 47
    iput-object p3, p0, Lcom/example/myapplication/databinding/AdminLayoutBinding;->btnNewRecipe:Lcom/google/android/material/button/MaterialButton;

    .line 48
    iput-object p4, p0, Lcom/example/myapplication/databinding/AdminLayoutBinding;->btnSettings:Lcom/google/android/material/button/MaterialButton;

    .line 49
    iput-object p5, p0, Lcom/example/myapplication/databinding/AdminLayoutBinding;->btnTesting:Lcom/google/android/material/button/MaterialButton;

    .line 50
    iput-object p6, p0, Lcom/example/myapplication/databinding/AdminLayoutBinding;->btnUserMode:Lcom/google/android/material/button/MaterialButton;

    .line 51
    iput-object p7, p0, Lcom/example/myapplication/databinding/AdminLayoutBinding;->menuContainer:Landroid/widget/LinearLayout;

    .line 52
    return-void
.end method

.method public static bind(Landroid/view/View;)Lcom/example/myapplication/databinding/AdminLayoutBinding;
    .locals 10
    .param p0, "rootView"    # Landroid/view/View;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rootView"
        }
    .end annotation

    .line 81
    sget v0, Lcom/example/myapplication/R$id;->btn_layout:I

    .line 82
    .local v0, "id":I
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Lcom/google/android/material/button/MaterialButton;

    .line 83
    .local v4, "btnLayout":Lcom/google/android/material/button/MaterialButton;
    if-eqz v4, :cond_5

    .line 87
    sget v0, Lcom/example/myapplication/R$id;->btn_new_recipe:I

    .line 88
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Lcom/google/android/material/button/MaterialButton;

    .line 89
    .local v5, "btnNewRecipe":Lcom/google/android/material/button/MaterialButton;
    if-eqz v5, :cond_4

    .line 93
    sget v0, Lcom/example/myapplication/R$id;->btn_settings:I

    .line 94
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Lcom/google/android/material/button/MaterialButton;

    .line 95
    .local v6, "btnSettings":Lcom/google/android/material/button/MaterialButton;
    if-eqz v6, :cond_3

    .line 99
    sget v0, Lcom/example/myapplication/R$id;->btn_testing:I

    .line 100
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Lcom/google/android/material/button/MaterialButton;

    .line 101
    .local v7, "btnTesting":Lcom/google/android/material/button/MaterialButton;
    if-eqz v7, :cond_2

    .line 105
    sget v0, Lcom/example/myapplication/R$id;->btn_user_mode:I

    .line 106
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v8, v1

    check-cast v8, Lcom/google/android/material/button/MaterialButton;

    .line 107
    .local v8, "btnUserMode":Lcom/google/android/material/button/MaterialButton;
    if-eqz v8, :cond_1

    .line 111
    sget v0, Lcom/example/myapplication/R$id;->menu_container:I

    .line 112
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Landroid/widget/LinearLayout;

    .line 113
    .local v9, "menuContainer":Landroid/widget/LinearLayout;
    if-eqz v9, :cond_0

    .line 117
    new-instance v2, Lcom/example/myapplication/databinding/AdminLayoutBinding;

    move-object v3, p0

    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-direct/range {v2 .. v9}, Lcom/example/myapplication/databinding/AdminLayoutBinding;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Landroid/widget/LinearLayout;)V

    return-object v2

    .line 114
    :cond_0
    goto :goto_0

    .line 108
    .end local v9    # "menuContainer":Landroid/widget/LinearLayout;
    :cond_1
    goto :goto_0

    .line 102
    .end local v8    # "btnUserMode":Lcom/google/android/material/button/MaterialButton;
    :cond_2
    goto :goto_0

    .line 96
    .end local v7    # "btnTesting":Lcom/google/android/material/button/MaterialButton;
    :cond_3
    goto :goto_0

    .line 90
    .end local v6    # "btnSettings":Lcom/google/android/material/button/MaterialButton;
    :cond_4
    goto :goto_0

    .line 84
    .end local v5    # "btnNewRecipe":Lcom/google/android/material/button/MaterialButton;
    :cond_5
    nop

    .line 120
    .end local v4    # "btnLayout":Lcom/google/android/material/button/MaterialButton;
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v1

    .line 121
    .local v1, "missingId":Ljava/lang/String;
    new-instance v2, Ljava/lang/NullPointerException;

    const-string v3, "Missing required view with ID: "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public static inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/AdminLayoutBinding;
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

    .line 62
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/example/myapplication/databinding/AdminLayoutBinding;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/AdminLayoutBinding;

    move-result-object v0

    return-object v0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/AdminLayoutBinding;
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

    .line 68
    sget v0, Lcom/example/myapplication/R$layout;->admin_layout:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 69
    .local v0, "root":Landroid/view/View;
    if-eqz p2, :cond_0

    .line 70
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 72
    :cond_0
    invoke-static {v0}, Lcom/example/myapplication/databinding/AdminLayoutBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/AdminLayoutBinding;

    move-result-object v1

    return-object v1
.end method


# virtual methods
.method public bridge synthetic getRoot()Landroid/view/View;
    .locals 1

    .line 19
    invoke-virtual {p0}, Lcom/example/myapplication/databinding/AdminLayoutBinding;->getRoot()Landroidx/constraintlayout/widget/ConstraintLayout;

    move-result-object v0

    return-object v0
.end method

.method public getRoot()Landroidx/constraintlayout/widget/ConstraintLayout;
    .locals 1

    .line 57
    iget-object v0, p0, Lcom/example/myapplication/databinding/AdminLayoutBinding;->rootView:Landroidx/constraintlayout/widget/ConstraintLayout;

    return-object v0
.end method
