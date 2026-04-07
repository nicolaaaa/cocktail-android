.class public Lcom/skydoves/colorpickerview/ColorPickerView;
.super Landroid/widget/FrameLayout;
.source "ColorPickerView.java"

# interfaces
.implements Landroidx/lifecycle/LifecycleObserver;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/skydoves/colorpickerview/ColorPickerView$Builder;
    }
.end annotation


# instance fields
.field private VISIBLE_FLAG:Z

.field private actionMode:Lcom/skydoves/colorpickerview/ActionMode;

.field private alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

.field private brightnessSlider:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

.field public colorListener:Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

.field private debounceDuration:J

.field private final debounceHandler:Landroid/os/Handler;

.field private flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

.field private flag_alpha:F

.field private flag_isFlipAble:Z

.field private palette:Landroid/widget/ImageView;

.field private paletteDrawable:Landroid/graphics/drawable/Drawable;

.field private final preferenceManager:Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

.field private preferenceName:Ljava/lang/String;

.field private selectedColor:I

.field private selectedPoint:Landroid/graphics/Point;

.field private selectedPureColor:I

.field private selector:Landroid/widget/ImageView;

.field private selectorDrawable:Landroid/graphics/drawable/Drawable;

.field private selectorSize:I

.field private selector_alpha:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    .line 106
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 84
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceDuration:J

    .line 85
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceHandler:Landroid/os/Handler;

    .line 87
    sget-object v0, Lcom/skydoves/colorpickerview/ActionMode;->ALWAYS:Lcom/skydoves/colorpickerview/ActionMode;

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->actionMode:Lcom/skydoves/colorpickerview/ActionMode;

    .line 89
    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector_alpha:F

    .line 92
    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_alpha:F

    .line 95
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_isFlipAble:Z

    .line 97
    const/4 v0, 0x0

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorSize:I

    .line 99
    iput-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->VISIBLE_FLAG:Z

    .line 102
    nop

    .line 103
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;->getInstance(Landroid/content/Context;)Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    move-result-object v0

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceManager:Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    .line 107
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "attrs"    # Landroid/util/AttributeSet;

    .line 110
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 84
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceDuration:J

    .line 85
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceHandler:Landroid/os/Handler;

    .line 87
    sget-object v0, Lcom/skydoves/colorpickerview/ActionMode;->ALWAYS:Lcom/skydoves/colorpickerview/ActionMode;

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->actionMode:Lcom/skydoves/colorpickerview/ActionMode;

    .line 89
    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector_alpha:F

    .line 92
    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_alpha:F

    .line 95
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_isFlipAble:Z

    .line 97
    const/4 v0, 0x0

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorSize:I

    .line 99
    iput-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->VISIBLE_FLAG:Z

    .line 102
    nop

    .line 103
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;->getInstance(Landroid/content/Context;)Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    move-result-object v0

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceManager:Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    .line 111
    invoke-direct {p0, p2}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAttrs(Landroid/util/AttributeSet;)V

    .line 112
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->onCreate()V

    .line 113
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "attrs"    # Landroid/util/AttributeSet;
    .param p3, "defStyleAttr"    # I

    .line 116
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 84
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceDuration:J

    .line 85
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceHandler:Landroid/os/Handler;

    .line 87
    sget-object v0, Lcom/skydoves/colorpickerview/ActionMode;->ALWAYS:Lcom/skydoves/colorpickerview/ActionMode;

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->actionMode:Lcom/skydoves/colorpickerview/ActionMode;

    .line 89
    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector_alpha:F

    .line 92
    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_alpha:F

    .line 95
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_isFlipAble:Z

    .line 97
    const/4 v0, 0x0

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorSize:I

    .line 99
    iput-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->VISIBLE_FLAG:Z

    .line 102
    nop

    .line 103
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;->getInstance(Landroid/content/Context;)Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    move-result-object v0

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceManager:Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    .line 117
    invoke-direct {p0, p2}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAttrs(Landroid/util/AttributeSet;)V

    .line 118
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->onCreate()V

    .line 119
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "attrs"    # Landroid/util/AttributeSet;
    .param p3, "defStyleAttr"    # I
    .param p4, "defStyleRes"    # I

    .line 123
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 84
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceDuration:J

    .line 85
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceHandler:Landroid/os/Handler;

    .line 87
    sget-object v0, Lcom/skydoves/colorpickerview/ActionMode;->ALWAYS:Lcom/skydoves/colorpickerview/ActionMode;

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->actionMode:Lcom/skydoves/colorpickerview/ActionMode;

    .line 89
    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector_alpha:F

    .line 92
    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_alpha:F

    .line 95
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_isFlipAble:Z

    .line 97
    const/4 v0, 0x0

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorSize:I

    .line 99
    iput-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->VISIBLE_FLAG:Z

    .line 102
    nop

    .line 103
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;->getInstance(Landroid/content/Context;)Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    move-result-object v0

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceManager:Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    .line 124
    invoke-direct {p0, p2}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAttrs(Landroid/util/AttributeSet;)V

    .line 125
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->onCreate()V

    .line 126
    return-void
.end method

.method static synthetic access$000(Lcom/skydoves/colorpickerview/ColorPickerView;)V
    .locals 0
    .param p0, "x0"    # Lcom/skydoves/colorpickerview/ColorPickerView;

    .line 71
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->onFinishInflated()V

    return-void
.end method

