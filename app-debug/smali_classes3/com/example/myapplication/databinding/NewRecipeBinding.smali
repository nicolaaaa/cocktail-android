.class public final Lcom/example/myapplication/databinding/NewRecipeBinding;
.super Ljava/lang/Object;
.source "NewRecipeBinding.java"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

.field public final colorPreview:Landroid/view/View;

.field public final fruitOption1:Landroid/widget/ImageView;

.field public final fruitOption2:Landroid/widget/ImageView;

.field public final fruitOption3:Landroid/widget/ImageView;

.field public final fruitOption4:Landroid/widget/ImageView;

.field public final fruitOption5:Landroid/widget/ImageView;

.field public final fruitOption6:Landroid/widget/ImageView;

.field public final imageOption1:Landroid/widget/ImageView;

.field public final imageOption2:Landroid/widget/ImageView;

.field public final imageOption3:Landroid/widget/ImageView;

.field public final mainLinearLayout:Landroid/widget/LinearLayout;

.field public final numberPicker1:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final numberPicker2:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final numberPicker3:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final numberPicker4:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final numberPicker5:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final numberPicker6:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final recipeNameInput:Landroid/widget/EditText;

.field private final rootView:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

.field public final saveRecipeButton:Lcom/google/android/material/button/MaterialButton;

.field public final tagsContainer:Lcom/google/android/flexbox/FlexboxLayout;


# direct methods
.method private constructor <init>(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Landroid/widget/EditText;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/flexbox/FlexboxLayout;)V
    .locals 16
    .param p1, "rootView"    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
    .param p2, "colorPickerView"    # Lcom/skydoves/colorpickerview/ColorPickerView;
    .param p3, "colorPreview"    # Landroid/view/View;
    .param p4, "fruitOption1"    # Landroid/widget/ImageView;
    .param p5, "fruitOption2"    # Landroid/widget/ImageView;
    .param p6, "fruitOption3"    # Landroid/widget/ImageView;
    .param p7, "fruitOption4"    # Landroid/widget/ImageView;
    .param p8, "fruitOption5"    # Landroid/widget/ImageView;
    .param p9, "fruitOption6"    # Landroid/widget/ImageView;
    .param p10, "imageOption1"    # Landroid/widget/ImageView;
    .param p11, "imageOption2"    # Landroid/widget/ImageView;
    .param p12, "imageOption3"    # Landroid/widget/ImageView;
    .param p13, "mainLinearLayout"    # Landroid/widget/LinearLayout;
    .param p14, "numberPicker1"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p15, "numberPicker2"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p16, "numberPicker3"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p17, "numberPicker4"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p18, "numberPicker5"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p19, "numberPicker6"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p20, "recipeNameInput"    # Landroid/widget/EditText;
    .param p21, "saveRecipeButton"    # Lcom/google/android/material/button/MaterialButton;
    .param p22, "tagsContainer"    # Lcom/google/android/flexbox/FlexboxLayout;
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
            0x0
        }
        names = {
            "rootView",
            "colorPickerView",
            "colorPreview",
            "fruitOption1",
            "fruitOption2",
            "fruitOption3",
            "fruitOption4",
            "fruitOption5",
            "fruitOption6",
            "imageOption1",
            "imageOption2",
            "imageOption3",
            "mainLinearLayout",
            "numberPicker1",
            "numberPicker2",
            "numberPicker3",
            "numberPicker4",
            "numberPicker5",
            "numberPicker6",
            "recipeNameInput",
            "saveRecipeButton",
            "tagsContainer"
        }
    .end annotation

    .line 116
    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 117
    move-object/from16 v1, p1

    iput-object v1, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->rootView:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 118
    move-object/from16 v2, p2

    iput-object v2, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    .line 119
    move-object/from16 v3, p3

    iput-object v3, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->colorPreview:Landroid/view/View;

    .line 120
    move-object/from16 v4, p4

    iput-object v4, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption1:Landroid/widget/ImageView;

    .line 121
    move-object/from16 v5, p5

    iput-object v5, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption2:Landroid/widget/ImageView;

    .line 122
    move-object/from16 v6, p6

    iput-object v6, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption3:Landroid/widget/ImageView;

    .line 123
    move-object/from16 v7, p7

    iput-object v7, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption4:Landroid/widget/ImageView;

    .line 124
    move-object/from16 v8, p8

    iput-object v8, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption5:Landroid/widget/ImageView;

    .line 125
    move-object/from16 v9, p9

    iput-object v9, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->fruitOption6:Landroid/widget/ImageView;

    .line 126
    move-object/from16 v10, p10

    iput-object v10, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption1:Landroid/widget/ImageView;

    .line 127
    move-object/from16 v11, p11

    iput-object v11, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption2:Landroid/widget/ImageView;

    .line 128
    move-object/from16 v12, p12

    iput-object v12, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->imageOption3:Landroid/widget/ImageView;

    .line 129
    move-object/from16 v13, p13

    iput-object v13, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->mainLinearLayout:Landroid/widget/LinearLayout;

    .line 130
    move-object/from16 v14, p14

    iput-object v14, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker1:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 131
    move-object/from16 v15, p15

    iput-object v15, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker2:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 132
    move-object/from16 v1, p16

    iput-object v1, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker3:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 133
    move-object/from16 v1, p17

    iput-object v1, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker4:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 134
    move-object/from16 v1, p18

    iput-object v1, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker5:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 135
    move-object/from16 v1, p19

    iput-object v1, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->numberPicker6:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 136
    move-object/from16 v1, p20

    iput-object v1, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->recipeNameInput:Landroid/widget/EditText;

    .line 137
    move-object/from16 v1, p21

    iput-object v1, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->saveRecipeButton:Lcom/google/android/material/button/MaterialButton;

    .line 138
    move-object/from16 v1, p22

    iput-object v1, v0, Lcom/example/myapplication/databinding/NewRecipeBinding;->tagsContainer:Lcom/google/android/flexbox/FlexboxLayout;

    .line 139
    return-void
