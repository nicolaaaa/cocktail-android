.class public final Lcom/example/myapplication/databinding/ItemRecipeBinding;
.super Ljava/lang/Object;
.source "ItemRecipeBinding.java"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final btnDeleteRecipe:Landroid/widget/Button;

.field public final gridPumps:Landroid/widget/GridLayout;

.field public final ivFruit:Landroid/widget/ImageView;

.field public final ivGlass:Landroid/widget/ImageView;

.field public final ivGlassOutline:Landroid/widget/ImageView;

.field public final leftFrame:Landroid/widget/FrameLayout;

.field public final recipeItem:Landroid/widget/LinearLayout;

.field public final rightContainer:Landroid/widget/LinearLayout;

.field private final rootView:Landroid/widget/LinearLayout;

.field public final tvPump1:Landroid/widget/TextView;

.field public final tvPump2:Landroid/widget/TextView;

.field public final tvPump3:Landroid/widget/TextView;

.field public final tvPump4:Landroid/widget/TextView;

.field public final tvPump5:Landroid/widget/TextView;

.field public final tvPump6:Landroid/widget/TextView;

.field public final tvRecipeId:Landroid/widget/TextView;

.field public final tvRecipeName:Landroid/widget/TextView;


# direct methods
.method private constructor <init>(Landroid/widget/LinearLayout;Landroid/widget/Button;Landroid/widget/GridLayout;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/FrameLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 16
    .param p1, "rootView"    # Landroid/widget/LinearLayout;
    .param p2, "btnDeleteRecipe"    # Landroid/widget/Button;
    .param p3, "gridPumps"    # Landroid/widget/GridLayout;
    .param p4, "ivFruit"    # Landroid/widget/ImageView;
    .param p5, "ivGlass"    # Landroid/widget/ImageView;
    .param p6, "ivGlassOutline"    # Landroid/widget/ImageView;
    .param p7, "leftFrame"    # Landroid/widget/FrameLayout;
    .param p8, "recipeItem"    # Landroid/widget/LinearLayout;
    .param p9, "rightContainer"    # Landroid/widget/LinearLayout;
    .param p10, "tvPump1"    # Landroid/widget/TextView;
    .param p11, "tvPump2"    # Landroid/widget/TextView;
    .param p12, "tvPump3"    # Landroid/widget/TextView;
    .param p13, "tvPump4"    # Landroid/widget/TextView;
    .param p14, "tvPump5"    # Landroid/widget/TextView;
    .param p15, "tvPump6"    # Landroid/widget/TextView;
    .param p16, "tvRecipeId"    # Landroid/widget/TextView;
    .param p17, "tvRecipeName"    # Landroid/widget/TextView;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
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
            "btnDeleteRecipe",
            "gridPumps",
            "ivFruit",
            "ivGlass",
            "ivGlassOutline",
            "leftFrame",
            "recipeItem",
            "rightContainer",
            "tvPump1",
            "tvPump2",
            "tvPump3",
            "tvPump4",
            "tvPump5",
            "tvPump6",
            "tvRecipeId",
            "tvRecipeName"
        }
    .end annotation

    .line 80
    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 81
    move-object/from16 v1, p1

    iput-object v1, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->rootView:Landroid/widget/LinearLayout;

    .line 82
    move-object/from16 v2, p2

    iput-object v2, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->btnDeleteRecipe:Landroid/widget/Button;

    .line 83
    move-object/from16 v3, p3

    iput-object v3, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->gridPumps:Landroid/widget/GridLayout;

    .line 84
    move-object/from16 v4, p4

    iput-object v4, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->ivFruit:Landroid/widget/ImageView;

    .line 85
    move-object/from16 v5, p5

    iput-object v5, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->ivGlass:Landroid/widget/ImageView;

    .line 86
    move-object/from16 v6, p6

    iput-object v6, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->ivGlassOutline:Landroid/widget/ImageView;

    .line 87
    move-object/from16 v7, p7

    iput-object v7, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->leftFrame:Landroid/widget/FrameLayout;

    .line 88
    move-object/from16 v8, p8

    iput-object v8, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->recipeItem:Landroid/widget/LinearLayout;

    .line 89
    move-object/from16 v9, p9

    iput-object v9, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->rightContainer:Landroid/widget/LinearLayout;

    .line 90
    move-object/from16 v10, p10

    iput-object v10, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump1:Landroid/widget/TextView;

    .line 91
    move-object/from16 v11, p11

    iput-object v11, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump2:Landroid/widget/TextView;

    .line 92
    move-object/from16 v12, p12

    iput-object v12, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump3:Landroid/widget/TextView;

    .line 93
    move-object/from16 v13, p13

    iput-object v13, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump4:Landroid/widget/TextView;

    .line 94
    move-object/from16 v14, p14

    iput-object v14, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump5:Landroid/widget/TextView;

    .line 95
    move-object/from16 v15, p15

    iput-object v15, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvPump6:Landroid/widget/TextView;

    .line 96
    move-object/from16 v1, p16

    iput-object v1, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvRecipeId:Landroid/widget/TextView;

    .line 97
    move-object/from16 v1, p17

    iput-object v1, v0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->tvRecipeName:Landroid/widget/TextView;

    .line 98
    return-void
