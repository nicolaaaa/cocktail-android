.class public final Lcom/example/myapplication/MainActivity$onCreate$6;
.super Ljava/lang/Object;
.source "MainActivity.kt"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/myapplication/MainActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J*\u0010\n\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007H\u0016J\u0012\u0010\u000c\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\rH\u0016\u00a8\u0006\u000e"
    }
    d2 = {
        "com/example/myapplication/MainActivity$onCreate$6",
        "Landroid/text/TextWatcher;",
        "beforeTextChanged",
        "",
        "s",
        "",
        "start",
        "",
        "count",
        "after",
        "onTextChanged",
        "before",
        "afterTextChanged",
        "Landroid/text/Editable;",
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
.field final synthetic this$0:Lcom/example/myapplication/MainActivity;


# direct methods
.method constructor <init>(Lcom/example/myapplication/MainActivity;)V
    .locals 0
    .param p1, "$receiver"    # Lcom/example/myapplication/MainActivity;

    iput-object p1, p0, Lcom/example/myapplication/MainActivity$onCreate$6;->this$0:Lcom/example/myapplication/MainActivity;

    .line 183
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 10
    .param p1, "s"    # Landroid/text/Editable;

    .line 189
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 191
    .local v0, "inputText":Ljava/lang/String;
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "binding"

    const/4 v3, 0x0

    if-eqz v1, :cond_3

    .line 192
    invoke-static {v0}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v1

    .line 193
    .local v1, "recipeId":Ljava/lang/Integer;
    if-eqz v1, :cond_1

    .line 195
    iget-object v2, p0, Lcom/example/myapplication/MainActivity$onCreate$6;->this$0:Lcom/example/myapplication/MainActivity;

    check-cast v2, Landroidx/lifecycle/LifecycleOwner;

    invoke-static {v2}, Landroidx/lifecycle/LifecycleOwnerKt;->getLifecycleScope(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleCoroutineScope;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Lkotlinx/coroutines/CoroutineScope;

    new-instance v2, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;

    iget-object v5, p0, Lcom/example/myapplication/MainActivity$onCreate$6;->this$0:Lcom/example/myapplication/MainActivity;

    invoke-direct {v2, v5, v1, v3}, Lcom/example/myapplication/MainActivity$onCreate$6$afterTextChanged$1;-><init>(Lcom/example/myapplication/MainActivity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    move-object v7, v2

    check-cast v7, Lkotlin/jvm/functions/Function2;

    const/4 v8, 0x3

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    goto :goto_3

    .line 209
    :cond_1
    iget-object v4, p0, Lcom/example/myapplication/MainActivity$onCreate$6;->this$0:Lcom/example/myapplication/MainActivity;

    invoke-static {v4}, Lcom/example/myapplication/MainActivity;->access$getBinding$p(Lcom/example/myapplication/MainActivity;)Lcom/example/myapplication/databinding/ActivityMainBinding;

    move-result-object v4

    if-nez v4, :cond_2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    move-object v3, v4

    :goto_1
    iget-object v2, v3, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    const/high16 v3, -0x10000

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 210
    iget-object v2, p0, Lcom/example/myapplication/MainActivity$onCreate$6;->this$0:Lcom/example/myapplication/MainActivity;

    invoke-static {v2}, Lcom/example/myapplication/MainActivity;->access$clearRecipeDisplay(Lcom/example/myapplication/MainActivity;)V

    .end local v1    # "recipeId":Ljava/lang/Integer;
    goto :goto_3

    .line 214
    :cond_3
    iget-object v1, p0, Lcom/example/myapplication/MainActivity$onCreate$6;->this$0:Lcom/example/myapplication/MainActivity;

    invoke-static {v1}, Lcom/example/myapplication/MainActivity;->access$getBinding$p(Lcom/example/myapplication/MainActivity;)Lcom/example/myapplication/databinding/ActivityMainBinding;

    move-result-object v1

    if-nez v1, :cond_4

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_2

    :cond_4
    move-object v3, v1

    :goto_2
    iget-object v1, v3, Lcom/example/myapplication/databinding/ActivityMainBinding;->txtInputDisplay:Landroid/widget/TextView;

    const/high16 v2, -0x1000000

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 215
    iget-object v1, p0, Lcom/example/myapplication/MainActivity$onCreate$6;->this$0:Lcom/example/myapplication/MainActivity;

    invoke-static {v1}, Lcom/example/myapplication/MainActivity;->access$clearRecipeDisplay(Lcom/example/myapplication/MainActivity;)V

    .line 217
    :goto_3
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0
    .param p1, "s"    # Ljava/lang/CharSequence;
    .param p2, "start"    # I
    .param p3, "count"    # I
    .param p4, "after"    # I

    .line 184
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0
    .param p1, "s"    # Ljava/lang/CharSequence;
    .param p2, "start"    # I
    .param p3, "before"    # I
    .param p4, "count"    # I

    .line 186
    return-void
.end method