.end method

.method public static bind(Landroid/view/View;)Lcom/example/myapplication/databinding/NewRecipeBinding;
    .locals 31
    .param p0, "rootView"    # Landroid/view/View;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rootView"
        }
    .end annotation

    .line 168
    move-object/from16 v0, p0

    sget v1, Lcom/example/myapplication/R$id;->colorPickerView:I

    .line 169
    .local v1, "id":I
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lcom/skydoves/colorpickerview/ColorPickerView;

    .line 170
    .local v5, "colorPickerView":Lcom/skydoves/colorpickerview/ColorPickerView;
    if-eqz v5, :cond_13

    .line 174
    sget v1, Lcom/example/myapplication/R$id;->color_preview:I

    .line 175
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v6

    .line 176
    .local v6, "colorPreview":Landroid/view/View;
    if-eqz v6, :cond_12

    .line 180
    sget v1, Lcom/example/myapplication/R$id;->fruit_option_1:I

    .line 181
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Landroid/widget/ImageView;

    .line 182
    .local v7, "fruitOption1":Landroid/widget/ImageView;
    if-eqz v7, :cond_11

    .line 186
    sget v1, Lcom/example/myapplication/R$id;->fruit_option_2:I

    .line 187
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Landroid/widget/ImageView;

    .line 188
    .local v8, "fruitOption2":Landroid/widget/ImageView;
    if-eqz v8, :cond_10

    .line 192
    sget v1, Lcom/example/myapplication/R$id;->fruit_option_3:I

    .line 193
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Landroid/widget/ImageView;

    .line 194
    .local v9, "fruitOption3":Landroid/widget/ImageView;
    if-eqz v9, :cond_f

    .line 198
    sget v1, Lcom/example/myapplication/R$id;->fruit_option_4:I

    .line 199
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Landroid/widget/ImageView;

    .line 200
    .local v10, "fruitOption4":Landroid/widget/ImageView;
    if-eqz v10, :cond_e

    .line 204
    sget v1, Lcom/example/myapplication/R$id;->fruit_option_5:I

    .line 205
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Landroid/widget/ImageView;

    .line 206
    .local v11, "fruitOption5":Landroid/widget/ImageView;
    if-eqz v11, :cond_d

    .line 210
    sget v1, Lcom/example/myapplication/R$id;->fruit_option_6:I

    .line 211
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Landroid/widget/ImageView;

    .line 212
    .local v12, "fruitOption6":Landroid/widget/ImageView;
    if-eqz v12, :cond_c

    .line 216
    sget v1, Lcom/example/myapplication/R$id;->image_option_1:I

    .line 217
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Landroid/widget/ImageView;

    .line 218
    .local v13, "imageOption1":Landroid/widget/ImageView;
    if-eqz v13, :cond_b

    .line 222
    sget v1, Lcom/example/myapplication/R$id;->image_option_2:I

    .line 223
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Landroid/widget/ImageView;

    .line 224
    .local v14, "imageOption2":Landroid/widget/ImageView;
    if-eqz v14, :cond_a

    .line 228
    sget v1, Lcom/example/myapplication/R$id;->image_option_3:I

    .line 229
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Landroid/widget/ImageView;

    .line 230
    .local v15, "imageOption3":Landroid/widget/ImageView;
    if-eqz v15, :cond_9

    .line 234
    sget v1, Lcom/example/myapplication/R$id;->main_linear_layout:I

    .line 235
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v16, v2

    check-cast v16, Landroid/widget/LinearLayout;

    .line 237
    .local v16, "mainLinearLayout":Landroid/widget/LinearLayout;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_1:I

    .line 238
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    .line 239
    .local v2, "numberPicker1":Landroid/view/View;
    if-eqz v2, :cond_8

    .line 242
    invoke-static {v2}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v17

    .line 244
    .local v17, "binding_numberPicker1":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_2:I

    .line 245
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v26

    .line 246
    .local v26, "numberPicker2":Landroid/view/View;
    if-eqz v26, :cond_7

    .line 249
    invoke-static/range {v26 .. v26}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v18

    .line 251
    .local v18, "binding_numberPicker2":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_3:I

    .line 252
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v27

    .line 253
    .local v27, "numberPicker3":Landroid/view/View;
    if-eqz v27, :cond_6

    .line 256
    invoke-static/range {v27 .. v27}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v19

    .line 258
    .local v19, "binding_numberPicker3":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_4:I

    .line 259
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v28

    .line 260
    .local v28, "numberPicker4":Landroid/view/View;
    if-eqz v28, :cond_5

    .line 263
    invoke-static/range {v28 .. v28}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v20

    .line 265
    .local v20, "binding_numberPicker4":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_5:I

    .line 266
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v29

    .line 267
    .local v29, "numberPicker5":Landroid/view/View;
    if-eqz v29, :cond_4

    .line 270
    invoke-static/range {v29 .. v29}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v21

    .line 272
    .local v21, "binding_numberPicker5":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_6:I

    .line 273
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v30

    .line 274
    .local v30, "numberPicker6":Landroid/view/View;
    if-eqz v30, :cond_3

    .line 277
    invoke-static/range {v30 .. v30}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v22

    .line 279
    .local v22, "binding_numberPicker6":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->recipe_name_input:I

    .line 280
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v23, v3

    check-cast v23, Landroid/widget/EditText;

    .line 281
    .local v23, "recipeNameInput":Landroid/widget/EditText;
    if-eqz v23, :cond_2

    .line 285
    sget v1, Lcom/example/myapplication/R$id;->save_recipe_button:I

    .line 286
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v24, v3

    check-cast v24, Lcom/google/android/material/button/MaterialButton;

    .line 287
    .local v24, "saveRecipeButton":Lcom/google/android/material/button/MaterialButton;
    if-eqz v24, :cond_1

    .line 291
    sget v1, Lcom/example/myapplication/R$id;->tags_container:I

    .line 292
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v25, v3

    check-cast v25, Lcom/google/android/flexbox/FlexboxLayout;

    .line 293
    .local v25, "tagsContainer":Lcom/google/android/flexbox/FlexboxLayout;
    if-eqz v25, :cond_0

    .line 297
    new-instance v3, Lcom/example/myapplication/databinding/NewRecipeBinding;

    move-object v4, v0

    check-cast v4, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    invoke-direct/range {v3 .. v25}, Lcom/example/myapplication/databinding/NewRecipeBinding;-><init>(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Landroid/widget/EditText;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/flexbox/FlexboxLayout;)V

    return-object v3

    .line 294
    :cond_0
    goto :goto_0

    .line 288
    .end local v25    # "tagsContainer":Lcom/google/android/flexbox/FlexboxLayout;
    :cond_1
    goto :goto_0

    .line 282
    .end local v24    # "saveRecipeButton":Lcom/google/android/material/button/MaterialButton;
    :cond_2
    goto :goto_0

    .line 275
    .end local v22    # "binding_numberPicker6":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v23    # "recipeNameInput":Landroid/widget/EditText;
    :cond_3
    goto :goto_0

    .line 268
    .end local v21    # "binding_numberPicker5":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v30    # "numberPicker6":Landroid/view/View;
    :cond_4
    goto :goto_0

    .line 261
    .end local v20    # "binding_numberPicker4":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v29    # "numberPicker5":Landroid/view/View;
    :cond_5
    goto :goto_0

    .line 254
    .end local v19    # "binding_numberPicker3":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v28    # "numberPicker4":Landroid/view/View;
    :cond_6
    goto :goto_0

    .line 247
    .end local v18    # "binding_numberPicker2":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v27    # "numberPicker3":Landroid/view/View;
    :cond_7
    goto :goto_0

    .line 240
    .end local v17    # "binding_numberPicker1":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v26    # "numberPicker2":Landroid/view/View;
    :cond_8
    goto :goto_0

    .line 231
    .end local v2    # "numberPicker1":Landroid/view/View;
    .end local v16    # "mainLinearLayout":Landroid/widget/LinearLayout;
    :cond_9
    goto :goto_0

    .line 225
    .end local v15    # "imageOption3":Landroid/widget/ImageView;
    :cond_a
    goto :goto_0

    .line 219
    .end local v14    # "imageOption2":Landroid/widget/ImageView;
    :cond_b
    goto :goto_0

    .line 213
    .end local v13    # "imageOption1":Landroid/widget/ImageView;
    :cond_c
    goto :goto_0

    .line 207
    .end local v12    # "fruitOption6":Landroid/widget/ImageView;
    :cond_d
    goto :goto_0

    .line 201
    .end local v11    # "fruitOption5":Landroid/widget/ImageView;
    :cond_e
    goto :goto_0

    .line 195
    .end local v10    # "fruitOption4":Landroid/widget/ImageView;
    :cond_f
    goto :goto_0

    .line 189
    .end local v9    # "fruitOption3":Landroid/widget/ImageView;
    :cond_10
    goto :goto_0

    .line 183
    .end local v8    # "fruitOption2":Landroid/widget/ImageView;
    :cond_11
    goto :goto_0

    .line 177
    .end local v7    # "fruitOption1":Landroid/widget/ImageView;
    :cond_12
    goto :goto_0

    .line 171
    .end local v6    # "colorPreview":Landroid/view/View;
    :cond_13
    nop

    .line 304
    .end local v5    # "colorPickerView":Lcom/skydoves/colorpickerview/ColorPickerView;
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v2

    .line 305
    .local v2, "missingId":Ljava/lang/String;
    new-instance v3, Ljava/lang/NullPointerException;

    const-string v4, "Missing required view with ID: "

    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v3
.end method

.method public static inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/NewRecipeBinding;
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

    .line 149
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/example/myapplication/databinding/NewRecipeBinding;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/NewRecipeBinding;

    move-result-object v0

    return-object v0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/NewRecipeBinding;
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

    .line 155
    sget v0, Lcom/example/myapplication/R$layout;->new_recipe:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 156
    .local v0, "root":Landroid/view/View;
    if-eqz p2, :cond_0

    .line 157
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 159
    :cond_0
    invoke-static {v0}, Lcom/example/myapplication/databinding/NewRecipeBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/NewRecipeBinding;

    move-result-object v1

    return-object v1
.end method


# virtual methods
.method public bridge synthetic getRoot()Landroid/view/View;
    .locals 1

    .line 23
    invoke-virtual {p0}, Lcom/example/myapplication/databinding/NewRecipeBinding;->getRoot()Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    move-result-object v0

    return-object v0
.end method

.method public getRoot()Landroidx/coordinatorlayout/widget/CoordinatorLayout;
    .locals 1

    .line 144
    iget-object v0, p0, Lcom/example/myapplication/databinding/NewRecipeBinding;->rootView:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    return-object v0
.end method
