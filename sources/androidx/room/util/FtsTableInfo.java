package androidx.room.util;

import androidx.sqlite.db.SupportSQLiteDatabase;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B%\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\tJ\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/room/util/FtsTableInfo;", "", "name", "", "columns", "", "createSql", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;)V", "options", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)V", "equals", "", "other", "hashCode", "", "toString", "Companion", "room-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: FtsTableInfo.kt */
public final class FtsTableInfo {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static final String[] FTS_OPTIONS = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};
    public final Set<String> columns;
    public final String name;
    public final Set<String> options;

    @JvmStatic
    public static final Set<String> parseOptions(String str) {
        return Companion.parseOptions(str);
    }

    @JvmStatic
    public static final FtsTableInfo read(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        return Companion.read(supportSQLiteDatabase, str);
    }

    public FtsTableInfo(String name2, Set<String> columns2, Set<String> options2) {
        Intrinsics.checkNotNullParameter(name2, "name");
        Intrinsics.checkNotNullParameter(columns2, "columns");
        Intrinsics.checkNotNullParameter(options2, "options");
        this.name = name2;
        this.columns = columns2;
        this.options = options2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public FtsTableInfo(String name2, Set<String> columns2, String createSql) {
        this(name2, columns2, Companion.parseOptions(createSql));
        Intrinsics.checkNotNullParameter(name2, "name");
        Intrinsics.checkNotNullParameter(columns2, "columns");
        Intrinsics.checkNotNullParameter(createSql, "createSql");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FtsTableInfo)) {
            return false;
        }
        Object that = other;
        if (Intrinsics.areEqual((Object) this.name, (Object) ((FtsTableInfo) that).name) && Intrinsics.areEqual((Object) this.columns, (Object) ((FtsTableInfo) that).columns)) {
            return Intrinsics.areEqual((Object) this.options, (Object) ((FtsTableInfo) that).options);
        }
        return false;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.columns.hashCode()) * 31) + this.options.hashCode();
    }

    public String toString() {
        return "FtsTableInfo{name='" + this.name + "', columns=" + this.columns + ", options=" + this.options + "'}";
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/room/util/FtsTableInfo$Companion;", "", "()V", "FTS_OPTIONS", "", "", "[Ljava/lang/String;", "parseOptions", "", "createStatement", "read", "Landroidx/room/util/FtsTableInfo;", "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "tableName", "readColumns", "readOptions", "room-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: FtsTableInfo.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final FtsTableInfo read(SupportSQLiteDatabase database, String tableName) {
            Intrinsics.checkNotNullParameter(database, "database");
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            return new FtsTableInfo(tableName, (Set<String>) readColumns(database, tableName), (Set<String>) readOptions(database, tableName));
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x005a, code lost:
            r6 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x005b, code lost:
            kotlin.io.CloseableKt.closeFinally(r5, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x005e, code lost:
            throw r6;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final java.util.Set<java.lang.String> readColumns(androidx.sqlite.db.SupportSQLiteDatabase r12, java.lang.String r13) {
            /*
                r11 = this;
                java.util.Set r0 = kotlin.collections.SetsKt.createSetBuilder()
                r1 = r0
                r2 = 0
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "PRAGMA table_info(`"
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.StringBuilder r3 = r3.append(r13)
                java.lang.String r4 = "`)"
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.String r3 = r3.toString()
                android.database.Cursor r3 = r12.query((java.lang.String) r3)
                r4 = 0
                r5 = r3
                java.io.Closeable r5 = (java.io.Closeable) r5
                r6 = r5
                android.database.Cursor r6 = (android.database.Cursor) r6     // Catch:{ all -> 0x0058 }
                r7 = 0
                int r8 = r6.getColumnCount()     // Catch:{ all -> 0x0058 }
                if (r8 <= 0) goto L_0x004b
                java.lang.String r8 = "name"
                int r8 = r6.getColumnIndex(r8)     // Catch:{ all -> 0x0058 }
            L_0x0038:
                boolean r9 = r6.moveToNext()     // Catch:{ all -> 0x0058 }
                if (r9 == 0) goto L_0x004b
                java.lang.String r9 = r6.getString(r8)     // Catch:{ all -> 0x0058 }
                java.lang.String r10 = "cursor.getString(nameIndex)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)     // Catch:{ all -> 0x0058 }
                r1.add(r9)     // Catch:{ all -> 0x0058 }
                goto L_0x0038
            L_0x004b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0058 }
                r6 = 0
                kotlin.io.CloseableKt.closeFinally(r5, r6)
                java.util.Set r0 = kotlin.collections.SetsKt.build(r0)
                return r0
            L_0x0058:
                r0 = move-exception
                throw r0     // Catch:{ all -> 0x005a }
            L_0x005a:
                r6 = move-exception
                kotlin.io.CloseableKt.closeFinally(r5, r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.FtsTableInfo.Companion.readColumns(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String):java.util.Set");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x004d, code lost:
            r4 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x004e, code lost:
            kotlin.io.CloseableKt.closeFinally(r2, r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0051, code lost:
            throw r4;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final java.util.Set<java.lang.String> readOptions(androidx.sqlite.db.SupportSQLiteDatabase r8, java.lang.String r9) {
            /*
                r7 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "SELECT * FROM sqlite_master WHERE `name` = '"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r9)
                r1 = 39
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                android.database.Cursor r0 = r8.query((java.lang.String) r0)
                r1 = 0
                r2 = r0
                java.io.Closeable r2 = (java.io.Closeable) r2
                r3 = r2
                android.database.Cursor r3 = (android.database.Cursor) r3     // Catch:{ all -> 0x004b }
                r4 = 0
                boolean r5 = r3.moveToFirst()     // Catch:{ all -> 0x004b }
                java.lang.String r6 = "sql"
                if (r5 == 0) goto L_0x003a
                int r5 = r3.getColumnIndexOrThrow(r6)     // Catch:{ all -> 0x004b }
                java.lang.String r5 = r3.getString(r5)     // Catch:{ all -> 0x004b }
                goto L_0x003c
            L_0x003a:
                java.lang.String r5 = ""
            L_0x003c:
                r3 = 0
                kotlin.io.CloseableKt.closeFinally(r2, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
                java.util.Set r0 = r7.parseOptions(r5)
                return r0
            L_0x004b:
                r3 = move-exception
                throw r3     // Catch:{ all -> 0x004d }
            L_0x004d:
                r4 = move-exception
                kotlin.io.CloseableKt.closeFinally(r2, r3)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.FtsTableInfo.Companion.readOptions(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String):java.util.Set");
        }

        @JvmStatic
        public final Set<String> parseOptions(String createStatement) {
            String str;
            String argsString;
            int $i$f$filter;
            Iterable $this$filterTo$iv$iv;
            boolean z;
            String str2;
            int endIndex$iv$iv;
            Character ch;
            String str3 = createStatement;
            Intrinsics.checkNotNullParameter(str3, "createStatement");
            boolean z2 = true;
            if (str3.length() == 0) {
                return SetsKt.emptySet();
            }
            String argsString2 = str3.substring(StringsKt.indexOf$default((CharSequence) str3, '(', 0, false, 6, (Object) null) + 1, StringsKt.lastIndexOf$default((CharSequence) str3, ')', 0, false, 6, (Object) null));
            String str4 = "this as java.lang.String…ing(startIndex, endIndex)";
            Intrinsics.checkNotNullExpressionValue(argsString2, str4);
            List args = new ArrayList();
            ArrayDeque quoteStack = new ArrayDeque();
            int lastDelimiterIndex = -1;
            CharSequence $this$forEachIndexed$iv = argsString2;
            int index$iv = 0;
            int i = 0;
            while (i < $this$forEachIndexed$iv.length()) {
                int index$iv2 = index$iv + 1;
                char value = $this$forEachIndexed$iv.charAt(i);
                boolean z3 = z2;
                if ((!((value != '\'' && value != '\"') ? false : z3) && value != '`') ? false : z3) {
                    if (quoteStack.isEmpty()) {
                        quoteStack.push(Character.valueOf(value));
                        str2 = str;
                    } else {
                        Character ch2 = (Character) quoteStack.peek();
                        if (ch2 != null && ch2.charValue() == value) {
                            quoteStack.pop();
                            str2 = str;
                        } else {
                            str2 = str;
                        }
                    }
                } else if (value == '[') {
                    if (quoteStack.isEmpty()) {
                        quoteStack.push(Character.valueOf(value));
                        str2 = str;
                    } else {
                        str2 = str;
                    }
                } else if (value == ']') {
                    if (quoteStack.isEmpty() || (ch = (Character) quoteStack.peek()) == null || ch.charValue() != '[') {
                        str2 = str;
                    } else {
                        quoteStack.pop();
                        str2 = str;
                    }
                } else if (value != ',' || !quoteStack.isEmpty()) {
                    str2 = str;
                } else {
                    String $this$trim$iv = argsString2.substring(lastDelimiterIndex + 1, index$iv);
                    Intrinsics.checkNotNullExpressionValue($this$trim$iv, str);
                    CharSequence $this$trim$iv$iv = $this$trim$iv;
                    boolean startFound$iv$iv = false;
                    String str5 = $this$trim$iv;
                    int startIndex$iv$iv = 0;
                    int $i$f$trim = $this$trim$iv$iv.length() - 1;
                    while (true) {
                        if (startIndex$iv$iv > $i$f$trim) {
                            endIndex$iv$iv = $i$f$trim;
                            str2 = str;
                            break;
                        }
                        endIndex$iv$iv = $i$f$trim;
                        int index$iv$iv = !startFound$iv$iv ? startIndex$iv$iv : $i$f$trim;
                        str2 = str;
                        int i2 = index$iv$iv;
                        boolean match$iv$iv = Intrinsics.compare((int) $this$trim$iv$iv.charAt(index$iv$iv), 32) <= 0 ? z3 : false;
                        if (!startFound$iv$iv) {
                            if (!match$iv$iv) {
                                startFound$iv$iv = true;
                                $i$f$trim = endIndex$iv$iv;
                                str = str2;
                            } else {
                                startIndex$iv$iv++;
                                $i$f$trim = endIndex$iv$iv;
                                str = str2;
                            }
                        } else if (!match$iv$iv) {
                            break;
                        } else {
                            $i$f$trim = endIndex$iv$iv - 1;
                            str = str2;
                        }
                    }
                    args.add($this$trim$iv$iv.subSequence(startIndex$iv$iv, endIndex$iv$iv + 1).toString());
                    lastDelimiterIndex = index$iv;
                }
                i++;
                String str6 = createStatement;
                index$iv = index$iv2;
                z2 = z3;
                str4 = str2;
            }
            boolean z4 = z2;
            String substring = argsString2.substring(lastDelimiterIndex + 1);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
            args.add(StringsKt.trim((CharSequence) substring).toString());
            Iterable $this$filter$iv = args;
            int $i$f$filter2 = 0;
            Collection destination$iv$iv = new ArrayList();
            Iterable $this$filterTo$iv$iv2 = $this$filter$iv;
            for (Object element$iv$iv : $this$filterTo$iv$iv2) {
                String arg = (String) element$iv$iv;
                String[] access$getFTS_OPTIONS$cp = FtsTableInfo.FTS_OPTIONS;
                int length = access$getFTS_OPTIONS$cp.length;
                Iterable $this$filter$iv2 = $this$filter$iv;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        argsString = argsString2;
                        $i$f$filter = $i$f$filter2;
                        $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                        z = false;
                        break;
                    }
                    int i4 = i3;
                    argsString = argsString2;
                    $i$f$filter = $i$f$filter2;
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                    if (StringsKt.startsWith$default(arg, access$getFTS_OPTIONS$cp[i3], false, 2, (Object) null)) {
                        z = z4;
                        break;
                    }
                    i3 = i4 + 1;
                    $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                    argsString2 = argsString;
                    $i$f$filter2 = $i$f$filter;
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                $this$filter$iv = $this$filter$iv2;
                argsString2 = argsString;
                $i$f$filter2 = $i$f$filter;
            }
            return CollectionsKt.toSet((List) destination$iv$iv);
        }
    }
}
