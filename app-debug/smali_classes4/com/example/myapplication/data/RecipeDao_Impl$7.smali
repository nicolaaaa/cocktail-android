.class Lcom/example/myapplication/data/RecipeDao_Impl$7;
.super Ljava/lang/Object;
.source "RecipeDao_Impl.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/myapplication/data/RecipeDao_Impl;->getAllRecipes(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/util/List<",
        "Lcom/example/myapplication/data/Recipe;",
        ">;>;"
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

    .line 195
    iput-object p1, p0, Lcom/example/myapplication/data/RecipeDao_Impl$7;->this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

    iput-object p2, p0, Lcom/example/myapplication/data/RecipeDao_Impl$7;->val$_statement:Landroidx/room/RoomSQLiteQuery;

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

    .line 195
    invoke-virtual {p0}, Lcom/example/myapplication/data/RecipeDao_Impl$7;->call()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public call()Ljava/util/List;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/myapplication/data/Recipe;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 199
    move-object/from16 v1, p0

    iget-object v0, v1, Lcom/example/myapplication/data/RecipeDao_Impl$7;->this$0:Lcom/example/myapplication/data/RecipeDao_Impl;

    invoke-static {v0}, Lcom/example/myapplication/data/RecipeDao_Impl;->-$$Nest$fget__db(Lcom/example/myapplication/data/RecipeDao_Impl;)Landroidx/room/RoomDatabase;

    move-result-object v0

    iget-object v2, v1, Lcom/example/myapplication/data/RecipeDao_Impl$7;->val$_statement:Landroidx/room/RoomSQLiteQuery;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static {v0, v2, v3, v4}, Landroidx/room/util/DBUtil;->query(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object v2

    .line 201
    .local v2, "_cursor":Landroid/database/Cursor;
    :try_start_0
    const-string v0, "id"

    invoke-static {v2, v0}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    .line 202
    .local v0, "_cursorIndexOfId":I
    const-string v3, "name"

    invoke-static {v2, v3}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    .line 203
    .local v3, "_cursorIndexOfName":I
    const-string v4, "glassImage"

    invoke-static {v2, v4}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    .line 204
    .local v4, "_cursorIndexOfGlassImage":I
    const-string v5, "color"

    invoke-static {v2, v5}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    .line 205
    .local v5, "_cursorIndexOfColor":I
    const-string v6, "fruitImage"

    invoke-static {v2, v6}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    .line 206
    .local v6, "_cursorIndexOfFruitImage":I
    const-string v7, "pump1"

    invoke-static {v2, v7}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    .line 207
    .local v7, "_cursorIndexOfPump1":I
    const-string v8, "pump2"

    invoke-static {v2, v8}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    .line 208
    .local v8, "_cursorIndexOfPump2":I
    const-string v9, "pump3"

    invoke-static {v2, v9}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    .line 209
    .local v9, "_cursorIndexOfPump3":I
    const-string v10, "pump4"

    invoke-static {v2, v10}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    .line 210
    .local v10, "_cursorIndexOfPump4":I
    const-string v11, "pump5"

    invoke-static {v2, v11}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    .line 211
    .local v11, "_cursorIndexOfPump5":I
    const-string v12, "pump6"

    invoke-static {v2, v12}, Landroidx/room/util/CursorUtil;->getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    .line 212
    .local v12, "_cursorIndexOfPump6":I
    new-instance v13, Ljava/util/ArrayList;

    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    move-result v14

    invoke-direct {v13, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 213
    .local v13, "_result":Ljava/util/List;, "Ljava/util/List<Lcom/example/myapplication/data/Recipe;>;"
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    move-result v14

    if-eqz v14, :cond_4

    .line 216
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v14

    move/from16 v16, v14

    .line 218
    .local v16, "_tmpId":I
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v14

    if-eqz v14, :cond_0

    .line 219
    const/4 v14, 0x0

    move-object/from16 v17, v14

    .local v14, "_tmpName":Ljava/lang/String;
    goto :goto_1

    .line 221
    .end local v14    # "_tmpName":Ljava/lang/String;
    :cond_0
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v17, v14

    .line 224
    .local v17, "_tmpName":Ljava/lang/String;
    :goto_1
    invoke-interface {v2, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v14

    if-eqz v14, :cond_1

    .line 225
    const/4 v14, 0x0

    move-object/from16 v18, v14

    .local v14, "_tmpGlassImage":Ljava/lang/String;
    goto :goto_2

    .line 227
    .end local v14    # "_tmpGlassImage":Ljava/lang/String;
    :cond_1
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v18, v14

    .line 230
    .local v18, "_tmpGlassImage":Ljava/lang/String;
    :goto_2
    invoke-interface {v2, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v14

    if-eqz v14, :cond_2

    .line 231
    const/4 v14, 0x0

    move-object/from16 v19, v14

    .local v14, "_tmpColor":Ljava/lang/String;
    goto :goto_3

    .line 233
    .end local v14    # "_tmpColor":Ljava/lang/String;
    :cond_2
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v19, v14

    .line 236
    .local v19, "_tmpColor":Ljava/lang/String;
    :goto_3
    invoke-interface {v2, v6}, Landroid/database/Cursor;->isNull(I)Z

    move-result v14

    if-eqz v14, :cond_3

    .line 237
    const/4 v14, 0x0

    move-object/from16 v20, v14

    .local v14, "_tmpFruitImage":Ljava/lang/String;
    goto :goto_4

    .line 239
    .end local v14    # "_tmpFruitImage":Ljava/lang/String;
    :cond_3
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v20, v14

    .line 242
    .local v20, "_tmpFruitImage":Ljava/lang/String;
    :goto_4
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v21

    .line 244
    .local v21, "_tmpPump1":I
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getInt(I)I

    move-result v22

    .line 246
    .local v22, "_tmpPump2":I
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getInt(I)I

    move-result v23

    .line 248
    .local v23, "_tmpPump3":I
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v24

    .line 250
    .local v24, "_tmpPump4":I
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getInt(I)I

    move-result v25

    .line 252
    .local v25, "_tmpPump5":I
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getInt(I)I

    move-result v26

    .line 253
    .local v26, "_tmpPump6":I
    new-instance v15, Lcom/example/myapplication/data/Recipe;

    invoke-direct/range {v15 .. v26}, Lcom/example/myapplication/data/Recipe;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIII)V

    .line 254
    .local v15, "_item":Lcom/example/myapplication/data/Recipe;
    invoke-interface {v13, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 255
    nop

    .end local v15    # "_item":Lcom/example/myapplication/data/Recipe;
    .end local v16    # "_tmpId":I
    .end local v17    # "_tmpName":Ljava/lang/String;
    .end local v18    # "_tmpGlassImage":Ljava/lang/String;
    .end local v19    # "_tmpColor":Ljava/lang/String;
    .end local v20    # "_tmpFruitImage":Ljava/lang/String;
    .end local v21    # "_tmpPump1":I
    .end local v22    # "_tmpPump2":I
    .end local v23    # "_tmpPump3":I
    .end local v24    # "_tmpPump4":I
    .end local v25    # "_tmpPump5":I
    .end local v26    # "_tmpPump6":I
    goto :goto_0

    .line 256
    :cond_4
    nop

    .line 258
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 259
    iget-object v14, v1, Lcom/example/myapplication/data/RecipeDao_Impl$7;->val$_statement:Landroidx/room/RoomSQLiteQuery;

    invoke-virtual {v14}, Landroidx/room/RoomSQLiteQuery;->release()V

    .line 256
    return-object v13

    .line 258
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
    .end local v13    # "_result":Ljava/util/List;, "Ljava/util/List<Lcom/example/myapplication/data/Recipe;>;"
    :catchall_0
    move-exception v0

    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 259
    iget-object v3, v1, Lcom/example/myapplication/data/RecipeDao_Impl$7;->val$_statement:Landroidx/room/RoomSQLiteQuery;

    invoke-virtual {v3}, Landroidx/room/RoomSQLiteQuery;->release()V

    .line 260
    throw v0
.end method
