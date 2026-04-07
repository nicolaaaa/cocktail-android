package androidx.room;

import androidx.room.AmbiguousColumnResolver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "startIndex", "", "endIndex", "resultColumnsSublist", "", "Landroidx/room/AmbiguousColumnResolver$ResultColumn;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* compiled from: AmbiguousColumnResolver.kt */
final class AmbiguousColumnResolver$resolve$1$1 extends Lambda implements Function3<Integer, Integer, List<? extends AmbiguousColumnResolver.ResultColumn>, Unit> {
    final /* synthetic */ String[] $mapping;
    final /* synthetic */ int $mappingIndex;
    final /* synthetic */ List<List<AmbiguousColumnResolver.Match>> $mappingMatches;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AmbiguousColumnResolver$resolve$1$1(String[] strArr, List<? extends List<AmbiguousColumnResolver.Match>> list, int i) {
        super(3);
        this.$mapping = strArr;
        this.$mappingMatches = list;
        this.$mappingIndex = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke(((Number) p1).intValue(), ((Number) p2).intValue(), (List<AmbiguousColumnResolver.ResultColumn>) (List) p3);
        return Unit.INSTANCE;
    }

    public final void invoke(int startIndex, int endIndex, List<AmbiguousColumnResolver.ResultColumn> resultColumnsSublist) {
        Object element$iv;
        List<AmbiguousColumnResolver.ResultColumn> $this$firstOrNull$iv = resultColumnsSublist;
        Intrinsics.checkNotNullParameter($this$firstOrNull$iv, "resultColumnsSublist");
        String[] strArr = this.$mapping;
        Collection destination$iv$iv = new ArrayList(strArr.length);
        String[] $this$mapTo$iv$iv = strArr;
        int length = $this$mapTo$iv$iv.length;
        int i = 0;
        while (i < length) {
            String mappingColumnName = $this$mapTo$iv$iv[i];
            Iterator it = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                if (Intrinsics.areEqual((Object) mappingColumnName, (Object) ((AmbiguousColumnResolver.ResultColumn) element$iv).component1())) {
                    break;
                }
                List<AmbiguousColumnResolver.ResultColumn> list = resultColumnsSublist;
            }
            AmbiguousColumnResolver.ResultColumn resultColumn = (AmbiguousColumnResolver.ResultColumn) element$iv;
            if (resultColumn != null) {
                destination$iv$iv.add(Integer.valueOf(resultColumn.getIndex()));
                i++;
                $this$firstOrNull$iv = resultColumnsSublist;
            } else {
                return;
            }
        }
        this.$mappingMatches.get(this.$mappingIndex).add(new AmbiguousColumnResolver.Match(new IntRange(startIndex, endIndex - 1), (List) destination$iv$iv));
    }
}