.method private getAttrs(Landroid/util/AttributeSet;)V
    .locals 5
    .param p1, "attrs"    # Landroid/util/AttributeSet;

    .line 129
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView:[I

    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    .line 131
    .local v0, "a":Landroid/content/res/TypedArray;
    :try_start_0
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_palette:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 132
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_palette:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->paletteDrawable:Landroid/graphics/drawable/Drawable;

    .line 134
    :cond_0
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_selector:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    const/4 v2, -0x1

    if-eqz v1, :cond_1

    .line 135
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_selector:I

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    .line 136
    .local v1, "resourceId":I
    if-eq v1, v2, :cond_1

    .line 137
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, v1}, Landroidx/appcompat/content/res/AppCompatResources;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorDrawable:Landroid/graphics/drawable/Drawable;

    .line 140
    .end local v1    # "resourceId":I
    :cond_1
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_selector_alpha:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 141
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_selector_alpha:I

    iget v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector_alpha:F

    .line 142
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector_alpha:F

    .line 144
    :cond_2
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_selector_size:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 145
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_selector_size:I

    iget v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorSize:I

    .line 146
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v1

    iput v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorSize:I

    .line 148
    :cond_3
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_flag_alpha:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 149
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_flag_alpha:I

    iget v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_alpha:F

    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_alpha:F

    .line 151
    :cond_4
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_flag_isFlipAble:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 152
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_flag_isFlipAble:I

    iget-boolean v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_isFlipAble:Z

    .line 153
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_isFlipAble:Z

    .line 155
    :cond_5
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_actionMode:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 156
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_actionMode:I

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    .line 157
    .local v1, "actionMode":I
    if-nez v1, :cond_6

    .line 158
    sget-object v3, Lcom/skydoves/colorpickerview/ActionMode;->ALWAYS:Lcom/skydoves/colorpickerview/ActionMode;

    iput-object v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->actionMode:Lcom/skydoves/colorpickerview/ActionMode;

    goto :goto_0

    .line 159
    :cond_6
    const/4 v3, 0x1

    if-ne v1, v3, :cond_7

    sget-object v3, Lcom/skydoves/colorpickerview/ActionMode;->LAST:Lcom/skydoves/colorpickerview/ActionMode;

    iput-object v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->actionMode:Lcom/skydoves/colorpickerview/ActionMode;

    .line 161
    .end local v1    # "actionMode":I
    :cond_7
    :goto_0
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_debounceDuration:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 162
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_debounceDuration:I

    iget-wide v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceDuration:J

    long-to-int v3, v3

    .line 163
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    int-to-long v3, v1

    iput-wide v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceDuration:J

    .line 165
    :cond_8
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_preferenceName:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 166
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_preferenceName:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceName:Ljava/lang/String;

    .line 168
    :cond_9
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_initialColor:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 169
    sget v1, Lcom/skydoves/colorpickerview/R$styleable;->ColorPickerView_initialColor:I

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    invoke-virtual {p0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->setInitialColor(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 172
    :cond_a
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 173
    nop

    .line 174
    return-void

    .line 172
    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 173
    throw v1
.end method

.method private getCenterPoint(II)Landroid/graphics/Point;
    .locals 3
    .param p1, "x"    # I
    .param p2, "y"    # I

    .line 586
    new-instance v0, Landroid/graphics/Point;

    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    sub-int v1, p1, v1

    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getMeasuredHeight()I

    move-result v2

    div-int/lit8 v2, v2, 0x2

    sub-int v2, p2, v2

    invoke-direct {v0, v1, v2}, Landroid/graphics/Point;-><init>(II)V

    return-object v0
.end method

.method private notifyColorChanged()V
    .locals 4

    .line 338
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceHandler:Landroid/os/Handler;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 339
    new-instance v0, Lcom/skydoves/colorpickerview/ColorPickerView$$ExternalSyntheticLambda1;

    invoke-direct {v0, p0}, Lcom/skydoves/colorpickerview/ColorPickerView$$ExternalSyntheticLambda1;-><init>(Lcom/skydoves/colorpickerview/ColorPickerView;)V

    .line 344
    .local v0, "debounceRunnable":Ljava/lang/Runnable;
    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceHandler:Landroid/os/Handler;

    iget-wide v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceDuration:J

    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 345
    return-void
.end method

.method private notifyToFlagView(Landroid/graphics/Point;)V
    .locals 7
    .param p1, "point"    # Landroid/graphics/Point;

    .line 460
    iget v0, p1, Landroid/graphics/Point;->x:I

    iget v1, p1, Landroid/graphics/Point;->y:I

    invoke-direct {p0, v0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->getCenterPoint(II)Landroid/graphics/Point;

    move-result-object v0

    .line 461
    .local v0, "centerPoint":Landroid/graphics/Point;
    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    if-eqz v1, :cond_4

    .line 462
    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v1}, Lcom/skydoves/colorpickerview/flag/FlagView;->getFlagMode()Lcom/skydoves/colorpickerview/flag/FlagMode;

    move-result-object v1

    sget-object v2, Lcom/skydoves/colorpickerview/flag/FlagMode;->ALWAYS:Lcom/skydoves/colorpickerview/flag/FlagMode;

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v1}, Lcom/skydoves/colorpickerview/flag/FlagView;->visible()V

    .line 463
    :cond_0
    iget v1, v0, Landroid/graphics/Point;->x:I

    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v2}, Lcom/skydoves/colorpickerview/flag/FlagView;->getWidth()I

    move-result v2

    div-int/lit8 v2, v2, 0x2

    sub-int/2addr v1, v2

    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getWidth()I

    move-result v2

    div-int/lit8 v2, v2, 0x2

    add-int/2addr v1, v2

    .line 464
    .local v1, "posX":I
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v2}, Lcom/skydoves/colorpickerview/flag/FlagView;->isFlipAble()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    .line 465
    iget v2, v0, Landroid/graphics/Point;->y:I

    iget-object v4, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v4}, Lcom/skydoves/colorpickerview/flag/FlagView;->getHeight()I

    move-result v4

    sub-int/2addr v2, v4

    if-lez v2, :cond_1

    .line 466
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v2, v3}, Lcom/skydoves/colorpickerview/flag/FlagView;->setRotation(F)V

    .line 467
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    int-to-float v4, v1

    invoke-virtual {v2, v4}, Lcom/skydoves/colorpickerview/flag/FlagView;->setX(F)V

    .line 468
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    iget v4, v0, Landroid/graphics/Point;->y:I

    iget-object v5, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v5}, Lcom/skydoves/colorpickerview/flag/FlagView;->getHeight()I

    move-result v5

    sub-int/2addr v4, v5

    int-to-float v4, v4

    invoke-virtual {v2, v4}, Lcom/skydoves/colorpickerview/flag/FlagView;->setY(F)V

    goto :goto_0

    .line 470
    :cond_1
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    const/high16 v4, 0x43340000    # 180.0f

    invoke-virtual {v2, v4}, Lcom/skydoves/colorpickerview/flag/FlagView;->setRotation(F)V

    .line 471
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    int-to-float v4, v1

    invoke-virtual {v2, v4}, Lcom/skydoves/colorpickerview/flag/FlagView;->setX(F)V

    .line 472
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    iget v4, v0, Landroid/graphics/Point;->y:I

    iget-object v5, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v5}, Lcom/skydoves/colorpickerview/flag/FlagView;->getHeight()I

    move-result v5

    add-int/2addr v4, v5

    int-to-float v4, v4

    iget-object v5, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v5}, Landroid/widget/ImageView;->getHeight()I

    move-result v5

    int-to-float v5, v5

    const/high16 v6, 0x3f000000    # 0.5f

    mul-float/2addr v5, v6

    sub-float/2addr v4, v5

    invoke-virtual {v2, v4}, Lcom/skydoves/colorpickerview/flag/FlagView;->setY(F)V

    goto :goto_0

    .line 475
    :cond_2
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v2, v3}, Lcom/skydoves/colorpickerview/flag/FlagView;->setRotation(F)V

    .line 476
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    int-to-float v4, v1

    invoke-virtual {v2, v4}, Lcom/skydoves/colorpickerview/flag/FlagView;->setX(F)V

    .line 477
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    iget v4, v0, Landroid/graphics/Point;->y:I

    iget-object v5, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v5}, Lcom/skydoves/colorpickerview/flag/FlagView;->getHeight()I

    move-result v5

    sub-int/2addr v4, v5

    int-to-float v4, v4

    invoke-virtual {v2, v4}, Lcom/skydoves/colorpickerview/flag/FlagView;->setY(F)V

    .line 479
    :goto_0
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getColorEnvelope()Lcom/skydoves/colorpickerview/ColorEnvelope;

    move-result-object v4

    invoke-virtual {v2, v4}, Lcom/skydoves/colorpickerview/flag/FlagView;->onRefresh(Lcom/skydoves/colorpickerview/ColorEnvelope;)V

    .line 480
    if-gez v1, :cond_3

    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v2, v3}, Lcom/skydoves/colorpickerview/flag/FlagView;->setX(F)V

    .line 481
    :cond_3
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v2}, Lcom/skydoves/colorpickerview/flag/FlagView;->getMeasuredWidth()I

    move-result v2

    add-int/2addr v2, v1

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getMeasuredWidth()I

    move-result v3

    if-le v2, v3, :cond_4

    .line 482
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getMeasuredWidth()I

    move-result v3

    iget-object v4, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v4}, Lcom/skydoves/colorpickerview/flag/FlagView;->getMeasuredWidth()I

    move-result v4

    sub-int/2addr v3, v4

    int-to-float v3, v3

    invoke-virtual {v2, v3}, Lcom/skydoves/colorpickerview/flag/FlagView;->setX(F)V

    .line 485
    .end local v1    # "posX":I
    :cond_4
    return-void
