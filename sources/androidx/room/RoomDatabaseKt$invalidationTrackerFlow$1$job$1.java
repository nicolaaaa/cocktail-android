package androidx.room;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$job$1", f = "RoomDatabaseExt.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: RoomDatabaseExt.kt */
final class RoomDatabaseKt$invalidationTrackerFlow$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProducerScope<Set<String>> $$this$callbackFlow;
    final /* synthetic */ boolean $emitInitialState;
    final /* synthetic */ AtomicBoolean $ignoreInvalidation;
    final /* synthetic */ RoomDatabaseKt$invalidationTrackerFlow$1$observer$1 $observer;
    final /* synthetic */ String[] $tables;
    final /* synthetic */ RoomDatabase $this_invalidationTrackerFlow;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RoomDatabaseKt$invalidationTrackerFlow$1$job$1(RoomDatabase roomDatabase, RoomDatabaseKt$invalidationTrackerFlow$1$observer$1 roomDatabaseKt$invalidationTrackerFlow$1$observer$1, boolean z, ProducerScope<? super Set<String>> producerScope, String[] strArr, AtomicBoolean atomicBoolean, Continuation<? super RoomDatabaseKt$invalidationTrackerFlow$1$job$1> continuation) {
        super(2, continuation);
        this.$this_invalidationTrackerFlow = roomDatabase;
        this.$observer = roomDatabaseKt$invalidationTrackerFlow$1$observer$1;
        this.$emitInitialState = z;
        this.$$this$callbackFlow = producerScope;
        this.$tables = strArr;
        this.$ignoreInvalidation = atomicBoolean;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RoomDatabaseKt$invalidationTrackerFlow$1$job$1(this.$this_invalidationTrackerFlow, this.$observer, this.$emitInitialState, this.$$this$callbackFlow, this.$tables, this.$ignoreInvalidation, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RoomDatabaseKt$invalidationTrackerFlow$1$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0052, code lost:
        throw new kotlin.KotlinNothingValueException();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            switch(r1) {
                case 0: goto L_0x0018;
                case 1: goto L_0x0011;
                default: goto L_0x0009;
            }
        L_0x0009:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0011:
            r0 = r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch:{ all -> 0x0016 }
            goto L_0x004d
        L_0x0016:
            r1 = move-exception
            goto L_0x0057
        L_0x0018:
            kotlin.ResultKt.throwOnFailure(r6)
            r1 = r5
            androidx.room.RoomDatabase r2 = r1.$this_invalidationTrackerFlow
            androidx.room.InvalidationTracker r2 = r2.getInvalidationTracker()
            androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$observer$1 r3 = r1.$observer
            androidx.room.InvalidationTracker$Observer r3 = (androidx.room.InvalidationTracker.Observer) r3
            r2.addObserver(r3)
            boolean r2 = r1.$emitInitialState     // Catch:{ all -> 0x0053 }
            if (r2 == 0) goto L_0x0039
            kotlinx.coroutines.channels.ProducerScope<java.util.Set<java.lang.String>> r2 = r1.$$this$callbackFlow     // Catch:{ all -> 0x0053 }
            java.lang.String[] r3 = r1.$tables     // Catch:{ all -> 0x0053 }
            java.util.Set r3 = kotlin.collections.ArraysKt.toSet((T[]) r3)     // Catch:{ all -> 0x0053 }
            r2.m287trySendJP2dKIU(r3)     // Catch:{ all -> 0x0053 }
        L_0x0039:
            java.util.concurrent.atomic.AtomicBoolean r2 = r1.$ignoreInvalidation     // Catch:{ all -> 0x0053 }
            r3 = 0
            r2.set(r3)     // Catch:{ all -> 0x0053 }
            r2 = r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2     // Catch:{ all -> 0x0053 }
            r3 = 1
            r1.label = r3     // Catch:{ all -> 0x0053 }
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.awaitCancellation(r2)     // Catch:{ all -> 0x0053 }
            if (r2 != r0) goto L_0x004c
            return r0
        L_0x004c:
            r0 = r1
        L_0x004d:
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException     // Catch:{ all -> 0x0016 }
            r1.<init>()     // Catch:{ all -> 0x0016 }
            throw r1     // Catch:{ all -> 0x0016 }
        L_0x0053:
            r0 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L_0x0057:
            androidx.room.RoomDatabase r2 = r0.$this_invalidationTrackerFlow
            androidx.room.InvalidationTracker r2 = r2.getInvalidationTracker()
            androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$observer$1 r3 = r0.$observer
            androidx.room.InvalidationTracker$Observer r3 = (androidx.room.InvalidationTracker.Observer) r3
            r2.removeObserver(r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
