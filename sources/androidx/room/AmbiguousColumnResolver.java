package androidx.room;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u001b\u001c\u001dB\u0007\b\u0002¢\u0006\u0002\u0010\u0002JV\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00070\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u0007\u0012\u0004\u0012\u00020\u00040\rH\u0002JO\u0010\u000e\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112$\u0010\u0013\u001a \u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0007\u0012\u0004\u0012\u00020\u00040\u0014H\u0002¢\u0006\u0002\u0010\u0015J5\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0011H\u0007¢\u0006\u0002\u0010\u001a¨\u0006\u001e"}, d2 = {"Landroidx/room/AmbiguousColumnResolver;", "", "()V", "dfs", "", "T", "content", "", "current", "", "depth", "", "block", "Lkotlin/Function1;", "rabinKarpSearch", "Landroidx/room/AmbiguousColumnResolver$ResultColumn;", "pattern", "", "", "onHashMatch", "Lkotlin/Function3;", "(Ljava/util/List;[Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "resolve", "", "resultColumns", "mappings", "([Ljava/lang/String;[[Ljava/lang/String;)[[I", "Match", "ResultColumn", "Solution", "room-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: AmbiguousColumnResolver.kt */
public final class AmbiguousColumnResolver {
    public static final AmbiguousColumnResolver INSTANCE = new AmbiguousColumnResolver();

    private AmbiguousColumnResolver() {
    }

    @JvmStatic
    public static final int[][] resolve(String[] resultColumns, String[][] mappings) {
        boolean z;
        List usefulResultColumns;
        Set requestedColumns;
        List usefulResultColumns2;
        List usefulResultColumns3;
        String str;
        String[] strArr = resultColumns;
        String[][] strArr2 = mappings;
        Intrinsics.checkNotNullParameter(strArr, "resultColumns");
        Intrinsics.checkNotNullParameter(strArr2, "mappings");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String column = strArr[i];
            if (column.charAt(0) == '`' && column.charAt(column.length() - 1) == '`') {
                str = column.substring(1, column.length() - 1);
                Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                str = column;
            }
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            strArr[i] = lowerCase;
        }
        int length2 = ((Object[]) strArr2).length;
        for (int i2 = 0; i2 < length2; i2++) {
            int length3 = strArr2[i2].length;
            for (int j = 0; j < length3; j++) {
                String[] strArr3 = strArr2[i2];
                String str2 = strArr2[i2][j];
                Locale locale2 = Locale.US;
                Intrinsics.checkNotNullExpressionValue(locale2, "US");
                String lowerCase2 = str2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                strArr3[j] = lowerCase2;
            }
        }
        Set createSetBuilder = SetsKt.createSetBuilder();
        Set $this$resolve_u24lambda_u241 = createSetBuilder;
        for (Object element$iv : (Object[]) strArr2) {
            CollectionsKt.addAll($this$resolve_u24lambda_u241, (T[]) (String[]) element$iv);
        }
        Set requestedColumns2 = SetsKt.build(createSetBuilder);
        List createListBuilder = CollectionsKt.createListBuilder();
        List $this$resolve_u24lambda_u243 = createListBuilder;
        String[] strArr4 = resultColumns;
        int index$iv = 0;
        int length4 = strArr4.length;
        int i3 = 0;
        while (i3 < length4) {
            int index$iv2 = index$iv + 1;
            String columnName = strArr4[i3];
            if (requestedColumns2.contains(columnName)) {
                $this$resolve_u24lambda_u243.add(new ResultColumn(columnName, index$iv));
            }
            i3++;
            index$iv = index$iv2;
        }
        List<ResultColumn> $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246 = CollectionsKt.build(createListBuilder);
        int length5 = ((Object[]) strArr2).length;
        ArrayList arrayList = new ArrayList(length5);
        for (int i4 = 0; i4 < length5; i4++) {
            int i5 = i4;
            arrayList.add(new ArrayList());
        }
        List mappingMatches = arrayList;
        Object[] $this$forEachIndexed$iv = (Object[]) strArr2;
        int index$iv3 = 0;
        int length6 = $this$forEachIndexed$iv.length;
        int i6 = 0;
        while (i6 < length6) {
            int index$iv4 = index$iv3 + 1;
            String[] mapping = (String[]) $this$forEachIndexed$iv[i6];
            INSTANCE.rabinKarpSearch($this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246, mapping, new AmbiguousColumnResolver$resolve$1$1(mapping, mappingMatches, index$iv3));
            if (((List) mappingMatches.get(index$iv3)).isEmpty()) {
                String[] strArr5 = mapping;
                Collection destination$iv$iv = new ArrayList(strArr5.length);
                String[] strArr6 = strArr5;
                requestedColumns = requestedColumns2;
                int length7 = strArr6.length;
                String[] strArr7 = strArr6;
                int i7 = 0;
                while (i7 < length7) {
                    String mappingColumnName = strArr7[i7];
                    List createListBuilder2 = CollectionsKt.createListBuilder();
                    List $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u2462 = createListBuilder2;
                    for (ResultColumn resultColumn : $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246) {
                        int i8 = i7;
                        int i9 = length7;
                        String mappingColumnName2 = mappingColumnName;
                        if (Intrinsics.areEqual((Object) mappingColumnName2, (Object) resultColumn.getName())) {
                            usefulResultColumns2 = $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246;
                            usefulResultColumns3 = $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u2462;
                            usefulResultColumns3.add(Integer.valueOf(resultColumn.getIndex()));
                        } else {
                            usefulResultColumns2 = $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246;
                            usefulResultColumns3 = $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u2462;
                        }
                        $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u2462 = usefulResultColumns3;
                        $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246 = usefulResultColumns2;
                        i7 = i8;
                        mappingColumnName = mappingColumnName2;
                        length7 = i9;
                    }
                    int i10 = i7;
                    int i11 = length7;
                    String mappingColumnName3 = mappingColumnName;
                    List usefulResultColumns4 = $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246;
                    List usefulResultColumns5 = $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u2462;
                    List it = CollectionsKt.build(createListBuilder2);
                    if (!it.isEmpty()) {
                        destination$iv$iv.add(it);
                        i7 = i10 + 1;
                        $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246 = usefulResultColumns4;
                        length7 = i11;
                    } else {
                        throw new IllegalStateException(("Column " + mappingColumnName3 + " not found in result").toString());
                    }
                }
                usefulResultColumns = $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246;
                dfs$default(INSTANCE, (List) destination$iv$iv, (List) null, 0, new AmbiguousColumnResolver$resolve$1$2(mappingMatches, index$iv3), 6, (Object) null);
            } else {
                requestedColumns = requestedColumns2;
                usefulResultColumns = $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246;
            }
            i6++;
            String[] strArr8 = resultColumns;
            String[][] strArr9 = mappings;
            index$iv3 = index$iv4;
            requestedColumns2 = requestedColumns;
            $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246 = usefulResultColumns;
        }
        List list = $this$resolve_u24lambda_u2410_u24lambda_u249_u24lambda_u246;
        Iterable $this$all$iv = mappingMatches;
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            Iterator it2 = $this$all$iv.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((List) it2.next()).isEmpty()) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            Ref.ObjectRef bestSolution = new Ref.ObjectRef();
            bestSolution.element = Solution.Companion.getNO_SOLUTION();
            dfs$default(INSTANCE, mappingMatches, (List) null, 0, new AmbiguousColumnResolver$resolve$4(bestSolution), 6, (Object) null);
            Iterable<Match> $this$map$iv = ((Solution) bestSolution.element).getMatches();
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Match it3 : $this$map$iv) {
                destination$iv$iv2.add(CollectionsKt.toIntArray(it3.getResultIndices()));
            }
            return (int[][]) ((List) destination$iv$iv2).toArray(new int[0][]);
        }
        throw new IllegalStateException("Failed to find matches for all mappings".toString());
    }

    private final void rabinKarpSearch(List<ResultColumn> content, String[] pattern, Function3<? super Integer, ? super Integer, ? super List<ResultColumn>, Unit> onHashMatch) {
        int rollingHash = 0;
        int mappingHash = 0;
        for (String it : pattern) {
            mappingHash += it.hashCode();
        }
        int startIndex = 0;
        int endIndex = pattern.length;
        for (ResultColumn it2 : content.subList(0, endIndex)) {
            rollingHash += it2.getName().hashCode();
        }
        while (true) {
            if (mappingHash == rollingHash) {
                onHashMatch.invoke(Integer.valueOf(startIndex), Integer.valueOf(endIndex), content.subList(startIndex, endIndex));
            }
            startIndex++;
            endIndex++;
            if (endIndex <= content.size()) {
                rollingHash = (rollingHash - content.get(startIndex - 1).getName().hashCode()) + content.get(endIndex - 1).getName().hashCode();
            } else {
                return;
            }
        }
    }

    static /* synthetic */ void dfs$default(AmbiguousColumnResolver ambiguousColumnResolver, List list, List list2, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list2 = new ArrayList();
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        ambiguousColumnResolver.dfs(list, list2, i, function1);
    }

    private final <T> void dfs(List<? extends List<? extends T>> content, List<T> current, int depth, Function1<? super List<? extends T>, Unit> block) {
        if (depth == content.size()) {
            block.invoke(CollectionsKt.toList(current));
            return;
        }
        for (Object element$iv : (Iterable) content.get(depth)) {
            current.add(element$iv);
            INSTANCE.dfs(content, current, depth + 1, block);
            CollectionsKt.removeLast(current);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$ResultColumn;", "", "name", "", "index", "", "(Ljava/lang/String;I)V", "getIndex", "()I", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "room-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: AmbiguousColumnResolver.kt */
    private static final class ResultColumn {
        private final int index;
        private final String name;

        public static /* synthetic */ ResultColumn copy$default(ResultColumn resultColumn, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = resultColumn.name;
            }
            if ((i2 & 2) != 0) {
                i = resultColumn.index;
            }
            return resultColumn.copy(str, i);
        }

        public final String component1() {
            return this.name;
        }

        public final int component2() {
            return this.index;
        }

        public final ResultColumn copy(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "name");
            return new ResultColumn(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResultColumn)) {
                return false;
            }
            ResultColumn resultColumn = (ResultColumn) obj;
            return Intrinsics.areEqual((Object) this.name, (Object) resultColumn.name) && this.index == resultColumn.index;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + Integer.hashCode(this.index);
        }

        public String toString() {
            return "ResultColumn(name=" + this.name + ", index=" + this.index + ')';
        }

        public ResultColumn(String name2, int index2) {
            Intrinsics.checkNotNullParameter(name2, "name");
            this.name = name2;
            this.index = index2;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getName() {
            return this.name;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$Match;", "", "resultRange", "Lkotlin/ranges/IntRange;", "resultIndices", "", "", "(Lkotlin/ranges/IntRange;Ljava/util/List;)V", "getResultIndices", "()Ljava/util/List;", "getResultRange", "()Lkotlin/ranges/IntRange;", "room-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: AmbiguousColumnResolver.kt */
    private static final class Match {
        private final List<Integer> resultIndices;
        private final IntRange resultRange;

        public Match(IntRange resultRange2, List<Integer> resultIndices2) {
            Intrinsics.checkNotNullParameter(resultRange2, "resultRange");
            Intrinsics.checkNotNullParameter(resultIndices2, "resultIndices");
            this.resultRange = resultRange2;
            this.resultIndices = resultIndices2;
        }

        public final IntRange getResultRange() {
            return this.resultRange;
        }

        public final List<Integer> getResultIndices() {
            return this.resultIndices;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u0011\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0000H\u0002R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0011"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$Solution;", "", "matches", "", "Landroidx/room/AmbiguousColumnResolver$Match;", "coverageOffset", "", "overlaps", "(Ljava/util/List;II)V", "getCoverageOffset", "()I", "getMatches", "()Ljava/util/List;", "getOverlaps", "compareTo", "other", "Companion", "room-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: AmbiguousColumnResolver.kt */
    private static final class Solution implements Comparable<Solution> {
        public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
        /* access modifiers changed from: private */
        public static final Solution NO_SOLUTION = new Solution(CollectionsKt.emptyList(), Integer.MAX_VALUE, Integer.MAX_VALUE);
        private final int coverageOffset;
        private final List<Match> matches;
        private final int overlaps;

        public Solution(List<Match> matches2, int coverageOffset2, int overlaps2) {
            Intrinsics.checkNotNullParameter(matches2, "matches");
            this.matches = matches2;
            this.coverageOffset = coverageOffset2;
            this.overlaps = overlaps2;
        }

        public final List<Match> getMatches() {
            return this.matches;
        }

        public final int getCoverageOffset() {
            return this.coverageOffset;
        }

        public final int getOverlaps() {
            return this.overlaps;
        }

        public int compareTo(Solution other) {
            Intrinsics.checkNotNullParameter(other, "other");
            int overlapCmp = Intrinsics.compare(this.overlaps, other.overlaps);
            if (overlapCmp != 0) {
                return overlapCmp;
            }
            return Intrinsics.compare(this.coverageOffset, other.coverageOffset);
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/room/AmbiguousColumnResolver$Solution$Companion;", "", "()V", "NO_SOLUTION", "Landroidx/room/AmbiguousColumnResolver$Solution;", "getNO_SOLUTION", "()Landroidx/room/AmbiguousColumnResolver$Solution;", "build", "matches", "", "Landroidx/room/AmbiguousColumnResolver$Match;", "room-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* compiled from: AmbiguousColumnResolver.kt */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Solution getNO_SOLUTION() {
                return Solution.NO_SOLUTION;
            }

            public final Solution build(List<Match> matches) {
                int overlaps;
                boolean z;
                List<Match> $this$forEach$iv = matches;
                Intrinsics.checkNotNullParameter($this$forEach$iv, "matches");
                int coverageOffset = 0;
                for (Match it : $this$forEach$iv) {
                    coverageOffset += ((it.getResultRange().getLast() - it.getResultRange().getFirst()) + 1) - it.getResultIndices().size();
                }
                Iterator it2 = $this$forEach$iv.iterator();
                if (it2.hasNext()) {
                    int min = ((Match) it2.next()).getResultRange().getFirst();
                    while (it2.hasNext() != 0) {
                        int first = ((Match) it2.next()).getResultRange().getFirst();
                        if (min > first) {
                            min = first;
                        }
                    }
                    Iterator it3 = $this$forEach$iv.iterator();
                    if (it3.hasNext()) {
                        int max = ((Match) it3.next()).getResultRange().getLast();
                        while (it3.hasNext() != 0) {
                            int last = ((Match) it3.next()).getResultRange().getLast();
                            if (max < last) {
                                max = last;
                            }
                        }
                        Iterable $this$count$iv = new IntRange(min, max);
                        if (!($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
                            int count$iv = 0;
                            Iterator it4 = $this$count$iv.iterator();
                            while (it4.hasNext()) {
                                int i = ((IntIterator) it4).nextInt();
                                int count = 0;
                                Iterator it5 = $this$forEach$iv.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    if (((Match) it5.next()).getResultRange().contains(i)) {
                                        count++;
                                        continue;
                                    }
                                    if (count > 1) {
                                        z = true;
                                        break;
                                    }
                                }
                                if (z && (count$iv = count$iv + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                            overlaps = count$iv;
                        } else {
                            overlaps = 0;
                        }
                        return new Solution($this$forEach$iv, coverageOffset, overlaps);
                    }
                    throw new NoSuchElementException();
                }
                throw new NoSuchElementException();
            }
        }
    }
}
