.class abstract Lcom/skydoves/colorpickerview/sliders/AbstractSlider;
.super Landroid/widget/FrameLayout;
.source "AbstractSlider.java"


# instance fields
.field protected borderColor:I

.field protected borderPaint:Landroid/graphics/Paint;

.field protected borderSize:I

.field protected color:I

.field protected colorPaint:Landroid/graphics/Paint;

.field public colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

.field protected preferenceName:Ljava/lang/String;

.field protected selectedX:I

.field protected selector:Landroid/widget/ImageView;

.field protected selectorDrawable:Landroid/graphics/drawable/Drawable;

.field protected selectorPosition:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1, "context"    # Landroid/content/Context;

    .line 62
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 52
    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    .line 53
    const/4 v0, 0x0

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    .line 55
    const/4 v0, 0x2

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderSize:I

    .line 56
    const/high16 v0, -0x1000000

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderColor:I

    .line 57
    const/4 v0, -0x1

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->color:I

    .line 63
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->onCreate()V

    .line 64
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "attrs"    # Landroid/util/AttributeSet;

    .line 74
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 52
    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    .line 53
    const/4 v0, 0x0

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    .line 55
    const/4 v0, 0x2

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderSize:I

    .line 56
    const/high16 v0, -0x1000000

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderColor:I

    .line 57
    const/4 v0, -0x1

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->color:I

    .line 75
    invoke-virtual {p0, p2}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getAttrs(Landroid/util/AttributeSet;)V

    .line 76
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->onCreate()V

    .line 77
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "attrs"    # Landroid/util/AttributeSet;
    .param p3, "defStyleAttr"    # I

    .line 80
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 52
    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    .line 53
    const/4 v0, 0x0

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    .line 55
    const/4 v0, 0x2

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderSize:I

    .line 56
    const/high16 v0, -0x1000000

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderColor:I

    .line 57
    const/4 v0, -0x1

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->color:I

    .line 81
    invoke-virtual {p0, p2}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getAttrs(Landroid/util/AttributeSet;)V

    .line 82
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->onCreate()V

    .line 83
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "attrs"    # Landroid/util/AttributeSet;
    .param p3, "defStyleAttr"    # I
    .param p4, "defStyleRes"    # I

    .line 87
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 52
    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    .line 53
    const/4 v0, 0x0

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    .line 55
    const/4 v0, 0x2

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderSize:I

    .line 56
    const/high16 v0, -0x1000000

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderColor:I

    .line 57
    const/4 v0, -0x1

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->color:I

    .line 88
    invoke-virtual {p0, p2}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getAttrs(Landroid/util/AttributeSet;)V

    .line 89
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->onCreate()V

    .line 90
    return-void
.end method

.method private getBoundaryX(F)F
    .locals 2
    .param p1, "x"    # F

    .line 217
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getMeasuredWidth()I

    move-result v0

    iget-object v1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v1

    sub-int/2addr v0, v1

    .line 218
    .local v0, "maxPos":I
    int-to-float v1, v0

    cmpl-float v1, p1, v1

    if-ltz v1, :cond_0

    int-to-float v1, v0

    return v1

    .line 219
    :cond_0
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getSelectorSize()I

    move-result v1

    int-to-float v1, v1

    cmpg-float v1, p1, v1

    if-gtz v1, :cond_1

    const/4 v1, 0x0

    return v1

    .line 220
    :cond_1
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getSelectorSize()I

    move-result v1

    int-to-float v1, v1

    sub-float v1, p1, v1

    return v1
.end method