.end method

.method public static bind(Landroid/view/View;)Lcom/example/myapplication/databinding/ItemRecipeBinding;
    .locals 21
    .param p0, "rootView"    # Landroid/view/View;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rootView"
        }
    .end annotation

    .line 127
    move-object/from16 v0, p0

    sget v1, Lcom/example/myapplication/R$id;->btn_delete_recipe:I

    .line 128
    .local v1, "id":I
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Landroid/widget/Button;

    .line 129
    .local v5, "btnDeleteRecipe":Landroid/widget/Button;
    if-eqz v5, :cond_e

    .line 133
    sget v1, Lcom/example/myapplication/R$id;->grid_pumps:I

    .line 134
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Landroid/widget/GridLayout;

    .line 135
    .local v6, "gridPumps":Landroid/widget/GridLayout;
    if-eqz v6, :cond_d

    .line 139
    sget v1, Lcom/example/myapplication/R$id;->iv_fruit:I

    .line 140
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Landroid/widget/ImageView;

    .line 141
    .local v7, "ivFruit":Landroid/widget/ImageView;
    if-eqz v7, :cond_c

    .line 145
    sget v1, Lcom/example/myapplication/R$id;->iv_glass:I

    .line 146
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Landroid/widget/ImageView;

    .line 147
    .local v8, "ivGlass":Landroid/widget/ImageView;
    if-eqz v8, :cond_b

    .line 151
    sget v1, Lcom/example/myapplication/R$id;->iv_glass_outline:I

    .line 152
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Landroid/widget/ImageView;

    .line 153
    .local v9, "ivGlassOutline":Landroid/widget/ImageView;
    if-eqz v9, :cond_a

    .line 157
    sget v1, Lcom/example/myapplication/R$id;->left_frame:I

    .line 158
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Landroid/widget/FrameLayout;

    .line 159
    .local v10, "leftFrame":Landroid/widget/FrameLayout;
    if-eqz v10, :cond_9

    .line 163
    move-object v11, v0

    check-cast v11, Landroid/widget/LinearLayout;

    .line 165
    .local v11, "recipeItem":Landroid/widget/LinearLayout;
    sget v1, Lcom/example/myapplication/R$id;->right_container:I

    .line 166
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Landroid/widget/LinearLayout;

    .line 167
    .local v12, "rightContainer":Landroid/widget/LinearLayout;
    if-eqz v12, :cond_8

    .line 171
    sget v1, Lcom/example/myapplication/R$id;->tv_pump1:I

    .line 172
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Landroid/widget/TextView;

    .line 173
    .local v13, "tvPump1":Landroid/widget/TextView;
    if-eqz v13, :cond_7

    .line 177
    sget v1, Lcom/example/myapplication/R$id;->tv_pump2:I

    .line 178
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Landroid/widget/TextView;

    .line 179
    .local v14, "tvPump2":Landroid/widget/TextView;
    if-eqz v14, :cond_6

    .line 183
    sget v1, Lcom/example/myapplication/R$id;->tv_pump3:I

    .line 184
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Landroid/widget/TextView;

    .line 185
    .local v15, "tvPump3":Landroid/widget/TextView;
    if-eqz v15, :cond_5

    .line 189
    sget v1, Lcom/example/myapplication/R$id;->tv_pump4:I

    .line 190
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v16, v2

    check-cast v16, Landroid/widget/TextView;

    .line 191
    .local v16, "tvPump4":Landroid/widget/TextView;
    if-eqz v16, :cond_4

    .line 195
    sget v1, Lcom/example/myapplication/R$id;->tv_pump5:I

    .line 196
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v17, v2

    check-cast v17, Landroid/widget/TextView;

    .line 197
    .local v17, "tvPump5":Landroid/widget/TextView;
    if-eqz v17, :cond_3

    .line 201
    sget v1, Lcom/example/myapplication/R$id;->tv_pump6:I

    .line 202
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v18, v2

    check-cast v18, Landroid/widget/TextView;

    .line 203
    .local v18, "tvPump6":Landroid/widget/TextView;
    if-eqz v18, :cond_2

    .line 207
    sget v1, Lcom/example/myapplication/R$id;->tv_recipe_id:I

    .line 208
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Landroid/widget/TextView;

    .line 209
    .local v19, "tvRecipeId":Landroid/widget/TextView;
    if-eqz v19, :cond_1

    .line 213
    sget v1, Lcom/example/myapplication/R$id;->tv_recipe_name:I

    .line 214
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Landroid/widget/TextView;

    .line 215
    .local v20, "tvRecipeName":Landroid/widget/TextView;
    if-eqz v20, :cond_0

    .line 219
    new-instance v3, Lcom/example/myapplication/databinding/ItemRecipeBinding;

    move-object v4, v0

    check-cast v4, Landroid/widget/LinearLayout;

    invoke-direct/range {v3 .. v20}, Lcom/example/myapplication/databinding/ItemRecipeBinding;-><init>(Landroid/widget/LinearLayout;Landroid/widget/Button;Landroid/widget/GridLayout;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/FrameLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    return-object v3

    .line 216
    :cond_0
    goto :goto_0

    .line 210
    .end local v20    # "tvRecipeName":Landroid/widget/TextView;
    :cond_1
    goto :goto_0

    .line 204
    .end local v19    # "tvRecipeId":Landroid/widget/TextView;
    :cond_2
    goto :goto_0

    .line 198
    .end local v18    # "tvPump6":Landroid/widget/TextView;
    :cond_3
    goto :goto_0

    .line 192
    .end local v17    # "tvPump5":Landroid/widget/TextView;
    :cond_4
    goto :goto_0

    .line 186
    .end local v16    # "tvPump4":Landroid/widget/TextView;
    :cond_5
    goto :goto_0

    .line 180
    .end local v15    # "tvPump3":Landroid/widget/TextView;
    :cond_6
    goto :goto_0

    .line 174
    .end local v14    # "tvPump2":Landroid/widget/TextView;
    :cond_7
    goto :goto_0

    .line 168
    .end local v13    # "tvPump1":Landroid/widget/TextView;
    :cond_8
    goto :goto_0

    .line 160
    .end local v11    # "recipeItem":Landroid/widget/LinearLayout;
    .end local v12    # "rightContainer":Landroid/widget/LinearLayout;
    :cond_9
    goto :goto_0

    .line 154
    .end local v10    # "leftFrame":Landroid/widget/FrameLayout;
    :cond_a
    goto :goto_0

    .line 148
    .end local v9    # "ivGlassOutline":Landroid/widget/ImageView;
    :cond_b
    goto :goto_0

    .line 142
    .end local v8    # "ivGlass":Landroid/widget/ImageView;
    :cond_c
    goto :goto_0

    .line 136
    .end local v7    # "ivFruit":Landroid/widget/ImageView;
    :cond_d
    goto :goto_0

    .line 130
    .end local v6    # "gridPumps":Landroid/widget/GridLayout;
    :cond_e
    nop

    .line 223
    .end local v5    # "btnDeleteRecipe":Landroid/widget/Button;
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v2

    .line 224
    .local v2, "missingId":Ljava/lang/String;
    new-instance v3, Ljava/lang/NullPointerException;

    const-string v4, "Missing required view with ID: "

    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v3
.end method

.method public static inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/ItemRecipeBinding;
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

    .line 108
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/example/myapplication/databinding/ItemRecipeBinding;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/ItemRecipeBinding;

    move-result-object v0

    return-object v0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/ItemRecipeBinding;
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

    .line 114
    sget v0, Lcom/example/myapplication/R$layout;->item_recipe:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 115
    .local v0, "root":Landroid/view/View;
    if-eqz p2, :cond_0

    .line 116
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 118
    :cond_0
    invoke-static {v0}, Lcom/example/myapplication/databinding/ItemRecipeBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/ItemRecipeBinding;

    move-result-object v1

    return-object v1
.end method


# virtual methods
.method public bridge synthetic getRoot()Landroid/view/View;
    .locals 1

    .line 22
    invoke-virtual {p0}, Lcom/example/myapplication/databinding/ItemRecipeBinding;->getRoot()Landroid/widget/LinearLayout;

    move-result-object v0

    return-object v0
.end method

.method public getRoot()Landroid/widget/LinearLayout;
    .locals 1

    .line 103
    iget-object v0, p0, Lcom/example/myapplication/databinding/ItemRecipeBinding;->rootView:Landroid/widget/LinearLayout;

    return-object v0
.end method
