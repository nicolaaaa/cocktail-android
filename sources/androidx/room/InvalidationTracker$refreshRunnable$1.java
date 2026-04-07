package androidx.room;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"androidx/room/InvalidationTracker$refreshRunnable$1", "Ljava/lang/Runnable;", "checkUpdatedTable", "", "", "run", "", "room-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: InvalidationTracker.kt */
public final class InvalidationTracker$refreshRunnable$1 implements Runnable {
    final /* synthetic */ InvalidationTracker this$0;

    InvalidationTracker$refreshRunnable$1(InvalidationTracker $receiver) {
        this.this$0 = $receiver;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0089, code lost:
        if (r1 != null) goto L_0x00c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ac, code lost:
        if (r1 == null) goto L_0x00cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00c7, code lost:
        if (r1 == null) goto L_0x00cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c9, code lost:
        r1.decrementCountAndScheduleClose();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d6, code lost:
        if (r2.isEmpty() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d8, code lost:
        r1 = r11.this$0.getObserverMap$room_runtime_release();
        r3 = r11.this$0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00e0, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r6 = r3.getObserverMap$room_runtime_release().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00f1, code lost:
        if (r6.hasNext() == false) goto L_0x0107;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00f3, code lost:
        ((androidx.room.InvalidationTracker.ObserverWrapper) ((java.util.Map.Entry) r6.next()).getValue()).notifyByTableInvalidStatus$room_runtime_release(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0107, code lost:
        r3 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x010b, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r11 = this;
            androidx.room.InvalidationTracker r0 = r11.this$0
            androidx.room.RoomDatabase r0 = r0.getDatabase$room_runtime_release()
            java.util.concurrent.locks.Lock r0 = r0.getCloseLock$room_runtime_release()
            r0.lock()
            androidx.room.InvalidationTracker r1 = r11.this$0     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            boolean r1 = r1.ensureInitialization$room_runtime_release()     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            if (r1 != 0) goto L_0x0026
            r0.unlock()
            androidx.room.InvalidationTracker r1 = r11.this$0
            androidx.room.AutoCloser r1 = r1.autoCloser
            if (r1 == 0) goto L_0x0025
            r1.decrementCountAndScheduleClose()
        L_0x0025:
            return
        L_0x0026:
            androidx.room.InvalidationTracker r1 = r11.this$0     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.getPendingRefresh()     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            r2 = 1
            r3 = 0
            boolean r1 = r1.compareAndSet(r2, r3)     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            if (r1 != 0) goto L_0x0044
            r0.unlock()
            androidx.room.InvalidationTracker r1 = r11.this$0
            androidx.room.AutoCloser r1 = r1.autoCloser
            if (r1 == 0) goto L_0x0043
            r1.decrementCountAndScheduleClose()
        L_0x0043:
            return
        L_0x0044:
            androidx.room.InvalidationTracker r1 = r11.this$0     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            androidx.room.RoomDatabase r1 = r1.getDatabase$room_runtime_release()     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            boolean r1 = r1.inTransaction()     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            if (r1 == 0) goto L_0x0060
            r0.unlock()
            androidx.room.InvalidationTracker r1 = r11.this$0
            androidx.room.AutoCloser r1 = r1.autoCloser
            if (r1 == 0) goto L_0x005f
            r1.decrementCountAndScheduleClose()
        L_0x005f:
            return
        L_0x0060:
            androidx.room.InvalidationTracker r1 = r11.this$0     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            androidx.room.RoomDatabase r1 = r1.getDatabase$room_runtime_release()     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            androidx.sqlite.db.SupportSQLiteOpenHelper r1 = r1.getOpenHelper()     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            androidx.sqlite.db.SupportSQLiteDatabase r1 = r1.getWritableDatabase()     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            r1.beginTransactionNonExclusive()     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            r2 = 0
            java.util.Set r3 = r11.checkUpdatedTable()     // Catch:{ all -> 0x008c }
            r2 = r3
            r1.setTransactionSuccessful()     // Catch:{ all -> 0x008c }
            r1.endTransaction()     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            r0.unlock()
            androidx.room.InvalidationTracker r1 = r11.this$0
            androidx.room.AutoCloser r1 = r1.autoCloser
            if (r1 == 0) goto L_0x00cc
            goto L_0x00c9
        L_0x008c:
            r3 = move-exception
            r1.endTransaction()     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
            throw r3     // Catch:{ IllegalStateException -> 0x00af, SQLiteException -> 0x0094 }
        L_0x0091:
            r1 = move-exception
            goto L_0x0111
        L_0x0094:
            r1 = move-exception
            java.lang.String r2 = "ROOM"
            java.lang.String r3 = "Cannot run invalidation tracker. Is the db closed?"
            r4 = r1
            java.lang.Throwable r4 = (java.lang.Throwable) r4     // Catch:{ all -> 0x0091 }
            android.util.Log.e(r2, r3, r4)     // Catch:{ all -> 0x0091 }
            java.util.Set r2 = kotlin.collections.SetsKt.emptySet()     // Catch:{ all -> 0x0091 }
            r0.unlock()
            androidx.room.InvalidationTracker r1 = r11.this$0
            androidx.room.AutoCloser r1 = r1.autoCloser
            if (r1 == 0) goto L_0x00cc
            goto L_0x00c9
        L_0x00af:
            r1 = move-exception
            java.lang.String r2 = "ROOM"
            java.lang.String r3 = "Cannot run invalidation tracker. Is the db closed?"
            r4 = r1
            java.lang.Throwable r4 = (java.lang.Throwable) r4     // Catch:{ all -> 0x0091 }
            android.util.Log.e(r2, r3, r4)     // Catch:{ all -> 0x0091 }
            java.util.Set r2 = kotlin.collections.SetsKt.emptySet()     // Catch:{ all -> 0x0091 }
            r0.unlock()
            androidx.room.InvalidationTracker r1 = r11.this$0
            androidx.room.AutoCloser r1 = r1.autoCloser
            if (r1 == 0) goto L_0x00cc
        L_0x00c9:
            r1.decrementCountAndScheduleClose()
        L_0x00cc:
            r1 = r2
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0110
            androidx.room.InvalidationTracker r1 = r11.this$0
            androidx.arch.core.internal.SafeIterableMap r1 = r1.getObserverMap$room_runtime_release()
            androidx.room.InvalidationTracker r3 = r11.this$0
            monitor-enter(r1)
            r4 = 0
            androidx.arch.core.internal.SafeIterableMap r3 = r3.getObserverMap$room_runtime_release()     // Catch:{ all -> 0x010d }
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch:{ all -> 0x010d }
            r5 = 0
            java.util.Iterator r6 = r3.iterator()     // Catch:{ all -> 0x010d }
        L_0x00ed:
            boolean r7 = r6.hasNext()     // Catch:{ all -> 0x010d }
            if (r7 == 0) goto L_0x0107
            java.lang.Object r7 = r6.next()     // Catch:{ all -> 0x010d }
            r8 = r7
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch:{ all -> 0x010d }
            r9 = 0
            java.lang.Object r10 = r8.getValue()     // Catch:{ all -> 0x010d }
            androidx.room.InvalidationTracker$ObserverWrapper r10 = (androidx.room.InvalidationTracker.ObserverWrapper) r10     // Catch:{ all -> 0x010d }
            r10.notifyByTableInvalidStatus$room_runtime_release(r2)     // Catch:{ all -> 0x010d }
            goto L_0x00ed
        L_0x0107:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x010d }
            monitor-exit(r1)
            goto L_0x0110
        L_0x010d:
            r3 = move-exception
            monitor-exit(r1)
            throw r3
        L_0x0110:
            return
        L_0x0111:
            r0.unlock()
            androidx.room.InvalidationTracker r2 = r11.this$0
            androidx.room.AutoCloser r2 = r2.autoCloser
            if (r2 == 0) goto L_0x011f
            r2.decrementCountAndScheduleClose()
        L_0x011f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.InvalidationTracker$refreshRunnable$1.run():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0078, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0079, code lost:
        kotlin.io.CloseableKt.closeFinally(r5, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007c, code lost:
        throw r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.Set<java.lang.Integer> checkUpdatedTable() {
        /*
            r10 = this;
            androidx.room.InvalidationTracker r0 = r10.this$0
            java.util.Set r1 = kotlin.collections.SetsKt.createSetBuilder()
            r2 = r1
            r3 = 0
            androidx.room.RoomDatabase r0 = r0.getDatabase$room_runtime_release()
            androidx.sqlite.db.SimpleSQLiteQuery r4 = new androidx.sqlite.db.SimpleSQLiteQuery
            java.lang.String r5 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;"
            r4.<init>(r5)
            androidx.sqlite.db.SupportSQLiteQuery r4 = (androidx.sqlite.db.SupportSQLiteQuery) r4
            r5 = 2
            r6 = 0
            android.database.Cursor r0 = androidx.room.RoomDatabase.query$default(r0, r4, r6, r5, r6)
            r4 = 0
            r5 = r0
            java.io.Closeable r5 = (java.io.Closeable) r5
            r7 = r5
            android.database.Cursor r7 = (android.database.Cursor) r7     // Catch:{ all -> 0x0076 }
            r8 = 0
        L_0x0024:
            boolean r9 = r7.moveToNext()     // Catch:{ all -> 0x0076 }
            if (r9 == 0) goto L_0x0037
            r9 = 0
            int r9 = r7.getInt(r9)     // Catch:{ all -> 0x0076 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0076 }
            r2.add(r9)     // Catch:{ all -> 0x0076 }
            goto L_0x0024
        L_0x0037:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0076 }
            kotlin.io.CloseableKt.closeFinally(r5, r6)
            java.util.Set r0 = kotlin.collections.SetsKt.build(r1)
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0075
            androidx.room.InvalidationTracker r1 = r10.this$0
            androidx.sqlite.db.SupportSQLiteStatement r1 = r1.getCleanupStatement$room_runtime_release()
            java.lang.String r2 = "Required value was null."
            if (r1 == 0) goto L_0x006b
            androidx.room.InvalidationTracker r1 = r10.this$0
            androidx.sqlite.db.SupportSQLiteStatement r1 = r1.getCleanupStatement$room_runtime_release()
            if (r1 == 0) goto L_0x0061
            r1.executeUpdateDelete()
            goto L_0x0075
        L_0x0061:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L_0x006b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0075:
            return r0
        L_0x0076:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0078 }
        L_0x0078:
            r6 = move-exception
            kotlin.io.CloseableKt.closeFinally(r5, r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.InvalidationTracker$refreshRunnable$1.checkUpdatedTable():java.util.Set");
    }
}