.end method

.method private notifyToSlideBars()V
    .locals 2

    .line 444
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;->notifyColor()V

    .line 445
    :cond_0
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->brightnessSlider:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    if-eqz v0, :cond_2

    .line 446
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->brightnessSlider:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->notifyColor()V

    .line 448
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->brightnessSlider:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->assembleColor()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    .line 449
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->brightnessSlider:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->assembleColor()I

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    goto :goto_0

    .line 450
    :cond_1
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;->assembleColor()I

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    .line 452
    :cond_2
    :goto_0
    return-void
.end method

.method private onCreate()V
    .locals 5

    .line 177
    const/4 v0, 0x0

    invoke-virtual {p0, v0, v0, v0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->setPadding(IIII)V

    .line 178
    new-instance v0, Landroid/widget/ImageView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    .line 179
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->paletteDrawable:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    .line 180
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->paletteDrawable:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 183
    :cond_0
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v1, -0x1

    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 185
    .local v0, "paletteParam":Landroid/widget/FrameLayout$LayoutParams;
    const/16 v1, 0x11

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 186
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {p0, v2, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 188
    new-instance v2, Landroid/widget/ImageView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-direct {v2, v3}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    .line 189
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorDrawable:Landroid/graphics/drawable/Drawable;

    if-eqz v2, :cond_1

    .line 190
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    iget-object v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorDrawable:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    .line 192
    :cond_1
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v3

    sget v4, Lcom/skydoves/colorpickerview/R$drawable;->wheel:I

    invoke-static {v3, v4}, Landroidx/core/content/ContextCompat;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 194
    :goto_0
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v3, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 196
    .local v2, "selectorParam":Landroid/widget/FrameLayout$LayoutParams;
    iget v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorSize:I

    if-eqz v3, :cond_2

    .line 197
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v3

    iget v4, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorSize:I

    invoke-static {v3, v4}, Lcom/skydoves/colorpickerview/SizeUtils;->dp2Px(Landroid/content/Context;I)I

    move-result v3

    iput v3, v2, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 198
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v3

    iget v4, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorSize:I

    invoke-static {v3, v4}, Lcom/skydoves/colorpickerview/SizeUtils;->dp2Px(Landroid/content/Context;I)I

    move-result v3

    iput v3, v2, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 200
    :cond_2
    iput v1, v2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 201
    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {p0, v1, v2}, Lcom/skydoves/colorpickerview/ColorPickerView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 202
    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    iget v3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector_alpha:F

    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setAlpha(F)V

    .line 204
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    new-instance v3, Lcom/skydoves/colorpickerview/ColorPickerView$1;

    invoke-direct {v3, p0}, Lcom/skydoves/colorpickerview/ColorPickerView$1;-><init>(Lcom/skydoves/colorpickerview/ColorPickerView;)V

    .line 205
    invoke-virtual {v1, v3}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 217
    return-void
.end method

.method private onFinishInflated()V
    .locals 3

    .line 230
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    .line 231
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 234
    :cond_0
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getPreferenceName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 235
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceManager:Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    invoke-virtual {v0, p0}, Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;->restoreColorPickerData(Lcom/skydoves/colorpickerview/ColorPickerView;)V

    .line 236
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceManager:Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getPreferenceName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, -0x1

    invoke-virtual {v0, v1, v2}, Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;->getColor(Ljava/lang/String;I)I

    move-result v0

    .line 237
    .local v0, "persisted":I
    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    instance-of v1, v1, Lcom/skydoves/colorpickerview/ColorHsvPalette;

    if-eqz v1, :cond_1

    if-eq v0, v2, :cond_1

    .line 238
    new-instance v1, Lcom/skydoves/colorpickerview/ColorPickerView$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView$$ExternalSyntheticLambda2;-><init>(Lcom/skydoves/colorpickerview/ColorPickerView;I)V

    invoke-virtual {p0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->post(Ljava/lang/Runnable;)Z

    .line 247
    .end local v0    # "persisted":I
    :cond_1
    goto :goto_0

    .line 248
    :cond_2
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->selectCenter()V

    .line 250
    :goto_0
    return-void
.end method

.method private onTouchReceived(Landroid/view/MotionEvent;)Z
    .locals 5
    .param p1, "event"    # Landroid/view/MotionEvent;

    .line 309
    new-instance v0, Landroid/graphics/Point;

    .line 310
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    float-to-int v1, v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    float-to-int v2, v2

    invoke-direct {v0, v1, v2}, Landroid/graphics/Point;-><init>(II)V

    invoke-static {p0, v0}, Lcom/skydoves/colorpickerview/PointMapper;->getColorPoint(Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/graphics/Point;)Landroid/graphics/Point;

    move-result-object v0

    .line 311
    .local v0, "snapPoint":Landroid/graphics/Point;
    iget v1, v0, Landroid/graphics/Point;->x:I

    int-to-float v1, v1

    iget v2, v0, Landroid/graphics/Point;->y:I

    int-to-float v2, v2

    invoke-virtual {p0, v1, v2}, Lcom/skydoves/colorpickerview/ColorPickerView;->getColorFromBitmap(FF)I

    move-result v1

    .line 313
    .local v1, "pixelColor":I
    iput v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPureColor:I

    .line 314
    iput v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    .line 315
    new-instance v2, Landroid/graphics/Point;

    iget v3, v0, Landroid/graphics/Point;->x:I

    iget v4, v0, Landroid/graphics/Point;->y:I

    invoke-direct {v2, v3, v4}, Landroid/graphics/Point;-><init>(II)V

    invoke-static {p0, v2}, Lcom/skydoves/colorpickerview/PointMapper;->getColorPoint(Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/graphics/Point;)Landroid/graphics/Point;

    move-result-object v2

    iput-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPoint:Landroid/graphics/Point;

    .line 316
    iget v2, v0, Landroid/graphics/Point;->x:I

    iget v3, v0, Landroid/graphics/Point;->y:I

    invoke-virtual {p0, v2, v3}, Lcom/skydoves/colorpickerview/ColorPickerView;->setCoordinate(II)V

    .line 318
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->actionMode:Lcom/skydoves/colorpickerview/ActionMode;

    sget-object v3, Lcom/skydoves/colorpickerview/ActionMode;->LAST:Lcom/skydoves/colorpickerview/ActionMode;

    const/4 v4, 0x1

    if-ne v2, v3, :cond_0

    .line 319
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPoint:Landroid/graphics/Point;

    invoke-direct {p0, v2}, Lcom/skydoves/colorpickerview/ColorPickerView;->notifyToFlagView(Landroid/graphics/Point;)V

    .line 320
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v2

    if-ne v2, v4, :cond_1

    .line 321
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->notifyColorChanged()V

    goto :goto_0

    .line 324
    :cond_0
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->notifyColorChanged()V

    .line 326
    :cond_1
    :goto_0
    return v4
.end method


# virtual methods
.method public attachAlphaSlider(Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;)V
    .locals 1
    .param p1, "alphaSlideBar"    # Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    .line 868
    iput-object p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    .line 869
    invoke-virtual {p1, p0}, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;->attachColorPickerView(Lcom/skydoves/colorpickerview/ColorPickerView;)V

    .line 870
    invoke-virtual {p1}, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;->notifyColor()V

    .line 872
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getPreferenceName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 873
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getPreferenceName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;->setPreferenceName(Ljava/lang/String;)V

    .line 875
    :cond_0
    return-void
.end method

.method public attachBrightnessSlider(Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;)V
    .locals 1
    .param p1, "brightnessSlider"    # Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    .line 892
    iput-object p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->brightnessSlider:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    .line 893
    invoke-virtual {p1, p0}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->attachColorPickerView(Lcom/skydoves/colorpickerview/ColorPickerView;)V

    .line 894
    invoke-virtual {p1}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->notifyColor()V

    .line 896
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getPreferenceName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 897
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getPreferenceName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->setPreferenceName(Ljava/lang/String;)V

    .line 899
    :cond_0
    return-void
.end method

.method public fireColorListener(IZ)V
    .locals 2
    .param p1, "color"    # I
    .param p2, "fromUser"    # Z

    .line 407
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->colorListener:Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

    if-eqz v0, :cond_6

    .line 408
    iput p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    .line 409
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAlphaSlideBar()Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 410
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAlphaSlideBar()Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    move-result-object v0

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;->notifyColor()V

    .line 411
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAlphaSlideBar()Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    move-result-object v0

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;->assembleColor()I

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    .line 413
    :cond_0
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getBrightnessSlider()Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 414
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getBrightnessSlider()Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    move-result-object v0

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->notifyColor()V

    .line 415
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getBrightnessSlider()Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    move-result-object v0

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->assembleColor()I

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    .line 418
    :cond_1
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->colorListener:Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

    instance-of v0, v0, Lcom/skydoves/colorpickerview/listeners/ColorListener;

    if-eqz v0, :cond_2

    .line 419
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->colorListener:Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

    check-cast v0, Lcom/skydoves/colorpickerview/listeners/ColorListener;

    iget v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    invoke-interface {v0, v1, p2}, Lcom/skydoves/colorpickerview/listeners/ColorListener;->onColorSelected(IZ)V

    goto :goto_0

    .line 420
    :cond_2
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->colorListener:Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

    instance-of v0, v0, Lcom/skydoves/colorpickerview/listeners/ColorEnvelopeListener;

    if-eqz v0, :cond_3

    .line 421
    new-instance v0, Lcom/skydoves/colorpickerview/ColorEnvelope;

    iget v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    invoke-direct {v0, v1}, Lcom/skydoves/colorpickerview/ColorEnvelope;-><init>(I)V

    .line 422
    .local v0, "envelope":Lcom/skydoves/colorpickerview/ColorEnvelope;
    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->colorListener:Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

    check-cast v1, Lcom/skydoves/colorpickerview/listeners/ColorEnvelopeListener;

    invoke-interface {v1, v0, p2}, Lcom/skydoves/colorpickerview/listeners/ColorEnvelopeListener;->onColorSelected(Lcom/skydoves/colorpickerview/ColorEnvelope;Z)V

    .line 425
    .end local v0    # "envelope":Lcom/skydoves/colorpickerview/ColorEnvelope;
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    if-eqz v0, :cond_4

    .line 426
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getColorEnvelope()Lcom/skydoves/colorpickerview/ColorEnvelope;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/skydoves/colorpickerview/flag/FlagView;->onRefresh(Lcom/skydoves/colorpickerview/ColorEnvelope;)V

    .line 427
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->invalidate()V

    .line 430
    :cond_4
    iget-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->VISIBLE_FLAG:Z

    if-eqz v0, :cond_6

    .line 431
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->VISIBLE_FLAG:Z

    .line 432
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    if-eqz v0, :cond_5

    .line 433
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    iget v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector_alpha:F

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setAlpha(F)V

    .line 435
    :cond_5
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    if-eqz v0, :cond_6

    .line 436
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    iget v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_alpha:F

    invoke-virtual {v0, v1}, Lcom/skydoves/colorpickerview/flag/FlagView;->setAlpha(F)V

    .line 440
    :cond_6
    return-void
.end method

.method public getActionMode()Lcom/skydoves/colorpickerview/ActionMode;
    .locals 1

    .line 841
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->actionMode:Lcom/skydoves/colorpickerview/ActionMode;

    return-object v0
.end method

.method public getAlpha()F
    .locals 2

    .line 502
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getColor()I

    move-result v0

    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x437f0000    # 255.0f

    div-float/2addr v0, v1

    return v0
.end method

.method public getAlphaSlideBar()Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;
    .locals 1

    .line 859
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    return-object v0
.end method

.method public getBrightnessSlider()Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;
    .locals 1

    .line 883
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->brightnessSlider:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    return-object v0
.end method

.method public getColor()I
    .locals 1

    .line 493
    iget v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    return v0
.end method

.method public getColorEnvelope()Lcom/skydoves/colorpickerview/ColorEnvelope;
    .locals 2

    .line 529
    new-instance v0, Lcom/skydoves/colorpickerview/ColorEnvelope;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getColor()I

    move-result v1

    invoke-direct {v0, v1}, Lcom/skydoves/colorpickerview/ColorEnvelope;-><init>(I)V

    return-object v0
.end method

.method protected getColorFromBitmap(FF)I
    .locals 13
    .param p1, "x"    # F
    .param p2, "y"    # F

    .line 355
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 356
    .local v0, "invertMatrix":Landroid/graphics/Matrix;
    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getImageMatrix()Landroid/graphics/Matrix;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 358
    const/4 v1, 0x2

    new-array v1, v1, [F

    const/4 v2, 0x0

    aput p1, v1, v2

    const/4 v3, 0x1

    aput p2, v1, v3

    .line 359
    .local v1, "mappedPoints":[F
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 361
    iget-object v4, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v4}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v4, :cond_1

    iget-object v4, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    .line 362
    invoke-virtual {v4}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    instance-of v4, v4, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v4, :cond_1

    aget v4, v1, v2

    const/4 v5, 0x0

    cmpl-float v4, v4, v5

    if-ltz v4, :cond_1

    aget v4, v1, v3

    cmpl-float v4, v4, v5

    if-ltz v4, :cond_1

    aget v4, v1, v2

    iget-object v6, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    .line 365
    invoke-virtual {v6}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v6

    invoke-virtual {v6}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v6

    int-to-float v6, v6

    cmpg-float v4, v4, v6

    if-gez v4, :cond_1

    aget v4, v1, v3

    iget-object v6, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    .line 366
    invoke-virtual {v6}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v6

    invoke-virtual {v6}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v6

    int-to-float v6, v6

    cmpg-float v4, v4, v6

    if-gez v4, :cond_1

    .line 368
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->invalidate()V

    .line 370
    iget-object v4, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v4}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    instance-of v4, v4, Lcom/skydoves/colorpickerview/ColorHsvPalette;

    if-eqz v4, :cond_0

    .line 371
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getWidth()I

    move-result v4

    int-to-float v4, v4

    const/high16 v6, 0x3f000000    # 0.5f

    mul-float/2addr v4, v6

    sub-float/2addr p1, v4

    .line 372
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getHeight()I

    move-result v4

    int-to-float v4, v4

    mul-float/2addr v4, v6

    sub-float/2addr p2, v4

    .line 373
    mul-float v4, p1, p1

    mul-float v7, p2, p2

    add-float/2addr v4, v7

    float-to-double v7, v4

    invoke-static {v7, v8}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v7

    .line 374
    .local v7, "r":D
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getWidth()I

    move-result v4

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getHeight()I

    move-result v9

    invoke-static {v4, v9}, Ljava/lang/Math;->min(II)I

    move-result v4

    int-to-float v4, v4

    mul-float/2addr v4, v6

    .line 375
    .local v4, "radius":F
    const/4 v6, 0x3

    new-array v6, v6, [F

    fill-array-data v6, :array_0

    .line 376
    .local v6, "hsv":[F
    float-to-double v9, p2

    neg-float v11, p1

    float-to-double v11, v11

    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v9

    const-wide v11, 0x400921fb54442d18L    # Math.PI

    div-double/2addr v9, v11

    const-wide v11, 0x4066800000000000L    # 180.0

    mul-double/2addr v9, v11

    double-to-float v9, v9

    const/high16 v10, 0x43340000    # 180.0f

    add-float/2addr v9, v10

    aput v9, v6, v2

    .line 377
    float-to-double v9, v4

    div-double v9, v7, v9

    double-to-float v2, v9

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v9, v2}, Ljava/lang/Math;->min(FF)F

    move-result v2

    invoke-static {v5, v2}, Ljava/lang/Math;->max(FF)F

    move-result v2

    aput v2, v6, v3

    .line 378
    invoke-static {v6}, Landroid/graphics/Color;->HSVToColor([F)I

    move-result v2

    return v2

    .line 380
    .end local v4    # "radius":F
    .end local v6    # "hsv":[F
    .end local v7    # "r":D
    :cond_0
    iget-object v4, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v4}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v4

    .line 381
    .local v4, "rect":Landroid/graphics/Rect;
    aget v2, v1, v2

    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v2, v5

    .line 382
    .local v2, "scaleX":F
    iget-object v5, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v5}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v5

    check-cast v5, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v5}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v5

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v5

    int-to-float v5, v5

    mul-float/2addr v5, v2

    float-to-int v5, v5

    .line 383
    .local v5, "x1":I
    aget v3, v1, v3

    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    move-result v6

    int-to-float v6, v6

    div-float/2addr v3, v6

    .line 384
    .local v3, "scaleY":F
    iget-object v6, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v6}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v6

    check-cast v6, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v6}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v6

    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    int-to-float v6, v6

    mul-float/2addr v6, v3

    float-to-int v6, v6

    .line 385
    .local v6, "y1":I
    iget-object v7, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v7}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v7

    check-cast v7, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v7}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v7

    invoke-virtual {v7, v5, v6}, Landroid/graphics/Bitmap;->getPixel(II)I

    move-result v7

    return v7

    .line 388
    .end local v2    # "scaleX":F
    .end local v3    # "scaleY":F
    .end local v4    # "rect":Landroid/graphics/Rect;
    .end local v5    # "x1":I
    .end local v6    # "y1":I
    :cond_1
    return v2

    :array_0
    .array-data 4
        0x0
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public getDebounceDuration()J
    .locals 2

    .line 563
    iget-wide v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceDuration:J

    return-wide v0
