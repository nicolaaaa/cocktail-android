package androidx.room;

import android.content.Context;
import android.util.Log;
import androidx.room.util.DBUtil;
import androidx.room.util.FileUtil;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import androidx.sqlite.util.ProcessLock;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0001¢\u0006\u0002\u0010\u000fJ\b\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001cH\u0002J\u0010\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\bH\u0002J\u0018\u0010&\u001a\u00020 2\u0006\u0010%\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001cH\u0002J\u000e\u0010'\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001cH\u0017J\u0010\u0010*\u001a\u00020 2\u0006\u0010#\u001a\u00020\u001cH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X.¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00068VX\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u0001X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u00188VX\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001a¨\u0006+"}, d2 = {"Landroidx/room/SQLiteCopyOpenHelper;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "Landroidx/room/DelegatingOpenHelper;", "context", "Landroid/content/Context;", "copyFromAssetPath", "", "copyFromFile", "Ljava/io/File;", "copyFromInputStream", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "databaseVersion", "", "delegate", "(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILandroidx/sqlite/db/SupportSQLiteOpenHelper;)V", "databaseConfiguration", "Landroidx/room/DatabaseConfiguration;", "databaseName", "getDatabaseName", "()Ljava/lang/String;", "getDelegate", "()Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "readableDatabase", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "getReadableDatabase", "()Landroidx/sqlite/db/SupportSQLiteDatabase;", "verified", "", "writableDatabase", "getWritableDatabase", "close", "", "copyDatabaseFile", "destinationFile", "writable", "createFrameworkOpenHelper", "databaseFile", "dispatchOnOpenPrepackagedDatabase", "setDatabaseConfiguration", "setWriteAheadLoggingEnabled", "enabled", "verifyDatabaseFile", "room-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: SQLiteCopyOpenHelper.kt */
public final class SQLiteCopyOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {
    private final Context context;
    private final String copyFromAssetPath;
    private final File copyFromFile;
    private final Callable<InputStream> copyFromInputStream;
    private DatabaseConfiguration databaseConfiguration;
    private final int databaseVersion;
    private final SupportSQLiteOpenHelper delegate;
    private boolean verified;

    public SQLiteCopyOpenHelper(Context context2, String copyFromAssetPath2, File copyFromFile2, Callable<InputStream> copyFromInputStream2, int databaseVersion2, SupportSQLiteOpenHelper delegate2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(delegate2, "delegate");
        this.context = context2;
        this.copyFromAssetPath = copyFromAssetPath2;
        this.copyFromFile = copyFromFile2;
        this.copyFromInputStream = copyFromInputStream2;
        this.databaseVersion = databaseVersion2;
        this.delegate = delegate2;
    }

    public SupportSQLiteOpenHelper getDelegate() {
        return this.delegate;
    }

    public String getDatabaseName() {
        return getDelegate().getDatabaseName();
    }

    public void setWriteAheadLoggingEnabled(boolean enabled) {
        getDelegate().setWriteAheadLoggingEnabled(enabled);
    }

    public SupportSQLiteDatabase getWritableDatabase() {
        if (!this.verified) {
            verifyDatabaseFile(true);
            this.verified = true;
        }
        return getDelegate().getWritableDatabase();
    }

    public SupportSQLiteDatabase getReadableDatabase() {
        if (!this.verified) {
            verifyDatabaseFile(false);
            this.verified = true;
        }
        return getDelegate().getReadableDatabase();
    }

    public synchronized void close() {
        getDelegate().close();
        this.verified = false;
    }

    public final void setDatabaseConfiguration(DatabaseConfiguration databaseConfiguration2) {
        Intrinsics.checkNotNullParameter(databaseConfiguration2, "databaseConfiguration");
        this.databaseConfiguration = databaseConfiguration2;
    }

    private final void verifyDatabaseFile(boolean writable) {
        String name = getDatabaseName();
        if (name != null) {
            File databaseFile = this.context.getDatabasePath(name);
            DatabaseConfiguration databaseConfiguration2 = this.databaseConfiguration;
            DatabaseConfiguration databaseConfiguration3 = null;
            if (databaseConfiguration2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
                databaseConfiguration2 = null;
            }
            ProcessLock copyLock = new ProcessLock(name, this.context.getFilesDir(), databaseConfiguration2.multiInstanceInvalidation);
            try {
                ProcessLock.lock$default(copyLock, false, 1, (Object) null);
                if (!databaseFile.exists()) {
                    Intrinsics.checkNotNullExpressionValue(databaseFile, "databaseFile");
                    copyDatabaseFile(databaseFile, writable);
                    copyLock.unlock();
                    return;
                }
                try {
                    Intrinsics.checkNotNullExpressionValue(databaseFile, "databaseFile");
                    int currentVersion = DBUtil.readVersion(databaseFile);
                    if (currentVersion == this.databaseVersion) {
                        copyLock.unlock();
                        return;
                    }
                    DatabaseConfiguration databaseConfiguration4 = this.databaseConfiguration;
                    if (databaseConfiguration4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
                    } else {
                        databaseConfiguration3 = databaseConfiguration4;
                    }
                    if (databaseConfiguration3.isMigrationRequired(currentVersion, this.databaseVersion)) {
                        copyLock.unlock();
                        return;
                    }
                    if (this.context.deleteDatabase(name)) {
                        try {
                            copyDatabaseFile(databaseFile, writable);
                        } catch (IOException e) {
                            Log.w(Room.LOG_TAG, "Unable to copy database file.", e);
                        }
                    } else {
                        Log.w(Room.LOG_TAG, "Failed to delete database file (" + name + ") for a copy destructive migration.");
                    }
                    copyLock.unlock();
                } catch (IOException e2) {
                    Log.w(Room.LOG_TAG, "Unable to read database version.", e2);
                    copyLock.unlock();
                }
            } catch (IOException e3) {
                throw new RuntimeException("Unable to copy database file.", e3);
            } catch (Throwable th) {
                copyLock.unlock();
                throw th;
            }
        } else {
            throw new IllegalStateException("Required value was null.".toString());
        }
    }

