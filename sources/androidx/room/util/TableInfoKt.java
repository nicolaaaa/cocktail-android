package androidx.room.util;

import android.database.Cursor;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u001a\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u001a\"\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a \u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u001a\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0000¨\u0006\u0017"}, d2 = {"readColumns", "", "", "Landroidx/room/util/TableInfo$Column;", "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "tableName", "readForeignKeyFieldMappings", "", "Landroidx/room/util/TableInfo$ForeignKeyWithSequence;", "cursor", "Landroid/database/Cursor;", "readForeignKeys", "", "Landroidx/room/util/TableInfo$ForeignKey;", "readIndex", "Landroidx/room/util/TableInfo$Index;", "name", "unique", "", "readIndices", "readTableInfo", "Landroidx/room/util/TableInfo;", "room-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* compiled from: TableInfo.kt */
public final class TableInfoKt {
    public static final TableInfo readTableInfo(SupportSQLiteDatabase database, String tableName) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return new TableInfo(tableName, readColumns(database, tableName), readForeignKeys(database, tableName), readIndices(database, tableName));
    }

    private static final Set<TableInfo.ForeignKey> readForeignKeys(SupportSQLiteDatabase database, String tableName) {
        Throwable th;
        Closeable query = database.query("PRAGMA foreign_key_list(`" + tableName + "`)");
        try {
            Cursor cursor = (Cursor) query;
            int idColumnIndex = cursor.getColumnIndex("id");
            int seqColumnIndex = cursor.getColumnIndex("seq");
            int tableColumnIndex = cursor.getColumnIndex("table");
            int onDeleteColumnIndex = cursor.getColumnIndex("on_delete");
            int onUpdateColumnIndex = cursor.getColumnIndex("on_update");
            List<TableInfo.ForeignKeyWithSequence> $this$filter$iv = readForeignKeyFieldMappings(cursor);
            cursor.moveToPosition(-1);
            Set createSetBuilder = SetsKt.createSetBuilder();
            Set $this$readForeignKeys_u24lambda_u243_u24lambda_u242 = createSetBuilder;
            while (cursor.moveToNext()) {
                if (cursor.getInt(seqColumnIndex) == 0) {
                    int id = cursor.getInt(idColumnIndex);
                    List myColumns = new ArrayList();
                    List refColumns = new ArrayList();
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        int id2 = id;
                        if (((TableInfo.ForeignKeyWithSequence) element$iv$iv).getId() == id2) {
                            id = id2;
                            Collection destination$iv$iv2 = destination$iv$iv;
                            destination$iv$iv2.add(element$iv$iv);
                            Object element$iv$iv2 = database;
                            destination$iv$iv = destination$iv$iv2;
                        } else {
                            id = id2;
                            Collection collection = destination$iv$iv;
                            Object obj = element$iv$iv;
                            Object element$iv$iv3 = database;
                        }
                        String str = tableName;
                    }
                    Iterable<TableInfo.ForeignKeyWithSequence> $this$forEach$iv = (List) destination$iv$iv;
                    int i = false;
                    for (TableInfo.ForeignKeyWithSequence key : $this$forEach$iv) {
                        int $i$f$forEach = i;
                        List myColumns2 = myColumns;
                        myColumns2.add(key.getFrom());
                        myColumns = myColumns2;
                        List refColumns2 = refColumns;
                        refColumns2.add(key.getTo());
                        refColumns = refColumns2;
                        $this$forEach$iv = $this$forEach$iv;
                        i = $i$f$forEach;
                    }
                    int i2 = i;
                    String string = cursor.getString(tableColumnIndex);
                    Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(tableColumnIndex)");
                    String string2 = cursor.getString(onDeleteColumnIndex);
                    String str2 = string;
                    Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(onDeleteColumnIndex)");
                    String string3 = cursor.getString(onUpdateColumnIndex);
                    Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(onUpdateColumnIndex)");
                    $this$readForeignKeys_u24lambda_u243_u24lambda_u242.add(new TableInfo.ForeignKey(str2, string2, string3, myColumns, refColumns));
                    SupportSQLiteDatabase supportSQLiteDatabase = database;
                    String str3 = tableName;
                    cursor = cursor;
                }
            }
            Set<TableInfo.ForeignKey> build = SetsKt.build(createSetBuilder);
            CloseableKt.closeFinally(query, (Throwable) null);
            return build;
        } catch (Throwable th2) {
            CloseableKt.closeFinally(query, th);
            throw th2;
        }
    }

    private static final List<TableInfo.ForeignKeyWithSequence> readForeignKeyFieldMappings(Cursor cursor) {
        int idColumnIndex = cursor.getColumnIndex("id");
        int seqColumnIndex = cursor.getColumnIndex("seq");
        int fromColumnIndex = cursor.getColumnIndex(TypedValues.TransitionType.S_FROM);
        int toColumnIndex = cursor.getColumnIndex(TypedValues.TransitionType.S_TO);
        List createListBuilder = CollectionsKt.createListBuilder();
        List $this$readForeignKeyFieldMappings_u24lambda_u244 = createListBuilder;
        while (cursor.moveToNext()) {
            int i = cursor.getInt(idColumnIndex);
            int i2 = cursor.getInt(seqColumnIndex);
            String string = cursor.getString(fromColumnIndex);
            Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(toColumnIndex);
            Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(toColumnIndex)");
            $this$readForeignKeyFieldMappings_u24lambda_u244.add(new TableInfo.ForeignKeyWithSequence(i, i2, string, string2));
        }
        return CollectionsKt.sorted(CollectionsKt.build(createListBuilder));
    }

    private static final Map<String, TableInfo.Column> readColumns(SupportSQLiteDatabase database, String tableName) {
        Throwable th;
        String str = "type";
        String str2 = "name";
        Closeable query = database.query("PRAGMA table_info(`" + tableName + "`)");
        try {
            Cursor cursor = (Cursor) query;
            if (cursor.getColumnCount() <= 0) {
                Map<String, TableInfo.Column> emptyMap = MapsKt.emptyMap();
                CloseableKt.closeFinally(query, (Throwable) null);
                return emptyMap;
            }
            int nameIndex = cursor.getColumnIndex(str2);
            int typeIndex = cursor.getColumnIndex(str);
            int notNullIndex = cursor.getColumnIndex("notnull");
            int pkIndex = cursor.getColumnIndex("pk");
            int defaultValueIndex = cursor.getColumnIndex("dflt_value");
            Map createMapBuilder = MapsKt.createMapBuilder();
            Map $this$readColumns_u24lambda_u246_u24lambda_u245 = createMapBuilder;
            while (cursor.moveToNext()) {
                String name = cursor.getString(nameIndex);
                String type = cursor.getString(typeIndex);
                boolean notNull = cursor.getInt(notNullIndex) != 0;
                int primaryKeyPosition = cursor.getInt(pkIndex);
                String defaultValue = cursor.getString(defaultValueIndex);
                String name2 = name;
                Intrinsics.checkNotNullExpressionValue(name2, str2);
                String str3 = str2;
                String type2 = type;
                Intrinsics.checkNotNullExpressionValue(type2, str);
                String type3 = type2;
                Map $this$readColumns_u24lambda_u246_u24lambda_u2452 = $this$readColumns_u24lambda_u246_u24lambda_u245;
                $this$readColumns_u24lambda_u246_u24lambda_u2452.put(name2, new TableInfo.Column(name2, type3, notNull, primaryKeyPosition, defaultValue, 2));
                $this$readColumns_u24lambda_u246_u24lambda_u245 = $this$readColumns_u24lambda_u246_u24lambda_u2452;
                str = str;
                str2 = str3;
            }
            Map<String, TableInfo.Column> build = MapsKt.build(createMapBuilder);
            CloseableKt.closeFinally(query, (Throwable) null);
            return build;
        } catch (Throwable th2) {
            CloseableKt.closeFinally(query, th);
            throw th2;
        }
    }

    private static final Set<TableInfo.Index> readIndices(SupportSQLiteDatabase database, String tableName) {
        Throwable th;
        SupportSQLiteDatabase supportSQLiteDatabase = database;
        Cursor $this$useCursor$iv = supportSQLiteDatabase.query("PRAGMA index_list(`" + tableName + "`)");
        Closeable closeable = $this$useCursor$iv;
        try {
            Cursor cursor = (Cursor) closeable;
            int nameColumnIndex = cursor.getColumnIndex("name");
            int originColumnIndex = cursor.getColumnIndex("origin");
            int uniqueIndex = cursor.getColumnIndex("unique");
            if (nameColumnIndex == -1 || originColumnIndex == -1) {
            } else if (uniqueIndex == -1) {
                Cursor cursor2 = $this$useCursor$iv;
            } else {
                Set createSetBuilder = SetsKt.createSetBuilder();
                Set $this$readIndices_u24lambda_u248_u24lambda_u247 = createSetBuilder;
                while (cursor.moveToNext()) {
                    if (Intrinsics.areEqual((Object) "c", (Object) cursor.getString(originColumnIndex))) {
                        String name = cursor.getString(nameColumnIndex);
                        Cursor $this$useCursor$iv2 = $this$useCursor$iv;
                        try {
                            boolean unique = true;
                            if (cursor.getInt(uniqueIndex) != 1) {
                                unique = false;
                            }
                            Intrinsics.checkNotNullExpressionValue(name, "name");
                            TableInfo.Index index = readIndex(supportSQLiteDatabase, name, unique);
                            if (index == null) {
                                CloseableKt.closeFinally(closeable, (Throwable) null);
                                return null;
                            }
                            $this$readIndices_u24lambda_u248_u24lambda_u247.add(index);
                            String str = tableName;
                            $this$useCursor$iv = $this$useCursor$iv2;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(closeable, th);
                                throw th3;
                            }
                        }
                    }
                }
                Set<TableInfo.Index> build = SetsKt.build(createSetBuilder);
                CloseableKt.closeFinally(closeable, (Throwable) null);
                return build;
            }
            CloseableKt.closeFinally(closeable, (Throwable) null);
            return null;
        } catch (Throwable th4) {
            Cursor cursor3 = $this$useCursor$iv;
            th = th4;
            throw th;
        }
    }

    private static final TableInfo.Index readIndex(SupportSQLiteDatabase database, String name, boolean unique) {
        Throwable th;
        String str;
        String str2 = name;
        Cursor $this$useCursor$iv = database.query("PRAGMA index_xinfo(`" + str2 + "`)");
        Closeable closeable = $this$useCursor$iv;
        try {
            Cursor cursor = (Cursor) closeable;
            int seqnoColumnIndex = cursor.getColumnIndex("seqno");
            int cidColumnIndex = cursor.getColumnIndex("cid");
            int nameColumnIndex = cursor.getColumnIndex("name");
            int descColumnIndex = cursor.getColumnIndex("desc");
            if (seqnoColumnIndex == -1) {
                boolean z = unique;
                Cursor cursor2 = cursor;
                Cursor cursor3 = $this$useCursor$iv;
            } else if (cidColumnIndex == -1) {
                boolean z2 = unique;
                Cursor cursor4 = cursor;
                Cursor cursor5 = $this$useCursor$iv;
            } else if (nameColumnIndex == -1) {
                boolean z3 = unique;
                Cursor cursor6 = cursor;
                Cursor cursor7 = $this$useCursor$iv;
            } else if (descColumnIndex == -1) {
                boolean z4 = unique;
                Cursor cursor8 = cursor;
                Cursor cursor9 = $this$useCursor$iv;
            } else {
                TreeMap columnsMap = new TreeMap();
                TreeMap ordersMap = new TreeMap();
                while (cursor.moveToNext()) {
                    try {
                        if (cursor.getInt(cidColumnIndex) >= 0) {
                            int seq = cursor.getInt(seqnoColumnIndex);
                            String columnName = cursor.getString(nameColumnIndex);
                            if (cursor.getInt(descColumnIndex) > 0) {
                                str = "DESC";
                            } else {
                                str = "ASC";
                            }
                            String order = str;
                            Integer valueOf = Integer.valueOf(seq);
                            Cursor cursor10 = cursor;
                            Map map = columnsMap;
                            Cursor $this$useCursor$iv2 = $this$useCursor$iv;
                            String columnName2 = columnName;
                            Intrinsics.checkNotNullExpressionValue(columnName2, "columnName");
                            map.put(valueOf, columnName2);
                            ordersMap.put(Integer.valueOf(seq), order);
                            SupportSQLiteDatabase supportSQLiteDatabase = database;
                            cursor = cursor10;
                            $this$useCursor$iv = $this$useCursor$iv2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        boolean z5 = unique;
                        th = th;
                        throw th;
                    }
                }
                Cursor cursor11 = cursor;
                Cursor cursor12 = $this$useCursor$iv;
                Collection values = columnsMap.values();
                Intrinsics.checkNotNullExpressionValue(values, "columnsMap.values");
                List columns = CollectionsKt.toList(values);
                Collection values2 = ordersMap.values();
                Intrinsics.checkNotNullExpressionValue(values2, "ordersMap.values");
                try {
                    TableInfo.Index index = new TableInfo.Index(str2, unique, columns, CollectionsKt.toList(values2));
                    CloseableKt.closeFinally(closeable, (Throwable) null);
                    return index;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            }
            CloseableKt.closeFinally(closeable, (Throwable) null);
            return null;
        } catch (Throwable th4) {
            th = th4;
            boolean z6 = unique;
            Cursor cursor13 = $this$useCursor$iv;
            th = th;
            throw th;
        }
    }
}