.method private initializeSelector()V
    .locals 2

    .line 232
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    new-instance v1, Lcom/skydoves/colorpickerview/sliders/AbstractSlider$1;

    invoke-direct {v1, p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider$1;-><init>(Lcom/skydoves/colorpickerview/sliders/AbstractSlider;)V

    .line 233
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 245
    return-void
.end method

.method private onCreate()V
    .locals 2

    .line 106
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPaint:Landroid/graphics/Paint;

    .line 107
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderPaint:Landroid/graphics/Paint;

    .line 108
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderPaint:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 109
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderPaint:Landroid/graphics/Paint;

    iget v1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderSize:I

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 110
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderPaint:Landroid/graphics/Paint;

    iget v1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 111
    const/4 v0, -0x1

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->setBackgroundColor(I)V

    .line 113
    new-instance v0, Landroid/widget/ImageView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    .line 114
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorDrawable:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    .line 115
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorDrawable:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->setSelectorDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 118
    :cond_0
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->initializeSelector()V

    .line 119
    return-void
.end method

.method private onTouchReceived(Landroid/view/MotionEvent;)V
    .locals 7
    .param p1, "event"    # Landroid/view/MotionEvent;

    .line 162
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    .line 163
    .local v0, "eventX":F
    iget-object v1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v1

    int-to-float v1, v1

    .line 164
    .local v1, "left":F
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getMeasuredWidth()I

    move-result v2

    iget-object v3, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v3}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v3

    sub-int/2addr v2, v3

    int-to-float v2, v2

    .line 165
    .local v2, "right":F
    cmpg-float v3, v0, v1

    if-gez v3, :cond_0

    move v0, v1

    .line 166
    :cond_0
    cmpl-float v3, v0, v2

    if-lez v3, :cond_1

    move v0, v2

    .line 167
    :cond_1
    sub-float v3, v0, v1

    sub-float v4, v2, v1

    div-float/2addr v3, v4

    iput v3, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    .line 168
    iget v3, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    const/high16 v4, 0x3f800000    # 1.0f

    cmpl-float v3, v3, v4

    if-lez v3, :cond_2

    iput v4, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    .line 170
    :cond_2
    new-instance v3, Landroid/graphics/Point;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v4

    float-to-int v4, v4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v5

    float-to-int v5, v5

    invoke-direct {v3, v4, v5}, Landroid/graphics/Point;-><init>(II)V

    .line 171
    .local v3, "snapPoint":Landroid/graphics/Point;
    iget v4, v3, Landroid/graphics/Point;->x:I

    int-to-float v4, v4

    invoke-direct {p0, v4}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getBoundaryX(F)F

    move-result v4

    float-to-int v4, v4

    iput v4, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    .line 172
    iget-object v4, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    iget v5, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    int-to-float v5, v5

    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setX(F)V

    .line 173
    iget-object v4, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    invoke-virtual {v4}, Lcom/skydoves/colorpickerview/ColorPickerView;->getActionMode()Lcom/skydoves/colorpickerview/ActionMode;

    move-result-object v4

    sget-object v5, Lcom/skydoves/colorpickerview/ActionMode;->LAST:Lcom/skydoves/colorpickerview/ActionMode;

    const/4 v6, 0x1

    if-ne v4, v5, :cond_3

    .line 174
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v4

    if-ne v4, v6, :cond_4

    .line 175
    iget-object v4, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->assembleColor()I

    move-result v5

    invoke-virtual {v4, v5, v6}, Lcom/skydoves/colorpickerview/ColorPickerView;->fireColorListener(IZ)V

    goto :goto_0

    .line 178
    :cond_3
    iget-object v4, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->assembleColor()I

    move-result v5

    invoke-virtual {v4, v5, v6}, Lcom/skydoves/colorpickerview/ColorPickerView;->fireColorListener(IZ)V

    .line 181
    :cond_4
    :goto_0
    iget-object v4, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    invoke-virtual {v4}, Lcom/skydoves/colorpickerview/ColorPickerView;->getFlagView()Lcom/skydoves/colorpickerview/flag/FlagView;

    move-result-object v4

    if-eqz v4, :cond_5

    .line 182
    iget-object v4, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    invoke-virtual {v4}, Lcom/skydoves/colorpickerview/ColorPickerView;->getFlagView()Lcom/skydoves/colorpickerview/flag/FlagView;

    move-result-object v4

    invoke-virtual {v4, p1}, Lcom/skydoves/colorpickerview/flag/FlagView;->receiveOnTouchEvent(Landroid/view/MotionEvent;)V

    .line 185
    :cond_5
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getMeasuredWidth()I

    move-result v4

    iget-object v5, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v5}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v5

    sub-int/2addr v4, v5

    .line 186
    .local v4, "maxPos":I
    iget-object v5, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v5}, Landroid/widget/ImageView;->getX()F

    move-result v5

    int-to-float v6, v4

    cmpl-float v5, v5, v6

    if-ltz v5, :cond_6

    iget-object v5, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    int-to-float v6, v4

    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setX(F)V

    .line 187
    :cond_6
    iget-object v5, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v5}, Landroid/widget/ImageView;->getX()F

    move-result v5

    const/4 v6, 0x0

    cmpg-float v5, v5, v6

    if-gtz v5, :cond_7

    iget-object v5, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setX(F)V

    .line 188
    :cond_7
    return-void