    private final void copyDatabaseFile(File destinationFile, boolean writable) throws IOException {
        ReadableByteChannel input;
        if (this.copyFromAssetPath != null) {
            input = Channels.newChannel(this.context.getAssets().open(this.copyFromAssetPath));
            Intrinsics.checkNotNullExpressionValue(input, "newChannel(context.assets.open(copyFromAssetPath))");
        } else if (this.copyFromFile != null) {
            FileChannel channel = new FileInputStream(this.copyFromFile).getChannel();
            Intrinsics.checkNotNullExpressionValue(channel, "FileInputStream(copyFromFile).channel");
            input = channel;
        } else if (this.copyFromInputStream != null) {
            try {
                ReadableByteChannel newChannel = Channels.newChannel(this.copyFromInputStream.call());
                Intrinsics.checkNotNullExpressionValue(newChannel, "newChannel(inputStream)");
                input = newChannel;
            } catch (Exception e) {
                throw new IOException("inputStreamCallable exception on call", e);
            }
        } else {
            throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
        }
        File intermediateFile = File.createTempFile("room-copy-helper", ".tmp", this.context.getCacheDir());
        intermediateFile.deleteOnExit();
        FileChannel output = new FileOutputStream(intermediateFile).getChannel();
        Intrinsics.checkNotNullExpressionValue(output, "output");
        FileUtil.copy(input, output);
        File parent = destinationFile.getParentFile();
        if (parent == null || parent.exists() || parent.mkdirs()) {
            Intrinsics.checkNotNullExpressionValue(intermediateFile, "intermediateFile");
            dispatchOnOpenPrepackagedDatabase(intermediateFile, writable);
            if (!intermediateFile.renameTo(destinationFile)) {
                throw new IOException("Failed to move intermediate file (" + intermediateFile.getAbsolutePath() + ") to destination (" + destinationFile.getAbsolutePath() + ").");
            }
            return;
        }
        throw new IOException("Failed to create directories for " + destinationFile.getAbsolutePath());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003e, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003f, code lost:
        kotlin.io.CloseableKt.closeFinally(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0042, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void dispatchOnOpenPrepackagedDatabase(java.io.File r8, boolean r9) {
        /*
            r7 = this;
            androidx.room.DatabaseConfiguration r0 = r7.databaseConfiguration
            java.lang.String r1 = "databaseConfiguration"
            r2 = 0
            if (r0 != 0) goto L_0x000b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L_0x000b:
            androidx.room.RoomDatabase$PrepackagedDatabaseCallback r0 = r0.prepackagedDatabaseCallback
            if (r0 != 0) goto L_0x0010
            return
        L_0x0010:
            androidx.sqlite.db.SupportSQLiteOpenHelper r0 = r7.createFrameworkOpenHelper(r8)
            java.io.Closeable r0 = (java.io.Closeable) r0
            r3 = r0
            androidx.sqlite.db.SupportSQLiteOpenHelper r3 = (androidx.sqlite.db.SupportSQLiteOpenHelper) r3     // Catch:{ all -> 0x003c }
            r4 = 0
            if (r9 == 0) goto L_0x0021
            androidx.sqlite.db.SupportSQLiteDatabase r5 = r3.getWritableDatabase()     // Catch:{ all -> 0x003c }
            goto L_0x0025
        L_0x0021:
            androidx.sqlite.db.SupportSQLiteDatabase r5 = r3.getReadableDatabase()     // Catch:{ all -> 0x003c }
        L_0x0025:
            androidx.room.DatabaseConfiguration r6 = r7.databaseConfiguration     // Catch:{ all -> 0x003c }
            if (r6 != 0) goto L_0x002d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)     // Catch:{ all -> 0x003c }
            r6 = r2
        L_0x002d:
            androidx.room.RoomDatabase$PrepackagedDatabaseCallback r1 = r6.prepackagedDatabaseCallback     // Catch:{ all -> 0x003c }
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch:{ all -> 0x003c }
            r1.onOpenPrepackagedDatabase(r5)     // Catch:{ all -> 0x003c }
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x003c }
            kotlin.io.CloseableKt.closeFinally(r0, r2)
            return
        L_0x003c:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x003e }
        L_0x003e:
            r2 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.SQLiteCopyOpenHelper.dispatchOnOpenPrepackagedDatabase(java.io.File, boolean):void");
    }

    private final SupportSQLiteOpenHelper createFrameworkOpenHelper(File databaseFile) {
        try {
            int version = DBUtil.readVersion(databaseFile);
            return new FrameworkSQLiteOpenHelperFactory().create(SupportSQLiteOpenHelper.Configuration.Companion.builder(this.context).name(databaseFile.getAbsolutePath()).callback(new SQLiteCopyOpenHelper$createFrameworkOpenHelper$configuration$1(version, RangesKt.coerceAtLeast(version, 1))).build());
        } catch (IOException e) {
            throw new RuntimeException("Malformed database file, unable to read version.", e);
        }
    }
}
