.class public final Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;
.super Ljava/lang/Object;
.source "DialogColorpickerColorpickerviewSkydovesBinding.java"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

.field public final alphaSlideBarFrame:Landroid/widget/FrameLayout;

.field public final brightnessSlideBar:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

.field public final brightnessSlideBarFrame:Landroid/widget/FrameLayout;

.field public final colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

.field public final colorPickerViewFrame:Landroid/widget/FrameLayout;

.field private final rootView:Landroid/widget/ScrollView;

.field public final spaceBottom:Landroid/widget/Space;


# direct methods
.method private constructor <init>(Landroid/widget/ScrollView;Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;Landroid/widget/FrameLayout;Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;Landroid/widget/FrameLayout;Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/widget/FrameLayout;Landroid/widget/Space;)V
    .locals 0
    .param p1, "rootView"    # Landroid/widget/ScrollView;
    .param p2, "alphaSlideBar"    # Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;
    .param p3, "alphaSlideBarFrame"    # Landroid/widget/FrameLayout;
    .param p4, "brightnessSlideBar"    # Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;
    .param p5, "brightnessSlideBarFrame"    # Landroid/widget/FrameLayout;
    .param p6, "colorPickerView"    # Lcom/skydoves/colorpickerview/ColorPickerView;
    .param p7, "colorPickerViewFrame"    # Landroid/widget/FrameLayout;
    .param p8, "spaceBottom"    # Landroid/widget/Space;

    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 52
    iput-object p1, p0, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->rootView:Landroid/widget/ScrollView;

    .line 53
    iput-object p2, p0, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    .line 54
    iput-object p3, p0, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->alphaSlideBarFrame:Landroid/widget/FrameLayout;

    .line 55
    iput-object p4, p0, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->brightnessSlideBar:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    .line 56
    iput-object p5, p0, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->brightnessSlideBarFrame:Landroid/widget/FrameLayout;

    .line 57
    iput-object p6, p0, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    .line 58
    iput-object p7, p0, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->colorPickerViewFrame:Landroid/widget/FrameLayout;

    .line 59
    iput-object p8, p0, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->spaceBottom:Landroid/widget/Space;

    .line 60
    return-void
.end method

.method public static bind(Landroid/view/View;)Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;
    .locals 11
    .param p0, "rootView"    # Landroid/view/View;

    .line 90
    sget v0, Lcom/skydoves/colorpickerview/R$id;->alphaSlideBar:I

    .line 91
    .local v0, "id":I
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    .line 92
    .local v4, "alphaSlideBar":Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;
    if-eqz v4, :cond_6

    .line 96
    sget v0, Lcom/skydoves/colorpickerview/R$id;->alphaSlideBarFrame:I

    .line 97
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Landroid/widget/FrameLayout;

    .line 98
    .local v5, "alphaSlideBarFrame":Landroid/widget/FrameLayout;
    if-eqz v5, :cond_5

    .line 102
    sget v0, Lcom/skydoves/colorpickerview/R$id;->brightnessSlideBar:I

    .line 103
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    .line 104
    .local v6, "brightnessSlideBar":Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;
    if-eqz v6, :cond_4

    .line 108
    sget v0, Lcom/skydoves/colorpickerview/R$id;->brightnessSlideBarFrame:I

    .line 109
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Landroid/widget/FrameLayout;

    .line 110
    .local v7, "brightnessSlideBarFrame":Landroid/widget/FrameLayout;
    if-eqz v7, :cond_3

    .line 114
    sget v0, Lcom/skydoves/colorpickerview/R$id;->colorPickerView:I

    .line 115
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v8, v1

    check-cast v8, Lcom/skydoves/colorpickerview/ColorPickerView;

    .line 116
    .local v8, "colorPickerView":Lcom/skydoves/colorpickerview/ColorPickerView;
    if-eqz v8, :cond_2

    .line 120
    sget v0, Lcom/skydoves/colorpickerview/R$id;->colorPickerViewFrame:I

    .line 121
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Landroid/widget/FrameLayout;

    .line 122
    .local v9, "colorPickerViewFrame":Landroid/widget/FrameLayout;
    if-eqz v9, :cond_1

    .line 126
    sget v0, Lcom/skydoves/colorpickerview/R$id;->space_bottom:I

    .line 127
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v10, v1

    check-cast v10, Landroid/widget/Space;

    .line 128
    .local v10, "spaceBottom":Landroid/widget/Space;
    if-eqz v10, :cond_0

    .line 132
    new-instance v2, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;

    move-object v3, p0

    check-cast v3, Landroid/widget/ScrollView;

    invoke-direct/range {v2 .. v10}, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;-><init>(Landroid/widget/ScrollView;Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;Landroid/widget/FrameLayout;Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;Landroid/widget/FrameLayout;Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/widget/FrameLayout;Landroid/widget/Space;)V

    return-object v2

    .line 129
    :cond_0
    goto :goto_0

    .line 123
    .end local v10    # "spaceBottom":Landroid/widget/Space;
    :cond_1
    goto :goto_0

    .line 117
    .end local v9    # "colorPickerViewFrame":Landroid/widget/FrameLayout;
    :cond_2
    goto :goto_0

    .line 111
    .end local v8    # "colorPickerView":Lcom/skydoves/colorpickerview/ColorPickerView;
    :cond_3
    goto :goto_0

    .line 105
    .end local v7    # "brightnessSlideBarFrame":Landroid/widget/FrameLayout;
    :cond_4
    goto :goto_0

    .line 99
    .end local v6    # "brightnessSlideBar":Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;
    :cond_5
    goto :goto_0

    .line 93
    .end local v5    # "alphaSlideBarFrame":Landroid/widget/FrameLayout;
    :cond_6
    nop

    .line 136
    .end local v4    # "alphaSlideBar":Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v1

    .line 137
    .local v1, "missingId":Ljava/lang/String;
    new-instance v2, Ljava/lang/NullPointerException;

    const-string v3, "Missing required view with ID: "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public static inflate(Landroid/view/LayoutInflater;)Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;
    .locals 2
    .param p0, "inflater"    # Landroid/view/LayoutInflater;

    .line 71
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;

    move-result-object v0

    return-object v0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;
    .locals 2
    .param p0, "inflater"    # Landroid/view/LayoutInflater;
    .param p1, "parent"    # Landroid/view/ViewGroup;
    .param p2, "attachToParent"    # Z

    .line 77
    sget v0, Lcom/skydoves/colorpickerview/R$layout;->dialog_colorpicker_colorpickerview_skydoves:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 78
    .local v0, "root":Landroid/view/View;
    if-eqz p2, :cond_0

    .line 79
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 81
    :cond_0
    invoke-static {v0}, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->bind(Landroid/view/View;)Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;

    move-result-object v1

    return-object v1
.end method


# virtual methods
.method public bridge synthetic getRoot()Landroid/view/View;
    .locals 1

    .line 22
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->getRoot()Landroid/widget/ScrollView;

    move-result-object v0

    return-object v0
.end method

.method public getRoot()Landroid/widget/ScrollView;
    .locals 1

    .line 65
    iget-object v0, p0, Lcom/skydoves/colorpickerview/databinding/DialogColorpickerColorpickerviewSkydovesBinding;->rootView:Landroid/widget/ScrollView;

    return-object v0
.end method
