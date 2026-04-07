package androidx.room.util;

import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/room/util/ViewInfo;", "", "name", "", "sql", "(Ljava/lang/String;Ljava/lang/String;)V", "equals", "", "other", "hashCode", "", "toString", "Companion", "room-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: ViewInfo.kt */
public final class ViewInfo {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public final String name;
    public final String sql;

    @JvmStatic
    public static final ViewInfo read(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        return Companion.read(supportSQLiteDatabase, str);
    }

    public ViewInfo(String name2, String sql2) {
        Intrinsics.checkNotNullParameter(name2, "name");
        this.name = name2;
        this.sql = sql2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewInfo)) {
            return false;
        }
        if (Intrinsics.areEqual((Object) this.name, (Object) ((ViewInfo) other).name)) {
            if (this.sql != null ? Intrinsics.areEqual((Object) this.sql, (Object) ((ViewInfo) other).sql) : ((ViewInfo) other).sql == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.name.hashCode() * 31;
        String str = this.sql;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ViewInfo{name='" + this.name + "', sql='" + this.sql + "'}";
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/room/util/ViewInfo$Companion;", "", "()V", "read", "Landroidx/room/util/ViewInfo;", "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "viewName", "", "room-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: ViewInfo.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x005c, code lost:
            r4 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x005d, code lost:
            kotlin.io.CloseableKt.closeFinally(r2, r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0060, code lost:
            throw r4;
         */
        @kotlin.jvm.JvmStatic
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final androidx.room.util.ViewInfo read(androidx.sqlite.db.SupportSQLiteDatabase r10, java.lang.String r11) {
            /*
                r9 = this;
                java.lang.String r0 = "database"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                java.lang.String r0 = "viewName"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r11)
                r1 = 39
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                android.database.Cursor r0 = r10.query((java.lang.String) r0)
                r1 = 0
                r2 = r0
                java.io.Closeable r2 = (java.io.Closeable) r2
                r3 = r2
                android.database.Cursor r3 = (android.database.Cursor) r3     // Catch:{ all -> 0x005a }
                r4 = 0
                boolean r5 = r3.moveToFirst()     // Catch:{ all -> 0x005a }
                r6 = 0
                if (r5 == 0) goto L_0x0050
                androidx.room.util.ViewInfo r5 = new androidx.room.util.ViewInfo     // Catch:{ all -> 0x005a }
                r7 = 0
                java.lang.String r7 = r3.getString(r7)     // Catch:{ all -> 0x005a }
                java.lang.String r8 = "cursor.getString(0)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)     // Catch:{ all -> 0x005a }
                r8 = 1
                java.lang.String r8 = r3.getString(r8)     // Catch:{ all -> 0x005a }
                r5.<init>(r7, r8)     // Catch:{ all -> 0x005a }
                goto L_0x0055
            L_0x0050:
                androidx.room.util.ViewInfo r5 = new androidx.room.util.ViewInfo     // Catch:{ all -> 0x005a }
                r5.<init>(r11, r6)     // Catch:{ all -> 0x005a }
            L_0x0055:
                kotlin.io.CloseableKt.closeFinally(r2, r6)
                return r5
            L_0x005a:
                r3 = move-exception
                throw r3     // Catch:{ all -> 0x005c }
            L_0x005c:
                r4 = move-exception
                kotlin.io.CloseableKt.closeFinally(r2, r3)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.ViewInfo.Companion.read(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String):androidx.room.util.ViewInfo");
        }
    }
}