.end method


# virtual methods
.method public abstract assembleColor()I
.end method

.method public attachColorPickerView(Lcom/skydoves/colorpickerview/ColorPickerView;)V
    .locals 0
    .param p1, "colorPickerView"    # Lcom/skydoves/colorpickerview/ColorPickerView;

    .line 332
    iput-object p1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    .line 333
    return-void
.end method

.method protected abstract getAttrs(Landroid/util/AttributeSet;)V
.end method

.method protected getBorderHalfSize()I
    .locals 2

    .line 228
    iget v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderSize:I

    int-to-float v0, v0

    const/high16 v1, 0x3f000000    # 0.5f

    mul-float/2addr v0, v1

    float-to-int v0, v0

    return v0
.end method

.method public getColor()I
    .locals 1

    .line 323
    iget v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->color:I

    return v0
.end method

.method public getPreferenceName()Ljava/lang/String;
    .locals 1

    .line 359
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->preferenceName:Ljava/lang/String;

    return-object v0
.end method

.method public getSelectedX()I
    .locals 1

    .line 350
    iget v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    return v0
.end method

.method protected getSelectorPosition()F
    .locals 1

    .line 341
    iget v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    return v0
.end method

.method protected getSelectorSize()I
    .locals 1

    .line 224
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v0

    return v0
.end method

.method public notifyColor()V
    .locals 1

    .line 132
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/ColorPickerView;->getPureColor()I

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->color:I

    .line 133
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPaint:Landroid/graphics/Paint;

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->updatePaint(Landroid/graphics/Paint;)V

    .line 134
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->invalidate()V

    .line 135
    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 7
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    .line 123
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onDraw(Landroid/graphics/Canvas;)V

    .line 124
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getMeasuredWidth()I

    move-result v0

    int-to-float v4, v0

    .line 125
    .local v4, "width":F
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getMeasuredHeight()I

    move-result v0

    int-to-float v5, v0

    .line 126
    .local v5, "height":F
    const/4 v3, 0x0

    iget-object v6, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPaint:Landroid/graphics/Paint;

    const/4 v2, 0x0

    move-object v1, p1

    .end local p1    # "canvas":Landroid/graphics/Canvas;
    .local v1, "canvas":Landroid/graphics/Canvas;
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 127
    iget-object v6, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderPaint:Landroid/graphics/Paint;

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 128
    return-void
.end method

.method public abstract onInflateFinished()V
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2
    .param p1, "event"    # Landroid/view/MotionEvent;

    .line 140
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->isEnabled()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 141
    return v1

    .line 144
    :cond_0
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    if-eqz v0, :cond_1

    .line 145
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    .line 153
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setPressed(Z)V

    .line 154
    return v1

    .line 149
    :pswitch_0
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setPressed(Z)V

    .line 150
    invoke-direct {p0, p1}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->onTouchReceived(Landroid/view/MotionEvent;)V

    .line 151
    return v1

    .line 157
    :cond_1
    return v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public setBorderColor(I)V
    .locals 1
    .param p1, "color"    # I

    .line 278
    iput p1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderColor:I

    .line 279
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 280
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->invalidate()V

    .line 281
    return-void
.end method

.method public setBorderColorRes(I)V
    .locals 1
    .param p1, "resource"    # I

    .line 289
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result v0

    .line 290
    .local v0, "color":I
    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->setBorderColor(I)V

    .line 291
    return-void
.end method

.method public setBorderSize(I)V
    .locals 2
    .param p1, "borderSize"    # I

    .line 299
    iput p1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderSize:I

    .line 300
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->borderPaint:Landroid/graphics/Paint;

    int-to-float v1, p1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 301
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->invalidate()V

    .line 302
    return-void
.end method

.method public setBorderSizeRes(I)V
    .locals 1
    .param p1, "resource"    # I

    .line 310
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v0

    float-to-int v0, v0

    .line 311
    .local v0, "borderSize":I
    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->setBorderSize(I)V

    .line 312
    return-void
.end method

.method public setEnabled(Z)V
    .locals 2
    .param p1, "enabled"    # Z

    .line 68
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setEnabled(Z)V

    .line 69
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    if-eqz p1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v1, 0x4

    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 70
    invoke-virtual {p0, p1}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->setClickable(Z)V

    .line 71
    return-void
