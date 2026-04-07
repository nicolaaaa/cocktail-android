.class Lcom/example/myapplication/data/RecipeDao_Impl$8;
.super Ljava/lang/Object;
.source "RecipeDao_Impl.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/myapplication/data/RecipeDao_Impl;->getRecipeById(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/example/myapplication/data/Recipe;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

.field final synthetic val$_statement:Landroidx/room/RoomSQLiteQuery;


# direct methods
.method constructor <init>(Lcom/example/myapplication/data/RecipeDao_Impl;Landroidx/room/RoomSQLiteQuery;)V
    .locals 0
    .param p1, "this$0"    # Lcom/example/myapplication/data/RecipeDao_Impl;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            "this$0",
            "val$_statement"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 272
    iput-object p1, p0, Lcom/example/myapplication/data/RecipeDao_Impl$8;->this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

    iput-object p2, p0, Lcom/example/myapplication/data/RecipeDao_Impl$8;->val$_statement:Landroidx/room/RoomSQLiteQuery;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public call()Lcom/example/myapplication/data/Recipe;
    .locals 26
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 276
    move-object/from16 v1, p0

    iget-object v0, v1, Lcom/example/myapplication/data/RecipeDao_Impl$8;->this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

    invoke-static {v0}, Lcom/example/myapplication/data/RecipeDao_Impl;->-$$Nest$fget__db(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/RoomDatabase;

    move-result-object v0

    iget-object v2, v1, Lcom/example/myapplication/data/RecipeDao_Impl$8;->val$_statement:Landroidx/room/RoomSQLiteQuery;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static {v0, v2, v3, v4}, Landroidx/room/util/DBUtil;->query(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object v2

    .line 278
    .local v2, "_cursor":Landroid/database/Cursor;
    :try_start_0
    const-string v0, "id"

    invoke-static {v2, v0}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    .line 279
    .local v0, "_cursorIndexOfId":I
    const-string v3, "name"

    invoke-static {v2, v3}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    .line 280
    .local v3, "_cursorIndexOfName":I
    const-string v4, "glassImage"

    invoke-static {v2, v4}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    .line 281
    .local v4, "_cursorIndexOfGlassImage":I
    const-string v5, "color"

    invoke-static {v2, v5}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    .line 282
    .local v5, "_cursorIndexOfColor":I
    const-string v6, "fruitImage"

    invoke-static {v2, v6}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    .line 283
    .local v6, "_cursorIndexOfFruitImage":I
    const-string v7, "pump1"

    invoke-static {v2, v7}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    .line 284
    .local v7, "_cursorIndexOfPump1":I
    const-string v8, "pump2"

    invoke-static {v2, v8}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    .line 285
    .local v8, "_cursorIndexOfPump2":I
    const-string v9, "pump3"

    invoke-static {v2, v9}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    .line 286
    .local v9, "_cursorIndexOfPump3":I
    const-string v10, "pump4"

    invoke-static {v2, v10}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    .line 287
    .local v10, "_cursorIndexOfPump4":I
    const-string v11, "pump5"

    invoke-static {v2, v11}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    .line 288
    .local v11, "_cursorIndexOfPump5":I
    const-string v12, "pump6"

    invoke-static {v2, v12}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    .line 290
    .local v12, "_cursorIndexOfPump6":I
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v13

    if-eqz v13, :cond_4

    .line 292
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v13

    move v15, v13

    .line 294
    .local v15, "_tmpId":I
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v13

    if-eqz v13, :cond_0

    .line 295
    const/4 v13, 0x0

    move-object/from16 v16, v13

    .local v13, "_tmpName":Ljava/lang/String;
    goto :goto_0

    .line 297
    .end local v13    # "_tmpName":Ljava/lang/String;
    :cond_0
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v13

    move-object/from16 v16, v13

    .line 300
    .local v16, "_tmpName":Ljava/lang/String;
    :goto_0
    invoke-interface {v2, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v13

    if-eqz v13, :cond_1

    .line 301
    const/4 v13, 0x0

    move-object/from16 v17, v13

    .local v13, "_tmpGlassImage":Ljava/lang/String;
    goto :goto_1

    .line 303
    .end local v13    # "_tmpGlassImage":Ljava/lang/String;
    :cond_1
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v13

    move-object/from16 v17, v13

    .line 306
    .local v17, "_tmpGlassImage":Ljava/lang/String;
    :goto_1
    invoke-interface {v2, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v13

    if-eqz v13, :cond_2

    .line 307
    const/4 v13, 0x0

    move-object/from16 v18, v13

    .local v13, "_tmpColor":Ljava/lang/String;
    goto :goto_2

    .line 309
    .end local v13    # "_tmpColor":Ljava/lang/String;
    :cond_2
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v13

    move-object/from16 v18, v13

    .line 312
    .local v18, "_tmpColor":Ljava/lang/String;
    :goto_2
    invoke-interface {v2, v6}, Landroid/database/Cursor;->isNull(I)Z

    move-result v13

    if-eqz v13, :cond_3

    .line 313
    const/4 v13, 0x0

    move-object/from16 v19, v13

    .local v13, "_tmpFruitImage":Ljava/lang/String;
    goto :goto_3

    .line 315
    .end local v13    # "_tmpFruitImage":Ljava/lang/String;
    :cond_3
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v13

    move-object/from16 v19, v13

    .line 318
    .local v19, "_tmpFruitImage":Ljava/lang/String;
    :goto_3
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v20

    .line 320
    .local v20, "_tmpPump1":I
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getInt(I)I

    move-result v21

    .line 322
    .local v21, "_tmpPump2":I
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getInt(I)I

    move-result v22

    .line 324
    .local v22, "_tmpPump3":I
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v23

    .line 326
    .local v23, "_tmpPump4":I
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getInt(I)I

    move-result v24

    .line 328
    .local v24, "_tmpPump5":I
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getInt(I)I

    move-result v25

    .line 329
    .local v25, "_tmpPump6":I
    new-instance v14, Lcom/example/myapplication/data/Recipe;

    invoke-direct/range {v14 .. v25}, Lcom/example/myapplication/data/Recipe;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 330
    .end local v15    # "_tmpId":I
    .end local v16    # "_tmpName":Ljava/lang/String;
    .end local v17    # "_tmpGlassImage":Ljava/lang/String;
    .end local v18    # "_tmpColor":Ljava/lang/String;
    .end local v19    # "_tmpFruitImage":Ljava/lang/String;
    .end local v20    # "_tmpPump1":I
    .end local v21    # "_tmpPump2":I
    .end local v22    # "_tmpPump3":I
    .end local v23    # "_tmpPump4":I
    .end local v24    # "_tmpPump5":I
    .end local v25    # "_tmpPump6":I
    .local v14, "_result":Lcom/example/myapplication/data/Recipe;
    goto :goto_4

    .line 331
    .end local v14    # "_result":Lcom/example/myapplication/data/Recipe;
    :cond_4
    const/4 v14, 0x0

    .line 333
    .restart local v14    # "_result":Lcom/example/myapplication/data/Recipe;
    :goto_4
    nop

    .line 335
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 336
    iget-object v13, v1, Lcom/example/myapplication/data/RecipeDao_Impl$8;->val$_statement:Landroidx/room/RoomSQLiteQuery;

    invoke-virtual {v13}, Landroidx/room/RoomSQLiteQuery;->release()V

    .line 333
    return-object v14

    .line 335
    .end local v0    # "_cursorIndexOfId":I
    .end local v3    # "_cursorIndexOfName":I
    .end local v4    # "_cursorIndexOfGlassImage":I
    .end local v5    # "_cursorIndexOfColor":I
    .end local v6    # "_cursorIndexOfFruitImage":I
    .end local v7    # "_cursorIndexOfPump1":I
    .end local v8    # "_cursorIndexOfPump2":I
    .end local v9    # "_cursorIndexOfPump3":I
    .end local v10    # "_cursorIndexOfPump4":I
    .end local v11    # "_cursorIndexOfPump5":I
    .end local v12    # "_cursorIndexOfPump6":I
    .end local v14    # "_result":Lcom/example/myapplication/data/Recipe;
    :catchall_0
    move-exception v0

    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 336
    iget-object v3, v1, Lcom/example/myapplication/data/RecipeDao_Impl$8;->val$_statement:Landroidx/room/RoomSQLiteQuery;

    invoke-virtual {v3}, Landroidx/room/RoomSQLiteQuery;->release()V

    .line 337
    throw v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 272
    invoke-virtual {p0}, Lcom/example/myapplication/data/RecipeDao_Impl$8;->call()Lcom/example/myapplication/data/Recipe;

    move-result-object v0

    return-object v0
.end method
