.class public final Lcom/example/myapplication/databinding/TestBinding;
.super Ljava/lang/Object;
.source "TestBinding.java"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final containerLinearLayout:Landroid/widget/LinearLayout;

.field public final mainLinearLayout:Landroid/widget/LinearLayout;

.field public final numberPicker1:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final numberPicker2:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final numberPicker3:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final numberPicker4:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final numberPicker5:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field public final numberPicker6:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

.field private final rootView:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

.field public final sendButton1:Lcom/google/android/material/button/MaterialButton;

.field public final sendButton2:Lcom/google/android/material/button/MaterialButton;

.field public final sendButton3:Lcom/google/android/material/button/MaterialButton;

.field public final sendButton4:Lcom/google/android/material/button/MaterialButton;

.field public final sendButton5:Lcom/google/android/material/button/MaterialButton;

.field public final sendButton6:Lcom/google/android/material/button/MaterialButton;


# direct methods
.method private constructor <init>(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;)V
    .locals 16
    .param p1, "rootView"    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
    .param p2, "containerLinearLayout"    # Landroid/widget/LinearLayout;
    .param p3, "mainLinearLayout"    # Landroid/widget/LinearLayout;
    .param p4, "numberPicker1"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p5, "numberPicker2"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p6, "numberPicker3"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p7, "numberPicker4"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p8, "numberPicker5"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p9, "numberPicker6"    # Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .param p10, "sendButton1"    # Lcom/google/android/material/button/MaterialButton;
    .param p11, "sendButton2"    # Lcom/google/android/material/button/MaterialButton;
    .param p12, "sendButton3"    # Lcom/google/android/material/button/MaterialButton;
    .param p13, "sendButton4"    # Lcom/google/android/material/button/MaterialButton;
    .param p14, "sendButton5"    # Lcom/google/android/material/button/MaterialButton;
    .param p15, "sendButton6"    # Lcom/google/android/material/button/MaterialButton;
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
            0x0
        }
        names = {
            "rootView",
            "containerLinearLayout",
            "mainLinearLayout",
            "numberPicker1",
            "numberPicker2",
            "numberPicker3",
            "numberPicker4",
            "numberPicker5",
            "numberPicker6",
            "sendButton1",
            "sendButton2",
            "sendButton3",
            "sendButton4",
            "sendButton5",
            "sendButton6"
        }
    .end annotation

    .line 75
    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 76
    move-object/from16 v1, p1

    iput-object v1, v0, Lcom/example/myapplication/databinding/TestBinding;->rootView:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 77
    move-object/from16 v2, p2

    iput-object v2, v0, Lcom/example/myapplication/databinding/TestBinding;->containerLinearLayout:Landroid/widget/LinearLayout;

    .line 78
    move-object/from16 v3, p3

    iput-object v3, v0, Lcom/example/myapplication/databinding/TestBinding;->mainLinearLayout:Landroid/widget/LinearLayout;

    .line 79
    move-object/from16 v4, p4

    iput-object v4, v0, Lcom/example/myapplication/databinding/TestBinding;->numberPicker1:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 80
    move-object/from16 v5, p5

    iput-object v5, v0, Lcom/example/myapplication/databinding/TestBinding;->numberPicker2:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 81
    move-object/from16 v6, p6

    iput-object v6, v0, Lcom/example/myapplication/databinding/TestBinding;->numberPicker3:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 82
    move-object/from16 v7, p7

    iput-object v7, v0, Lcom/example/myapplication/databinding/TestBinding;->numberPicker4:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 83
    move-object/from16 v8, p8

    iput-object v8, v0, Lcom/example/myapplication/databinding/TestBinding;->numberPicker5:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 84
    move-object/from16 v9, p9

    iput-object v9, v0, Lcom/example/myapplication/databinding/TestBinding;->numberPicker6:Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    .line 85
    move-object/from16 v10, p10

    iput-object v10, v0, Lcom/example/myapplication/databinding/TestBinding;->sendButton1:Lcom/google/android/material/button/MaterialButton;

    .line 86
    move-object/from16 v11, p11

    iput-object v11, v0, Lcom/example/myapplication/databinding/TestBinding;->sendButton2:Lcom/google/android/material/button/MaterialButton;

    .line 87
    move-object/from16 v12, p12

    iput-object v12, v0, Lcom/example/myapplication/databinding/TestBinding;->sendButton3:Lcom/google/android/material/button/MaterialButton;

    .line 88
    move-object/from16 v13, p13

    iput-object v13, v0, Lcom/example/myapplication/databinding/TestBinding;->sendButton4:Lcom/google/android/material/button/MaterialButton;

    .line 89
    move-object/from16 v14, p14

    iput-object v14, v0, Lcom/example/myapplication/databinding/TestBinding;->sendButton5:Lcom/google/android/material/button/MaterialButton;

    .line 90
    move-object/from16 v15, p15

    iput-object v15, v0, Lcom/example/myapplication/databinding/TestBinding;->sendButton6:Lcom/google/android/material/button/MaterialButton;

    .line 91
    return-void
