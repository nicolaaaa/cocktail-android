.class public final Lcom/example/myapplication/LoadingColors;
.super Ljava/lang/Object;
.source "loadingDialog.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0013\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0008\u0018\u00002\u00020\u0001B9\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0015\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u000b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/example/myapplication/LoadingColors;",
        "",
        "background",
        "",
        "mainCloud",
        "secondaryCloud",
        "accent",
        "textColor",
        "<init>",
        "(IIIII)V",
        "getBackground",
        "()I",
        "getMainCloud",
        "getSecondaryCloud",
        "getAccent",
        "getTextColor",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "toString",
        "",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final accent:I

.field private final background:I

.field private final mainCloud:I

.field private final secondaryCloud:I

.field private final textColor:I


# direct methods
.method public constructor <init>()V
    .locals 8

    const/16 v6, 0x1f

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lcom/example/myapplication/LoadingColors;-><init>(IIIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(IIIII)V
    .locals 0
    .param p1, "background"    # I
    .param p2, "mainCloud"    # I
    .param p3, "secondaryCloud"    # I
    .param p4, "accent"    # I
    .param p5, "textColor"    # I

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    iput p1, p0, Lcom/example/myapplication/LoadingColors;->background:I

    .line 30
    iput p2, p0, Lcom/example/myapplication/LoadingColors;->mainCloud:I

    .line 31
    iput p3, p0, Lcom/example/myapplication/LoadingColors;->secondaryCloud:I

    .line 32
    iput p4, p0, Lcom/example/myapplication/LoadingColors;->accent:I

    .line 33
    iput p5, p0, Lcom/example/myapplication/LoadingColors;->textColor:I

    .line 28
    return-void
.end method

.method public synthetic constructor <init>(IIIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 28
    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    .line 29
    const/high16 p1, -0x1000000

    .line 28
    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    .line 30
    const-string p2, "#E8F5FF"

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    .line 28
    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    .line 31
    const-string p3, "#B3E5FF"

    invoke-static {p3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p3

    .line 28
    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    .line 32
    const-string p4, "#81D4FA"

    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p4

    .line 28
    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    .line 33
    const/4 p5, -0x1

    move p7, p5

    goto :goto_0

    .line 28
    :cond_4
    move p7, p5

    :goto_0
    move p5, p3

    move p6, p4

    move p3, p1

    move p4, p2

    move-object p2, p0

    invoke-direct/range {p2 .. p7}, Lcom/example/myapplication/LoadingColors;-><init>(IIIII)V

    .line 34
    return-void
.end method

.method public static synthetic copy$default(Lcom/example/myapplication/LoadingColors;IIIIIILjava/lang/Object;)Lcom/example/myapplication/LoadingColors;
    .locals 0

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget p1, p0, Lcom/example/myapplication/LoadingColors;->background:I

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    iget p2, p0, Lcom/example/myapplication/LoadingColors;->mainCloud:I

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    iget p3, p0, Lcom/example/myapplication/LoadingColors;->secondaryCloud:I

    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    iget p4, p0, Lcom/example/myapplication/LoadingColors;->accent:I

    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    iget p5, p0, Lcom/example/myapplication/LoadingColors;->textColor:I

    :cond_4
    move p6, p4

    move p7, p5

    move p4, p2

    move p5, p3

    move-object p2, p0

    move p3, p1

    invoke-virtual/range {p2 .. p7}, Lcom/example/myapplication/LoadingColors;->copy(IIIII)Lcom/example/myapplication/LoadingColors;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()I
    .locals 1

    iget v0, p0, Lcom/example/myapplication/LoadingColors;->background:I

    return v0
.end method

.method public final component2()I
    .locals 1

    iget v0, p0, Lcom/example/myapplication/LoadingColors;->mainCloud:I

    return v0
.end method

.method public final component3()I
    .locals 1

    iget v0, p0, Lcom/example/myapplication/LoadingColors;->secondaryCloud:I

    return v0
.end method

.method public final component4()I
    .locals 1

    iget v0, p0, Lcom/example/myapplication/LoadingColors;->accent:I

    return v0
.end method

.method public final component5()I
    .locals 1

    iget v0, p0, Lcom/example/myapplication/LoadingColors;->textColor:I

    return v0
.end method

.method public final copy(IIIII)Lcom/example/myapplication/LoadingColors;
    .locals 6

    new-instance v0, Lcom/example/myapplication/LoadingColors;

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/example/myapplication/LoadingColors;-><init>(IIIII)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/example/myapplication/LoadingColors;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    move-object v1, p1

    check-cast v1, Lcom/example/myapplication/LoadingColors;

    iget v3, p0, Lcom/example/myapplication/LoadingColors;->background:I

    iget v4, v1, Lcom/example/myapplication/LoadingColors;->background:I

    if-eq v3, v4, :cond_2

    return v2

    :cond_2
    iget v3, p0, Lcom/example/myapplication/LoadingColors;->mainCloud:I

    iget v4, v1, Lcom/example/myapplication/LoadingColors;->mainCloud:I

    if-eq v3, v4, :cond_3

    return v2

    :cond_3
    iget v3, p0, Lcom/example/myapplication/LoadingColors;->secondaryCloud:I

    iget v4, v1, Lcom/example/myapplication/LoadingColors;->secondaryCloud:I

    if-eq v3, v4, :cond_4

    return v2

    :cond_4
    iget v3, p0, Lcom/example/myapplication/LoadingColors;->accent:I

    iget v4, v1, Lcom/example/myapplication/LoadingColors;->accent:I

    if-eq v3, v4, :cond_5

    return v2

    :cond_5
    iget v3, p0, Lcom/example/myapplication/LoadingColors;->textColor:I

    iget v1, v1, Lcom/example/myapplication/LoadingColors;->textColor:I

    if-eq v3, v1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final getAccent()I
    .locals 1

    .line 32
    iget v0, p0, Lcom/example/myapplication/LoadingColors;->accent:I

    return v0
.end method

.method public final getBackground()I
    .locals 1

    .line 29
    iget v0, p0, Lcom/example/myapplication/LoadingColors;->background:I

    return v0
.end method

.method public final getMainCloud()I
    .locals 1

    .line 30
    iget v0, p0, Lcom/example/myapplication/LoadingColors;->mainCloud:I

    return v0
.end method

.method public final getSecondaryCloud()I
    .locals 1

    .line 31
    iget v0, p0, Lcom/example/myapplication/LoadingColors;->secondaryCloud:I

    return v0
.end method

.method public final getTextColor()I
    .locals 1

    .line 33
    iget v0, p0, Lcom/example/myapplication/LoadingColors;->textColor:I

    return v0
.end method

.method public hashCode()I
    .locals 3

    iget v0, p0, Lcom/example/myapplication/LoadingColors;->background:I

    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    mul-int/lit8 v1, v0, 0x1f

    iget v2, p0, Lcom/example/myapplication/LoadingColors;->mainCloud:I

    invoke-static {v2}, Ljava/lang/Integer;->hashCode(I)I

    move-result v2

    add-int/2addr v1, v2

    mul-int/lit8 v0, v1, 0x1f

    iget v2, p0, Lcom/example/myapplication/LoadingColors;->secondaryCloud:I

    invoke-static {v2}, Ljava/lang/Integer;->hashCode(I)I

    move-result v2

    add-int/2addr v0, v2

    mul-int/lit8 v1, v0, 0x1f

    iget v2, p0, Lcom/example/myapplication/LoadingColors;->accent:I

    invoke-static {v2}, Ljava/lang/Integer;->hashCode(I)I

    move-result v2

    add-int/2addr v1, v2

    mul-int/lit8 v0, v1, 0x1f

    iget v2, p0, Lcom/example/myapplication/LoadingColors;->textColor:I

    invoke-static {v2}, Ljava/lang/Integer;->hashCode(I)I

    move-result v2

    add-int/2addr v0, v2

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    iget v0, p0, Lcom/example/myapplication/LoadingColors;->background:I

    iget v1, p0, Lcom/example/myapplication/LoadingColors;->mainCloud:I

    iget v2, p0, Lcom/example/myapplication/LoadingColors;->secondaryCloud:I

    iget v3, p0, Lcom/example/myapplication/LoadingColors;->accent:I

    iget v4, p0, Lcom/example/myapplication/LoadingColors;->textColor:I

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "LoadingColors(background="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ", mainCloud="

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", secondaryCloud="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", accent="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", textColor="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
