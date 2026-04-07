.class public final Lcom/example/myapplication/databinding/ActivityMainBinding;
.super Ljava/lang/Object;
.source "ActivityMainBinding.java"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final bottomSection:Landroid/widget/LinearLayout;

.field public final btnAdminSettings:Landroid/widget/Button;

.field public final btnBrowseRecipes:Lcom/google/android/material/button/MaterialButton;

.field public final btnNum0:Lcom/google/android/material/button/MaterialButton;

.field public final btnNum1:Lcom/google/android/material/button/MaterialButton;

.field public final btnNum2:Lcom/google/android/material/button/MaterialButton;

.field public final btnNum3:Lcom/google/android/material/button/MaterialButton;

.field public final btnNum4:Lcom/google/android/material/button/MaterialButton;

.field public final btnNum5:Lcom/google/android/material/button/MaterialButton;

.field public final btnNum6:Lcom/google/android/material/button/MaterialButton;

.field public final btnNum7:Lcom/google/android/material/button/MaterialButton;

.field public final btnNum8:Lcom/google/android/material/button/MaterialButton;

.field public final btnNum9:Lcom/google/android/material/button/MaterialButton;

.field public final btnNumDelete:Lcom/google/android/material/button/MaterialButton;

.field public final btnRandom:Lcom/google/android/material/button/MaterialButton;

.field public final btnSend:Lcom/google/android/material/button/MaterialButton;

.field public final ivFruitDisplay:Landroid/widget/ImageView;

.field public final ivGlassDisplay:Landroid/widget/ImageView;

.field public final ivGlassOutline:Landroid/widget/ImageView;

.field public final ivPlaceholder:Landroid/widget/ImageView;

.field public final ivPlaceholderContainer:Landroid/widget/LinearLayout;

.field public final ivPlaceholderText:Landroid/widget/TextView;

.field public final mainContent:Landroid/widget/LinearLayout;

.field public final middleSection:Landroid/widget/FrameLayout;

.field public final recipeDisplayContainer:Landroid/widget/LinearLayout;

.field private final rootView:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final topButtons:Landroid/widget/LinearLayout;

.field public final tvRecipeDisplayName:Landroid/widget/TextView;

.field public final txtInputDisplay:Landroid/widget/TextView;


