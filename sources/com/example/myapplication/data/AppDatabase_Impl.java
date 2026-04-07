package com.example.myapplication.data;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class AppDatabase_Impl extends AppDatabase {
    private volatile RecipeDao _recipeDao;

    /* access modifiers changed from: protected */
    public SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
            public void createAllTables(SupportSQLiteDatabase db) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `recipes` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `glassImage` TEXT, `color` TEXT, `fruitImage` TEXT, `pump1` INTEGER NOT NULL, `pump2` INTEGER NOT NULL, `pump3` INTEGER NOT NULL, `pump4` INTEGER NOT NULL, `pump5` INTEGER NOT NULL, `pump6` INTEGER NOT NULL)");
                db.execSQL(RoomMasterTable.CREATE_QUERY);
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '2672ad05f565fba24027d4f1e91574ec')");
            }

            public void dropAllTables(SupportSQLiteDatabase db) {
                db.execSQL("DROP TABLE IF EXISTS `recipes`");
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(SupportSQLiteDatabase db) {
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onCreate(db);
                    }
                }
            }

            public void onOpen(SupportSQLiteDatabase db) {
                SupportSQLiteDatabase unused = AppDatabase_Impl.this.mDatabase = db;
                AppDatabase_Impl.this.internalInitInvalidationTracker(db);
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onOpen(db);
                    }
                }
            }

            public void onPreMigrate(SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            public void onPostMigrate(SupportSQLiteDatabase db) {
            }

            public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase db) {
                HashMap<String, TableInfo.Column> _columnsRecipes = new HashMap<>(11);
                _columnsRecipes.put("id", new TableInfo.Column("id", "INTEGER", true, 1, (String) null, 1));
                _columnsRecipes.put("name", new TableInfo.Column("name", "TEXT", true, 0, (String) null, 1));
                _columnsRecipes.put("glassImage", new TableInfo.Column("glassImage", "TEXT", false, 0, (String) null, 1));
                _columnsRecipes.put(TypedValues.Custom.S_COLOR, new TableInfo.Column(TypedValues.Custom.S_COLOR, "TEXT", false, 0, (String) null, 1));
                _columnsRecipes.put("fruitImage", new TableInfo.Column("fruitImage", "TEXT", false, 0, (String) null, 1));
                _columnsRecipes.put("pump1", new TableInfo.Column("pump1", "INTEGER", true, 0, (String) null, 1));
                _columnsRecipes.put("pump2", new TableInfo.Column("pump2", "INTEGER", true, 0, (String) null, 1));
                _columnsRecipes.put("pump3", new TableInfo.Column("pump3", "INTEGER", true, 0, (String) null, 1));
                _columnsRecipes.put("pump4", new TableInfo.Column("pump4", "INTEGER", true, 0, (String) null, 1));
                _columnsRecipes.put("pump5", new TableInfo.Column("pump5", "INTEGER", true, 0, (String) null, 1));
                _columnsRecipes.put("pump6", new TableInfo.Column("pump6", "INTEGER", true, 0, (String) null, 1));
                TableInfo _infoRecipes = new TableInfo("recipes", _columnsRecipes, new HashSet<>(0), new HashSet<>(0));
                TableInfo _existingRecipes = TableInfo.read(db, "recipes");
                if (!_infoRecipes.equals(_existingRecipes)) {
                    return new RoomOpenHelper.ValidationResult(false, "recipes(com.example.myapplication.data.Recipe).\n Expected:\n" + _infoRecipes + "\n Found:\n" + _existingRecipes);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "2672ad05f565fba24027d4f1e91574ec", "7777e7d39d93952e7d9a3623fc6f7aa6")).build());
    }

    /* access modifiers changed from: protected */
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap<>(0), new HashMap<>(0), "recipes");
    }

    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            _db.execSQL("DELETE FROM `recipes`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            _db.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!_db.inTransaction()) {
                _db.execSQL("VACUUM");
            }
        }
    }

    /* access modifiers changed from: protected */
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<>();
        _typeConvertersMap.put(RecipeDao.class, RecipeDao_Impl.getRequiredConverters());
        return _typeConvertersMap;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet<>();
    }

    public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return new ArrayList<>();
    }

    public RecipeDao recipeDao() {
        RecipeDao recipeDao;
        if (this._recipeDao != null) {
            return this._recipeDao;
        }
        synchronized (this) {
            if (this._recipeDao == null) {
                this._recipeDao = new RecipeDao_Impl(this);
            }
            recipeDao = this._recipeDao;
        }
        return recipeDao;
    }
}