.end method

.method public setPreferenceName(Ljava/lang/String;)V
    .locals 0
    .param p1, "preferenceName"    # Ljava/lang/String;

    .line 368
    iput-object p1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->preferenceName:Ljava/lang/String;

    .line 369
    return-void
.end method

.method public setSelectorByHalfSelectorPosition(F)V
    .locals 3
    .param p1, "selectorPosition"    # F

    .line 209
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    .line 210
    nop

    .line 211
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getMeasuredWidth()I

    move-result v0

    int-to-float v0, v0

    mul-float/2addr v0, p1

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getSelectorSize()I

    move-result v1

    int-to-float v1, v1

    const/high16 v2, 0x3f000000    # 0.5f

    mul-float/2addr v1, v2

    sub-float/2addr v0, v1

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getBorderHalfSize()I

    move-result v1

    int-to-float v1, v1

    sub-float/2addr v0, v1

    .line 212
    .local v0, "x":F
    invoke-direct {p0, v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getBoundaryX(F)F

    move-result v1

    float-to-int v1, v1

    iput v1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    .line 213
    iget-object v1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    iget v2, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    int-to-float v2, v2

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setX(F)V

    .line 214
    return-void
.end method

.method public setSelectorDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2
    .param p1, "drawable"    # Landroid/graphics/drawable/Drawable;

    .line 253
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->removeView(Landroid/view/View;)V

    .line 254
    iput-object p1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorDrawable:Landroid/graphics/drawable/Drawable;

    .line 255
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 256
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 258
    .local v0, "thumbParams":Landroid/widget/FrameLayout$LayoutParams;
    const/16 v1, 0x10

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 259
    iget-object v1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {p0, v1, v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 260
    return-void
.end method

.method public setSelectorDrawableRes(I)V
    .locals 2
    .param p1, "resource"    # I

    .line 268
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, Landroidx/core/content/res/ResourcesCompat;->getDrawable(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 269
    .local v0, "drawable":Landroid/graphics/drawable/Drawable;
    invoke-virtual {p0, v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->setSelectorDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 270
    return-void
.end method

.method public setSelectorPosition(F)V
    .locals 3
    .param p1, "selectorPosition"    # F

    .line 201
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    .line 202
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getMeasuredWidth()I

    move-result v0

    int-to-float v0, v0

    mul-float/2addr v0, p1

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getSelectorSize()I

    move-result v1

    int-to-float v1, v1

    sub-float/2addr v0, v1

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getBorderHalfSize()I

    move-result v1

    int-to-float v1, v1

    sub-float/2addr v0, v1

    .line 203
    .local v0, "x":F
    invoke-direct {p0, v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getBoundaryX(F)F

    move-result v1

    float-to-int v1, v1

    iput v1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    .line 204
    iget-object v1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    iget v2, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    int-to-float v2, v2

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setX(F)V

    .line 205
    return-void
.end method

.method protected abstract updatePaint(Landroid/graphics/Paint;)V
.end method

.method public updateSelectorX(I)V
    .locals 5
    .param p1, "x"    # I

    .line 191
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v0

    int-to-float v0, v0

    .line 192
    .local v0, "left":F
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getMeasuredWidth()I

    move-result v1

    iget-object v2, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v2

    sub-int/2addr v1, v2

    int-to-float v1, v1

    .line 193
    .local v1, "right":F
    int-to-float v2, p1

    sub-float/2addr v2, v0

    sub-float v3, v1, v0

    div-float/2addr v2, v3

    iput v2, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    .line 194
    iget v2, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    const/high16 v3, 0x3f800000    # 1.0f

    cmpl-float v2, v2, v3

    if-lez v2, :cond_0

    iput v3, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectorPosition:F

    .line 195
    :cond_0
    int-to-float v2, p1

    invoke-direct {p0, v2}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getBoundaryX(F)F

    move-result v2

    float-to-int v2, v2

    iput v2, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    .line 196
    iget-object v2, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selector:Landroid/widget/ImageView;

    iget v3, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->selectedX:I

    int-to-float v3, v3

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setX(F)V

    .line 197
    iget-object v2, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->colorPickerView:Lcom/skydoves/colorpickerview/ColorPickerView;

    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->assembleColor()I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Lcom/skydoves/colorpickerview/ColorPickerView;->fireColorListener(IZ)V

    .line 198
    return-void
.end method
