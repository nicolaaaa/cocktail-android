.class public final Lcom/example/myapplication/MainActivity;
.super Lcom/example/myapplication/BaseActivity;
.source "MainActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0008\u0010\u0014\u001a\u00020\u0011H\u0014J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0008\u0010\u0018\u001a\u00020\u0011H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\rH\u0002J2\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\r2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001f2\u0010\u0008\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""
    }
    d2 = {
        "Lcom/example/myapplication/MainActivity;",
        "Lcom/example/myapplication/BaseActivity;",
        "<init>",
        "()V",
        "db",
        "Lcom/example/myapplication/data/AppDatabase;",
        "binding",
        "Lcom/example/myapplication/databinding/ActivityMainBinding;",
        "textView",
        "Landroid/widget/TextView;",
        "isFirstLaunch",
        "",
        "greeting",
        "",
        "fullText",
        "next",
        "onCreate",
        "",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "onResume",
        "displayRecipe",
        "recipe",
        "Lcom/example/myapplication/data/Recipe;",
        "clearRecipeDisplay",
        "getDrawableId",
        "",
        "name",
        "typewriterAnimation",
        "text",
        "durationMs",
        "",
        "onComplete",
        "Lkotlin/Function0;",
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
.field private binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

.field private db:Lcom/example/myapplication/data/AppDatabase;

.field private final fullText:Ljava/lang/String;

.field private final greeting:Ljava/lang/String;

.field private isFirstLaunch:Z

.field private final next:Ljava/lang/String;

.field private textView:Landroid/widget/TextView;


# direct methods
.method public static synthetic $r8$lambda$BSRxowRQWcKqu9JPuc-x0aYStLs(Lcom/example/myapplication/MainActivity;Lcom/example/myapplication/PreferencesManager;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/example/myapplication/MainActivity;->onCreate$lambda$6(Lcom/example/myapplication/MainActivity;Lcom/example/myapplication/PreferencesManager;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$CvYoNG6XjTKC8kFMhMggco93q5Q(Lcom/example/myapplication/MainActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/MainActivity;->onCreate$lambda$1(Lcom/example/myapplication/MainActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$DSliZhkl8a7ga3P7P-9YLUfEDGY(Lcom/example/myapplication/MainActivity;Lcom/google/android/material/button/MaterialButton;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/example/myapplication/MainActivity;->onCreate$lambda$2(Lcom/example/myapplication/MainActivity;Lcom/google/android/material/button/MaterialButton;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$Eqf7TmKyOcTfcWpsDdae-qJQwuM(Lcom/example/myapplication/MainActivity;)V
    .locals 0

    invoke-static {p0}, Lcom/example/myapplication/MainActivity;->onResume$lambda$8$lambda$7(Lcom/example/myapplication/MainActivity;)V

    return-void
.end method

.method public static synthetic $r8$lambda$URAt3E96oGBPz8MX1xKJV9e6ZjM(Lcom/example/myapplication/MainActivity;)Lkotlin/Unit;
    .locals 0

    invoke-static {p0}, Lcom/example/myapplication/MainActivity;->onResume$lambda$8(Lcom/example/myapplication/MainActivity;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$VqK9oBYZLzFIIsAejFC2dfwep-k(Lcom/example/myapplication/MainActivity;)Lkotlin/Unit;
    .locals 0

    invoke-static {p0}, Lcom/example/myapplication/MainActivity;->onCreate$lambda$6$lambda$5(Lcom/example/myapplication/MainActivity;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$bNx3iNHD6bBjQ608wwwvPD0Orn8(Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;Landroid/widget/TextView;JLkotlin/jvm/functions/Function0;)V
    .locals 0

    invoke-static/range {p0 .. p5}, Lcom/example/myapplication/MainActivity;->typewriterAnimation$appendNextCharacter$lambda$10(Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;Landroid/widget/TextView;JLkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method public static synthetic $r8$lambda$oPYYKzvpUnyVCSq_p_LBwGSCeRo(Lcom/example/myapplication/MainActivity;)V
    .locals 0

    invoke-static {p0}, Lcom/example/myapplication/MainActivity;->displayRecipe$lambda$9(Lcom/example/myapplication/MainActivity;)V

    return-void
.end method

.method public static synthetic $r8$lambda$s7fYh6WuiuJY5kIYZ8j9hBtEbjA(Lcom/example/myapplication/MainActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/MainActivity;->onCreate$lambda$0(Lcom/example/myapplication/MainActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$tRq8EiVvmkGMFOdavCIHeA81ikc(Lcom/example/myapplication/MainActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/example/myapplication/MainActivity;->onCreate$lambda$3(Lcom/example/myapplication/MainActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$vO2_yprEPr0iX5XqOK7-4p76Oho(Lcom/example/myapplication/MainActivity;)Lkotlin/Unit;
    .locals 0

    invoke-static {p0}, Lcom/example/myapplication/MainActivity;->onCreate$lambda$6$lambda$4(Lcom/example/myapplication/MainActivity;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public constructor <init>()V
    .locals 1

    .line 18
    invoke-direct {p0}, Lcom/example/myapplication/BaseActivity;-><init>()V

    .line 24
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/example/myapplication/MainActivity;->isFirstLaunch:Z

    .line 26
    const-string v0, "Hello..."

    iput-object v0, p0, Lcom/example/myapplication/MainActivity;->greeting:Ljava/lang/String;

    .line 29
    const-string v0, "W\u00e4hle eine Cocktail Nummer oder\n\n -> Spinne Gl\u00fccksrad f\u00fcr zuf\u00e4lligen Cocktail (To Do)\n -> Cocktail Vorschlag basierend auf Tag (To Do)"

    iput-object v0, p0, Lcom/example/myapplication/MainActivity;->fullText:Ljava/lang/String;

    .line 34
    const-string v0, "Was m\u00f6chtest du als n\u00e4chstes tun?\n\n -> Zuf\u00e4lligen Cocktail (To Do)\n -> Cocktail Vorschlag (To Do)"

    iput-object v0, p0, Lcom/example/myapplication/MainActivity;->next:Ljava/lang/String;

    .line 18
    return-void
.end method

.method public static final synthetic access$clearRecipeDisplay(Lcom/example/myapplication/MainActivity;)V
    .locals 0
    .param p0, "$this"    # Lcom/example/myapplication/MainActivity;

    .line 18
    invoke-direct {p0}, Lcom/example/myapplication/MainActivity;->clearRecipeDisplay()V

    return-void
.end method

.method public static final synthetic access$displayRecipe(Lcom/example/myapplication/MainActivity;Lcom/example/myapplication/data/Recipe;)V
    .locals 0
    .param p0, "$this"    # Lcom/example/myapplication/MainActivity;
    .param p1, "recipe"    # Lcom/example/myapplication/data/Recipe;

    .line 18
    invoke-direct {p0, p1}, Lcom/example/myapplication/MainActivity;->displayRecipe(Lcom/example/myapplication/data/Recipe;)V

    return-void
.end method

.method public static final synthetic access$getBinding$p(Lcom/example/myapplication/MainActivity;)Lcom/example/myapplication/databinding/ActivityMainBinding;
    .locals 1
    .param p0, "$this"    # Lcom/example/myapplication/MainActivity;

    .line 18
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    return-object v0
.end method

.method public static final synthetic access$getDb$p(Lcom/example/myapplication/MainActivity;)Lcom/example/myapplication/data/AppDatabase;
    .locals 1
    .param p0, "$this"    # Lcom/example/myapplication/MainActivity;

    .line 18
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->db:Lcom/example/myapplication/data/AppDatabase;

    return-object v0
.end method

.method private final clearRecipeDisplay()V
    .locals 10

    .line 304
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->recipeDisplayContainer:Landroid/widget/LinearLayout;

    const/16 v3, 0x8

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 305
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v0, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    move-object v1, v0

    :goto_0
    iget-object v0, v1, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivPlaceholderContainer:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 307
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->textView:Landroid/widget/TextView;

    if-eqz v0, :cond_2

    const-string v1, ""

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 308
    :cond_2
    iget-object v3, p0, Lcom/example/myapplication/MainActivity;->textView:Landroid/widget/TextView;

    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->next:Ljava/lang/String;

    const/16 v8, 0x8

    const/4 v9, 0x0

    const-wide/16 v5, 0x1388

    const/4 v7, 0x0

    move-object v2, p0

    invoke-static/range {v2 .. v9}, Lcom/example/myapplication/MainActivity;->typewriterAnimation$default(Lcom/example/myapplication/MainActivity;Landroid/widget/TextView;Ljava/lang/String;JLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 310
    return-void
.end method

.method private final displayRecipe(Lcom/example/myapplication/data/Recipe;)V
    .locals 8
    .param p1, "recipe"    # Lcom/example/myapplication/data/Recipe;

    .line 249
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    const-string v1, "binding"

    const/4 v2, 0x0

    if-nez v0, :cond_0

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v2

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->recipeDisplayContainer:Landroid/widget/LinearLayout;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 250
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v0, :cond_1

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v2

    :cond_1
    iget-object v0, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivPlaceholderContainer:Landroid/widget/LinearLayout;

    const/16 v3, 0x8

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 253
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v0, :cond_2

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v2

    :cond_2
    iget-object v0, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->tvRecipeDisplayName:Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getName()Ljava/lang/String;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 256
    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getGlassImage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    const-string v0, "drink"

    .line 257
    .local v0, "glassImageName":Ljava/lang/String;
    :cond_3
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "_inside"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v3}, Lcom/example/myapplication/MainActivity;->getDrawableId(Ljava/lang/String;)I

    move-result v3

    .line 258
    .local v3, "glassInsideId":I
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "_outline"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0, v4}, Lcom/example/myapplication/MainActivity;->getDrawableId(Ljava/lang/String;)I

    move-result v4

    .line 266
    .local v4, "glassOutlineId":I
    nop

    .line 263
    invoke-virtual {p0}, Lcom/example/myapplication/MainActivity;->getApplication()Landroid/app/Application;

    move-result-object v5

    invoke-virtual {v5}, Landroid/app/Application;->getBaseContext()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    .line 264
    nop

    .line 265
    nop

    .line 262
    invoke-static {v5, v3, v2}, Landroidx/core/content/res/ResourcesCompat;->getDrawable(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v5

    .line 266
    if-eqz v5, :cond_4

    .line 262
    nop

    .line 266
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v5

    goto :goto_0

    :cond_4
    move-object v5, v2

    .line 262
    :goto_0
    nop

    .line 268
    .local v5, "glassInsideDrawable":Landroid/graphics/drawable/Drawable;
    if-eqz v5, :cond_7

    .line 270
    nop

    .line 271
    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getColor()Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_5

    const-string v6, "#FFFFFF"

    :cond_5
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    .line 269
    invoke-static {v5, v6}, Landroidx/core/graphics/drawable/DrawableCompat;->setTint(Landroid/graphics/drawable/Drawable;I)V

    .line 273
    iget-object v6, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v6, :cond_6

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v2

    :cond_6
    iget-object v6, v6, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivGlassDisplay:Landroid/widget/ImageView;

    invoke-virtual {v6, v5}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_1

    .line 275
    :cond_7
    iget-object v6, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v6, :cond_8

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v2

    :cond_8
    iget-object v6, v6, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivGlassDisplay:Landroid/widget/ImageView;

    invoke-virtual {v6, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 278
    :goto_1
    iget-object v6, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v6, :cond_9

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v2

    :cond_9
    iget-object v6, v6, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivGlassOutline:Landroid/widget/ImageView;

    invoke-virtual {v6, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 281
    invoke-virtual {p1}, Lcom/example/myapplication/data/Recipe;->getFruitImage()Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_a

    const-string v6, "mango"

    :cond_a
    invoke-direct {p0, v6}, Lcom/example/myapplication/MainActivity;->getDrawableId(Ljava/lang/String;)I

    move-result v6

    .line 282
    .local v6, "fruitDrawableId":I
    iget-object v7, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v7, :cond_b

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v7, v2

    :cond_b
    iget-object v7, v7, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivFruitDisplay:Landroid/widget/ImageView;

    invoke-virtual {v7, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 285
    iget-object v7, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v7, :cond_c

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_2

    :cond_c
    move-object v2, v7

    :goto_2
    iget-object v1, v2, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivGlassDisplay:Landroid/widget/ImageView;

    new-instance v2, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda10;

    invoke-direct {v2, p0}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda10;-><init>(Lcom/example/myapplication/MainActivity;)V

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->post(Ljava/lang/Runnable;)Z

    .line 301
    return-void
.end method

.method private static final displayRecipe$lambda$9(Lcom/example/myapplication/MainActivity;)V
    .locals 7
    .param p0, "this$0"    # Lcom/example/myapplication/MainActivity;

    .line 286
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivGlassDisplay:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getWidth()I

    move-result v0

    .line 287
    .local v0, "glassWidth":I
    iget-object v3, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v3, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v1

    :cond_1
    iget-object v3, v3, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivGlassDisplay:Landroid/widget/ImageView;

    invoke-virtual {v3}, Landroid/widget/ImageView;->getHeight()I

    move-result v3

    .line 288
    .local v3, "glassHeight":I
    div-int/lit8 v4, v3, 0x2

    .line 290
    .local v4, "fruitSize":I
    iget-object v5, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v5, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v1

    :cond_2
    iget-object v5, v5, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivFruitDisplay:Landroid/widget/ImageView;

    invoke-virtual {v5}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v5

    const-string v6, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Landroid/widget/FrameLayout$LayoutParams;

    .line 291
    .local v5, "params":Landroid/widget/FrameLayout$LayoutParams;
    iput v4, v5, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 292
    iput v4, v5, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 295
    div-int/lit8 v6, v0, 0x2

    iput v6, v5, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 296
    const/4 v6, 0x0

    iput v6, v5, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 297
    const v6, 0x800055

    iput v6, v5, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 299
    iget-object v6, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v6, :cond_3

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    move-object v1, v6

    :goto_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivFruitDisplay:Landroid/widget/ImageView;

    move-object v2, v5

    check-cast v2, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 300
    return-void
.end method

.method private final getDrawableId(Ljava/lang/String;)I
    .locals 4
    .param p1, "name"    # Ljava/lang/String;

    .line 313
    invoke-virtual {p0}, Lcom/example/myapplication/MainActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 314
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "toLowerCase(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 315
    nop

    .line 316
    invoke-virtual {p0}, Lcom/example/myapplication/MainActivity;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 313
    const-string v3, "drawable"

    invoke-virtual {v0, v1, v3, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    return v0
.end method

.method private static final onCreate$lambda$0(Lcom/example/myapplication/MainActivity;Landroid/view/View;)V
    .locals 3
    .param p0, "this$0"    # Lcom/example/myapplication/MainActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 63
    new-instance v0, Landroid/content/Intent;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    const-class v2, Lcom/example/myapplication/MenuActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 64
    .local v0, "intent":Landroid/content/Intent;
    invoke-virtual {p0, v0}, Lcom/example/myapplication/MainActivity;->startActivity(Landroid/content/Intent;)V

    .line 65
    return-void
.end method

.method private static final onCreate$lambda$1(Lcom/example/myapplication/MainActivity;Landroid/view/View;)V
    .locals 3
    .param p0, "this$0"    # Lcom/example/myapplication/MainActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 68
    new-instance v0, Landroid/content/Intent;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    const-class v2, Lcom/example/myapplication/AdminActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 69
    .local v0, "intent":Landroid/content/Intent;
    invoke-virtual {p0, v0}, Lcom/example/myapplication/MainActivity;->startActivity(Landroid/content/Intent;)V

    .line 70
    return-void
.end method

.method private static final onCreate$lambda$2(Lcom/example/myapplication/MainActivity;Lcom/google/android/material/button/MaterialButton;Landroid/view/View;)V
    .locals 2
    .param p0, "this$0"    # Lcom/example/myapplication/MainActivity;
    .param p1, "$button"    # Lcom/google/android/material/button/MaterialButton;
    .param p2, "it"    # Landroid/view/View;

    .line 88
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v0, :cond_0

    const-string v0, "binding"

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/google/android/material/button/MaterialButton;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    .line 89
    return-void
.end method

.method private static final onCreate$lambda$3(Lcom/example/myapplication/MainActivity;Landroid/view/View;)V
    .locals 5
    .param p0, "this$0"    # Lcom/example/myapplication/MainActivity;
    .param p1, "it"    # Landroid/view/View;

    .line 94
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-nez v0, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    .line 95
    .local v0, "currentText":Ljava/lang/String;
    move-object v3, v0

    check-cast v3, Ljava/lang/CharSequence;

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    const/4 v4, 0x1

    if-lez v3, :cond_1

    move v3, v4

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_3

    .line 96
    iget-object v3, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v3, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    move-object v1, v3

    :goto_1
    iget-object v1, v1, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    invoke-static {v0, v4}, Lkotlin/text/StringsKt;->dropLast(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 98
    :cond_3
    return-void
.end method

.method private static final onCreate$lambda$6(Lcom/example/myapplication/MainActivity;Lcom/example/myapplication/PreferencesManager;Landroid/view/View;)V
    .locals 17
    .param p0, "this$0"    # Lcom/example/myapplication/MainActivity;
    .param p1, "$preferencesManager"    # Lcom/example/myapplication/PreferencesManager;
    .param p2, "it"    # Landroid/view/View;

    .line 110
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const-string v1, "binding"

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v1, v2

    :cond_0
    iget-object v1, v1, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    .line 111
    .local v1, "inputText":Ljava/lang/String;
    move-object v3, v1

    check-cast v3, Ljava/lang/CharSequence;

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    const/4 v4, 0x0

    if-lez v3, :cond_1

    const/4 v3, 0x1

    goto :goto_0

    :cond_1
    move v3, v4

    :goto_0
    if-eqz v3, :cond_4

    .line 112
    invoke-static {v1}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v3

    .line 113
    .local v3, "recipeId":Ljava/lang/Integer;
    if-eqz v3, :cond_3

    .line 115
    invoke-virtual/range {p1 .. p1}, Lcom/example/myapplication/PreferencesManager;->isZauberMode()Z

    move-result v4

    const-wide/16 v5, 0x2710

    const-string v7, "#121212"

    if-eqz v4, :cond_2

    .line 116
    new-instance v4, Lcom/example/myapplication/LoadingDialog;

    .line 117
    move-object v8, v0

    check-cast v8, Landroid/content/Context;

    .line 118
    new-instance v9, Lcom/example/myapplication/LoadingColors;

    .line 119
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v10

    .line 120
    const-string v7, "#EBD6FF"

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v11

    .line 121
    const-string v7, "#47136E"

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v12

    .line 122
    const-string v7, "#B980FF"

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v13

    .line 118
    const/16 v15, 0x10

    const/16 v16, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v9 .. v16}, Lcom/example/myapplication/LoadingColors;-><init>(IIIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 124
    sget v7, Lcom/example/myapplication/R$drawable;->wizard1:I

    .line 125
    sget v10, Lcom/example/myapplication/R$drawable;->wizard2:I

    .line 116
    invoke-direct {v4, v8, v9, v7, v10}, Lcom/example/myapplication/LoadingDialog;-><init>(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;II)V

    .line 128
    .local v4, "loadingDialog":Lcom/example/myapplication/LoadingDialog;
    new-instance v7, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda0;

    invoke-direct {v7, v0}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda0;-><init>(Lcom/example/myapplication/MainActivity;)V

    invoke-virtual {v4, v5, v6, v7}, Lcom/example/myapplication/LoadingDialog;->showForDuration(JLkotlin/jvm/functions/Function0;)V

    .end local v4    # "loadingDialog":Lcom/example/myapplication/LoadingDialog;
    goto :goto_1

    .line 133
    :cond_2
    new-instance v4, Lcom/example/myapplication/LoadingDialog;

    .line 134
    move-object v8, v0

    check-cast v8, Landroid/content/Context;

    .line 135
    new-instance v9, Lcom/example/myapplication/LoadingColors;

    .line 136
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v10

    .line 137
    const-string v7, "#D6FCFF"

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v11

    .line 138
    const-string v7, "#2E7AB8"

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v12

    .line 139
    const-string v7, "#80FFF0"

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v13

    .line 135
    const/16 v15, 0x10

    const/16 v16, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v9 .. v16}, Lcom/example/myapplication/LoadingColors;-><init>(IIIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 141
    sget v7, Lcom/example/myapplication/R$drawable;->dance2:I

    .line 142
    sget v10, Lcom/example/myapplication/R$drawable;->dance3:I

    .line 133
    invoke-direct {v4, v8, v9, v7, v10}, Lcom/example/myapplication/LoadingDialog;-><init>(Landroid/content/Context;Lcom/example/myapplication/LoadingColors;II)V

    .line 146
    .restart local v4    # "loadingDialog":Lcom/example/myapplication/LoadingDialog;
    new-instance v7, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda2;

    invoke-direct {v7, v0}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda2;-><init>(Lcom/example/myapplication/MainActivity;)V

    invoke-virtual {v4, v5, v6, v7}, Lcom/example/myapplication/LoadingDialog;->showForDuration(JLkotlin/jvm/functions/Function0;)V

    .line 156
    .end local v4    # "loadingDialog":Lcom/example/myapplication/LoadingDialog;
    :goto_1
    move-object v4, v0

    check-cast v4, Landroidx/lifecycle/LifecycleOwner;

    invoke-static {v4}, Landroidx/lifecycle/LifecycleOwnerKt;->getLifecycleScope(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleCoroutineScope;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Lkotlinx/coroutines/CoroutineScope;

    new-instance v4, Lcom/example/myapplication/MainActivity$onCreate$5$3;

    invoke-direct {v4, v0, v3, v2}, Lcom/example/myapplication/MainActivity$onCreate$5$3;-><init>(Lcom/example/myapplication/MainActivity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    move-object v8, v4

    check-cast v8, Lkotlin/jvm/functions/Function2;

    const/4 v9, 0x3

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    goto :goto_2

    .line 174
    :cond_3
    move-object v2, v0

    check-cast v2, Landroid/content/Context;

    .line 175
    const-string v5, "Invalid ID"

    check-cast v5, Ljava/lang/CharSequence;

    .line 176
    nop

    .line 173
    invoke-static {v2, v5, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v2

    .line 177
    invoke-virtual {v2}, Landroid/widget/Toast;->show()V

    .line 180
    .end local v3    # "recipeId":Ljava/lang/Integer;
    :cond_4
    :goto_2
    return-void
.end method

.method private static final onCreate$lambda$6$lambda$4(Lcom/example/myapplication/MainActivity;)Lkotlin/Unit;
    .locals 2
    .param p0, "this$0"    # Lcom/example/myapplication/MainActivity;

    .line 129
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v0, :cond_0

    const-string v0, "binding"

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    const-string v1, ""

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method private static final onCreate$lambda$6$lambda$5(Lcom/example/myapplication/MainActivity;)Lkotlin/Unit;
    .locals 2
    .param p0, "this$0"    # Lcom/example/myapplication/MainActivity;

    .line 147
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v0, :cond_0

    const-string v0, "binding"

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    iget-object v0, v0, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    const-string v1, ""

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 149
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method private static final onResume$lambda$8(Lcom/example/myapplication/MainActivity;)Lkotlin/Unit;
    .locals 4
    .param p0, "this$0"    # Lcom/example/myapplication/MainActivity;

    .line 236
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->textView:Landroid/widget/TextView;

    if-eqz v0, :cond_0

    new-instance v1, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda3;

    invoke-direct {v1, p0}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda3;-><init>(Lcom/example/myapplication/MainActivity;)V

    .line 239
    nop

    .line 236
    const-wide/16 v2, 0x7d0

    invoke-virtual {v0, v1, v2, v3}, Landroid/widget/TextView;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 240
    :cond_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method private static final onResume$lambda$8$lambda$7(Lcom/example/myapplication/MainActivity;)V
    .locals 10
    .param p0, "this$0"    # Lcom/example/myapplication/MainActivity;

    .line 237
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->textView:Landroid/widget/TextView;

    if-eqz v0, :cond_0

    const-string v1, ""

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 238
    :cond_0
    iget-object v3, p0, Lcom/example/myapplication/MainActivity;->textView:Landroid/widget/TextView;

    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->fullText:Ljava/lang/String;

    const/16 v8, 0x8

    const/4 v9, 0x0

    const-wide/16 v5, 0x1f40

    const/4 v7, 0x0

    move-object v2, p0

    .end local p0    # "this$0":Lcom/example/myapplication/MainActivity;
    .local v2, "this$0":Lcom/example/myapplication/MainActivity;
    invoke-static/range {v2 .. v9}, Lcom/example/myapplication/MainActivity;->typewriterAnimation$default(Lcom/example/myapplication/MainActivity;Landroid/widget/TextView;Ljava/lang/String;JLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 239
    return-void
.end method

.method private static final typewriterAnimation$appendNextCharacter(Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;Landroid/widget/TextView;JLkotlin/jvm/functions/Function0;)V
    .locals 10
    .param p0, "index"    # Lkotlin/jvm/internal/Ref$IntRef;
    .param p1, "$text"    # Ljava/lang/String;
    .param p2, "$textView"    # Landroid/widget/TextView;
    .param p3, "characterDelay"    # J
    .param p5, "$onComplete"    # Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/Ref$IntRef;",
            "Ljava/lang/String;",
            "Landroid/widget/TextView;",
            "J",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 329
    iget v0, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 330
    iget v0, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    .line 331
    .local v0, "currentChar":C
    const/16 v1, 0x6e

    if-ne v0, v1, :cond_0

    iget v1, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    if-lez v1, :cond_0

    iget v1, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x5c

    if-ne v1, v2, :cond_0

    .line 333
    invoke-virtual {p2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    invoke-static {v1, v2}, Lkotlin/text/StringsKt;->dropLast(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "\n"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    .line 335
    :cond_0
    invoke-virtual {p2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 331
    :goto_0
    nop

    .line 337
    .local v1, "displayText":Ljava/lang/String;
    move-object v2, v1

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {p2, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 338
    iget v2, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    add-int/lit8 v2, v2, 0x1

    iput v2, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 339
    new-instance v3, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda9;

    move-object v4, p0

    move-object v5, p1

    move-object v6, p2

    move-wide v7, p3

    move-object v9, p5

    .end local p0    # "index":Lkotlin/jvm/internal/Ref$IntRef;
    .end local p1    # "$text":Ljava/lang/String;
    .end local p2    # "$textView":Landroid/widget/TextView;
    .end local p3    # "characterDelay":J
    .end local p5    # "$onComplete":Lkotlin/jvm/functions/Function0;
    .local v4, "index":Lkotlin/jvm/internal/Ref$IntRef;
    .local v5, "$text":Ljava/lang/String;
    .local v6, "$textView":Landroid/widget/TextView;
    .local v7, "characterDelay":J
    .local v9, "$onComplete":Lkotlin/jvm/functions/Function0;
    invoke-direct/range {v3 .. v9}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda9;-><init>(Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;Landroid/widget/TextView;JLkotlin/jvm/functions/Function0;)V

    invoke-virtual {v6, v3, v7, v8}, Landroid/widget/TextView;->postDelayed(Ljava/lang/Runnable;J)Z

    .end local v0    # "currentChar":C
    .end local v1    # "displayText":Ljava/lang/String;
    goto :goto_1

    .line 342
    .end local v4    # "index":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v5    # "$text":Ljava/lang/String;
    .end local v6    # "$textView":Landroid/widget/TextView;
    .end local v7    # "characterDelay":J
    .end local v9    # "$onComplete":Lkotlin/jvm/functions/Function0;
    .restart local p0    # "index":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local p1    # "$text":Ljava/lang/String;
    .restart local p2    # "$textView":Landroid/widget/TextView;
    .restart local p3    # "characterDelay":J
    .restart local p5    # "$onComplete":Lkotlin/jvm/functions/Function0;
    :cond_1
    move-object v4, p0

    move-object v5, p1

    move-object v6, p2

    move-wide v7, p3

    move-object v9, p5

    .end local p0    # "index":Lkotlin/jvm/internal/Ref$IntRef;
    .end local p1    # "$text":Ljava/lang/String;
    .end local p2    # "$textView":Landroid/widget/TextView;
    .end local p3    # "characterDelay":J
    .end local p5    # "$onComplete":Lkotlin/jvm/functions/Function0;
    .restart local v4    # "index":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local v5    # "$text":Ljava/lang/String;
    .restart local v6    # "$textView":Landroid/widget/TextView;
    .restart local v7    # "characterDelay":J
    .restart local v9    # "$onComplete":Lkotlin/jvm/functions/Function0;
    if-eqz v9, :cond_2

    invoke-interface {v9}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 344
    :cond_2
    :goto_1
    return-void
.end method

.method private static final typewriterAnimation$appendNextCharacter$lambda$10(Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;Landroid/widget/TextView;JLkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p0, "$index"    # Lkotlin/jvm/internal/Ref$IntRef;
    .param p1, "$text"    # Ljava/lang/String;
    .param p2, "$textView"    # Landroid/widget/TextView;
    .param p3, "$characterDelay"    # J
    .param p5, "$onComplete"    # Lkotlin/jvm/functions/Function0;

    .line 339
    invoke-static/range {p0 .. p5}, Lcom/example/myapplication/MainActivity;->typewriterAnimation$appendNextCharacter(Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;Landroid/widget/TextView;JLkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method public static synthetic typewriterAnimation$default(Lcom/example/myapplication/MainActivity;Landroid/widget/TextView;Ljava/lang/String;JLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
    .locals 6

    .line 320
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 323
    const-wide/16 p3, 0x7d0

    move-wide v3, p3

    goto :goto_0

    .line 320
    :cond_0
    move-wide v3, p3

    :goto_0
    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    .line 324
    const/4 p5, 0x0

    move-object v5, p5

    goto :goto_1

    .line 320
    :cond_1
    move-object v5, p5

    :goto_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-virtual/range {v0 .. v5}, Lcom/example/myapplication/MainActivity;->typewriterAnimation(Landroid/widget/TextView;Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 11
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 39
    invoke-super {p0, p1}, Lcom/example/myapplication/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 40
    invoke-virtual {p0}, Lcom/example/myapplication/MainActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    invoke-static {v0}, Lcom/example/myapplication/databinding/ActivityMainBinding;->inflate(Landroid/view/LayoutInflater;)Lcom/example/myapplication/databinding/ActivityMainBinding;

    move-result-object v0

    iput-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    .line 41
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    const-string v1, "binding"

    const/4 v2, 0x0

    if-nez v0, :cond_0

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v2

    :cond_0
    invoke-virtual {v0}, Lcom/example/myapplication/databinding/ActivityMainBinding;->getRoot()Landroidx/constraintlayout/widget/ConstraintLayout;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {p0, v0}, Lcom/example/myapplication/MainActivity;->setContentView(Landroid/view/View;)V

    .line 43
    iget-object v0, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v0, :cond_1

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v2

    :cond_1
    invoke-virtual {v0}, Lcom/example/myapplication/databinding/ActivityMainBinding;->getRoot()Landroidx/constraintlayout/widget/ConstraintLayout;

    move-result-object v0

    const-string v3, "getRoot(...)"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .local v0, "rootLayout":Landroidx/constraintlayout/widget/ConstraintLayout;
    move-object v3, v0

    check-cast v3, Landroid/view/ViewGroup;

    invoke-virtual {p0, v3}, Lcom/example/myapplication/MainActivity;->applyModeBackground(Landroid/view/ViewGroup;)V

    .line 46
    sget-object v3, Lcom/example/myapplication/data/AppDatabase;->Companion:Lcom/example/myapplication/data/AppDatabase$Companion;

    move-object v4, p0

    check-cast v4, Landroid/content/Context;

    invoke-virtual {v3, v4}, Lcom/example/myapplication/data/AppDatabase$Companion;->getDatabase(Landroid/content/Context;)Lcom/example/myapplication/data/AppDatabase;

    move-result-object v3

    iput-object v3, p0, Lcom/example/myapplication/MainActivity;->db:Lcom/example/myapplication/data/AppDatabase;

    .line 48
    iget-object v3, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v3, :cond_2

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v2

    :cond_2
    iget-object v3, v3, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivPlaceholderText:Landroid/widget/TextView;

    iput-object v3, p0, Lcom/example/myapplication/MainActivity;->textView:Landroid/widget/TextView;

    .line 62
    iget-object v3, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v3, :cond_3

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v2

    :cond_3
    iget-object v3, v3, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnBrowseRecipes:Lcom/google/android/material/button/MaterialButton;

    new-instance v4, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda4;

    invoke-direct {v4, p0}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda4;-><init>(Lcom/example/myapplication/MainActivity;)V

    invoke-virtual {v3, v4}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    iget-object v3, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v3, :cond_4

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v2

    :cond_4
    iget-object v3, v3, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnAdminSettings:Landroid/widget/Button;

    new-instance v4, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda5;

    invoke-direct {v4, p0}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda5;-><init>(Lcom/example/myapplication/MainActivity;)V

    invoke-virtual {v3, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    const/16 v3, 0xa

    new-array v3, v3, [Lcom/google/android/material/button/MaterialButton;

    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_5

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_5
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum0:Lcom/google/android/material/button/MaterialButton;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 74
    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_6

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_6
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum1:Lcom/google/android/material/button/MaterialButton;

    const/4 v5, 0x1

    aput-object v4, v3, v5

    .line 73
    nop

    .line 75
    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_7

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_7
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum2:Lcom/google/android/material/button/MaterialButton;

    const/4 v5, 0x2

    aput-object v4, v3, v5

    .line 73
    nop

    .line 76
    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_8

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_8
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum3:Lcom/google/android/material/button/MaterialButton;

    const/4 v5, 0x3

    aput-object v4, v3, v5

    .line 73
    nop

    .line 77
    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_9

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_9
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum4:Lcom/google/android/material/button/MaterialButton;

    const/4 v5, 0x4

    aput-object v4, v3, v5

    .line 73
    nop

    .line 78
    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_a

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_a
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum5:Lcom/google/android/material/button/MaterialButton;

    const/4 v5, 0x5

    aput-object v4, v3, v5

    .line 73
    nop

    .line 79
    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_b

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_b
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum6:Lcom/google/android/material/button/MaterialButton;

    const/4 v5, 0x6

    aput-object v4, v3, v5

    .line 73
    nop

    .line 80
    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_c

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_c
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum7:Lcom/google/android/material/button/MaterialButton;

    const/4 v5, 0x7

    aput-object v4, v3, v5

    .line 73
    nop

    .line 81
    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_d

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_d
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum8:Lcom/google/android/material/button/MaterialButton;

    const/16 v5, 0x8

    aput-object v4, v3, v5

    .line 73
    nop

    .line 82
    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_e

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_e
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNum9:Lcom/google/android/material/button/MaterialButton;

    const/16 v5, 0x9

    aput-object v4, v3, v5

    .line 73
    nop

    .line 72
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    .line 86
    .local v3, "numberButtons":Ljava/util/List;
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_f

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    const-string v6, "next(...)"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Lcom/google/android/material/button/MaterialButton;

    .line 87
    .local v5, "button":Lcom/google/android/material/button/MaterialButton;
    new-instance v6, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda6;

    invoke-direct {v6, p0, v5}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda6;-><init>(Lcom/example/myapplication/MainActivity;Lcom/google/android/material/button/MaterialButton;)V

    invoke-virtual {v5, v6}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .end local v5    # "button":Lcom/google/android/material/button/MaterialButton;
    goto :goto_0

    .line 93
    :cond_f
    iget-object v4, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v4, :cond_10

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_10
    iget-object v4, v4, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnNumDelete:Lcom/google/android/material/button/MaterialButton;

    new-instance v5, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda7;

    invoke-direct {v5, p0}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda7;-><init>(Lcom/example/myapplication/MainActivity;)V

    invoke-virtual {v4, v5}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 100
    new-instance v4, Lcom/example/myapplication/PreferencesManager;

    move-object v5, p0

    check-cast v5, Landroid/content/Context;

    invoke-direct {v4, v5}, Lcom/example/myapplication/PreferencesManager;-><init>(Landroid/content/Context;)V

    .line 102
    .local v4, "preferencesManager":Lcom/example/myapplication/PreferencesManager;
    invoke-virtual {v4}, Lcom/example/myapplication/PreferencesManager;->isHulaMode()Z

    move-result v5

    if-eqz v5, :cond_12

    .line 103
    iget-object v5, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v5, :cond_11

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_11
    iget-object v5, v5, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivPlaceholder:Landroid/widget/ImageView;

    sget v6, Lcom/example/myapplication/R$drawable;->hawaii:I

    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_1

    .line 105
    :cond_12
    iget-object v5, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v5, :cond_13

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_13
    iget-object v5, v5, Lcom/example/myapplication/databinding/ActivityMainBinding;->ivPlaceholder:Landroid/widget/ImageView;

    sget v6, Lcom/example/myapplication/R$drawable;->wizard:I

    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 109
    :goto_1
    iget-object v5, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v5, :cond_14

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_14
    iget-object v5, v5, Lcom/example/myapplication/databinding/ActivityMainBinding;->btnSend:Lcom/google/android/material/button/MaterialButton;

    new-instance v6, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda8;

    invoke-direct {v6, p0, v4}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda8;-><init>(Lcom/example/myapplication/MainActivity;Lcom/example/myapplication/PreferencesManager;)V

    invoke-virtual {v5, v6}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 183
    iget-object v5, p0, Lcom/example/myapplication/MainActivity;->binding:Lcom/example/myapplication/databinding/ActivityMainBinding;

    if-nez v5, :cond_15

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_15
    iget-object v1, v5, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    new-instance v5, Lcom/example/myapplication/MainActivity$onCreate$6;

    invoke-direct {v5, p0}, Lcom/example/myapplication/MainActivity$onCreate$6;-><init>(Lcom/example/myapplication/MainActivity;)V

    check-cast v5, Landroid/text/TextWatcher;

    invoke-virtual {v1, v5}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 221
    move-object v1, p0

    check-cast v1, Landroidx/lifecycle/LifecycleOwner;

    invoke-static {v1}, Landroidx/lifecycle/LifecycleOwnerKt;->getLifecycleScope(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleCoroutineScope;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Lkotlinx/coroutines/CoroutineScope;

    new-instance v1, Lcom/example/myapplication/MainActivity$onCreate$7;

    invoke-direct {v1, p0, v2}, Lcom/example/myapplication/MainActivity$onCreate$7;-><init>(Lcom/example/myapplication/MainActivity;Lkotlin/coroutines/Continuation;)V

    move-object v8, v1

    check-cast v8, Lkotlin/jvm/functions/Function2;

    const/4 v9, 0x3

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    .line 227
    return-void
.end method

.method protected onResume()V
    .locals 15

    .line 230
    invoke-super {p0}, Lcom/example/myapplication/BaseActivity;->onResume()V

    .line 232
    iget-boolean v0, p0, Lcom/example/myapplication/MainActivity;->isFirstLaunch:Z

    if-eqz v0, :cond_0

    .line 233
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/example/myapplication/MainActivity;->isFirstLaunch:Z

    .line 234
    iget-object v2, p0, Lcom/example/myapplication/MainActivity;->textView:Landroid/widget/TextView;

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-object v3, p0, Lcom/example/myapplication/MainActivity;->greeting:Ljava/lang/String;

    new-instance v6, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda1;

    invoke-direct {v6, p0}, Lcom/example/myapplication/MainActivity$$ExternalSyntheticLambda1;-><init>(Lcom/example/myapplication/MainActivity;)V

    const-wide/16 v4, 0x3e8

    move-object v1, p0

    invoke-virtual/range {v1 .. v6}, Lcom/example/myapplication/MainActivity;->typewriterAnimation(Landroid/widget/TextView;Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V

    goto :goto_0

    .line 243
    :cond_0
    move-object v1, p0

    iget-object v0, v1, Lcom/example/myapplication/MainActivity;->textView:Landroid/widget/TextView;

    if-eqz v0, :cond_1

    const-string v2, ""

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 244
    :cond_1
    iget-object v8, v1, Lcom/example/myapplication/MainActivity;->textView:Landroid/widget/TextView;

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-object v9, v1, Lcom/example/myapplication/MainActivity;->next:Ljava/lang/String;

    const/16 v13, 0x8

    const/4 v14, 0x0

    const-wide/16 v10, 0x1388

    const/4 v12, 0x0

    move-object v7, v1

    invoke-static/range {v7 .. v14}, Lcom/example/myapplication/MainActivity;->typewriterAnimation$default(Lcom/example/myapplication/MainActivity;Landroid/widget/TextView;Ljava/lang/String;JLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 246
    :goto_0
    return-void
.end method

.method public final typewriterAnimation(Landroid/widget/TextView;Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V
    .locals 8
    .param p1, "textView"    # Landroid/widget/TextView;
    .param p2, "text"    # Ljava/lang/String;
    .param p3, "durationMs"    # J
    .param p5, "onComplete"    # Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/TextView;",
            "Ljava/lang/String;",
            "J",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "textView"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "text"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 325
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    int-to-long v0, v0

    div-long v5, p3, v0

    .line 326
    .local v5, "characterDelay":J
    new-instance v2, Lkotlin/jvm/internal/Ref$IntRef;

    invoke-direct {v2}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 346
    .local v2, "index":Lkotlin/jvm/internal/Ref$IntRef;
    move-object v4, p1

    move-object v3, p2

    move-object v7, p5

    .end local p1    # "textView":Landroid/widget/TextView;
    .end local p2    # "text":Ljava/lang/String;
    .end local p5    # "onComplete":Lkotlin/jvm/functions/Function0;
    .local v3, "text":Ljava/lang/String;
    .local v4, "textView":Landroid/widget/TextView;
    .local v7, "onComplete":Lkotlin/jvm/functions/Function0;
    invoke-static/range {v2 .. v7}, Lcom/example/myapplication/MainActivity;->typewriterAnimation$appendNextCharacter(Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;Landroid/widget/TextView;JLkotlin/jvm/functions/Function0;)V

    .line 347
    return-void
.end method
