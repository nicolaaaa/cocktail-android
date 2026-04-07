.class public Lcom/skydoves/colorpickerview/ColorHsvPalette;
.super Landroid/graphics/drawable/BitmapDrawable;
.source "ColorHsvPalette.java"


# instance fields
.field private final huePaint:Landroid/graphics/Paint;

.field private final saturationPaint:Landroid/graphics/Paint;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V
    .locals 2
    .param p1, "resources"    # Landroid/content/res/Resources;
    .param p2, "bitmap"    # Landroid/graphics/Bitmap;

    .line 43
    invoke-direct {p0, p1, p2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 44
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorHsvPalette;->huePaint:Landroid/graphics/Paint;

    .line 45
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/ColorHsvPalette;->saturationPaint:Landroid/graphics/Paint;

    .line 46
    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 11
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    .line 50
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorHsvPalette;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    .line 51
    .local v0, "width":I
    invoke-virtual {p0}, Lcom/skydoves/colorpickerview/ColorHsvPalette;->getBounds()Landroid/graphics/Rect;

    move-result-object v1

    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v1

    .line 52
    .local v1, "height":I
    int-to-float v2, v0

    const/high16 v3, 0x3f000000    # 0.5f

    mul-float v5, v2, v3

    .line 53
    .local v5, "centerX":F
    int-to-float v2, v1

    mul-float v6, v2, v3

    .line 54
    .local v6, "centerY":F
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v2

    int-to-float v2, v2

    mul-float v7, v2, v3

    .line 56
    .local v7, "radius":F
    new-instance v2, Landroid/graphics/SweepGradient;

    const/4 v3, 0x7

    new-array v4, v3, [I

    fill-array-data v4, :array_0

    new-array v3, v3, [F

    fill-array-data v3, :array_1

    invoke-direct {v2, v5, v6, v4, v3}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 65
    .local v2, "sweepShader":Landroid/graphics/Shader;
    iget-object v3, p0, Lcom/skydoves/colorpickerview/ColorHsvPalette;->huePaint:Landroid/graphics/Paint;

    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 67
    new-instance v4, Landroid/graphics/RadialGradient;

    const v9, 0xffffff

    sget-object v10, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v8, -0x1

    invoke-direct/range {v4 .. v10}, Landroid/graphics/RadialGradient;-><init>(FFFIILandroid/graphics/Shader$TileMode;)V

    .line 70
    .local v4, "saturationShader":Landroid/graphics/Shader;
    iget-object v3, p0, Lcom/skydoves/colorpickerview/ColorHsvPalette;->saturationPaint:Landroid/graphics/Paint;

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 72
    iget-object v3, p0, Lcom/skydoves/colorpickerview/ColorHsvPalette;->huePaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v5, v6, v7, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 73
    iget-object v3, p0, Lcom/skydoves/colorpickerview/ColorHsvPalette;->saturationPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v5, v6, v7, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 74
    return-void

    nop

    :array_0
    .array-data 4
        -0x10000
        -0xff01
        -0xffff01
        -0xff0001
        -0xff0100
        -0x100
        -0x10000
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x3e29fbe7    # 0.166f
        0x3eaa7efa    # 0.333f
        0x3eff7cee    # 0.499f
        0x3f2a7efa    # 0.666f
        0x3f553f7d    # 0.833f
        0x3f7fbe77    # 0.999f
    .end array-data
.end method

.method public getOpacity()I
    .locals 1

    .line 88
    const/4 v0, -0x1

    return v0
.end method

.method public setAlpha(I)V
    .locals 1
    .param p1, "alpha"    # I

    .line 78
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorHsvPalette;->huePaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 79
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1
    .param p1, "colorFilter"    # Landroid/graphics/ColorFilter;

    .line 83
    iget-object v0, p0, Lcom/skydoves/colorpickerview/ColorHsvPalette;->huePaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 84
    return-void
.end method
