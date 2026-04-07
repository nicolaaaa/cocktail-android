.class final Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MainActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/myapplication/MainActivity$onCreate$6;->afterTextChanged(Landroid/text/Editable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/CoroutineScope;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlinx/coroutines/CoroutineScope;"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.example.myapplication.MainActivity$onCreate$6$afterTextChanged$1"
    f = "MainActivity.kt"
    i = {}
    l = {
        0xc4
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field final synthetic $recipeId:Ljava/lang/Integer;

.field label:I

.field final synthetic this$0:Lcom/example/myapplication/MainActivity;


# direct methods
.method constructor <init>(Lcom/example/myapplication/MainActivity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/example/myapplication/MainActivity;",
            "Ljava/lang/Integer;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->this$0:Lcom/example/myapplication/MainActivity;

    iput-object p2, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->$recipeId:Ljava/lang/Integer;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    new-instance v0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;

    iget-object v1, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->this$0:Lcom/example/myapplication/MainActivity;

    iget-object v2, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->$recipeId:Ljava/lang/Integer;

    invoke-direct {v0, v1, v2, p2}, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;-><init>(Lcom/example/myapplication/MainActivity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/CoroutineScope;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object v0

    check-cast v0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {v0, v1}, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 195
    iget v1, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->label:I

    const/4 v2, 0x0

    packed-switch v1, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .local p1, "$result":Ljava/lang/Object;
    :pswitch_0
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object v0, p1

    goto :goto_0

    .end local p1    # "$result":Ljava/lang/Object;
    :pswitch_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 196
    .restart local p1    # "$result":Ljava/lang/Object;
    iget-object v1, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->this$0:Lcom/example/myapplication/MainActivity;

    invoke-static {v1}, Lcom/example/myapplication/MainActivity;->access$getDb$p(Lcom/example/myapplication/MainActivity;)Lcom/example/myapplication/data/AppDatabase;

    move-result-object v1

    if-nez v1, :cond_0

    const-string v1, "db"

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v1, v2

    :cond_0
    invoke-virtual {v1}, Lcom/example/myapplication/data/AppDatabase;->recipeDao()Lcom/example/myapplication/data/RecipeDao;

    move-result-object v1

    iget-object v3, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->$recipeId:Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    move-object v4, p0

    check-cast v4, Lkotlin/coroutines/Continuation;

    const/4 v5, 0x1

    iput v5, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->label:I

    invoke-interface {v1, v3, v4}, Lcom/example/myapplication/data/RecipeDao;->getRecipeById(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_1

    .line 195
    return-object v0

    .line 196
    :cond_1
    move-object v0, p1

    move-object p1, v1

    .line 195
    .end local p1    # "$result":Ljava/lang/Object;
    .local v0, "$result":Ljava/lang/Object;
    :goto_0
    check-cast p1, Lcom/example/myapplication/data/Recipe;

    .line 197
    .local p1, "recipe":Lcom/example/myapplication/data/Recipe;
    const-string v1, "binding"

    if-eqz p1, :cond_3

    .line 199
    iget-object v3, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->this$0:Lcom/example/myapplication/MainActivity;

    invoke-static {v3}, Lcom/example/myapplication/MainActivity;->access$getBinding$p(Lcom/example/myapplication/MainActivity;)Lcom/example/myapplication/databinding/ActivityMainBinding;

    move-result-object v3

    if-nez v3, :cond_2

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    move-object v2, v3

    :goto_1
    iget-object v1, v2, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    const v2, -0xff0100

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 200
    iget-object v1, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->this$0:Lcom/example/myapplication/MainActivity;

    invoke-static {v1, p1}, Lcom/example/myapplication/MainActivity;->access$displayRecipe(Lcom/example/myapplication/MainActivity;Lcom/example/myapplication/data/Recipe;)V

    goto :goto_3

    .line 203
    .end local p1    # "recipe":Lcom/example/myapplication/data/Recipe;
    :cond_3
    iget-object p1, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->this$0:Lcom/example/myapplication/MainActivity;

    invoke-static {p1}, Lcom/example/myapplication/MainActivity;->access$getBinding$p(Lcom/example/myapplication/MainActivity;)Lcom/example/myapplication/databinding/ActivityMainBinding;

    move-result-object p1

    if-nez p1, :cond_4

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_2

    :cond_4
    move-object v2, p1

    :goto_2
    iget-object p1, v2, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    const/high16 v1, -0x10000

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 204
    iget-object p1, p0, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;->this$0:Lcom/example/myapplication/MainActivity;

    invoke-static {p1}, Lcom/example/myapplication/MainActivity;->access$clearRecipeDisplay(Lcom/example/myapplication/MainActivity;)V

    .line 206
    :goto_3
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