# direct methods
.method private constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/LinearLayout;Landroid/widget/Button;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/LinearLayout;Landroid/widget/FrameLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 16
    .param p1, "rootView"    # Landroidx/constraintlayout/widget/ConstraintLayout;
    .param p2, "bottomSection"    # Landroid/widget/LinearLayout;
    .param p3, "btnAdminSettings"    # Landroid/widget/Button;
    .param p4, "btnBrowseRecipes"    # Lcom/google/android/material/button/MaterialButton;
    .param p5, "btnNum0"    # Lcom/google/android/material/button/MaterialButton;
    .param p6, "btnNum1"    # Lcom/google/android/material/button/MaterialButton;
    .param p7, "btnNum2"    # Lcom/google/android/material/button/MaterialButton;
    .param p8, "btnNum3"    # Lcom/google/android/material/button/MaterialButton;
    .param p9, "btnNum4"    # Lcom/google/android/material/button/MaterialButton;
    .param p10, "btnNum5"    # Lcom/google/android/material/button/MaterialButton;
    .param p11, "btnNum6"    # Lcom/google/android/material/button/MaterialButton;
    .param p12, "btnNum7"    # Lcom/google/android/material/button/MaterialButton;
    .param p13, "btnNum8"    # Lcom/google/android/material/button/MaterialButton;
    .param p14, "btnNum9"    # Lcom/google/android/material/button/MaterialButton;
    .param p15, "btnNumDelete"    # Lcom/google/android/material/button/MaterialButton;
    .param p16, "btnRandom"    # Lcom/google/android/material/button/MaterialButton;
    .param p17, "btnSend"    # Lcom/google/android/material/button/MaterialButton;
    .param p18, "ivFruitDisplay"    # Landroid/widget/ImageView;
    .param p19, "ivGlassDisplay"    # Landroid/widget/ImageView;
    .param p20, "ivGlassOutline"    # Landroid/widget/ImageView;
    .param p21, "ivPlaceholder"    # Landroid/widget/ImageView;
    .param p22, "ivPlaceholderContainer"    # Landroid/widget/LinearLayout;
    .param p23, "ivPlaceholderText"    # Landroid/widget/TextView;
    .param p24, "mainContent"    # Landroid/widget/LinearLayout;
    .param p25, "middleSection"    # Landroid/widget/FrameLayout;
    .param p26, "recipeDisplayContainer"    # Landroid/widget/LinearLayout;
    .param p27, "topButtons"    # Landroid/widget/LinearLayout;
    .param p28, "tvRecipeDisplayName"    # Landroid/widget/TextView;
    .param p29, "txtInputDisplay"    # Landroid/widget/TextView;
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
            "bottomSection",
            "btnAdminSettings",
            "btnBrowseRecipes",
            "btnNum0",
            "btnNum1",
            "btnNum2",
            "btnNum3",
            "btnNum4",
            "btnNum5",
            "btnNum6",
            "btnNum7",
            "btnNum8",
            "btnNum9",
            "btnNumDelete",
            "btnRandom",
            "btnSend",
            "ivFruitDisplay",
            "ivGlassDisplay",
            "ivGlassOutline",
            "ivPlaceholder",
            "ivPlaceholderContainer",
            "ivPlaceholderText",
            "mainContent",
            "middleSection",
            "recipeDisplayContainer",
            "topButtons",
            "tvRecipeDisplayName",
            "txtInputDisplay"
        }
    .end annotation

    .line 138
    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 139
    move-object/from16 v1, p1

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->rootView:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 140
    move-object/from16 v2, p2

    iput-object v2, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->bottomSection:Landroid/widget/LinearLayout;

    .line 141
    move-object/from16 v3, p3

    iput-object v3, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnAdminSettings:Landroid/widget/Button;

    .line 142
    move-object/from16 v4, p4

    iput-object v4, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnBrowseRecipes:Lcom/google/android/material/button/MaterialButton;

    .line 143
    move-object/from16 v5, p5

    iput-object v5, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum0:Lcom/google/android/material/button/MaterialButton;

    .line 144
    move-object/from16 v6, p6

    iput-object v6, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum1:Lcom/google/android/material/button/MaterialButton;

    .line 145
    move-object/from16 v7, p7

    iput-object v7, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum2:Lcom/google/android/material/button/MaterialButton;

    .line 146
    move-object/from16 v8, p8

    iput-object v8, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum3:Lcom/google/android/material/button/MaterialButton;

    .line 147
    move-object/from16 v9, p9

    iput-object v9, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum4:Lcom/google/android/material/button/MaterialButton;

    .line 148
    move-object/from16 v10, p10

    iput-object v10, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum5:Lcom/google/android/material/button/MaterialButton;

    .line 149
    move-object/from16 v11, p11

    iput-object v11, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum6:Lcom/google/android/material/button/MaterialButton;

    .line 150
    move-object/from16 v12, p12

    iput-object v12, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum7:Lcom/google/android/material/button/MaterialButton;

    .line 151
    move-object/from16 v13, p13

    iput-object v13, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum8:Lcom/google/android/material/button/MaterialButton;

    .line 152
    move-object/from16 v14, p14

    iput-object v14, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum9:Lcom/google/android/material/button/MaterialButton;

    .line 153
    move-object/from16 v15, p15

    iput-object v15, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNumDelete:Lcom/google/android/material/button/MaterialButton;

    .line 154
    move-object/from16 v1, p16

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnRandom:Lcom/google/android/material/button/MaterialButton;

    .line 155
    move-object/from16 v1, p17

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnSend:Lcom/google/android/material/button/MaterialButton;

    .line 156
    move-object/from16 v1, p18

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivFruitDisplay:Landroid/widget/ImageView;

    .line 157
    move-object/from16 v1, p19

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivGlassDisplay:Landroid/widget/ImageView;

    .line 158
    move-object/from16 v1, p20

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivGlassOutline:Landroid/widget/ImageView;

    .line 159
    move-object/from16 v1, p21

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivPlaceholder:Landroid/widget/ImageView;

    .line 160
    move-object/from16 v1, p22

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivPlaceholderContainer:Landroid/widget/LinearLayout;

    .line 161
    move-object/from16 v1, p23

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivPlaceholderText:Landroid/widget/TextView;

    .line 162
    move-object/from16 v1, p24

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->mainContent:Landroid/widget/LinearLayout;

    .line 163
    move-object/from16 v1, p25

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->middleSection:Landroid/widget/FrameLayout;

    .line 164
    move-object/from16 v1, p26

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->recipeDisplayContainer:Landroid/widget/LinearLayout;

    .line 165
    move-object/from16 v1, p27

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->topButtons:Landroid/widget/LinearLayout;

    .line 166
    move-object/from16 v1, p28

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->tvRecipeDisplayName:Landroid/widget/TextView;

    .line 167
    move-object/from16 v1, p29

    iput-object v1, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    .line 168
    return-void