.end method

.method public getFlagView()Lcom/skydoves/colorpickerview/flag/FlagView;
    .locals 1

    .line 538
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    return-object v0
.end method

.method public getPreferenceName()Ljava/lang/String;
    .locals 1

    .line 907
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceName:Ljava/lang/String;

    return-object v0
.end method

.method public getPureColor()I
    .locals 1

    .line 511
    iget v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPureColor:I

    return v0
.end method

.method public getSelectedPoint()Landroid/graphics/Point;
    .locals 1

    .line 622
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPoint:Landroid/graphics/Point;

    return-object v0
.end method

.method public getSelector()Landroid/widget/ImageView;
    .locals 1

    .line 595
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    return-object v0
.end method

.method public getSelectorX()F
    .locals 3

    .line 604
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getX()F

    move-result v0

    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v1

    int-to-float v1, v1

    const/high16 v2, 0x3f000000    # 0.5f

    mul-float/2addr v1, v2

    sub-float/2addr v0, v1

    return v0
.end method

.method public getSelectorY()F
    .locals 3

    .line 613
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getY()F

    move-result v0

    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getMeasuredHeight()I

    move-result v1

    int-to-float v1, v1

    const/high16 v2, 0x3f000000    # 0.5f

    mul-float/2addr v1, v2

    sub-float/2addr v0, v1

    return v0
