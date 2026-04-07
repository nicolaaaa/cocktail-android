package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteCompat;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u0004\u0018\u00010\u0001\u001a\u000e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0016\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b\u001a\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007\u001a(\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001\u001a\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016¨\u0006\u0017"}, d2 = {"createCancellationSignal", "Landroid/os/CancellationSignal;", "dropFtsSyncTriggers", "", "db", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "foreignKeyCheck", "tableName", "", "processForeignKeyCheckFailure", "cursor", "Landroid/database/Cursor;", "query", "Landroidx/room/RoomDatabase;", "sqLiteQuery", "Landroidx/sqlite/db/SupportSQLiteQuery;", "maybeCopy", "", "signal", "readVersion", "", "databaseFile", "Ljava/io/File;", "room-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* compiled from: DBUtil.kt */
public final class DBUtil {
    @Deprecated(message = "This is only used in the generated code and shouldn't be called directly.")
    public static final Cursor query(RoomDatabase db, SupportSQLiteQuery sqLiteQuery, boolean maybeCopy) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(sqLiteQuery, "sqLiteQuery");
        return query(db, sqLiteQuery, maybeCopy, (CancellationSignal) null);
    }

    public static final Cursor query(RoomDatabase db, SupportSQLiteQuery sqLiteQuery, boolean maybeCopy, CancellationSignal signal) {
        int rowsInWindow;
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(sqLiteQuery, "sqLiteQuery");
        Cursor cursor = db.query(sqLiteQuery, signal);
        if (maybeCopy && (cursor instanceof AbstractWindowedCursor)) {
            int rowsInCursor = ((AbstractWindowedCursor) cursor).getCount();
            if (((AbstractWindowedCursor) cursor).hasWindow()) {
                rowsInWindow = ((AbstractWindowedCursor) cursor).getWindow().getNumRows();
            } else {
                rowsInWindow = rowsInCursor;
            }
            if (rowsInWindow < rowsInCursor) {
                return CursorUtil.copyAndClose(cursor);
            }
        }
        return cursor;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0077, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0078, code lost:
        kotlin.io.CloseableKt.closeFinally(r5, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007b, code lost:
        throw r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void dropFtsSyncTriggers(androidx.sqlite.db.SupportSQLiteDatabase r11) {
        /*
            java.lang.String r0 = "db"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.createListBuilder()
            r1 = r0
            r2 = 0
            java.lang.String r3 = "SELECT name FROM sqlite_master WHERE type = 'trigger'"
            android.database.Cursor r3 = r11.query((java.lang.String) r3)
            r4 = 0
            r5 = r3
            java.io.Closeable r5 = (java.io.Closeable) r5
            r6 = r5
            android.database.Cursor r6 = (android.database.Cursor) r6     // Catch:{ all -> 0x0075 }
            r7 = 0
        L_0x001a:
            boolean r8 = r6.moveToNext()     // Catch:{ all -> 0x0075 }
            r9 = 0
            if (r8 == 0) goto L_0x0029
            java.lang.String r8 = r6.getString(r9)     // Catch:{ all -> 0x0075 }
            r1.add(r8)     // Catch:{ all -> 0x0075 }
            goto L_0x001a
        L_0x0029:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0075 }
            r6 = 0
            kotlin.io.CloseableKt.closeFinally(r5, r6)
            java.util.List r0 = kotlin.collections.CollectionsKt.build(r0)
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 0
            java.util.Iterator r3 = r1.iterator()
        L_0x003d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0073
            java.lang.Object r4 = r3.next()
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            r7 = 0
            java.lang.String r8 = "triggerName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r8)
            java.lang.String r8 = "room_fts_content_sync_"
            r10 = 2
            boolean r8 = kotlin.text.StringsKt.startsWith$default(r5, r8, r9, r10, r6)
            if (r8 == 0) goto L_0x0070
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r10 = "DROP TRIGGER IF EXISTS "
            java.lang.StringBuilder r8 = r8.append(r10)
            java.lang.StringBuilder r8 = r8.append(r5)
            java.lang.String r8 = r8.toString()
            r11.execSQL(r8)
        L_0x0070:
            goto L_0x003d
        L_0x0073:
            return
        L_0x0075:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0077 }
        L_0x0077:
            r6 = move-exception
            kotlin.io.CloseableKt.closeFinally(r5, r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.DBUtil.dropFtsSyncTriggers(androidx.sqlite.db.SupportSQLiteDatabase):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004b, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004c, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004f, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void foreignKeyCheck(androidx.sqlite.db.SupportSQLiteDatabase r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "db"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "tableName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "PRAGMA foreign_key_check(`"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r1 = "`)"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.database.Cursor r0 = r7.query((java.lang.String) r0)
            r1 = 0
            r2 = r0
            java.io.Closeable r2 = (java.io.Closeable) r2
            r3 = r2
            android.database.Cursor r3 = (android.database.Cursor) r3     // Catch:{ all -> 0x0049 }
            r4 = 0
            int r5 = r3.getCount()     // Catch:{ all -> 0x0049 }
            if (r5 > 0) goto L_0x003f
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0049 }
            r3 = 0
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            return
        L_0x003f:
            java.lang.String r5 = processForeignKeyCheckFailure(r3)     // Catch:{ all -> 0x0049 }
            android.database.sqlite.SQLiteConstraintException r6 = new android.database.sqlite.SQLiteConstraintException     // Catch:{ all -> 0x0049 }
            r6.<init>(r5)     // Catch:{ all -> 0x0049 }
            throw r6     // Catch:{ all -> 0x0049 }
        L_0x0049:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x004b }
        L_0x004b:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.DBUtil.foreignKeyCheck(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String):void");
    }

    public static final int readVersion(File databaseFile) throws IOException {
        Throwable th;
        Intrinsics.checkNotNullParameter(databaseFile, "databaseFile");
        Closeable channel = new FileInputStream(databaseFile).getChannel();
        try {
            FileChannel input = (FileChannel) channel;
            ByteBuffer buffer = ByteBuffer.allocate(4);
            input.tryLock(60, 4, true);
            input.position(60);
            if (input.read(buffer) == 4) {
                buffer.rewind();
                int i = buffer.getInt();
                CloseableKt.closeFinally(channel, (Throwable) null);
                return i;
            }
            throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
        } catch (Throwable th2) {
            CloseableKt.closeFinally(channel, th);
            throw th2;
        }
    }

    public static final CancellationSignal createCancellationSignal() {
        return SupportSQLiteCompat.Api16Impl.createCancellationSignal();
    }

    private static final String processForeignKeyCheckFailure(Cursor cursor) {
        StringBuilder sb = new StringBuilder();
        StringBuilder $this$processForeignKeyCheckFailure_u24lambda_u245 = sb;
        int rowCount = cursor.getCount();
        Map fkParentTables = new LinkedHashMap();
        while (cursor.moveToNext()) {
            if (cursor.isFirst()) {
                $this$processForeignKeyCheckFailure_u24lambda_u245.append("Foreign key violation(s) detected in '");
                $this$processForeignKeyCheckFailure_u24lambda_u245.append(cursor.getString(0)).append("'.\n");
            }
            String constraintIndex = cursor.getString(3);
            if (!fkParentTables.containsKey(constraintIndex)) {
                Intrinsics.checkNotNullExpressionValue(constraintIndex, "constraintIndex");
                String string = cursor.getString(2);
                Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(2)");
                fkParentTables.put(constraintIndex, string);
            }
        }
        $this$processForeignKeyCheckFailure_u24lambda_u245.append("Number of different violations discovered: ");
        $this$processForeignKeyCheckFailure_u24lambda_u245.append(fkParentTables.keySet().size()).append("\n");
        $this$processForeignKeyCheckFailure_u24lambda_u245.append("Number of rows in violation: ");
        $this$processForeignKeyCheckFailure_u24lambda_u245.append(rowCount).append("\n");
        $this$processForeignKeyCheckFailure_u24lambda_u245.append("Violation(s) detected in the following constraint(s):\n");
        for (Map.Entry entry : fkParentTables.entrySet()) {
            $this$processForeignKeyCheckFailure_u24lambda_u245.append("\tParent Table = ");
            $this$processForeignKeyCheckFailure_u24lambda_u245.append((String) entry.getValue());
            $this$processForeignKeyCheckFailure_u24lambda_u245.append(", Foreign Key Constraint Index = ");
            $this$processForeignKeyCheckFailure_u24lambda_u245.append((String) entry.getKey()).append("\n");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
