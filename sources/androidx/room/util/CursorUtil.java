package androidx.room.util;

import android.database.Cursor;
import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a#\u0010\u0003\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\n\u001a\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0016\u0010\f\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007\u001a)\u0010\r\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010\u001a/\u0010\u0011\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u0012*\u00020\u00012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002H\u00120\u0014H\bø\u0001\u0000¢\u0006\u0002\u0010\u0015\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0016"}, d2 = {"copyAndClose", "Landroid/database/Cursor;", "c", "findColumnIndexBySuffix", "", "cursor", "name", "", "columnNames", "", "([Ljava/lang/String;Ljava/lang/String;)I", "getColumnIndex", "getColumnIndexOrThrow", "wrapMappedColumns", "mapping", "", "(Landroid/database/Cursor;[Ljava/lang/String;[I)Landroid/database/Cursor;", "useCursor", "R", "block", "Lkotlin/Function1;", "(Landroid/database/Cursor;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "room-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* compiled from: CursorUtil.kt */
public final class CursorUtil {
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0075, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0076, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0079, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.database.Cursor copyAndClose(android.database.Cursor r12) {
        /*
            java.lang.String r0 = "c"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r0 = r12
            r1 = 0
            r2 = r0
            java.io.Closeable r2 = (java.io.Closeable) r2
            r3 = r2
            android.database.Cursor r3 = (android.database.Cursor) r3     // Catch:{ all -> 0x0073 }
            r4 = 0
            android.database.MatrixCursor r5 = new android.database.MatrixCursor     // Catch:{ all -> 0x0073 }
            java.lang.String[] r6 = r3.getColumnNames()     // Catch:{ all -> 0x0073 }
            int r7 = r3.getCount()     // Catch:{ all -> 0x0073 }
            r5.<init>(r6, r7)     // Catch:{ all -> 0x0073 }
        L_0x001c:
            boolean r6 = r3.moveToNext()     // Catch:{ all -> 0x0073 }
            r7 = 0
            if (r6 == 0) goto L_0x006b
            int r6 = r3.getColumnCount()     // Catch:{ all -> 0x0073 }
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch:{ all -> 0x0073 }
            r8 = 0
            int r9 = r12.getColumnCount()     // Catch:{ all -> 0x0073 }
        L_0x002e:
            if (r8 >= r9) goto L_0x0067
            int r10 = r3.getType(r8)     // Catch:{ all -> 0x0073 }
            switch(r10) {
                case 0: goto L_0x005e;
                case 1: goto L_0x0053;
                case 2: goto L_0x0048;
                case 3: goto L_0x0041;
                case 4: goto L_0x003a;
                default: goto L_0x0037;
            }     // Catch:{ all -> 0x0073 }
        L_0x0037:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0073 }
            goto L_0x0063
        L_0x003a:
            byte[] r10 = r3.getBlob(r8)     // Catch:{ all -> 0x0073 }
            r6[r8] = r10     // Catch:{ all -> 0x0073 }
            goto L_0x0060
        L_0x0041:
            java.lang.String r10 = r3.getString(r8)     // Catch:{ all -> 0x0073 }
            r6[r8] = r10     // Catch:{ all -> 0x0073 }
            goto L_0x0060
        L_0x0048:
            double r10 = r3.getDouble(r8)     // Catch:{ all -> 0x0073 }
            java.lang.Double r10 = java.lang.Double.valueOf(r10)     // Catch:{ all -> 0x0073 }
            r6[r8] = r10     // Catch:{ all -> 0x0073 }
            goto L_0x0060
        L_0x0053:
            long r10 = r3.getLong(r8)     // Catch:{ all -> 0x0073 }
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x0073 }
            r6[r8] = r10     // Catch:{ all -> 0x0073 }
            goto L_0x0060
        L_0x005e:
            r6[r8] = r7     // Catch:{ all -> 0x0073 }
        L_0x0060:
            int r8 = r8 + 1
            goto L_0x002e
        L_0x0063:
            r7.<init>()     // Catch:{ all -> 0x0073 }
            throw r7     // Catch:{ all -> 0x0073 }
        L_0x0067:
            r5.addRow(r6)     // Catch:{ all -> 0x0073 }
            goto L_0x001c
        L_0x006b:
            kotlin.io.CloseableKt.closeFinally(r2, r7)
            r0 = r5
            android.database.Cursor r0 = (android.database.Cursor) r0
            return r0
        L_0x0073:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0075 }
        L_0x0075:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.CursorUtil.copyAndClose(android.database.Cursor):android.database.Cursor");
    }

    public static final int getColumnIndex(Cursor c, String name) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        int index = c.getColumnIndex(name);
        if (index >= 0) {
            return index;
        }
        int index2 = c.getColumnIndex('`' + name + '`');
        if (index2 >= 0) {
            return index2;
        }
        return findColumnIndexBySuffix(c, name);
    }

    public static final int getColumnIndexOrThrow(Cursor c, String name) {
        String availableColumns;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        int index = getColumnIndex(c, name);
        if (index >= 0) {
            return index;
        }
        try {
            String[] columnNames = c.getColumnNames();
            Intrinsics.checkNotNullExpressionValue(columnNames, "c.columnNames");
            availableColumns = ArraysKt.joinToString$default((Object[]) columnNames, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        } catch (Exception e) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e);
            availableColumns = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        throw new IllegalArgumentException("column '" + name + "' does not exist. Available columns: " + availableColumns);
    }

    private static final int findColumnIndexBySuffix(Cursor cursor, String name) {
        return -1;
    }

    public static final int findColumnIndexBySuffix(String[] columnNames, String name) {
        String str = name;
        Intrinsics.checkNotNullParameter(columnNames, "columnNames");
        Intrinsics.checkNotNullParameter(str, "name");
        String dotSuffix = '.' + str;
        String backtickSuffix = '.' + str + '`';
        String[] strArr = columnNames;
        int index$iv = 0;
        int length = strArr.length;
        boolean z = false;
        int i = 0;
        while (i < length) {
            int index$iv2 = index$iv + 1;
            String columnName = strArr[i];
            if (columnName.length() >= str.length() + 2) {
                if (StringsKt.endsWith$default(columnName, dotSuffix, z, 2, (Object) null)) {
                    return index$iv;
                }
                if (columnName.charAt(z ? 1 : 0) == '`') {
                    z = false;
                    if (StringsKt.endsWith$default(columnName, backtickSuffix, false, 2, (Object) null)) {
                        return index$iv;
                    }
                } else {
                    z = false;
                }
            }
            i++;
            index$iv = index$iv2;
        }
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001b, code lost:
        kotlin.io.CloseableKt.closeFinally(r1, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <R> R useCursor(android.database.Cursor r4, kotlin.jvm.functions.Function1<? super android.database.Cursor, ? extends R> r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            r1 = r4
            java.io.Closeable r1 = (java.io.Closeable) r1
            java.lang.Object r2 = r5.invoke(r1)     // Catch:{ all -> 0x0018 }
            r3 = 0
            kotlin.io.CloseableKt.closeFinally(r1, r3)
            return r2
        L_0x0018:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x001a }
        L_0x001a:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.CursorUtil.useCursor(android.database.Cursor, kotlin.jvm.functions.Function1):java.lang.Object");
    }

    public static final Cursor wrapMappedColumns(Cursor cursor, String[] columnNames, int[] mapping) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(columnNames, "columnNames");
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        if (columnNames.length == mapping.length) {
            return new CursorUtil$wrapMappedColumns$2(cursor, columnNames, mapping);
        }
        throw new IllegalStateException("Expected columnNames.length == mapping.length".toString());
    }
}