.end method

.method public static bind(Landroid/view/View;)Lcom/example/myapplication/databinding/TestBinding;
    .locals 24
    .param p0, "rootView"    # Landroid/view/View;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rootView"
        }
    .end annotation

    .line 120
    move-object/from16 v0, p0

    sget v1, Lcom/example/myapplication/R$id;->container_linear_layout:I

    .line 121
    .local v1, "id":I
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Landroid/widget/LinearLayout;

    .line 122
    .local v5, "containerLinearLayout":Landroid/widget/LinearLayout;
    if-eqz v5, :cond_d

    .line 126
    sget v1, Lcom/example/myapplication/R$id;->main_linear_layout:I

    .line 127
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Landroid/widget/LinearLayout;

    .line 128
    .local v6, "mainLinearLayout":Landroid/widget/LinearLayout;
    if-eqz v6, :cond_c

    .line 132
    sget v1, Lcom/example/myapplication/R$id;->number_picker_1:I

    .line 133
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    .line 134
    .local v2, "numberPicker1":Landroid/view/View;
    if-eqz v2, :cond_b

    .line 137
    invoke-static {v2}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v7

    .line 139
    .local v7, "binding_numberPicker1":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_2:I

    .line 140
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v19

    .line 141
    .local v19, "numberPicker2":Landroid/view/View;
    if-eqz v19, :cond_a

    .line 144
    invoke-static/range {v19 .. v19}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v8

    .line 146
    .local v8, "binding_numberPicker2":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_3:I

    .line 147
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v20

    .line 148
    .local v20, "numberPicker3":Landroid/view/View;
    if-eqz v20, :cond_9

    .line 151
    invoke-static/range {v20 .. v20}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v9

    .line 153
    .local v9, "binding_numberPicker3":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_4:I

    .line 154
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v21

    .line 155
    .local v21, "numberPicker4":Landroid/view/View;
    if-eqz v21, :cond_8

    .line 158
    invoke-static/range {v21 .. v21}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v10

    .line 160
    .local v10, "binding_numberPicker4":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_5:I

    .line 161
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v22

    .line 162
    .local v22, "numberPicker5":Landroid/view/View;
    if-eqz v22, :cond_7

    .line 165
    invoke-static/range {v22 .. v22}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v11

    .line 167
    .local v11, "binding_numberPicker5":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->number_picker_6:I

    .line 168
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v23

    .line 169
    .local v23, "numberPicker6":Landroid/view/View;
    if-eqz v23, :cond_6

    .line 172
    invoke-static/range {v23 .. v23}, Lcom/example/myapplication/databinding/CustomNumberPickerBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/CustomNumberPickerBinding;

    move-result-object v12

    .line 174
    .local v12, "binding_numberPicker6":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    sget v1, Lcom/example/myapplication/R$id;->send_button_1:I

    .line 175
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v13, v3

    check-cast v13, Lcom/google/android/material/button/MaterialButton;

    .line 176
    .local v13, "sendButton1":Lcom/google/android/material/button/MaterialButton;
    if-eqz v13, :cond_5

    .line 180
    sget v1, Lcom/example/myapplication/R$id;->send_button_2:I

    .line 181
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v14, v3

    check-cast v14, Lcom/google/android/material/button/MaterialButton;

    .line 182
    .local v14, "sendButton2":Lcom/google/android/material/button/MaterialButton;
    if-eqz v14, :cond_4

    .line 186
    sget v1, Lcom/example/myapplication/R$id;->send_button_3:I

    .line 187
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v15, v3

    check-cast v15, Lcom/google/android/material/button/MaterialButton;

    .line 188
    .local v15, "sendButton3":Lcom/google/android/material/button/MaterialButton;
    if-eqz v15, :cond_3

    .line 192
    sget v1, Lcom/example/myapplication/R$id;->send_button_4:I

    .line 193
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v16, v3

    check-cast v16, Lcom/google/android/material/button/MaterialButton;

    .line 194
    .local v16, "sendButton4":Lcom/google/android/material/button/MaterialButton;
    if-eqz v16, :cond_2

    .line 198
    sget v1, Lcom/example/myapplication/R$id;->send_button_5:I

    .line 199
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v17, v3

    check-cast v17, Lcom/google/android/material/button/MaterialButton;

    .line 200
    .local v17, "sendButton5":Lcom/google/android/material/button/MaterialButton;
    if-eqz v17, :cond_1

    .line 204
    sget v1, Lcom/example/myapplication/R$id;->send_button_6:I

    .line 205
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v18, v3

    check-cast v18, Lcom/google/android/material/button/MaterialButton;

    .line 206
    .local v18, "sendButton6":Lcom/google/android/material/button/MaterialButton;
    if-eqz v18, :cond_0

    .line 210
    new-instance v3, Lcom/example/myapplication/databinding/TestBinding;

    move-object v4, v0

    check-cast v4, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    invoke-direct/range {v3 .. v18}, Lcom/example/myapplication/databinding/TestBinding;-><init>(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/example/myapplication/databinding/CustomNumberPickerBinding;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;)V

    return-object v3

    .line 207
    :cond_0
    goto :goto_0

    .line 201
    .end local v18    # "sendButton6":Lcom/google/android/material/button/MaterialButton;
    :cond_1
    goto :goto_0

    .line 195
    .end local v17    # "sendButton5":Lcom/google/android/material/button/MaterialButton;
    :cond_2
    goto :goto_0

    .line 189
    .end local v16    # "sendButton4":Lcom/google/android/material/button/MaterialButton;
    :cond_3
    goto :goto_0

    .line 183
    .end local v15    # "sendButton3":Lcom/google/android/material/button/MaterialButton;
    :cond_4
    goto :goto_0

    .line 177
    .end local v14    # "sendButton2":Lcom/google/android/material/button/MaterialButton;
    :cond_5
    goto :goto_0

    .line 170
    .end local v12    # "binding_numberPicker6":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v13    # "sendButton1":Lcom/google/android/material/button/MaterialButton;
    :cond_6
    goto :goto_0

    .line 163
    .end local v11    # "binding_numberPicker5":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v23    # "numberPicker6":Landroid/view/View;
    :cond_7
    goto :goto_0

    .line 156
    .end local v10    # "binding_numberPicker4":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v22    # "numberPicker5":Landroid/view/View;
    :cond_8
    goto :goto_0

    .line 149
    .end local v9    # "binding_numberPicker3":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v21    # "numberPicker4":Landroid/view/View;
    :cond_9
    goto :goto_0

    .line 142
    .end local v8    # "binding_numberPicker2":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v20    # "numberPicker3":Landroid/view/View;
    :cond_a
    goto :goto_0

    .line 135
    .end local v7    # "binding_numberPicker1":Lcom/example/myapplication/databinding/CustomNumberPickerBinding;
    .end local v19    # "numberPicker2":Landroid/view/View;
    :cond_b
    goto :goto_0

    .line 129
    .end local v2    # "numberPicker1":Landroid/view/View;
    :cond_c
    goto :goto_0

    .line 123
    .end local v6    # "mainLinearLayout":Landroid/widget/LinearLayout;
    :cond_d
    nop

    .line 215
    .end local v5    # "containerLinearLayout":Landroid/widget/LinearLayout;
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v2

    .line 216
    .local v2, "missingId":Ljava/lang/String;
    new-instance v3, Ljava/lang/NullPointerException;

    const-string v4, "Missing required view with ID: "

    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v3
.end method

.method public static inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/TestBinding;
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

    .line 101
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/example/myapplication/databinding/TestBinding;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/TestBinding;

    move-result-object v0

    return-object v0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/example/myapplication/databinding/TestBinding;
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

    .line 107
    sget v0, Lcom/example/myapplication/R$layout;->test:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 108
    .local v0, "root":Landroid/view/View;
    if-eqz p2, :cond_0

    .line 109
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 111
    :cond_0
    invoke-static {v0}, Lcom/example/myapplication/databinding/TestBinding;->bind(Landroid/view/View;)Lcom/example/myapplication/databinding/TestBinding;

    move-result-object v1

    return-object v1
.end method


# virtual methods
.method public bridge synthetic getRoot()Landroid/view/View;
    .locals 1

    .line 19
    invoke-virtual {p0}, Lcom/example/myapplication/databinding/TestBinding;->getRoot()Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    move-result-object v0

    return-object v0
.end method

.method public getRoot()Landroidx/coordinatorlayout/widget/CoordinatorLayout;
    .locals 1

    .line 96
    iget-object v0, p0, Lcom/example/myapplication/databinding/TestBinding;->rootView:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    return-object v0
.end method
