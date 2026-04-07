.class public final Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;
.super Ljava/lang/Object;
.source "FlagBubbleColorpickerviewSkydovesBinding.java"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final bubble:Landroidx/appcompat/widget/AppCompatImageView;

.field public final layout:Landroid/widget/FrameLayout;

.field private final rootView:Landroid/widget/FrameLayout;


# direct methods
.method private constructor <init>(Landroid/widget/FrameLayout;Landroidx/appcompat/widget/AppCompatImageView;Landroid/widget/FrameLayout;)V
    .locals 0
    .param p1, "rootView"    # Landroid/widget/FrameLayout;
    .param p2, "bubble"    # Landroidx/appcompat/widget/AppCompatImageView;
    .param p3, "layout"    # Landroid/widget/FrameLayout;

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    iput-object p1, p0, Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;->rootView:Landroid/widget/FrameLayout;

    .line 31
    iput-object p2, p0, Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;->bubble:Landroidx/appcompat/widget/AppCompatImageView;

    .line 32
    iput-object p3, p0, Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;->layout:Landroid/widget/FrameLayout;

    .line 33
    return-void
.end method

.method public static bind(Landroid/view/View;)Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;
    .locals 5
    .param p0, "rootView"    # Landroid/view/View;

    .line 62
    sget v0, Lcom/skydoves/colorpickerview/R$id;->bubble:I

    .line 63
    .local v0, "id":I
    invoke-static {p0, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 64
    .local v1, "bubble":Landroidx/appcompat/widget/AppCompatImageView;
    if-eqz v1, :cond_0

    .line 68
    move-object v2, p0

    check-cast v2, Landroid/widget/FrameLayout;

    .line 70
    .local v2, "layout":Landroid/widget/FrameLayout;
    new-instance v3, Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;

    move-object v4, p0

    check-cast v4, Landroid/widget/FrameLayout;

    invoke-direct {v3, v4, v1, v2}, Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;-><init>(Landroid/widget/FrameLayout;Landroidx/appcompat/widget/AppCompatImageView;Landroid/widget/FrameLayout;)V

    return-object v3

    .line 65
    .end local v2    # "layout":Landroid/widget/FrameLayout;
    :cond_0
    nop

    .line 72
    .end local v1    # "bubble":Landroidx/appcompat/widget/AppCompatImageView;
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v1

    .line 73
    .local v1, "missingId":Ljava/lang/String;
    new-instance v2, Ljava/lang/NullPointerException;

    const-string v3, "Missing required view with ID: "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public static inflate(Landroid/view/LayoutInflater;)Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;
    .locals 2
    .param p0, "inflater"    # Landroid/view/LayoutInflater;

    .line 43
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;

    move-result-object v0

    return-object v0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;
    .locals 2
    .param p0, "inflater"    # Landroid/view/LayoutInflater;
    .param p1, "parent"    # Landroid/view/ViewGroup;
    .param p2, "attachToParent"    # Z

    .line 49
    sget v0, Lcom/skydoves/colorpickerview/R$layout;->flag_bubble_colorpickerview_skydoves:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 50
    .local v0, "root":Landroid/view/View;
    if-eqz p2, :cond_0

    .line 51
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 53
    :cond_0
    invoke-static {v0}, Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;->bind(Landroid/view/View;)Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;

    move-result-object v1

    return-object v1
.end method


# virtual methods
.method public bridge synthetic getRoot()Landroid/view/View;
    .locals 1

    .line 18
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;->getRoot()Landroid/widget/FrameLayout;

    move-result-object v0

    return-object v0
.end method

.method public getRoot()Landroid/widget/FrameLayout;
    .locals 1

    .line 38
    iget-object v0, p0, Lcom/skydoves/colorpickerview/databinding/FlagBubbleColorpickerviewSkydovesBinding;->rootView:Landroid/widget/FrameLayout;

    return-object v0
.end method