.end method

.method public isHuePalette()Z
    .locals 1

    .line 330
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, Lcom/skydoves/colorpickerview/ColorHsvPalette;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method synthetic lambda$notifyColorChanged$1$com-skydoves-colorpickerview-ColorPickerView()V
    .locals 2

    .line 341
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getColor()I

    move-result v0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->fireColorListener(IZ)V

    .line 342
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPoint:Landroid/graphics/Point;

    invoke-direct {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->notifyToFlagView(Landroid/graphics/Point;)V

    .line 343
    return-void
.end method

.method synthetic lambda$onFinishInflated$0$com-skydoves-colorpickerview-ColorPickerView(I)V
    .locals 1
    .param p1, "persisted"    # I

    .line 241
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/skydoves/colorpickerview/ColorPickerView;->selectByHsvColor(I)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 244
    goto :goto_0

    .line 242
    :catch_0
    move-exception v0

    .line 243
    .local v0, "e":Ljava/lang/IllegalAccessException;
    invoke-virtual {v0}, Ljava/lang/IllegalAccessException;->printStackTrace()V

    .line 245
    .end local v0    # "e":Ljava/lang/IllegalAccessException;
    :goto_0
    return-void
.end method

.method synthetic lambda$setInitialColor$2$com-skydoves-colorpickerview-ColorPickerView(I)V
    .locals 1
    .param p1, "color"    # I

    .line 681
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/skydoves/colorpickerview/ColorPickerView;->selectByHsvColor(I)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 684
    goto :goto_0

    .line 682
    :catch_0
    move-exception v0

    .line 683
    .local v0, "e":Ljava/lang/IllegalAccessException;
    invoke-virtual {v0}, Ljava/lang/IllegalAccessException;->printStackTrace()V

    .line 685
    .end local v0    # "e":Ljava/lang/IllegalAccessException;
    :goto_0
    return-void
.end method

.method public moveSelectorPoint(III)V
    .locals 2
    .param p1, "x"    # I
    .param p2, "y"    # I
    .param p3, "color"    # I

    .line 649
    iput p3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPureColor:I

    .line 650
    iput p3, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    .line 651
    new-instance v0, Landroid/graphics/Point;

    invoke-direct {v0, p1, p2}, Landroid/graphics/Point;-><init>(II)V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPoint:Landroid/graphics/Point;

    .line 652
    invoke-virtual {p0, p1, p2}, Lcom/skydoves/colorpickerview/ColorPickerView;->setCoordinate(II)V

    .line 653
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getColor()I

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->fireColorListener(IZ)V

    .line 654
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPoint:Landroid/graphics/Point;

    invoke-direct {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->notifyToFlagView(Landroid/graphics/Point;)V

    .line 655
    return-void
.end method

.method protected onCreateByBuilder(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)V
    .locals 4
    .param p1, "builder"    # Lcom/skydoves/colorpickerview/ColorPickerView$Builder;

    .line 258
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 260
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$100(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)I

    move-result v2

    invoke-static {v1, v2}, Lcom/skydoves/colorpickerview/SizeUtils;->dp2Px(Landroid/content/Context;I)I

    move-result v1

    .line 261
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$200(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)I

    move-result v3

    invoke-static {v2, v3}, Lcom/skydoves/colorpickerview/SizeUtils;->dp2Px(Landroid/content/Context;I)I

    move-result v2

    invoke-direct {v0, v1, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 262
    .local v0, "params":Landroid/widget/FrameLayout$LayoutParams;
    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 264
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$300(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->paletteDrawable:Landroid/graphics/drawable/Drawable;

    .line 265
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$400(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorDrawable:Landroid/graphics/drawable/Drawable;

    .line 266
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$500(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)F

    move-result v1

    iput v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector_alpha:F

    .line 267
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$600(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)F

    move-result v1

    iput v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_alpha:F

    .line 268
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$700(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)I

    move-result v1

    iput v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectorSize:I

    .line 269
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$800(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)I

    move-result v1

    int-to-long v1, v1

    iput-wide v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceDuration:J

    .line 270
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->onCreate()V

    .line 272
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$900(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$900(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->setColorListener(Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;)V

    .line 273
    :cond_0
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1000(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1000(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->attachAlphaSlider(Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;)V

    .line 274
    :cond_1
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1100(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1100(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->attachBrightnessSlider(Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;)V

    .line 275
    :cond_2
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1200(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Lcom/skydoves/colorpickerview/ActionMode;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1200(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Lcom/skydoves/colorpickerview/ActionMode;

    move-result-object v1

    iput-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->actionMode:Lcom/skydoves/colorpickerview/ActionMode;

    .line 276
    :cond_3
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1300(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Lcom/skydoves/colorpickerview/flag/FlagView;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1300(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Lcom/skydoves/colorpickerview/flag/FlagView;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->setFlagView(Lcom/skydoves/colorpickerview/flag/FlagView;)V

    .line 277
    :cond_4
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1400(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1400(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->setPreferenceName(Ljava/lang/String;)V

    .line 278
    :cond_5
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1500(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)I

    move-result v1

    if-eqz v1, :cond_6

    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1500(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)I

    move-result v1

    invoke-virtual {p0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->setInitialColor(I)V

    .line 279
    :cond_6
    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1600(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Landroidx/lifecycle/LifecycleOwner;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-static {p1}, Lcom/skydoves/colorpickerview/ColorPickerView$Builder;->access$1600(Lcom/skydoves/colorpickerview/ColorPickerView$Builder;)Landroidx/lifecycle/LifecycleOwner;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->setLifecycleOwner(Landroidx/lifecycle/LifecycleOwner;)V

    .line 280
    :cond_7
    return-void
.end method

.method public onDestroy()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/OnLifecycleEvent;
        value = .enum Landroidx/lifecycle/Lifecycle$Event;->ON_DESTROY:Landroidx/lifecycle/Lifecycle$Event;
    .end annotation

    .line 951
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceManager:Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    invoke-virtual {v0, p0}, Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;->saveColorPickerData(Lcom/skydoves/colorpickerview/ColorPickerView;)V

    .line 952
    return-void
.end method

.method protected onSizeChanged(IIII)V
    .locals 4
    .param p1, "width"    # I
    .param p2, "height"    # I
    .param p3, "oldWidth"    # I
    .param p4, "oldHeight"    # I

    .line 221
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->onSizeChanged(IIII)V

    .line 223
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-nez v0, :cond_0

    .line 224
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p1, p2, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    .line 225
    .local v0, "bitmap":Landroid/graphics/Bitmap;
    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    new-instance v2, Lcom/skydoves/colorpickerview/ColorHsvPalette;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-direct {v2, v3, v0}, Lcom/skydoves/colorpickerview/ColorHsvPalette;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 227
    .end local v0    # "bitmap":Landroid/graphics/Bitmap;
    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2
    .param p1, "event"    # Landroid/view/MotionEvent;

    .line 285
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->isEnabled()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 286
    return v1

    .line 288
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    .line 296
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setPressed(Z)V

    .line 297
    return v1

    .line 292
    :pswitch_0
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getFlagView()Lcom/skydoves/colorpickerview/flag/FlagView;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getFlagView()Lcom/skydoves/colorpickerview/flag/FlagView;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/skydoves/colorpickerview/flag/FlagView;->receiveOnTouchEvent(Landroid/view/MotionEvent;)V

    .line 293
    :cond_1
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setPressed(Z)V

    .line 294
    invoke-direct {p0, p1}, Lcom/skydoves/colorpickerview/ColorPickerView;->onTouchReceived(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public removeLifecycleOwner(Landroidx/lifecycle/LifecycleOwner;)V
    .locals 1
    .param p1, "lifecycleOwner"    # Landroidx/lifecycle/LifecycleOwner;

    .line 940
    invoke-interface {p1}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/lifecycle/Lifecycle;->removeObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 941
    return-void
.end method

.method public selectByHsvColor(I)V
    .locals 11
    .param p1, "color"    # I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalAccessException;
        }
    .end annotation

    .line 707
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, Lcom/skydoves/colorpickerview/ColorHsvPalette;

    if-eqz v0, :cond_2

    .line 708
    const/4 v0, 0x3

    new-array v0, v0, [F

    .line 709
    .local v0, "hsv":[F
    invoke-static {p1, v0}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 711
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getWidth()I

    move-result v1

    int-to-float v1, v1

    const/high16 v2, 0x3f000000    # 0.5f

    mul-float/2addr v1, v2

    .line 712
    .local v1, "centerX":F
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getHeight()I

    move-result v3

    int-to-float v3, v3

    mul-float/2addr v3, v2

    .line 713
    .local v3, "centerY":F
    const/4 v2, 0x1

    aget v2, v0, v2

    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    move-result v4

    mul-float/2addr v2, v4

    .line 714
    .local v2, "radius":F
    float-to-double v4, v2

    const/4 v6, 0x0

    aget v7, v0, v6

    float-to-double v7, v7

    invoke-static {v7, v8}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    move-result-wide v7

    mul-double/2addr v4, v7

    float-to-double v7, v1

    add-double/2addr v4, v7

    double-to-int v4, v4

    .line 715
    .local v4, "pointX":I
    neg-float v5, v2

    float-to-double v7, v5

    aget v5, v0, v6

    float-to-double v9, v5

    invoke-static {v9, v10}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Math;->sin(D)D

    move-result-wide v9

    mul-double/2addr v7, v9

    float-to-double v9, v3

    add-double/2addr v7, v9

    double-to-int v5, v7

    .line 717
    .local v5, "pointY":I
    new-instance v7, Landroid/graphics/Point;

    invoke-direct {v7, v4, v5}, Landroid/graphics/Point;-><init>(II)V

    invoke-static {p0, v7}, Lcom/skydoves/colorpickerview/PointMapper;->getColorPoint(Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/graphics/Point;)Landroid/graphics/Point;

    move-result-object v7

    .line 718
    .local v7, "mappedPoint":Landroid/graphics/Point;
    iput p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPureColor:I

    .line 719
    iput p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    .line 720
    new-instance v8, Landroid/graphics/Point;

    iget v9, v7, Landroid/graphics/Point;->x:I

    iget v10, v7, Landroid/graphics/Point;->y:I

    invoke-direct {v8, v9, v10}, Landroid/graphics/Point;-><init>(II)V

    iput-object v8, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPoint:Landroid/graphics/Point;

    .line 721
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAlphaSlideBar()Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    move-result-object v8

    if-eqz v8, :cond_0

    .line 722
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAlphaSlideBar()Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    move-result-object v8

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAlpha()F

    move-result v9

    invoke-virtual {v8, v9}, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;->setSelectorByHalfSelectorPosition(F)V

    .line 724
    :cond_0
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getBrightnessSlider()Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    move-result-object v8

    if-eqz v8, :cond_1

    .line 725
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getBrightnessSlider()Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    move-result-object v8

    const/4 v9, 0x2

    aget v9, v0, v9

    invoke-virtual {v8, v9}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->setSelectorByHalfSelectorPosition(F)V

    .line 727
    :cond_1
    iget v8, v7, Landroid/graphics/Point;->x:I

    iget v9, v7, Landroid/graphics/Point;->y:I

    invoke-virtual {p0, v8, v9}, Lcom/skydoves/colorpickerview/ColorPickerView;->setCoordinate(II)V

    .line 728
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getColor()I

    move-result v8

    invoke-virtual {p0, v8, v6}, Lcom/skydoves/colorpickerview/ColorPickerView;->fireColorListener(IZ)V

    .line 729
    iget-object v6, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPoint:Landroid/graphics/Point;

    invoke-direct {p0, v6}, Lcom/skydoves/colorpickerview/ColorPickerView;->notifyToFlagView(Landroid/graphics/Point;)V

    .line 730
    .end local v0    # "hsv":[F
    .end local v1    # "centerX":F
    .end local v2    # "radius":F
    .end local v3    # "centerY":F
    .end local v4    # "pointX":I
    .end local v5    # "pointY":I
    .end local v7    # "mappedPoint":Landroid/graphics/Point;
    nop

    .line 735
    return-void

    .line 731
    :cond_2
    new-instance v0, Ljava/lang/IllegalAccessException;

    const-string/jumbo v1, "selectByHsvColor(@ColorInt int color) can be called only when the palette is an instance of ColorHsvPalette. Use setHsvPaletteDrawable();"

    invoke-direct {v0, v1}, Ljava/lang/IllegalAccessException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public selectByHsvColorRes(I)V
    .locals 1
    .param p1, "resource"    # I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalAccessException;
        }
    .end annotation

    .line 745
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->selectByHsvColor(I)V

    .line 746
    return-void
.end method

.method public selectCenter()V
    .locals 2

    .line 805
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getMeasuredWidth()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getMeasuredHeight()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    invoke-virtual {p0, v0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->setSelectorPoint(II)V

    .line 806
    return-void
.end method

.method public setActionMode(Lcom/skydoves/colorpickerview/ActionMode;)V
    .locals 0
    .param p1, "actionMode"    # Lcom/skydoves/colorpickerview/ActionMode;

    .line 850
    iput-object p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->actionMode:Lcom/skydoves/colorpickerview/ActionMode;

    .line 851
    return-void
.end method

.method public setColorListener(Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;)V
    .locals 0
    .param p1, "colorListener"    # Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

    .line 397
    iput-object p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->colorListener:Lcom/skydoves/colorpickerview/listeners/ColorPickerViewListener;

    .line 398
    return-void
.end method

.method public setCoordinate(II)V
    .locals 4
    .param p1, "x"    # I
    .param p2, "y"    # I

    .line 664
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    int-to-float v1, p1

    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x3f000000    # 0.5f

    mul-float/2addr v2, v3

    sub-float/2addr v1, v2

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setX(F)V

    .line 665
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    int-to-float v1, p2

    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getMeasuredHeight()I

    move-result v2

    int-to-float v2, v2

    mul-float/2addr v2, v3

    sub-float/2addr v1, v2

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setY(F)V

    .line 666
    return-void
.end method

.method public setDebounceDuration(J)V
    .locals 0
    .param p1, "debounceDuration"    # J

    .line 575
    iput-wide p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->debounceDuration:J

    .line 576
    return-void
.end method

.method public setEnabled(Z)V
    .locals 2
    .param p1, "enabled"    # Z

    .line 815
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setEnabled(Z)V

    .line 817
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    if-eqz p1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v1, 0x4

    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 819
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAlphaSlideBar()Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 820
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getAlphaSlideBar()Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;->setEnabled(Z)V

    .line 823
    :cond_1
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getBrightnessSlider()Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 824
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getBrightnessSlider()Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->setEnabled(Z)V

    .line 827
    :cond_2
    if-eqz p1, :cond_3

    .line 828
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->clearColorFilter()V

    goto :goto_1

    .line 830
    :cond_3
    const/16 v0, 0x46

    const/16 v1, 0xff

    invoke-static {v0, v1, v1, v1}, Landroid/graphics/Color;->argb(IIII)I

    move-result v0

    .line 831
    .local v0, "color":I
    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 833
    .end local v0    # "color":I
    :goto_1
    return-void
.end method

.method public setFlagView(Lcom/skydoves/colorpickerview/flag/FlagView;)V
    .locals 1
    .param p1, "flagView"    # Lcom/skydoves/colorpickerview/flag/FlagView;

    .line 547
    invoke-virtual {p1}, Lcom/skydoves/colorpickerview/flag/FlagView;->gone()V

    .line 548
    invoke-virtual {p0, p1}, Lcom/skydoves/colorpickerview/ColorPickerView;->addView(Landroid/view/View;)V

    .line 549
    iput-object p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    .line 550
    iget v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_alpha:F

    invoke-virtual {p1, v0}, Lcom/skydoves/colorpickerview/flag/FlagView;->setAlpha(F)V

    .line 551
    iget-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_isFlipAble:Z

    invoke-virtual {p1, v0}, Lcom/skydoves/colorpickerview/flag/FlagView;->setFlipAble(Z)V

    .line 552
    return-void
.end method

.method public setHsvPaletteDrawable()V
    .locals 3

    .line 754
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getHeight()I

    move-result v1

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    .line 755
    .local v0, "bitmap":Landroid/graphics/Bitmap;
    new-instance v1, Lcom/skydoves/colorpickerview/ColorHsvPalette;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Lcom/skydoves/colorpickerview/ColorHsvPalette;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    invoke-virtual {p0, v1}, Lcom/skydoves/colorpickerview/ColorPickerView;->setPaletteDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 756
    return-void
.end method

.method public setInitialColor(I)V
    .locals 3
    .param p1, "color"    # I

    .line 675
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getPreferenceName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 676
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getPreferenceName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceManager:Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;

    .line 677
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getPreferenceName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, -0x1

    invoke-virtual {v0, v1, v2}, Lcom/skydoves/colorpickerview/preference/ColorPickerPreferenceManager;->getColor(Ljava/lang/String;I)I

    move-result v0

    if-ne v0, v2, :cond_1

    .line 678
    :cond_0
    new-instance v0, Lcom/skydoves/colorpickerview/ColorPickerView$$ExternalSyntheticLambda0;

    invoke-direct {v0, p0, p1}, Lcom/skydoves/colorpickerview/ColorPickerView$$ExternalSyntheticLambda0;-><init>(Lcom/skydoves/colorpickerview/ColorPickerView;I)V

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->post(Ljava/lang/Runnable;)Z

    .line 687
    :cond_1
    return-void
.end method

.method public setInitialColorRes(I)V
    .locals 1
    .param p1, "colorRes"    # I

    .line 696
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->setInitialColor(I)V

    .line 697
    return-void
.end method

.method public setLifecycleOwner(Landroidx/lifecycle/LifecycleOwner;)V
    .locals 1
    .param p1, "lifecycleOwner"    # Landroidx/lifecycle/LifecycleOwner;

    .line 931
    invoke-interface {p1}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/lifecycle/Lifecycle;->addObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 932
    return-void
.end method

.method public setPaletteDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2
    .param p1, "drawable"    # Landroid/graphics/drawable/Drawable;

    .line 764
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->removeView(Landroid/view/View;)V

    .line 765
    new-instance v0, Landroid/widget/ImageView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    .line 766
    iput-object p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->paletteDrawable:Landroid/graphics/drawable/Drawable;

    .line 767
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    iget-object v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->paletteDrawable:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 768
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->palette:Landroid/widget/ImageView;

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->addView(Landroid/view/View;)V

    .line 770
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->removeView(Landroid/view/View;)V

    .line 771
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->addView(Landroid/view/View;)V

    .line 773
    const/4 v0, -0x1

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPureColor:I

    .line 774
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->notifyToSlideBars()V

    .line 776
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    if-eqz v0, :cond_0

    .line 777
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->removeView(Landroid/view/View;)V

    .line 778
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->addView(Landroid/view/View;)V

    .line 781
    :cond_0
    iget-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->VISIBLE_FLAG:Z

    if-nez v0, :cond_2

    .line 782
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->VISIBLE_FLAG:Z

    .line 783
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 784
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getAlpha()F

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector_alpha:F

    .line 785
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setAlpha(F)V

    .line 787
    :cond_1
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    if-eqz v0, :cond_2

    .line 788
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/flag/FlagView;->getAlpha()F

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flag_alpha:F

    .line 789
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->flagView:Lcom/skydoves/colorpickerview/flag/FlagView;

    invoke-virtual {v0, v1}, Lcom/skydoves/colorpickerview/flag/FlagView;->setAlpha(F)V

    .line 792
    :cond_2
    return-void
.end method

.method public setPreferenceName(Ljava/lang/String;)V
    .locals 1
    .param p1, "preferenceName"    # Ljava/lang/String;

    .line 916
    iput-object p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->preferenceName:Ljava/lang/String;

    .line 917
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    if-eqz v0, :cond_0

    .line 918
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->alphaSlideBar:Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;

    invoke-virtual {v0, p1}, Lcom/skydoves/colorpickerview/sliders/AlphaSlideBar;->setPreferenceName(Ljava/lang/String;)V

    .line 920
    :cond_0
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->brightnessSlider:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    if-eqz v0, :cond_1

    .line 921
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->brightnessSlider:Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;

    invoke-virtual {v0, p1}, Lcom/skydoves/colorpickerview/sliders/BrightnessSlideBar;->setPreferenceName(Ljava/lang/String;)V

    .line 923
    :cond_1
    return-void
.end method

.method public setPureColor(I)V
    .locals 0
    .param p1, "color"    # I

    .line 520
    iput p1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPureColor:I

    .line 521
    return-void
.end method

.method public setSelectorDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1, "drawable"    # Landroid/graphics/drawable/Drawable;

    .line 800
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selector:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 801
    return-void
.end method

.method public setSelectorPoint(II)V
    .locals 5
    .param p1, "x"    # I
    .param p2, "y"    # I

    .line 632
    new-instance v0, Landroid/graphics/Point;

    invoke-direct {v0, p1, p2}, Landroid/graphics/Point;-><init>(II)V

    invoke-static {p0, v0}, Lcom/skydoves/colorpickerview/PointMapper;->getColorPoint(Lcom/skydoves/colorpickerview/ColorPickerView;Landroid/graphics/Point;)Landroid/graphics/Point;

    move-result-object v0

    .line 633
    .local v0, "mappedPoint":Landroid/graphics/Point;
    iget v1, v0, Landroid/graphics/Point;->x:I

    int-to-float v1, v1

    iget v2, v0, Landroid/graphics/Point;->y:I

    int-to-float v2, v2

    invoke-virtual {p0, v1, v2}, Lcom/skydoves/colorpickerview/ColorPickerView;->getColorFromBitmap(FF)I

    move-result v1

    .line 634
    .local v1, "color":I
    iput v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPureColor:I

    .line 635
    iput v1, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedColor:I

    .line 636
    new-instance v2, Landroid/graphics/Point;

    iget v3, v0, Landroid/graphics/Point;->x:I

    iget v4, v0, Landroid/graphics/Point;->y:I

    invoke-direct {v2, v3, v4}, Landroid/graphics/Point;-><init>(II)V

    iput-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPoint:Landroid/graphics/Point;

    .line 637
    iget v2, v0, Landroid/graphics/Point;->x:I

    iget v3, v0, Landroid/graphics/Point;->y:I

    invoke-virtual {p0, v2, v3}, Lcom/skydoves/colorpickerview/ColorPickerView;->setCoordinate(II)V

    .line 638
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getColor()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {p0, v2, v3}, Lcom/skydoves/colorpickerview/ColorPickerView;->fireColorListener(IZ)V

    .line 639
    iget-object v2, p0, Lcom/skydoves/colorpickerview/ColorPickerView;->selectedPoint:Landroid/graphics/Point;

    invoke-direct {p0, v2}, Lcom/skydoves/colorpickerview/ColorPickerView;->notifyToFlagView(Landroid/graphics/Point;)V

    .line 640
    return-void
.end method