.end method

.method public static bind(Landroid/view/View;)Lcom/example/myapplication/databinding/ActivityMainBinding;
    .locals 33
    .param p0, "rootView"    # Landroid/view/View;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rootView"
        }
    .end annotation

    .line 197
    move-object/from16 v0, p0

    sget v1, Lcom/example/myapplication/R$id;->bottom_section:I

    .line 198
    .local v1, "id":I
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Landroid/widget/LinearLayout;

    .line 199
    .local v5, "bottomSection":Landroid/widget/LinearLayout;
    if-eqz v5, :cond_1a

    .line 203
    sget v1, Lcom/example/myapplication/R$id;->btn_admin_settings:I

    .line 204
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Landroid/widget/Button;

    .line 205
    .local v6, "btnAdminSettings":Landroid/widget/Button;
    if-eqz v6, :cond_19

    .line 209
    sget v1, Lcom/example/myapplication/R$id;->btn_browse_recipes:I

    .line 210
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Lcom/google/android/material/button/MaterialButton;

    .line 211
    .local v7, "btnBrowseRecipes":Lcom/google/android/material/button/MaterialButton;
    if-eqz v7, :cond_18

    .line 215
    sget v1, Lcom/example/myapplication/R$id;->btn_num_0:I

    .line 216
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Lcom/google/android/material/button/MaterialButton;

    .line 217
    .local v8, "btnNum0":Lcom/google/android/material/button/MaterialButton;
    if-eqz v8, :cond_17

    .line 221
    sget v1, Lcom/example/myapplication/R$id;->btn_num_1:I

    .line 222
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Lcom/google/android/material/button/MaterialButton;

    .line 223
    .local v9, "btnNum1":Lcom/google/android/material/button/MaterialButton;
    if-eqz v9, :cond_16

    .line 227
    sget v1, Lcom/example/myapplication/R$id;->btn_num_2:I

    .line 228
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Lcom/google/android/material/button/MaterialButton;

    .line 229
    .local v10, "btnNum2":Lcom/google/android/material/button/MaterialButton;
    if-eqz v10, :cond_15

    .line 233
    sget v1, Lcom/example/myapplication/R$id;->btn_num_3:I

    .line 234
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Lcom/google/android/material/button/MaterialButton;

    .line 235
    .local v11, "btnNum3":Lcom/google/android/material/button/MaterialButton;
    if-eqz v11, :cond_14

    .line 239
    sget v1, Lcom/example/myapplication/R$id;->btn_num_4:I

    .line 240
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Lcom/google/android/material/button/MaterialButton;

    .line 241
    .local v12, "btnNum4":Lcom/google/android/material/button/MaterialButton;
    if-eqz v12, :cond_13

    .line 245
    sget v1, Lcom/example/myapplication/R$id;->btn_num_5:I

    .line 246
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Lcom/google/android/material/button/MaterialButton;

    .line 247
    .local v13, "btnNum5":Lcom/google/android/material/button/MaterialButton;
    if-eqz v13, :cond_12

    .line 251
    sget v1, Lcom/example/myapplication/R$id;->btn_num_6:I

    .line 252
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Lcom/google/android/material/button/MaterialButton;

    .line 253
    .local v14, "btnNum6":Lcom/google/android/material/button/MaterialButton;
    if-eqz v14, :cond_11

    .line 257
    sget v1, Lcom/example/myapplication/R$id;->btn_num_7:I

    .line 258
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Lcom/google/android/material/button/MaterialButton;

    .line 259
    .local v15, "btnNum7":Lcom/google/android/material/button/MaterialButton;
    if-eqz v15, :cond_10

    .line 263
    sget v1, Lcom/example/myapplication/R$id;->btn_num_8:I

    .line 264
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v16, v2

    check-cast v16, Lcom/google/android/material/button/MaterialButton;

    .line 265
    .local v16, "btnNum8":Lcom/google/android/material/button/MaterialButton;
    if-eqz v16, :cond_f

    .line 269
    sget v1, Lcom/example/myapplication/R$id;->btn_num_9:I

    .line 270
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v17, v2

    check-cast v17, Lcom/google/android/material/button/MaterialButton;

    .line 271
    .local v17, "btnNum9":Lcom/google/android/material/button/MaterialButton;
    if-eqz v17, :cond_e

    .line 275
    sget v1, Lcom/example/myapplication/R$id;->btn_num_delete:I

    .line 276
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v18, v2

    check-cast v18, Lcom/google/android/material/button/MaterialButton;

    .line 277
    .local v18, "btnNumDelete":Lcom/google/android/material/button/MaterialButton;
    if-eqz v18, :cond_d

    .line 281
    sget v1, Lcom/example/myapplication/R$id;->btn_random:I

    .line 282
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Lcom/google/android/material/button/MaterialButton;

    .line 283
    .local v19, "btnRandom":Lcom/google/android/material/button/MaterialButton;
    if-eqz v19, :cond_c

    .line 287
    sget v1, Lcom/example/myapplication/R$id;->btn_send:I

    .line 288
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Lcom/google/android/material/button/MaterialButton;

    .line 289
    .local v20, "btnSend":Lcom/google/android/material/button/MaterialButton;
    if-eqz v20, :cond_b

    .line 293
    sget v1, Lcom/example/myapplication/R$id;->iv_fruit_display:I

    .line 294
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v21, v2

    check-cast v21, Landroid/widget/ImageView;

    .line 295
    .local v21, "ivFruitDisplay":Landroid/widget/ImageView;
    if-eqz v21, :cond_a

    .line 299
    sget v1, Lcom/example/myapplication/R$id;->iv_glass_display:I

    .line 300
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v22, v2

    check-cast v22, Landroid/widget/ImageView;

    .line 301
    .local v22, "ivGlassDisplay":Landroid/widget/ImageView;
    if-eqz v22, :cond_9

    .line 305
    sget v1, Lcom/example/myapplication/R$id;->iv_glass_outline:I

    .line 306
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v23, v2

    check-cast v23, Landroid/widget/ImageView;

    .line 307
    .local v23, "ivGlassOutline":Landroid/widget/ImageView;
    if-eqz v23, :cond_8

    .line 311
    sget v1, Lcom/example/myapplication/R$id;->iv_placeholder:I

    .line 312
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v24, v2

    check-cast v24, Landroid/widget/ImageView;

    .line 313
    .local v24, "ivPlaceholder":Landroid/widget/ImageView;
    if-eqz v24, :cond_7

    .line 317
    sget v1, Lcom/example/myapplication/R$id;->iv_placeholder_container:I

    .line 318
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v25, v2

    check-cast v25, Landroid/widget/LinearLayout;

    .line 319
    .local v25, "ivPlaceholderContainer":Landroid/widget/LinearLayout;
    if-eqz v25, :cond_6

    .line 323
    sget v1, Lcom/example/myapplication/R$id;->iv_placeholder_text:I

    .line 324
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v26, v2

    check-cast v26, Landroid/widget/TextView;

    .line 325
    .local v26, "ivPlaceholderText":Landroid/widget/TextView;
    if-eqz v26, :cond_5

    .line 329
    sget v1, Lcom/example/myapplication/R$id;->main_content:I

    .line 330
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v27, v2

    check-cast v27, Landroid/widget/LinearLayout;

    .line 332
    .local v27, "mainContent":Landroid/widget/LinearLayout;
    sget v1, Lcom/example/myapplication/R$id;->middle_section:I

    .line 333
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v28, v2

    check-cast v28, Landroid/widget/FrameLayout;

    .line 334
    .local v28, "middleSection":Landroid/widget/FrameLayout;
    if-eqz v28, :cond_4

    .line 338
    sget v1, Lcom/example/myapplication/R$id;->recipe_display_container:I

    .line 339
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v29, v2

    check-cast v29, Landroid/widget/LinearLayout;

    .line 340
    .local v29, "recipeDisplayContainer":Landroid/widget/LinearLayout;
    if-eqz v29, :cond_3

    .line 344
    sget v1, Lcom/example/myapplication/R$id;->top_buttons:I

    .line 345
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v30, v2

    check-cast v30, Landroid/widget/LinearLayout;

    .line 346
    .local v30, "topButtons":Landroid/widget/LinearLayout;
    if-eqz v30, :cond_2

    .line 350
    sget v1, Lcom/example/myapplication/R$id;->tv_recipe_display_name:I

    .line 351
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v31, v2

    check-cast v31, Landroid/widget/TextView;

    .line 352
    .local v31, "tvRecipeDisplayName":Landroid/widget/TextView;
    if-eqz v31, :cond_1

    .line 356
    sget v1, Lcom/example/myapplication/R$id;->txt_input_display:I

    .line 357
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v32, v2

    check-cast v32, Landroid/widget/TextView;

    .line 358
    .local v32, "txtInputDisplay":Landroid/widget/TextView;
    if-eqz v32, :cond_0

    .line 362
    new-instance v3, Lcom/example/myapplication/databinding/ActivityMainBinding;

    move-object v4, v0

    check-cast v4, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-direct/range {v3 .. v32}, Lcom/example/myapplication/databinding/ActivityMainBinding;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/LinearLayout;Landroid/widget/Button;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/LinearLayout;Landroid/widget/FrameLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/TextView;)V

    return-object v3

    .line 359
    :cond_0
    goto :goto_0

    .line 353
    .end local v32    # "txtInputDisplay":Landroid/widget/TextView;
    :cond_1
    goto :goto_0

    .line 347
    .end local v31    # "tvRecipeDisplayName":Landroid/widget/TextView;
    :cond_2
    goto :goto_0

    .line 341
    .end local v30    # "topButtons":Landroid/widget/LinearLayout;
    :cond_3
    goto :goto_0

    .line 335
    .end local v29    # "recipeDisplayContainer":Landroid/widget/LinearLayout;
    :cond_4
    goto :goto_0

    .line 326
    .end local v27    # "mainContent":Landroid/widget/LinearLayout;
    .end local v28    # "middleSection":Landroid/widget/FrameLayout;
    :cond_5
    goto :goto_0

    .line 320
    .end local v26    # "ivPlaceholderText":Landroid/widget/TextView;
    :cond_6
    goto :goto_0

    .line 314
    .end local v25    # "ivPlaceholderContainer":Landroid/widget/LinearLayout;
    :cond_7
    goto :goto_0

    .line 308
    .end local v24    # "ivPlaceholder":Landroid/widget/ImageView;
    :cond_8
    goto :goto_0

    .line 302
    .end local v23    # "ivGlassOutline":Landroid/widget/ImageView;
    :cond_9
    goto :goto_0

    .line 296
    .end local v22    # "ivGlassDisplay":Landroid/widget/ImageView;
    :cond_a
    goto :goto_0

    .line 290
    .end local v21    # "ivFruitDisplay":Landroid/widget/ImageView;
    :cond_b
    goto :goto_0

    .line 284
    .end local v20    # "btnSend":Lcom/google/android/material/button/MaterialButton;
    :cond_c
    goto :goto_0

    .line 278
    .end local v19    # "btnRandom":Lcom/google/android/material/button/MaterialButton;
    :cond_d
    goto :goto_0

    .line 272
    .end local v18    # "btnNumDelete":Lcom/google/android/material/button/MaterialButton;
    :cond_e
    goto :goto_0

    .line 266
    .end local v17    # "btnNum9":Lcom/google/android/material/button/MaterialButton;
    :cond_f
    goto :goto_0

    .line 260
    .end local v16    # "btnNum8":Lcom/google/android/material/button/MaterialButton;
    :cond_10
    goto :goto_0

    .line 254
    .end local v15    # "btnNum7":Lcom/google/android/material/button/MaterialButton;
    :cond_11
    goto :goto_0

    .line 248
    .end local v14    # "btnNum6":Lcom/google/android/material/button/MaterialButton;
    :cond_12
    goto :goto_0

    .line 242
    .end local v13    # "btnNum5":Lcom/google/android/material/button/MaterialButton;
    :cond_13
    goto :goto_0

    .line 236
    .end local v12    # "btnNum4":Lcom/google/android/material/button/MaterialButton;
    :cond_14
    goto :goto_0

    .line 230
    .end local v11    # "btnNum3":Lcom/google/android/material/button/MaterialButton;
    :cond_15
    goto :goto_0

    .line 224
    .end local v10    # "btnNum2":Lcom/google/android/material/button/MaterialButton;
    :cond_16
    goto :goto_0

    .line 218
    .end local v9    # "btnNum1":Lcom/google/android/material/button/MaterialButton;
    :cond_17
    goto :goto_0

    .line 212
    .end local v8    # "btnNum0":Lcom/google/android/material/button/MaterialButton;
    :cond_18
    goto :goto_0

    .line 206
    .end local v7    # "btnBrowseRecipes":Lcom/google/android/material/button/MaterialButton;
    :cond_19
    goto :goto_0

    .line 200
    .end local v6    # "btnAdminSettings":Landroid/widget/Button;
    :cond_1a
    nop

    .line 368
    .end local v5    # "bottomSection":Landroid/widget/LinearLayout;
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v2

    .line 369
    .local v2, "missingId":Ljava/lang/String;
    new-instance v3, Ljava/lang/NullPointerException;

    const-string v4, "Missing required view with ID: "

    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v3
