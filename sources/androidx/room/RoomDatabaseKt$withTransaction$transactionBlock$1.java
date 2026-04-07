package androidx.room;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "androidx.room.RoomDatabaseKt$withTransaction$transactionBlock$1", f = "RoomDatabaseExt.kt", i = {0}, l = {62}, m = "invokeSuspend", n = {"transactionElement"}, s = {"L$0"})
/* compiled from: RoomDatabaseExt.kt */
final class RoomDatabaseKt$withTransaction$transactionBlock$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
    final /* synthetic */ Function1<Continuation<? super R>, Object> $block;
    final /* synthetic */ RoomDatabase $this_withTransaction;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RoomDatabaseKt$withTransaction$transactionBlock$1(RoomDatabase roomDatabase, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super RoomDatabaseKt$withTransaction$transactionBlock$1> continuation) {
        super(2, continuation);
        this.$this_withTransaction = roomDatabase;
        this.$block = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RoomDatabaseKt$withTransaction$transactionBlock$1 roomDatabaseKt$withTransaction$transactionBlock$1 = new RoomDatabaseKt$withTransaction$transactionBlock$1(this.$this_withTransaction, this.$block, continuation);
        roomDatabaseKt$withTransaction$transactionBlock$1.L$0 = obj;
        return roomDatabaseKt$withTransaction$transactionBlock$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super R> continuation) {
        return ((RoomDatabaseKt$withTransaction$transactionBlock$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARNING: type inference failed for: r3v4, types: [kotlin.coroutines.CoroutineContext$Element, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            switch(r1) {
                case 0: goto L_0x001f;
                case 1: goto L_0x0011;
                default: goto L_0x0009;
            }
        L_0x0009:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0011:
            r0 = r6
            java.lang.Object r1 = r0.L$0
            androidx.room.TransactionElement r1 = (androidx.room.TransactionElement) r1
            kotlin.ResultKt.throwOnFailure(r7)     // Catch:{ all -> 0x001d }
            r2 = r1
            r1 = r0
            r0 = r7
            goto L_0x0053
        L_0x001d:
            r2 = move-exception
            goto L_0x0071
        L_0x001f:
            kotlin.ResultKt.throwOnFailure(r7)
            r1 = r6
            java.lang.Object r2 = r1.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlin.coroutines.CoroutineContext r3 = r2.getCoroutineContext()
            androidx.room.TransactionElement$Key r4 = androidx.room.TransactionElement.Key
            kotlin.coroutines.CoroutineContext$Key r4 = (kotlin.coroutines.CoroutineContext.Key) r4
            kotlin.coroutines.CoroutineContext$Element r3 = r3.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r2 = r3
            androidx.room.TransactionElement r2 = (androidx.room.TransactionElement) r2
            r2.acquire()
            androidx.room.RoomDatabase r3 = r1.$this_withTransaction     // Catch:{ all -> 0x007e }
            r3.beginTransaction()     // Catch:{ all -> 0x007e }
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super R>, java.lang.Object> r3 = r1.$block     // Catch:{ all -> 0x006c }
            r1.L$0 = r2     // Catch:{ all -> 0x006c }
            r4 = 1
            r1.label = r4     // Catch:{ all -> 0x006c }
            java.lang.Object r3 = r3.invoke(r1)     // Catch:{ all -> 0x006c }
            if (r3 != r0) goto L_0x0051
            return r0
        L_0x0051:
            r0 = r7
            r7 = r3
        L_0x0053:
            androidx.room.RoomDatabase r3 = r1.$this_withTransaction     // Catch:{ all -> 0x0065 }
            r3.setTransactionSuccessful()     // Catch:{ all -> 0x0065 }
            androidx.room.RoomDatabase r3 = r1.$this_withTransaction     // Catch:{ all -> 0x0063 }
            r3.endTransaction()     // Catch:{ all -> 0x0063 }
            r2.release()
            return r7
        L_0x0063:
            r7 = move-exception
            goto L_0x0082
        L_0x0065:
            r7 = move-exception
            r5 = r2
            r2 = r7
            r7 = r0
            r0 = r1
            r1 = r5
            goto L_0x0071
        L_0x006c:
            r0 = move-exception
            r5 = r2
            r2 = r0
            r0 = r1
            r1 = r5
        L_0x0071:
            androidx.room.RoomDatabase r3 = r0.$this_withTransaction     // Catch:{ all -> 0x0077 }
            r3.endTransaction()     // Catch:{ all -> 0x0077 }
            throw r2     // Catch:{ all -> 0x0077 }
        L_0x0077:
            r2 = move-exception
            r5 = r0
            r0 = r7
            r7 = r2
            r2 = r1
            r1 = r5
            goto L_0x0082
        L_0x007e:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L_0x0082:
            r2.release()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabaseKt$withTransaction$transactionBlock$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
