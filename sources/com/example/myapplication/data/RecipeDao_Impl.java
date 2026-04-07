package com.example.myapplication.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

public final class RecipeDao_Impl implements RecipeDao {
    /* access modifiers changed from: private */
    public final RoomDatabase __db;
    /* access modifiers changed from: private */
    public final EntityDeletionOrUpdateAdapter<Recipe> __deletionAdapterOfRecipe;
    /* access modifiers changed from: private */
    public final EntityInsertionAdapter<Recipe> __insertionAdapterOfRecipe;
    /* access modifiers changed from: private */
    public final EntityDeletionOrUpdateAdapter<Recipe> __updateAdapterOfRecipe;

    public RecipeDao_Impl(RoomDatabase __db2) {
        this.__db = __db2;
        this.__insertionAdapterOfRecipe = new EntityInsertionAdapter<Recipe>(__db2) {
            /* access modifiers changed from: protected */
            public String createQuery() {
                return "INSERT OR REPLACE INTO `recipes` (`id`,`name`,`glassImage`,`color`,`fruitImage`,`pump1`,`pump2`,`pump3`,`pump4`,`pump5`,`pump6`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
            }

            /* access modifiers changed from: protected */
            public void bind(SupportSQLiteStatement statement, Recipe entity) {
                statement.bindLong(1, (long) entity.getId());
                if (entity.getName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getName());
                }
                if (entity.getGlassImage() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getGlassImage());
                }
                if (entity.getColor() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getColor());
                }
                if (entity.getFruitImage() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getFruitImage());
                }
                statement.bindLong(6, (long) entity.getPump1());
                statement.bindLong(7, (long) entity.getPump2());
                statement.bindLong(8, (long) entity.getPump3());
                statement.bindLong(9, (long) entity.getPump4());
                statement.bindLong(10, (long) entity.getPump5());
                statement.bindLong(11, (long) entity.getPump6());
            }
        };
        this.__deletionAdapterOfRecipe = new EntityDeletionOrUpdateAdapter<Recipe>(__db2) {
            /* access modifiers changed from: protected */
            public String createQuery() {
                return "DELETE FROM `recipes` WHERE `id` = ?";
            }

            /* access modifiers changed from: protected */
            public void bind(SupportSQLiteStatement statement, Recipe entity) {
                statement.bindLong(1, (long) entity.getId());
            }
        };
        this.__updateAdapterOfRecipe = new EntityDeletionOrUpdateAdapter<Recipe>(__db2) {
            /* access modifiers changed from: protected */
            public String createQuery() {
                return "UPDATE OR ABORT `recipes` SET `id` = ?,`name` = ?,`glassImage` = ?,`color` = ?,`fruitImage` = ?,`pump1` = ?,`pump2` = ?,`pump3` = ?,`pump4` = ?,`pump5` = ?,`pump6` = ? WHERE `id` = ?";
            }

            /* access modifiers changed from: protected */
            public void bind(SupportSQLiteStatement statement, Recipe entity) {
                statement.bindLong(1, (long) entity.getId());
                if (entity.getName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getName());
                }
                if (entity.getGlassImage() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getGlassImage());
                }
                if (entity.getColor() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getColor());
                }
                if (entity.getFruitImage() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getFruitImage());
                }
                statement.bindLong(6, (long) entity.getPump1());
                statement.bindLong(7, (long) entity.getPump2());
                statement.bindLong(8, (long) entity.getPump3());
                statement.bindLong(9, (long) entity.getPump4());
                statement.bindLong(10, (long) entity.getPump5());
                statement.bindLong(11, (long) entity.getPump6());
                statement.bindLong(12, (long) entity.getId());
            }
        };
    }

    public Object insert(final Recipe recipe, Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() {
            public Unit call() throws Exception {
                RecipeDao_Impl.this.__db.beginTransaction();
                try {
                    RecipeDao_Impl.this.__insertionAdapterOfRecipe.insert(recipe);
                    RecipeDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    RecipeDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    public Object delete(final Recipe recipe, Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() {
            public Unit call() throws Exception {
                RecipeDao_Impl.this.__db.beginTransaction();
                try {
                    RecipeDao_Impl.this.__deletionAdapterOfRecipe.handle(recipe);
                    RecipeDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    RecipeDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    public Object update(final Recipe recipe, Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() {
            public Unit call() throws Exception {
                RecipeDao_Impl.this.__db.beginTransaction();
                try {
                    RecipeDao_Impl.this.__updateAdapterOfRecipe.handle(recipe);
                    RecipeDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    RecipeDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    public Object getAllRecipes(Continuation<? super List<Recipe>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM recipes", 0);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<List<Recipe>>() {
            public List<Recipe> call() throws Exception {
                String _tmpName;
                String _tmpGlassImage;
                String _tmpColor;
                String _tmpFruitImage;
                Cursor _cursor = DBUtil.query(RecipeDao_Impl.this.__db, _statement, false, (CancellationSignal) null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
                    int _cursorIndexOfGlassImage = CursorUtil.getColumnIndexOrThrow(_cursor, "glassImage");
                    int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, TypedValues.Custom.S_COLOR);
                    int _cursorIndexOfFruitImage = CursorUtil.getColumnIndexOrThrow(_cursor, "fruitImage");
                    int _cursorIndexOfPump1 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump1");
                    int _cursorIndexOfPump2 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump2");
                    int _cursorIndexOfPump3 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump3");
                    int _cursorIndexOfPump4 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump4");
                    int _cursorIndexOfPump5 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump5");
                    int _cursorIndexOfPump6 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump6");
                    List<Recipe> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        int _tmpId = _cursor.getInt(_cursorIndexOfId);
                        if (_cursor.isNull(_cursorIndexOfName)) {
                            _tmpName = null;
                        } else {
                            _tmpName = _cursor.getString(_cursorIndexOfName);
                        }
                        if (_cursor.isNull(_cursorIndexOfGlassImage)) {
                            _tmpGlassImage = null;
                        } else {
                            _tmpGlassImage = _cursor.getString(_cursorIndexOfGlassImage);
                        }
                        if (_cursor.isNull(_cursorIndexOfColor)) {
                            _tmpColor = null;
                        } else {
                            _tmpColor = _cursor.getString(_cursorIndexOfColor);
                        }
                        if (_cursor.isNull(_cursorIndexOfFruitImage)) {
                            _tmpFruitImage = null;
                        } else {
                            _tmpFruitImage = _cursor.getString(_cursorIndexOfFruitImage);
                        }
                        _result.add(new Recipe(_tmpId, _tmpName, _tmpGlassImage, _tmpColor, _tmpFruitImage, _cursor.getInt(_cursorIndexOfPump1), _cursor.getInt(_cursorIndexOfPump2), _cursor.getInt(_cursorIndexOfPump3), _cursor.getInt(_cursorIndexOfPump4), _cursor.getInt(_cursorIndexOfPump5), _cursor.getInt(_cursorIndexOfPump6)));
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    public Object getRecipeById(int id, Continuation<? super Recipe> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM recipes WHERE id = ?", 1);
        _statement.bindLong(1, (long) id);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<Recipe>() {
            public Recipe call() throws Exception {
                Recipe _result;
                String _tmpName;
                String _tmpGlassImage;
                String _tmpColor;
                String _tmpFruitImage;
                Cursor _cursor = DBUtil.query(RecipeDao_Impl.this.__db, _statement, false, (CancellationSignal) null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
                    int _cursorIndexOfGlassImage = CursorUtil.getColumnIndexOrThrow(_cursor, "glassImage");
                    int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, TypedValues.Custom.S_COLOR);
                    int _cursorIndexOfFruitImage = CursorUtil.getColumnIndexOrThrow(_cursor, "fruitImage");
                    int _cursorIndexOfPump1 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump1");
                    int _cursorIndexOfPump2 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump2");
                    int _cursorIndexOfPump3 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump3");
                    int _cursorIndexOfPump4 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump4");
                    int _cursorIndexOfPump5 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump5");
                    int _cursorIndexOfPump6 = CursorUtil.getColumnIndexOrThrow(_cursor, "pump6");
                    if (_cursor.moveToFirst()) {
                        int _tmpId = _cursor.getInt(_cursorIndexOfId);
                        if (_cursor.isNull(_cursorIndexOfName)) {
                            _tmpName = null;
                        } else {
                            _tmpName = _cursor.getString(_cursorIndexOfName);
                        }
                        if (_cursor.isNull(_cursorIndexOfGlassImage)) {
                            _tmpGlassImage = null;
                        } else {
                            _tmpGlassImage = _cursor.getString(_cursorIndexOfGlassImage);
                        }
                        if (_cursor.isNull(_cursorIndexOfColor)) {
                            _tmpColor = null;
                        } else {
                            _tmpColor = _cursor.getString(_cursorIndexOfColor);
                        }
                        if (_cursor.isNull(_cursorIndexOfFruitImage)) {
                            _tmpFruitImage = null;
                        } else {
                            _tmpFruitImage = _cursor.getString(_cursorIndexOfFruitImage);
                        }
                        _result = new Recipe(_tmpId, _tmpName, _tmpGlassImage, _tmpColor, _tmpFruitImage, _cursor.getInt(_cursorIndexOfPump1), _cursor.getInt(_cursorIndexOfPump2), _cursor.getInt(_cursorIndexOfPump3), _cursor.getInt(_cursorIndexOfPump4), _cursor.getInt(_cursorIndexOfPump5), _cursor.getInt(_cursorIndexOfPump6));
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
