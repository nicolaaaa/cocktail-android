.class public final Lcom/example/myapplication/data/RecipeDao_Impl;
.super Ljava/lang/Object;
.source "RecipeDao_Impl.java"

# interfaces
.implements Lcom/example/myapplication/data/RecipeDao;


# instance fields
.field private final __db:Landroidx/room/RoomDatabase;

.field private final __deletionAdapterOfRecipe:Landroidx/room/EntityDeletionOrUpdateAdapter;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/EntityDeletionOrUpdateAdapter<",
            "Lcom/example/myapplication/data/Recipe;",
            ">;"
        }
    .end annotation
.end field

.field private final __insertionAdapterOfRecipe:Landroidx/room/EntityInsertionAdapter;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/EntityInsertionAdapter<",
            "Lcom/example/myapplication/data/Recipe;",
            ">;"
        }
    .end annotation
.end field

.field private final __updateAdapterOfRecipe:Landroidx/room/EntityDeletionOrUpdateAdapter;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/EntityDeletionOrUpdateAdapter<",
            "Lcom/example/myapplication/data/Recipe;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static bridge synthetic -$$Nest$fget__db(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/RoomDatabase;
    .locals 0

    iget-object p0, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__db:Landroidx/room/RoomDatabase;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fget__deletionAdapterOfRecipe(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/EntityDeletionOrUpdateAdapter;
    .locals 0

    iget-object p0, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__deletionAdapterOfRecipe:Landroidx/room/EntityDeletionOrUpdateAdapter;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fget__insertionAdapterOfRecipe(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/EntityInsertionAdapter;
    .locals 0

    iget-object p0, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__insertionAdapterOfRecipe:Landroidx/room/EntityInsertionAdapter;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fget__updateAdapterOfRecipe(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/EntityDeletionOrUpdateAdapter;
    .locals 0

    iget-object p0, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__updateAdapterOfRecipe:Landroidx/room/EntityDeletionOrUpdateAdapter;

    return-object p0
.end method

.method public constructor <init>(Landroidx/room/RoomDatabase;)V
    .locals 1
    .param p1, "__db"    # Landroidx/room/RoomDatabase;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "__db"
        }
    .end annotation

    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    iput-object p1, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__db:Landroidx/room/RoomDatabase;

    .line 42
    new-instance v0, Lcom/example/myapplication/data/RecipeDao_Impl$1;

    invoke-direct {v0, p0, p1}, Lcom/example/myapplication/data/RecipeDao_Impl$1;-><init>(Lcom/example/myapplication/data/RecipeDao_Impl;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__insertionAdapterOfRecipe:Landroidx/room/EntityInsertionAdapter;

    .line 81
    new-instance v0, Lcom/example/myapplication/data/RecipeDao_Impl$2;

    invoke-direct {v0, p0, p1}, Lcom/example/myapplication/data/RecipeDao_Impl$2;-><init>(Lcom/example/myapplication/data/RecipeDao_Impl;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__deletionAdapterOfRecipe:Landroidx/room/EntityDeletionOrUpdateAdapter;

    .line 94
    new-instance v0, Lcom/example/myapplication/data/RecipeDao_Impl$3;

    invoke-direct {v0, p0, p1}, Lcom/example/myapplication/data/RecipeDao_Impl$3;-><init>(Lcom/example/myapplication/data/RecipeDao_Impl;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__updateAdapterOfRecipe:Landroidx/room/EntityDeletionOrUpdateAdapter;

    .line 134
    return-void
.end method

.method public static getRequiredConverters()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    .line 344
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public delete(Lcom/example/myapplication/data/Recipe;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1, "recipe"    # Lcom/example/myapplication/data/Recipe;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "recipe",
            "$completion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/example/myapplication/data/Recipe;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 156
    .local p2, "$completion":Lkotlin/coroutines/Continuation;, "Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;"
    iget-object v0, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__db:Landroidx/room/RoomDatabase;

    new-instance v1, Lcom/example/myapplication/data/RecipeDao_Impl$5;

    invoke-direct {v1, p0, p1}, Lcom/example/myapplication/data/RecipeDao_Impl$5;-><init>(Lcom/example/myapplication/data/RecipeDao_Impl;Lcom/example/myapplication/data/Recipe;)V

    const/4 v2, 0x1

    invoke-static {v0, v2, v1, p2}, Landroidx/room/CoroutinesRoom;->execute(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public getAllRecipes(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "$completion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/example/myapplication/data/Recipe;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 192
    .local p1, "$completion":Lkotlin/coroutines/Continuation;, "Lkotlin/coroutines/Continuation<-Ljava/util/List<Lcom/example/myapplication/data/Recipe;>;>;"
    const-string v0, "SELECT * FROM recipes"

    .line 193
    .local v0, "_sql":Ljava/lang/String;
    const-string v1, "SELECT * FROM recipes"

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/room/RoomSQLiteQuery;->acquire(Ljava/lang/String;I)Landroidx/room/RoomSQLiteQuery;

    move-result-object v1

    .line 194
    .local v1, "_statement":Landroidx/room/RoomSQLiteQuery;
    invoke-static {}, Landroidx/room/util/DBUtil;->createCancellationSignal()Landroid/os/CancellationSignal;

    move-result-object v3

    .line 195
    .local v3, "_cancellationSignal":Landroid/os/CancellationSignal;
    iget-object v4, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__db:Landroidx/room/RoomDatabase;

    new-instance v5, Lcom/example/myapplication/data/RecipeDao_Impl$7;

    invoke-direct {v5, p0, v1}, Lcom/example/myapplication/data/RecipeDao_Impl$7;-><init>(Lcom/example/myapplication/data/RecipeDao_Impl;Landroidx/room/RoomSQLiteQuery;)V

    invoke-static {v4, v2, v3, v5, p1}, Landroidx/room/CoroutinesRoom;->execute(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    return-object v2
.end method

.method public getRecipeById(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p1, "id"    # I
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "id",
            "$completion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/example/myapplication/data/Recipe;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 267
    .local p2, "$completion":Lkotlin/coroutines/Continuation;, "Lkotlin/coroutines/Continuation<-Lcom/example/myapplication/data/Recipe;>;"
    const-string v0, "SELECT * FROM recipes WHERE id = ?"

    .line 268
    .local v0, "_sql":Ljava/lang/String;
    const-string v1, "SELECT * FROM recipes WHERE id = ?"

    const/4 v2, 0x1

    invoke-static {v1, v2}, Landroidx/room/RoomSQLiteQuery;->acquire(Ljava/lang/String;I)Landroidx/room/RoomSQLiteQuery;

    move-result-object v1

    .line 269
    .local v1, "_statement":Landroidx/room/RoomSQLiteQuery;
    const/4 v2, 0x1

    .line 270
    .local v2, "_argIndex":I
    int-to-long v3, p1

    invoke-virtual {v1, v2, v3, v4}, Landroidx/room/RoomSQLiteQuery;->bindLong(IJ)V

    .line 271
    invoke-static {}, Landroidx/room/util/DBUtil;->createCancellationSignal()Landroid/os/CancellationSignal;

    move-result-object v3

    .line 272
    .local v3, "_cancellationSignal":Landroid/os/CancellationSignal;
    iget-object v4, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__db:Landroidx/room/RoomDatabase;

    new-instance v5, Lcom/example/myapplication/data/RecipeDao_Impl$8;

    invoke-direct {v5, p0, v1}, Lcom/example/myapplication/data/RecipeDao_Impl$8;-><init>(Lcom/example/myapplication/data/RecipeDao_Impl;Landroidx/room/RoomSQLiteQuery;)V

    const/4 v6, 0x0

    invoke-static {v4, v6, v3, v5, p2}, Landroidx/room/CoroutinesRoom;->execute(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v4

    return-object v4
.end method

.method public insert(Lcom/example/myapplication/data/Recipe;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1, "recipe"    # Lcom/example/myapplication/data/Recipe;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "recipe",
            "$completion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/example/myapplication/data/Recipe;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 138
    .local p2, "$completion":Lkotlin/coroutines/Continuation;, "Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;"
    iget-object v0, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__db:Landroidx/room/RoomDatabase;

    new-instance v1, Lcom/example/myapplication/data/RecipeDao_Impl$4;

    invoke-direct {v1, p0, p1}, Lcom/example/myapplication/data/RecipeDao_Impl$4;-><init>(Lcom/example/myapplication/data/RecipeDao_Impl;Lcom/example/myapplication/data/Recipe;)V

    const/4 v2, 0x1

    invoke-static {v0, v2, v1, p2}, Landroidx/room/CoroutinesRoom;->execute(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public update(Lcom/example/myapplication/data/Recipe;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1, "recipe"    # Lcom/example/myapplication/data/Recipe;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "recipe",
            "$completion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/example/myapplication/data/Recipe;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 174
    .local p2, "$completion":Lkotlin/coroutines/Continuation;, "Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;"
    iget-object v0, p0, Lcom/example/myapplication/data/RecipeDao_Impl;->__db:Landroidx/room/RoomDatabase;

    new-instance v1, Lcom/example/myapplication/data/RecipeDao_Impl$6;

    invoke-direct {v1, p0, p1}, Lcom/example/myapplication/data/RecipeDao_Impl$6;-><init>(Lcom/example/myapplication/data/RecipeDao_Impl;Lcom/example/myapplication/data/Recipe;)V

    const/4 v2, 0x1

    invoke-static {v0, v2, v1, p2}, Landroidx/room/CoroutinesRoom;->execute(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
