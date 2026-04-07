.class Lcom/example/myapplication/data/RecipeDao_Impl$5;
.super Ljava/lang/Object;
.source "RecipeDao_Impl.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/myapplication/data/RecipeDao_Impl;->delete(Lcom/example/myapplication/data/Recipe;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

.field final synthetic val$recipe:Lcom/example/myapplication/data/Recipe;


# direct methods
.method constructor <init>(Lcom/example/myapplication/data/RecipeDao_Impl;Lcom/example/myapplication/data/Recipe;)V
    .locals 0
    .param p1, "this$0"    # Lcom/example/myapplication/data/RecipeDao_Impl;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            "this$0",
            "val$recipe"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 156
    iput-object p1, p0, Lcom/example/myapplication/data/RecipeDao_Impl$5;->this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

    iput-object p2, p0, Lcom/example/myapplication/data/RecipeDao_Impl$5;->val$recipe:Lcom/example/myapplication/data/Recipe;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 156
    invoke-virtual {p0}, Lcom/example/myapplication/data/RecipeDao_Impl$5;->call()Lkotlin/Unit;

    move-result-object v0

    return-object v0
.end method

.method public call()Lkotlin/Unit;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 160
    iget-object v0, p0, Lcom/example/myapplication/data/RecipeDao_Impl$5;->this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

    invoke-static {v0}, Lcom/example/myapplication/data/RecipeDao_Impl;->-$$Nest$fget__db(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/RoomDatabase;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->beginTransaction()V

    .line 162
    :try_start_0
    iget-object v0, p0, Lcom/example/myapplication/data/RecipeDao_Impl$5;->this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

    invoke-static {v0}, Lcom/example/myapplication/data/RecipeDao_Impl;->-$$Nest$fget__deletionAdapterOfRecipe(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/EntityDeletionOrUpdateAdapter;

    move-result-object v0

    iget-object v1, p0, Lcom/example/myapplication/data/RecipeDao_Impl$5;->val$recipe:Lcom/example/myapplication/data/Recipe;

    invoke-virtual {v0, v1}, Landroidx/room/EntityDeletionOrUpdateAdapter;->handle(Ljava/lang/Object;)I

    .line 163
    iget-object v0, p0, Lcom/example/myapplication/data/RecipeDao_Impl$5;->this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

    invoke-static {v0}, Lcom/example/myapplication/data/RecipeDao_Impl;->-$$Nest$fget__db(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/RoomDatabase;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->setTransactionSuccessful()V

    .line 164
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 166
    iget-object v1, p0, Lcom/example/myapplication/data/RecipeDao_Impl$5;->this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

    invoke-static {v1}, Lcom/example/myapplication/data/RecipeDao_Impl;->-$$Nest$fget__db(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/RoomDatabase;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->endTransaction()V

    .line 164
    return-object v0

    .line 166
    :catchall_0
    move-exception v0

    iget-object v1, p0, Lcom/example/myapplication/data/RecipeDao_Impl$5;->this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

    invoke-static {v1}, Lcom/example/myapplication/data/RecipeDao_Impl;->-$$Nest$fget__db(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/RoomDatabase;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->endTransaction()V

    .line 167
    throw v0
.end method
