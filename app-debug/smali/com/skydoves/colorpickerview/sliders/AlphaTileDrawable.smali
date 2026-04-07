.class public Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;
.super Landroid/graphics/drawable/Drawable;
.source "AlphaTileDrawable.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;
    }
.end annotation


# instance fields
.field private paint:Landroid/graphics/Paint;

.field private tileEvenColor:I

.field private tileOddColor:I

.field private tileSize:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 42
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 36
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->paint:Landroid/graphics/Paint;

    .line 43
    new-instance v0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;

    invoke-direct {v0}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;-><init>()V

    .line 44
    .local v0, "builder":Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;
    invoke-static {v0}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;->access$000(Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;)I

    move-result v1

    iput v1, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    .line 45
    invoke-static {v0}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;->access$100(Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;)I

    move-result v1

    iput v1, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileOddColor:I

    .line 46
    invoke-static {v0}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;->access$200(Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;)I

    move-result v1

    iput v1, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileEvenColor:I

    .line 47
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->drawTiles()V

    .line 48
    return-void
.end method

.method public constructor <init>(Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;)V
    .locals 2
    .param p1, "builder"    # Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;

    .line 51
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 36
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->paint:Landroid/graphics/Paint;

    .line 52
    invoke-static {p1}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;->access$000(Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;)I

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    .line 53
    invoke-static {p1}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;->access$100(Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;)I

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileOddColor:I

    .line 54
    invoke-static {p1}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;->access$200(Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable$Builder;)I

    move-result v0

    iput v0, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileEvenColor:I

    .line 55
    invoke-direct {p0}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->drawTiles()V

    .line 56
    return-void
.end method

.method private drawTile(Landroid/graphics/Canvas;Landroid/graphics/Rect;Landroid/graphics/Paint;II)V
    .locals 0
    .param p1, "canvas"    # Landroid/graphics/Canvas;
    .param p2, "rect"    # Landroid/graphics/Rect;
    .param p3, "bitmapPaint"    # Landroid/graphics/Paint;
    .param p4, "dx"    # I
    .param p5, "dy"    # I

    .line 79
    invoke-virtual {p2, p4, p5}, Landroid/graphics/Rect;->offset(II)V

    .line 80
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 81
    return-void
.end method

.method private drawTiles()V
    .locals 9

    .line 59
    iget v0, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    mul-int/lit8 v0, v0, 0x2

    iget v1, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    mul-int/lit8 v1, v1, 0x2

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    .line 60
    .local v0, "bitmap":Landroid/graphics/Bitmap;
    new-instance v1, Landroid/graphics/Canvas;

    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    move-object v3, v1

    .line 61
    .local v3, "canvas":Landroid/graphics/Canvas;
    new-instance v4, Landroid/graphics/Rect;

    iget v1, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    iget v2, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    const/4 v5, 0x0

    invoke-direct {v4, v5, v5, v1, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 63
    .local v4, "rect":Landroid/graphics/Rect;
    new-instance v5, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v5, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 64
    .local v5, "bitmapPaint":Landroid/graphics/Paint;
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 66
    iget v1, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileOddColor:I

    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 67
    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v2, p0

    invoke-direct/range {v2 .. v7}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->drawTile(Landroid/graphics/Canvas;Landroid/graphics/Rect;Landroid/graphics/Paint;II)V

    .line 68
    iget v6, v2, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    iget v7, v2, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    invoke-direct/range {v2 .. v7}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->drawTile(Landroid/graphics/Canvas;Landroid/graphics/Rect;Landroid/graphics/Paint;II)V

    .line 70
    iget v1, v2, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileEvenColor:I

    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 71
    iget v1, v2, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    neg-int v6, v1

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->drawTile(Landroid/graphics/Canvas;Landroid/graphics/Rect;Landroid/graphics/Paint;II)V

    .line 72
    iget v6, v2, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    iget v1, v2, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->tileSize:I

    neg-int v7, v1

    invoke-direct/range {v2 .. v7}, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->drawTile(Landroid/graphics/Canvas;Landroid/graphics/Rect;Landroid/graphics/Paint;II)V

    .line 74
    iget-object v1, v2, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->paint:Landroid/graphics/Paint;

    new-instance v6, Landroid/graphics/BitmapShader;

    sget-object v7, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    sget-object v8, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    invoke-direct {v6, v0, v7, v8}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    invoke-virtual {v1, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 76
    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 1
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    .line 85
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 86
    return-void
.end method

.method public getOpacity()I
    .locals 1

    .line 100
    const/4 v0, -0x1

    return v0
.end method

.method public setAlpha(I)V
    .locals 1
    .param p1, "alpha"    # I

    .line 90
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->paint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 91
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1
    .param p1, "colorFilter"    # Landroid/graphics/ColorFilter;

    .line 95
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AlphaTileDrawable;->paint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 96
    return-void
.end method