.end method

.method public static inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/ActivityMainBinding;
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

    .line 178
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/example/myapplication/databinding/ActivityMainBinding;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/ActivityMainBinding;

    move-result-object v0

    return-object v0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/ActivityMainBinding;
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

    .line 184
    sget v0, Lcom/example/myapplication/R$layout;->activity_main:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 185
    .local v0, "root":Landroid/view/View;
    if-eqz p2, :cond_0

    .line 186
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 188
    :cond_0
    invoke-static {v0}, Lcom/example/myapplication/databinding/ActivityMainBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/ActivityMainBinding;

    move-result-object v1

    return-object v1
.end method


# virtual methods
.method public bridge synthetic getRoot()Landroid/view/View;
    .locals 1

    .line 23
    invoke-virtual {p0}, Lcom/example/myapplication/databinding/ActivityMainBinding;->getRoot()Landroidx/constraintlayout/widget/ConstraintLayout;

    move-result-object v0

    return-object v0
.end method

.method public getRoot()Landroidx/constraintlayout/widget/ConstraintLayout;
    .locals 1

    .line 173
    iget-object v0, p0, Lcom/example/myapplication/databinding/ActivityMainBinding;->rootView:Landroidx/constraintlayout/widget/ConstraintLayout;

    return-object v0
.end method
