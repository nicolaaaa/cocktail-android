package com.example.myapplication.data;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/example/myapplication/data/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "recipeDao", "Lcom/example/myapplication/data/RecipeDao;", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: AppDatabase.kt */
public abstract class AppDatabase extends RoomDatabase {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static volatile AppDatabase INSTANCE;

    public abstract RecipeDao recipeDao();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/example/myapplication/data/AppDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/example/myapplication/data/AppDatabase;", "getDatabase", "context", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    /* compiled from: AppDatabase.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AppDatabase getDatabase(Context context) {
            AppDatabase build;
            Intrinsics.checkNotNullParameter(context, "context");
            AppDatabase access$getINSTANCE$cp = AppDatabase.INSTANCE;
            if (access$getINSTANCE$cp != null) {
                return access$getINSTANCE$cp;
            }
            synchronized (this) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                build = Room.databaseBuilder(applicationContext, AppDatabase.class, "recipes_db").fallbackToDestructiveMigration().build();
                Companion companion = AppDatabase.Companion;
                AppDatabase.INSTANCE = build;
            }
            return build;
        }
    }
}
