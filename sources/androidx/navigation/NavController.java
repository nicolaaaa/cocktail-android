package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDeepLinkRequest;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 Ê\u00012\u00020\u0001:\u0006Ê\u0001Ë\u0001Ì\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J2\u0010q\u001a\u00020\u00172\u0006\u0010r\u001a\u0002052\b\u0010s\u001a\u0004\u0018\u00010_2\u0006\u0010\u0016\u001a\u00020\b2\u000e\b\u0002\u0010t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0010\u0010u\u001a\u00020\u00172\u0006\u0010v\u001a\u00020fH\u0016J\u0012\u0010w\u001a\u0002092\b\b\u0001\u0010x\u001a\u00020\u001eH\u0007J\u0010\u0010w\u001a\u0002092\u0006\u0010y\u001a\u00020\u001fH\u0007J\u0012\u0010z\u001a\u0002092\b\b\u0001\u0010x\u001a\u00020\u001eH\u0003J\u0010\u0010z\u001a\u0002092\u0006\u0010y\u001a\u00020\u001fH\u0003J\b\u0010{\u001a\u00020|H\u0016J\b\u0010}\u001a\u000209H\u0002J\u0010\u0010~\u001a\u00020\u00172\u0006\u0010\u001a\u000209H\u0017J7\u0010\u0001\u001a\u0002092\u0011\u0010\u0001\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\\0\u00072\u0007\u0010\u0001\u001a\u0002052\u0007\u0010\u0001\u001a\u0002092\u0007\u0010\u0001\u001a\u000209H\u0002J;\u0010\u0001\u001a\u0002092\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\t\u0010\u0001\u001a\u0004\u0018\u00010_2\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0002J\u0015\u0010\u0001\u001a\u0004\u0018\u0001052\b\b\u0001\u0010x\u001a\u00020\u001eH\u0007J\u0013\u0010\u0001\u001a\u0004\u0018\u0001052\u0006\u0010y\u001a\u00020\u001fH\u0007J\u0015\u0010\u0001\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0001\u001a\u00030\u0001H\u0002J\u0013\u0010\u0001\u001a\u00020\b2\b\b\u0001\u0010x\u001a\u00020\u001eH\u0016J\u000f\u0010\u0001\u001a\u00020\b2\u0006\u0010y\u001a\u00020\u001fJ\u0015\u0010\u0001\u001a\u00030\u00012\t\b\u0001\u0010\u0001\u001a\u00020\u001eH\u0016J\u0015\u0010\u0001\u001a\u0002092\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0017J \u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000f\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0019H\u0002J\u001c\u0010\u0001\u001a\u0002092\u0006\u0010r\u001a\u0002052\t\u0010\u0001\u001a\u0004\u0018\u00010_H\u0002J\u001b\u0010\u0001\u001a\u00020\u00172\u0007\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\bH\u0002J\u0013\u0010\u0001\u001a\u00020\u00172\b\u0010\u0001\u001a\u00030\u0001H\u0017J\u001f\u0010\u0001\u001a\u00020\u00172\b\u0010\u0001\u001a\u00030\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0017J+\u0010\u0001\u001a\u00020\u00172\b\u0010\u0001\u001a\u00030\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0017J\u0013\u0010\u0001\u001a\u00020\u00172\b\u0010\u0001\u001a\u00030 \u0001H\u0017J\u001f\u0010\u0001\u001a\u00020\u00172\b\u0010\u0001\u001a\u00030 \u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0017J+\u0010\u0001\u001a\u00020\u00172\b\u0010\u0001\u001a\u00030 \u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0017J4\u0010\u0001\u001a\u00020\u00172\u0006\u0010r\u001a\u0002052\t\u0010\u0001\u001a\u0004\u0018\u00010_2\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0003J\u0013\u0010\u0001\u001a\u00020\u00172\b\u0010¡\u0001\u001a\u00030¢\u0001H\u0017J\u001f\u0010\u0001\u001a\u00020\u00172\b\u0010¡\u0001\u001a\u00030¢\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0017J\u001d\u0010\u0001\u001a\u00020\u00172\b\u0010¡\u0001\u001a\u00030¢\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0017J\u0014\u0010\u0001\u001a\u00020\u00172\t\b\u0001\u0010£\u0001\u001a\u00020\u001eH\u0017J\u001f\u0010\u0001\u001a\u00020\u00172\t\b\u0001\u0010£\u0001\u001a\u00020\u001e2\t\u0010\u0001\u001a\u0004\u0018\u00010_H\u0017J+\u0010\u0001\u001a\u00020\u00172\t\b\u0001\u0010£\u0001\u001a\u00020\u001e2\t\u0010\u0001\u001a\u0004\u0018\u00010_2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0017J7\u0010\u0001\u001a\u00020\u00172\t\b\u0001\u0010£\u0001\u001a\u00020\u001e2\t\u0010\u0001\u001a\u0004\u0018\u00010_2\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0017J-\u0010\u0001\u001a\u00020\u00172\u0006\u0010y\u001a\u00020\u001f2\f\b\u0002\u0010\u0001\u001a\u0005\u0018\u00010\u00012\f\b\u0002\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0007J-\u0010\u0001\u001a\u00020\u00172\u0006\u0010y\u001a\u00020\u001f2\u001a\u0010¤\u0001\u001a\u0015\u0012\u0005\u0012\u00030¥\u0001\u0012\u0004\u0012\u00020\u00170\u0013¢\u0006\u0003\b¦\u0001H\u0007J\t\u0010§\u0001\u001a\u000209H\u0017J\u0014\u0010¨\u0001\u001a\u00020\u00172\t\u0010©\u0001\u001a\u0004\u0018\u00010_H\u0003J\t\u0010ª\u0001\u001a\u000209H\u0017J\u001c\u0010ª\u0001\u001a\u0002092\b\b\u0001\u0010x\u001a\u00020\u001e2\u0007\u0010\u0001\u001a\u000209H\u0017J%\u0010ª\u0001\u001a\u0002092\b\b\u0001\u0010x\u001a\u00020\u001e2\u0007\u0010\u0001\u001a\u0002092\u0007\u0010\u0001\u001a\u000209H\u0017J%\u0010ª\u0001\u001a\u0002092\u0006\u0010y\u001a\u00020\u001f2\u0007\u0010\u0001\u001a\u0002092\t\b\u0002\u0010\u0001\u001a\u000209H\u0007J'\u0010«\u0001\u001a\u00020\u00172\u0006\u0010j\u001a\u00020\b2\u000e\u0010¬\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170­\u0001H\u0000¢\u0006\u0003\b®\u0001J'\u0010¯\u0001\u001a\u0002092\b\b\u0001\u0010x\u001a\u00020\u001e2\u0007\u0010\u0001\u001a\u0002092\t\b\u0002\u0010\u0001\u001a\u000209H\u0003J#\u0010¯\u0001\u001a\u0002092\u0006\u0010y\u001a\u00020\u001f2\u0007\u0010\u0001\u001a\u0002092\u0007\u0010\u0001\u001a\u000209H\u0002J-\u0010°\u0001\u001a\u00020\u00172\u0006\u0010j\u001a\u00020\b2\t\b\u0002\u0010\u0001\u001a\u0002092\u000f\b\u0002\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020!0\u0019H\u0002J\u0015\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0003\b³\u0001J\u0011\u0010´\u0001\u001a\u00020\u00172\u0006\u0010v\u001a\u00020fH\u0016J\u0014\u0010µ\u0001\u001a\u00020\u00172\t\u0010¶\u0001\u001a\u0004\u0018\u00010_H\u0017J5\u0010·\u0001\u001a\u0002092\u0007\u0010¸\u0001\u001a\u00020\u001e2\t\u0010\u0001\u001a\u0004\u0018\u00010_2\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0002J\u0011\u0010·\u0001\u001a\u0002092\u0006\u0010y\u001a\u00020\u001fH\u0002J\u000b\u0010\u0001\u001a\u0004\u0018\u00010_H\u0017J\u001b\u0010C\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\f2\t\u0010©\u0001\u001a\u0004\u0018\u00010_H\u0017J\u0013\u0010C\u001a\u00020\u00172\t\b\u0001\u0010¹\u0001\u001a\u00020\u001eH\u0017J\u001e\u0010C\u001a\u00020\u00172\t\b\u0001\u0010¹\u0001\u001a\u00020\u001e2\t\u0010©\u0001\u001a\u0004\u0018\u00010_H\u0017J\u0012\u0010º\u0001\u001a\u00020\u00172\u0007\u0010»\u0001\u001a\u00020PH\u0017J\u0012\u0010¼\u0001\u001a\u00020\u00172\u0007\u0010½\u0001\u001a\u00020cH\u0017J\u0013\u0010¾\u0001\u001a\u00020\u00172\b\u0010¿\u0001\u001a\u00030À\u0001H\u0017J\t\u0010Á\u0001\u001a\u000209H\u0002J\t\u0010Â\u0001\u001a\u000209H\u0002J\u001a\u0010Ã\u0001\u001a\u0004\u0018\u00010\b2\u0007\u0010\u0001\u001a\u00020\bH\u0000¢\u0006\u0003\bÄ\u0001J\u000f\u0010Å\u0001\u001a\u00020\u0017H\u0000¢\u0006\u0003\bÆ\u0001J\t\u0010Ç\u0001\u001a\u00020\u0017H\u0002J\u0019\u0010\u0001\u001a\u0004\u0018\u000105*\u0002052\b\b\u0001\u0010x\u001a\u00020\u001eH\u0002Jb\u0010È\u0001\u001a\u00020\u0017*\n\u0012\u0006\b\u0001\u0012\u0002050\\2\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012$\b\u0002\u0010É\u0001\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0013H\u0002JL\u0010¯\u0001\u001a\u00020\u0017*\n\u0012\u0006\b\u0001\u0012\u0002050\\2\u0006\u0010j\u001a\u00020\b2\u0007\u0010\u0001\u001a\u0002092$\b\u0002\u0010É\u0001\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(j\u0012\u0004\u0012\u00020\u00170\u0013H\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R+\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0019X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001bX\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001dX\u0004¢\u0006\u0002\n\u0000R \u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00190\u001dX\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#X\u000e¢\u0006\u0004\n\u0002\u0010%R\u001a\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001dX\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\"\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070*8GX\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0016\u0010-\u001a\u0004\u0018\u00010\b8VX\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\b01¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u00104\u001a\u0004\u0018\u0001058VX\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u000e\u00108\u001a\u000209X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010:\u001a\u00020\u001e8BX\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u000e\u0010=\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u000209X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002090\u001dX\u0004¢\u0006\u0002\n\u0000R$\u0010@\u001a\u00020\f2\u0006\u0010@\u001a\u00020\f8W@WX\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010E\u001a\u00020F8@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0010\u0010K\u001a\u0004\u0018\u00010LX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020NX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010Q\u001a\u00020L8VX\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bR\u0010SR$\u0010V\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u000e8V@WX\u000e¢\u0006\f\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR&\u0010[\u001a\u001a\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002050\\\u0012\b\u0012\u00060]R\u00020\u00000\u001dX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010_X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020aX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010cX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020f0eX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020h0\u001dX\u0004¢\u0006\u0002\n\u0000R+\u0010i\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(j\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010k\u001a\u0004\u0018\u00010\b8VX\u0004¢\u0006\u0006\u001a\u0004\bl\u0010/R\u0010\u0010m\u001a\u0004\u0018\u00010nX\u000e¢\u0006\u0002\n\u0000R\u001d\u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070*¢\u0006\b\n\u0000\u001a\u0004\bp\u0010,¨\u0006Í\u0001"}, d2 = {"Landroidx/navigation/NavController;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "_currentBackStack", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Landroidx/navigation/NavBackStackEntry;", "_currentBackStackEntryFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_graph", "Landroidx/navigation/NavGraph;", "_navigatorProvider", "Landroidx/navigation/NavigatorProvider;", "_visibleEntries", "activity", "Landroid/app/Activity;", "addToBackStackHandler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "backStackEntry", "", "backQueue", "Lkotlin/collections/ArrayDeque;", "backStackEntriesToDispatch", "", "backStackMap", "", "", "", "backStackStates", "Landroidx/navigation/NavBackStackEntryState;", "backStackToRestore", "", "Landroid/os/Parcelable;", "[Landroid/os/Parcelable;", "childToParentEntries", "getContext", "()Landroid/content/Context;", "currentBackStack", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentBackStack", "()Lkotlinx/coroutines/flow/StateFlow;", "currentBackStackEntry", "getCurrentBackStackEntry", "()Landroidx/navigation/NavBackStackEntry;", "currentBackStackEntryFlow", "Lkotlinx/coroutines/flow/Flow;", "getCurrentBackStackEntryFlow", "()Lkotlinx/coroutines/flow/Flow;", "currentDestination", "Landroidx/navigation/NavDestination;", "getCurrentDestination", "()Landroidx/navigation/NavDestination;", "deepLinkHandled", "", "destinationCountOnBackStack", "getDestinationCountOnBackStack", "()I", "dispatchReentrantCount", "enableOnBackPressedCallback", "entrySavedState", "graph", "getGraph", "()Landroidx/navigation/NavGraph;", "setGraph", "(Landroidx/navigation/NavGraph;)V", "hostLifecycleState", "Landroidx/lifecycle/Lifecycle$State;", "getHostLifecycleState$navigation_runtime_release", "()Landroidx/lifecycle/Lifecycle$State;", "setHostLifecycleState$navigation_runtime_release", "(Landroidx/lifecycle/Lifecycle$State;)V", "inflater", "Landroidx/navigation/NavInflater;", "lifecycleObserver", "Landroidx/lifecycle/LifecycleObserver;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "navInflater", "getNavInflater", "()Landroidx/navigation/NavInflater;", "navInflater$delegate", "Lkotlin/Lazy;", "navigatorProvider", "getNavigatorProvider", "()Landroidx/navigation/NavigatorProvider;", "setNavigatorProvider", "(Landroidx/navigation/NavigatorProvider;)V", "navigatorState", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavController$NavControllerNavigatorState;", "navigatorStateToRestore", "Landroid/os/Bundle;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "onBackPressedDispatcher", "Landroidx/activity/OnBackPressedDispatcher;", "onDestinationChangedListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "parentToChildCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "popFromBackStackHandler", "popUpTo", "previousBackStackEntry", "getPreviousBackStackEntry", "viewModel", "Landroidx/navigation/NavControllerViewModel;", "visibleEntries", "getVisibleEntries", "addEntryToBackStack", "node", "finalArgs", "restoredEntries", "addOnDestinationChangedListener", "listener", "clearBackStack", "destinationId", "route", "clearBackStackInternal", "createDeepLink", "Landroidx/navigation/NavDeepLinkBuilder;", "dispatchOnDestinationChanged", "enableOnBackPressed", "enabled", "executePopOperations", "popOperations", "foundDestination", "inclusive", "saveState", "executeRestoreState", "entries", "args", "navOptions", "Landroidx/navigation/NavOptions;", "navigatorExtras", "Landroidx/navigation/Navigator$Extras;", "findDestination", "findInvalidDestinationDisplayNameInDeepLink", "deepLink", "", "getBackStackEntry", "getViewModelStoreOwner", "Landroidx/lifecycle/ViewModelStoreOwner;", "navGraphId", "handleDeepLink", "intent", "Landroid/content/Intent;", "instantiateBackStack", "backStackState", "launchSingleTopInternal", "linkChildToParent", "child", "parent", "navigate", "Landroid/net/Uri;", "request", "Landroidx/navigation/NavDeepLinkRequest;", "directions", "Landroidx/navigation/NavDirections;", "resId", "builder", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "navigateUp", "onGraphCreated", "startDestinationArgs", "popBackStack", "popBackStackFromNavigator", "onComplete", "Lkotlin/Function0;", "popBackStackFromNavigator$navigation_runtime_release", "popBackStackInternal", "popEntryFromBackStack", "savedState", "populateVisibleEntries", "populateVisibleEntries$navigation_runtime_release", "removeOnDestinationChangedListener", "restoreState", "navState", "restoreStateInternal", "id", "graphResId", "setLifecycleOwner", "owner", "setOnBackPressedDispatcher", "dispatcher", "setViewModelStore", "viewModelStore", "Landroidx/lifecycle/ViewModelStore;", "tryRelaunchUpToExplicitStack", "tryRelaunchUpToGeneratedStack", "unlinkChildFromParent", "unlinkChildFromParent$navigation_runtime_release", "updateBackStackLifecycle", "updateBackStackLifecycle$navigation_runtime_release", "updateOnBackPressedCallbackEnabled", "navigateInternal", "handler", "Companion", "NavControllerNavigatorState", "OnDestinationChangedListener", "navigation-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: NavController.kt */
public class NavController {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String KEY_BACK_STACK = "android-support-nav:controller:backStack";
    private static final String KEY_BACK_STACK_DEST_IDS = "android-support-nav:controller:backStackDestIds";
    private static final String KEY_BACK_STACK_IDS = "android-support-nav:controller:backStackIds";
    private static final String KEY_BACK_STACK_STATES_IDS = "android-support-nav:controller:backStackStates";
    private static final String KEY_BACK_STACK_STATES_PREFIX = "android-support-nav:controller:backStackStates:";
    public static final String KEY_DEEP_LINK_ARGS = "android-support-nav:controller:deepLinkArgs";
    public static final String KEY_DEEP_LINK_EXTRAS = "android-support-nav:controller:deepLinkExtras";
    public static final String KEY_DEEP_LINK_HANDLED = "android-support-nav:controller:deepLinkHandled";
    public static final String KEY_DEEP_LINK_IDS = "android-support-nav:controller:deepLinkIds";
    public static final String KEY_DEEP_LINK_INTENT = "android-support-nav:controller:deepLinkIntent";
    private static final String KEY_NAVIGATOR_STATE = "android-support-nav:controller:navigatorState";
    private static final String KEY_NAVIGATOR_STATE_NAMES = "android-support-nav:controller:navigatorState:names";
    private static final String TAG = "NavController";
    /* access modifiers changed from: private */
    public static boolean deepLinkSaveState = true;
    /* access modifiers changed from: private */
    public final MutableStateFlow<List<NavBackStackEntry>> _currentBackStack;
    private final MutableSharedFlow<NavBackStackEntry> _currentBackStackEntryFlow;
    private NavGraph _graph;
    /* access modifiers changed from: private */
    public NavigatorProvider _navigatorProvider;
    /* access modifiers changed from: private */
    public final MutableStateFlow<List<NavBackStackEntry>> _visibleEntries;
    private Activity activity;
    /* access modifiers changed from: private */
    public Function1<? super NavBackStackEntry, Unit> addToBackStackHandler;
    /* access modifiers changed from: private */
    public final ArrayDeque<NavBackStackEntry> backQueue;
    private final List<NavBackStackEntry> backStackEntriesToDispatch;
    /* access modifiers changed from: private */
    public final Map<Integer, String> backStackMap;
    private final Map<String, ArrayDeque<NavBackStackEntryState>> backStackStates;
    private Parcelable[] backStackToRestore;
    private final Map<NavBackStackEntry, NavBackStackEntry> childToParentEntries;
    private final Context context;
    private final StateFlow<List<NavBackStackEntry>> currentBackStack;
    private final Flow<NavBackStackEntry> currentBackStackEntryFlow;
    private boolean deepLinkHandled;
    private int dispatchReentrantCount;
    private boolean enableOnBackPressedCallback;
    /* access modifiers changed from: private */
    public final Map<NavBackStackEntry, Boolean> entrySavedState;
    private Lifecycle.State hostLifecycleState;
    /* access modifiers changed from: private */
    public NavInflater inflater;
    private final LifecycleObserver lifecycleObserver;
    private LifecycleOwner lifecycleOwner;
    private final Lazy navInflater$delegate;
    /* access modifiers changed from: private */
    public final Map<Navigator<? extends NavDestination>, NavControllerNavigatorState> navigatorState;
    private Bundle navigatorStateToRestore;
    private final OnBackPressedCallback onBackPressedCallback;
    private OnBackPressedDispatcher onBackPressedDispatcher;
    private final CopyOnWriteArrayList<OnDestinationChangedListener> onDestinationChangedListeners;
    private final Map<NavBackStackEntry, AtomicInteger> parentToChildCount;
    /* access modifiers changed from: private */
    public Function1<? super NavBackStackEntry, Unit> popFromBackStackHandler;
    /* access modifiers changed from: private */
    public NavControllerViewModel viewModel;
    private final StateFlow<List<NavBackStackEntry>> visibleEntries;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0001\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/navigation/NavController$OnDestinationChangedListener;", "", "onDestinationChanged", "", "controller", "Landroidx/navigation/NavController;", "destination", "Landroidx/navigation/NavDestination;", "arguments", "Landroid/os/Bundle;", "navigation-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: NavController.kt */
    public interface OnDestinationChangedListener {
        void onDestinationChanged(NavController navController, NavDestination navDestination, Bundle bundle);
    }

    @JvmStatic
    @NavDeepLinkSaveStateControl
    public static final void enableDeepLinkSaveState(boolean z) {
        Companion.enableDeepLinkSaveState(z);
    }

    public final void navigate(String str) {
        Intrinsics.checkNotNullParameter(str, "route");
        navigate$default(this, str, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
    }

    public final void navigate(String str, NavOptions navOptions) {
        Intrinsics.checkNotNullParameter(str, "route");
        navigate$default(this, str, navOptions, (Navigator.Extras) null, 4, (Object) null);
    }

    public final boolean popBackStack(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "route");
        return popBackStack$default(this, str, z, false, 4, (Object) null);
    }

    public NavController(Context context2) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(context2, "context");
        this.context = context2;
        Iterator it = SequencesKt.generateSequence(this.context, NavController$activity$1.INSTANCE).iterator();
        while (true) {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            if (((Context) element$iv) instanceof Activity) {
                break;
            }
        }
        this.activity = (Activity) element$iv;
        this.backQueue = new ArrayDeque<>();
        this._currentBackStack = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.currentBackStack = FlowKt.asStateFlow(this._currentBackStack);
        this._visibleEntries = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.visibleEntries = FlowKt.asStateFlow(this._visibleEntries);
        this.childToParentEntries = new LinkedHashMap();
        this.parentToChildCount = new LinkedHashMap();
        this.backStackMap = new LinkedHashMap();
        this.backStackStates = new LinkedHashMap();
        this.onDestinationChangedListeners = new CopyOnWriteArrayList<>();
        this.hostLifecycleState = Lifecycle.State.INITIALIZED;
        this.lifecycleObserver = new NavController$$ExternalSyntheticLambda0(this);
        this.onBackPressedCallback = new NavController$onBackPressedCallback$1(this);
        this.enableOnBackPressedCallback = true;
        this._navigatorProvider = new NavigatorProvider();
        this.navigatorState = new LinkedHashMap();
        this.entrySavedState = new LinkedHashMap();
        this._navigatorProvider.addNavigator(new NavGraphNavigator(this._navigatorProvider));
        this._navigatorProvider.addNavigator(new ActivityNavigator(this.context));
        this.backStackEntriesToDispatch = new ArrayList();
        this.navInflater$delegate = LazyKt.lazy(new NavController$navInflater$2(this));
        this._currentBackStackEntryFlow = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, (Object) null);
        this.currentBackStackEntryFlow = FlowKt.asSharedFlow(this._currentBackStackEntryFlow);
    }

    public final Context getContext() {
        return this.context;
    }

    public NavGraph getGraph() {
        if (this._graph != null) {
            NavGraph navGraph = this._graph;
            Intrinsics.checkNotNull(navGraph, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            return navGraph;
        }
        throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
    }

    public void setGraph(NavGraph graph) {
        Intrinsics.checkNotNullParameter(graph, "graph");
        setGraph(graph, (Bundle) null);
    }

    public final StateFlow<List<NavBackStackEntry>> getCurrentBackStack() {
        return this.currentBackStack;
    }

    public final StateFlow<List<NavBackStackEntry>> getVisibleEntries() {
        return this.visibleEntries;
    }

    private final void linkChildToParent(NavBackStackEntry child, NavBackStackEntry parent) {
        this.childToParentEntries.put(child, parent);
        if (this.parentToChildCount.get(parent) == null) {
            this.parentToChildCount.put(parent, new AtomicInteger(0));
        }
        AtomicInteger atomicInteger = this.parentToChildCount.get(parent);
        Intrinsics.checkNotNull(atomicInteger);
        atomicInteger.incrementAndGet();
    }

    public final NavBackStackEntry unlinkChildFromParent$navigation_runtime_release(NavBackStackEntry child) {
        Intrinsics.checkNotNullParameter(child, "child");
        NavBackStackEntry parent = this.childToParentEntries.remove(child);
        Integer count = null;
        if (parent == null) {
            return null;
        }
        AtomicInteger atomicInteger = this.parentToChildCount.get(parent);
        if (atomicInteger != null) {
            count = Integer.valueOf(atomicInteger.decrementAndGet());
        }
        if (count != null && count.intValue() == 0) {
            NavControllerNavigatorState navControllerNavigatorState = this.navigatorState.get(this._navigatorProvider.getNavigator(parent.getDestination().getNavigatorName()));
            if (navControllerNavigatorState != null) {
                navControllerNavigatorState.markTransitionComplete(parent);
            }
            this.parentToChildCount.remove(parent);
        }
        return parent;
    }

    public final void setHostLifecycleState$navigation_runtime_release(Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.hostLifecycleState = state;
    }

    public final Lifecycle.State getHostLifecycleState$navigation_runtime_release() {
        if (this.lifecycleOwner == null) {
            return Lifecycle.State.CREATED;
        }
        return this.hostLifecycleState;
    }

    /* access modifiers changed from: private */
    public static final void lifecycleObserver$lambda$2(NavController this$0, LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(lifecycleOwner2, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        this$0.hostLifecycleState = event.getTargetState();
        if (this$0._graph != null) {
            Iterator it = this$0.backQueue.iterator();
            while (it.hasNext()) {
                ((NavBackStackEntry) it.next()).handleLifecycleEvent(event);
            }
        }
    }

    public NavigatorProvider getNavigatorProvider() {
        return this._navigatorProvider;
    }

    public void setNavigatorProvider(NavigatorProvider navigatorProvider) {
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        if (this.backQueue.isEmpty()) {
            this._navigatorProvider = navigatorProvider;
            return;
        }
        throw new IllegalStateException("NavigatorProvider must be set before setGraph call".toString());
    }

    static /* synthetic */ void navigateInternal$default(NavController navController, Navigator navigator, List list, NavOptions navOptions, Navigator.Extras extras, Function1 function1, int i, Object obj) {
        Function1 function12;
        if (obj == null) {
            if ((i & 8) != 0) {
                function12 = NavController$navigateInternal$1.INSTANCE;
            } else {
                function12 = function1;
            }
            navController.navigateInternal(navigator, list, navOptions, extras, function12);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateInternal");
    }

    private final void navigateInternal(Navigator<? extends NavDestination> $this$navigateInternal, List<NavBackStackEntry> entries, NavOptions navOptions, Navigator.Extras navigatorExtras, Function1<? super NavBackStackEntry, Unit> handler) {
        this.addToBackStackHandler = handler;
        $this$navigateInternal.navigate(entries, navOptions, navigatorExtras);
        this.addToBackStackHandler = null;
    }

    static /* synthetic */ void popBackStackInternal$default(NavController navController, Navigator navigator, NavBackStackEntry navBackStackEntry, boolean z, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                function1 = NavController$popBackStackInternal$1.INSTANCE;
            }
            navController.popBackStackInternal(navigator, navBackStackEntry, z, function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
    }

    private final void popBackStackInternal(Navigator<? extends NavDestination> $this$popBackStackInternal, NavBackStackEntry popUpTo, boolean saveState, Function1<? super NavBackStackEntry, Unit> handler) {
        this.popFromBackStackHandler = handler;
        $this$popBackStackInternal.popBackStack(popUpTo, saveState);
        this.popFromBackStackHandler = null;
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0019\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, d2 = {"Landroidx/navigation/NavController$NavControllerNavigatorState;", "Landroidx/navigation/NavigatorState;", "navigator", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "(Landroidx/navigation/NavController;Landroidx/navigation/Navigator;)V", "getNavigator", "()Landroidx/navigation/Navigator;", "addInternal", "", "backStackEntry", "Landroidx/navigation/NavBackStackEntry;", "createBackStackEntry", "destination", "arguments", "Landroid/os/Bundle;", "markTransitionComplete", "entry", "pop", "popUpTo", "saveState", "", "popWithTransition", "prepareForTransition", "push", "navigation-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: NavController.kt */
    private final class NavControllerNavigatorState extends NavigatorState {
        private final Navigator<? extends NavDestination> navigator;
        final /* synthetic */ NavController this$0;

        public NavControllerNavigatorState(NavController this$02, Navigator<? extends NavDestination> navigator2) {
            Intrinsics.checkNotNullParameter(navigator2, "navigator");
            this.this$0 = this$02;
            this.navigator = navigator2;
        }

        public final Navigator<? extends NavDestination> getNavigator() {
            return this.navigator;
        }

        public void push(NavBackStackEntry backStackEntry) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            Navigator destinationNavigator = this.this$0._navigatorProvider.getNavigator(backStackEntry.getDestination().getNavigatorName());
            if (Intrinsics.areEqual((Object) destinationNavigator, (Object) this.navigator)) {
                Function1 handler = this.this$0.addToBackStackHandler;
                if (handler != null) {
                    handler.invoke(backStackEntry);
                    addInternal(backStackEntry);
                    return;
                }
                Log.i(NavController.TAG, "Ignoring add of destination " + backStackEntry.getDestination() + " outside of the call to navigate(). ");
                return;
            }
            Object obj = this.this$0.navigatorState.get(destinationNavigator);
            if (obj != null) {
                ((NavControllerNavigatorState) obj).push(backStackEntry);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.getDestination().getNavigatorName() + " should already be created").toString());
        }

        public final void addInternal(NavBackStackEntry backStackEntry) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            super.push(backStackEntry);
        }

        public NavBackStackEntry createBackStackEntry(NavDestination destination, Bundle arguments) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            return NavBackStackEntry.Companion.create$default(NavBackStackEntry.Companion, this.this$0.getContext(), destination, arguments, this.this$0.getHostLifecycleState$navigation_runtime_release(), this.this$0.viewModel, (String) null, (Bundle) null, 96, (Object) null);
        }

        public void pop(NavBackStackEntry popUpTo, boolean saveState) {
            Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
            Navigator destinationNavigator = this.this$0._navigatorProvider.getNavigator(popUpTo.getDestination().getNavigatorName());
            if (Intrinsics.areEqual((Object) destinationNavigator, (Object) this.navigator)) {
                Function1 handler = this.this$0.popFromBackStackHandler;
                if (handler != null) {
                    handler.invoke(popUpTo);
                    super.pop(popUpTo, saveState);
                    return;
                }
                this.this$0.popBackStackFromNavigator$navigation_runtime_release(popUpTo, new NavController$NavControllerNavigatorState$pop$1(this, popUpTo, saveState));
                return;
            }
            Object obj = this.this$0.navigatorState.get(destinationNavigator);
            Intrinsics.checkNotNull(obj);
            ((NavControllerNavigatorState) obj).pop(popUpTo, saveState);
        }

        public void popWithTransition(NavBackStackEntry popUpTo, boolean saveState) {
            Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
            super.popWithTransition(popUpTo, saveState);
            this.this$0.entrySavedState.put(popUpTo, Boolean.valueOf(saveState));
        }

        public void markTransitionComplete(NavBackStackEntry entry) {
            NavControllerViewModel access$getViewModel$p;
            Intrinsics.checkNotNullParameter(entry, "entry");
            boolean z = true;
            boolean savedState = Intrinsics.areEqual(this.this$0.entrySavedState.get(entry), (Object) true);
            super.markTransitionComplete(entry);
            this.this$0.entrySavedState.remove(entry);
            if (!this.this$0.backQueue.contains(entry)) {
                this.this$0.unlinkChildFromParent$navigation_runtime_release(entry);
                if (entry.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                    entry.setMaxLifecycle(Lifecycle.State.DESTROYED);
                }
                Iterable $this$none$iv = this.this$0.backQueue;
                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    Iterator it = $this$none$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual((Object) ((NavBackStackEntry) it.next()).getId(), (Object) entry.getId())) {
                                z = false;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (z && !savedState && (access$getViewModel$p = this.this$0.viewModel) != null) {
                    access$getViewModel$p.clear(entry.getId());
                }
                this.this$0.updateBackStackLifecycle$navigation_runtime_release();
                this.this$0._visibleEntries.tryEmit(this.this$0.populateVisibleEntries$navigation_runtime_release());
            } else if (!isNavigating()) {
                this.this$0.updateBackStackLifecycle$navigation_runtime_release();
                this.this$0._currentBackStack.tryEmit(CollectionsKt.toMutableList(this.this$0.backQueue));
                this.this$0._visibleEntries.tryEmit(this.this$0.populateVisibleEntries$navigation_runtime_release());
            }
        }

        public void prepareForTransition(NavBackStackEntry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            super.prepareForTransition(entry);
            if (this.this$0.backQueue.contains(entry)) {
                entry.setMaxLifecycle(Lifecycle.State.STARTED);
                return;
            }
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
    }

    public void addOnDestinationChangedListener(OnDestinationChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDestinationChangedListeners.add(listener);
        if (!this.backQueue.isEmpty()) {
            NavBackStackEntry backStackEntry = this.backQueue.last();
            listener.onDestinationChanged(this, backStackEntry.getDestination(), backStackEntry.getArguments());
        }
    }

    public void removeOnDestinationChangedListener(OnDestinationChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDestinationChangedListeners.remove(listener);
    }

    public boolean popBackStack() {
        if (this.backQueue.isEmpty()) {
            return false;
        }
        NavDestination currentDestination = getCurrentDestination();
        Intrinsics.checkNotNull(currentDestination);
        return popBackStack(currentDestination.getId(), true);
    }

    public boolean popBackStack(int destinationId, boolean inclusive) {
        return popBackStack(destinationId, inclusive, false);
    }

    public boolean popBackStack(int destinationId, boolean inclusive, boolean saveState) {
        return popBackStackInternal(destinationId, inclusive, saveState) && dispatchOnDestinationChanged();
    }

    public static /* synthetic */ boolean popBackStack$default(NavController navController, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z2 = false;
            }
            return navController.popBackStack(str, z, z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
    }

    public final boolean popBackStack(String route, boolean inclusive, boolean saveState) {
        Intrinsics.checkNotNullParameter(route, "route");
        return popBackStackInternal(route, inclusive, saveState) && dispatchOnDestinationChanged();
    }

    static /* synthetic */ boolean popBackStackInternal$default(NavController navController, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            return navController.popBackStackInternal(i, z, z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
    }

    private final boolean popBackStackInternal(int destinationId, boolean inclusive, boolean saveState) {
        if (this.backQueue.isEmpty()) {
            return false;
        }
        List popOperations = new ArrayList();
        Iterator iterator = CollectionsKt.reversed(this.backQueue).iterator();
        NavDestination foundDestination = null;
        while (true) {
            if (!iterator.hasNext()) {
                break;
            }
            NavDestination destination = ((NavBackStackEntry) iterator.next()).getDestination();
            Navigator navigator = this._navigatorProvider.getNavigator(destination.getNavigatorName());
            if (inclusive || destination.getId() != destinationId) {
                popOperations.add(navigator);
            }
            if (destination.getId() == destinationId) {
                foundDestination = destination;
                break;
            }
        }
        if (foundDestination != null) {
            return executePopOperations(popOperations, foundDestination, inclusive, saveState);
        }
        Log.i(TAG, "Ignoring popBackStack to destination " + NavDestination.Companion.getDisplayName(this.context, destinationId) + " as it was not found on the current back stack");
        return false;
    }

    private final boolean popBackStackInternal(String route, boolean inclusive, boolean saveState) {
        NavDestination foundDestination;
        Object element$iv;
        if (this.backQueue.isEmpty()) {
            return false;
        }
        List popOperations = new ArrayList();
        List $this$lastOrNull$iv = this.backQueue;
        ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
        while (true) {
            foundDestination = null;
            if (!iterator$iv.hasPrevious()) {
                element$iv = null;
                break;
            }
            element$iv = iterator$iv.previous();
            NavBackStackEntry entry = (NavBackStackEntry) element$iv;
            boolean hasRoute = entry.getDestination().hasRoute(route, entry.getArguments());
            if (inclusive || !hasRoute) {
                popOperations.add(this._navigatorProvider.getNavigator(entry.getDestination().getNavigatorName()));
                continue;
            }
            if (hasRoute) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) element$iv;
        if (navBackStackEntry != null) {
            foundDestination = navBackStackEntry.getDestination();
        }
        if (foundDestination != null) {
            return executePopOperations(popOperations, foundDestination, inclusive, saveState);
        }
        Log.i(TAG, "Ignoring popBackStack to route " + route + " as it was not found on the current back stack");
        return false;
    }

    private final boolean executePopOperations(List<? extends Navigator<?>> popOperations, NavDestination foundDestination, boolean inclusive, boolean saveState) {
        boolean z;
        Ref.BooleanRef popped = new Ref.BooleanRef();
        ArrayDeque savedState = new ArrayDeque();
        Iterator<? extends Navigator<?>> it = popOperations.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = saveState;
                break;
            }
            Ref.BooleanRef receivedPop = new Ref.BooleanRef();
            z = saveState;
            popBackStackInternal((Navigator) it.next(), this.backQueue.last(), z, new NavController$executePopOperations$1(receivedPop, popped, this, z, savedState));
            if (!receivedPop.element) {
                break;
            }
        }
        if (z) {
            if (!inclusive) {
                for (NavDestination destination : SequencesKt.takeWhile(SequencesKt.generateSequence(foundDestination, NavController$executePopOperations$2.INSTANCE), new NavController$executePopOperations$3(this))) {
                    Map<Integer, String> map = this.backStackMap;
                    Integer valueOf = Integer.valueOf(destination.getId());
                    NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) savedState.firstOrNull();
                    map.put(valueOf, navBackStackEntryState != null ? navBackStackEntryState.getId() : null);
                }
            } else {
                NavDestination navDestination = foundDestination;
            }
            if (!savedState.isEmpty()) {
                NavBackStackEntryState firstState = (NavBackStackEntryState) savedState.first();
                for (NavDestination destination2 : SequencesKt.takeWhile(SequencesKt.generateSequence(findDestination(firstState.getDestinationId()), NavController$executePopOperations$5.INSTANCE), new NavController$executePopOperations$6(this))) {
                    this.backStackMap.put(Integer.valueOf(destination2.getId()), firstState.getId());
                }
                this.backStackStates.put(firstState.getId(), savedState);
            }
        } else {
            NavDestination navDestination2 = foundDestination;
        }
        updateOnBackPressedCallbackEnabled();
        return popped.element;
    }

    public final void popBackStackFromNavigator$navigation_runtime_release(NavBackStackEntry popUpTo, Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        int popIndex = this.backQueue.indexOf(popUpTo);
        if (popIndex < 0) {
            Log.i(TAG, "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        if (popIndex + 1 != this.backQueue.size()) {
            popBackStackInternal(this.backQueue.get(popIndex + 1).getDestination().getId(), true, false);
        }
        popEntryFromBackStack$default(this, popUpTo, false, (ArrayDeque) null, 6, (Object) null);
        onComplete.invoke();
        updateOnBackPressedCallbackEnabled();
        dispatchOnDestinationChanged();
    }

    static /* synthetic */ void popEntryFromBackStack$default(NavController navController, NavBackStackEntry navBackStackEntry, boolean z, ArrayDeque arrayDeque, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                arrayDeque = new ArrayDeque();
            }
            navController.popEntryFromBackStack(navBackStackEntry, z, arrayDeque);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popEntryFromBackStack");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0036, code lost:
        r5 = (r5 = r2.getTransitionsInProgress()).getValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void popEntryFromBackStack(androidx.navigation.NavBackStackEntry r7, boolean r8, kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntryState> r9) {
        /*
            r6 = this;
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r0 = r6.backQueue
            java.lang.Object r0 = r0.last()
            androidx.navigation.NavBackStackEntry r0 = (androidx.navigation.NavBackStackEntry) r0
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r0, (java.lang.Object) r7)
            if (r1 == 0) goto L_0x0095
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r6.backQueue
            r1.removeLast()
            androidx.navigation.NavigatorProvider r1 = r6.getNavigatorProvider()
            androidx.navigation.NavDestination r2 = r0.getDestination()
            java.lang.String r2 = r2.getNavigatorName()
            androidx.navigation.Navigator r1 = r1.getNavigator((java.lang.String) r2)
            java.util.Map<androidx.navigation.Navigator<? extends androidx.navigation.NavDestination>, androidx.navigation.NavController$NavControllerNavigatorState> r2 = r6.navigatorState
            java.lang.Object r2 = r2.get(r1)
            androidx.navigation.NavController$NavControllerNavigatorState r2 = (androidx.navigation.NavController.NavControllerNavigatorState) r2
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0046
            kotlinx.coroutines.flow.StateFlow r5 = r2.getTransitionsInProgress()
            if (r5 == 0) goto L_0x0046
            java.lang.Object r5 = r5.getValue()
            java.util.Set r5 = (java.util.Set) r5
            if (r5 == 0) goto L_0x0046
            boolean r5 = r5.contains(r0)
            if (r5 != r3) goto L_0x0046
            r5 = r3
            goto L_0x0047
        L_0x0046:
            r5 = r4
        L_0x0047:
            if (r5 != 0) goto L_0x0054
            java.util.Map<androidx.navigation.NavBackStackEntry, java.util.concurrent.atomic.AtomicInteger> r5 = r6.parentToChildCount
            boolean r5 = r5.containsKey(r0)
            if (r5 == 0) goto L_0x0052
            goto L_0x0054
        L_0x0052:
            r3 = r4
            goto L_0x0055
        L_0x0054:
        L_0x0055:
            androidx.lifecycle.Lifecycle r4 = r0.getLifecycle()
            androidx.lifecycle.Lifecycle$State r4 = r4.getCurrentState()
            androidx.lifecycle.Lifecycle$State r5 = androidx.lifecycle.Lifecycle.State.CREATED
            boolean r4 = r4.isAtLeast(r5)
            if (r4 == 0) goto L_0x0085
            if (r8 == 0) goto L_0x0075
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.CREATED
            r0.setMaxLifecycle(r4)
            androidx.navigation.NavBackStackEntryState r4 = new androidx.navigation.NavBackStackEntryState
            r4.<init>((androidx.navigation.NavBackStackEntry) r0)
            r9.addFirst(r4)
        L_0x0075:
            if (r3 != 0) goto L_0x0080
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.DESTROYED
            r0.setMaxLifecycle(r4)
            r6.unlinkChildFromParent$navigation_runtime_release(r0)
            goto L_0x0085
        L_0x0080:
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.CREATED
            r0.setMaxLifecycle(r4)
        L_0x0085:
            if (r8 != 0) goto L_0x0094
            if (r3 != 0) goto L_0x0094
            androidx.navigation.NavControllerViewModel r4 = r6.viewModel
            if (r4 == 0) goto L_0x0094
            java.lang.String r5 = r0.getId()
            r4.clear(r5)
        L_0x0094:
            return
        L_0x0095:
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Attempted to pop "
            java.lang.StringBuilder r2 = r2.append(r3)
            androidx.navigation.NavDestination r3 = r7.getDestination()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = ", which is not the top of the back stack ("
            java.lang.StringBuilder r2 = r2.append(r3)
            androidx.navigation.NavDestination r3 = r0.getDestination()
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = 41
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r1 = r2.toString()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.popEntryFromBackStack(androidx.navigation.NavBackStackEntry, boolean, kotlin.collections.ArrayDeque):void");
    }

    public final boolean clearBackStack(String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return clearBackStackInternal(route) && dispatchOnDestinationChanged();
    }

    public final boolean clearBackStack(int destinationId) {
        return clearBackStackInternal(destinationId) && dispatchOnDestinationChanged();
    }

    private final boolean clearBackStackInternal(int destinationId) {
        for (NavControllerNavigatorState state : this.navigatorState.values()) {
            state.setNavigating(true);
        }
        boolean restored = restoreStateInternal(destinationId, (Bundle) null, NavOptionsBuilderKt.navOptions(NavController$clearBackStackInternal$restored$1.INSTANCE), (Navigator.Extras) null);
        for (NavControllerNavigatorState state2 : this.navigatorState.values()) {
            state2.setNavigating(false);
        }
        if (!restored || !popBackStackInternal(destinationId, true, false)) {
            return false;
        }
        return true;
    }

    private final boolean clearBackStackInternal(String route) {
        for (NavControllerNavigatorState state : this.navigatorState.values()) {
            state.setNavigating(true);
        }
        boolean restored = restoreStateInternal(route);
        for (NavControllerNavigatorState state2 : this.navigatorState.values()) {
            state2.setNavigating(false);
        }
        if (!restored || !popBackStackInternal(route, true, false)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = r0.getIntent();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean navigateUp() {
        /*
            r2 = this;
            int r0 = r2.getDestinationCountOnBackStack()
            r1 = 1
            if (r0 != r1) goto L_0x002c
            android.app.Activity r0 = r2.activity
            r1 = 0
            if (r0 == 0) goto L_0x0017
            android.content.Intent r0 = r0.getIntent()
            if (r0 == 0) goto L_0x0017
            android.os.Bundle r0 = r0.getExtras()
            goto L_0x0018
        L_0x0017:
            r0 = r1
        L_0x0018:
            if (r0 == 0) goto L_0x0020
            java.lang.String r1 = "android-support-nav:controller:deepLinkIds"
            int[] r1 = r0.getIntArray(r1)
        L_0x0020:
            if (r1 == 0) goto L_0x0027
            boolean r1 = r2.tryRelaunchUpToExplicitStack()
            return r1
        L_0x0027:
            boolean r1 = r2.tryRelaunchUpToGeneratedStack()
            return r1
        L_0x002c:
            boolean r0 = r2.popBackStack()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.navigateUp():boolean");
    }

    private final boolean tryRelaunchUpToExplicitStack() {
        if (!this.deepLinkHandled) {
            return false;
        }
        Activity activity2 = this.activity;
        Intrinsics.checkNotNull(activity2);
        Intent intent = activity2.getIntent();
        Bundle extras = intent.getExtras();
        Intrinsics.checkNotNull(extras);
        int[] intArray = extras.getIntArray(KEY_DEEP_LINK_IDS);
        Intrinsics.checkNotNull(intArray);
        List<Integer> $this$forEachIndexed$iv = ArraysKt.toMutableList(intArray);
        ArrayList deepLinkArgs = extras.getParcelableArrayList(KEY_DEEP_LINK_ARGS);
        int leafDestinationId = ((Number) CollectionsKt.removeLast($this$forEachIndexed$iv)).intValue();
        if (deepLinkArgs != null) {
            Bundle bundle = (Bundle) CollectionsKt.removeLast(deepLinkArgs);
        }
        if ($this$forEachIndexed$iv.isEmpty()) {
            return false;
        }
        NavDestination $this$tryRelaunchUpToExplicitStack_u24lambda_u2412 = findDestination(getGraph(), leafDestinationId);
        if ($this$tryRelaunchUpToExplicitStack_u24lambda_u2412 instanceof NavGraph) {
            leafDestinationId = NavGraph.Companion.findStartDestination((NavGraph) $this$tryRelaunchUpToExplicitStack_u24lambda_u2412).getId();
        }
        NavDestination currentDestination = getCurrentDestination();
        boolean z = true;
        if (!(currentDestination != null && leafDestinationId == currentDestination.getId())) {
            return false;
        }
        NavDeepLinkBuilder navDeepLinkBuilder = createDeepLink();
        Bundle arguments = BundleKt.bundleOf(TuplesKt.to(KEY_DEEP_LINK_INTENT, intent));
        Bundle it = extras.getBundle(KEY_DEEP_LINK_EXTRAS);
        if (it != null) {
            arguments.putAll(it);
        }
        navDeepLinkBuilder.setArguments(arguments);
        int index = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = index + 1;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            navDeepLinkBuilder.addDestination(((Number) item$iv).intValue(), deepLinkArgs != null ? (Bundle) deepLinkArgs.get(index) : null);
            index = index$iv;
            z = z;
        }
        boolean z2 = z;
        navDeepLinkBuilder.createTaskStackBuilder().startActivities();
        Activity activity3 = this.activity;
        if (activity3 != null) {
            activity3.finish();
        }
        return z2;
    }

    private final boolean tryRelaunchUpToGeneratedStack() {
        NavDestination currentDestination = getCurrentDestination();
        Intrinsics.checkNotNull(currentDestination);
        int destId = currentDestination.getId();
        for (NavGraph parent = currentDestination.getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getStartDestinationId() != destId) {
                Bundle args = new Bundle();
                if (this.activity != null) {
                    Activity activity2 = this.activity;
                    Intrinsics.checkNotNull(activity2);
                    if (activity2.getIntent() != null) {
                        Activity activity3 = this.activity;
                        Intrinsics.checkNotNull(activity3);
                        if (activity3.getIntent().getData() != null) {
                            Activity activity4 = this.activity;
                            Intrinsics.checkNotNull(activity4);
                            args.putParcelable(KEY_DEEP_LINK_INTENT, activity4.getIntent());
                            NavGraph navGraph = this._graph;
                            Intrinsics.checkNotNull(navGraph);
                            Activity activity5 = this.activity;
                            Intrinsics.checkNotNull(activity5);
                            Intent intent = activity5.getIntent();
                            Intrinsics.checkNotNullExpressionValue(intent, "activity!!.intent");
                            NavDestination.DeepLinkMatch matchingDeepLink = navGraph.matchDeepLink(new NavDeepLinkRequest(intent));
                            if ((matchingDeepLink != null ? matchingDeepLink.getMatchingArgs() : null) != null) {
                                args.putAll(matchingDeepLink.getDestination().addInDefaultArgs(matchingDeepLink.getMatchingArgs()));
                            }
                        }
                    }
                }
                NavDeepLinkBuilder.setDestination$default(new NavDeepLinkBuilder(this), parent.getId(), (Bundle) null, 2, (Object) null).setArguments(args).createTaskStackBuilder().startActivities();
                Activity activity6 = this.activity;
                if (activity6 == null) {
                    return true;
                }
                activity6.finish();
                return true;
            }
            destId = parent.getId();
        }
        return false;
    }

    private final int getDestinationCountOnBackStack() {
        Iterable<NavBackStackEntry> $this$count$iv = this.backQueue;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (NavBackStackEntry entry : $this$count$iv) {
            if (!(entry.getDestination() instanceof NavGraph) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    private final boolean dispatchOnDestinationChanged() {
        while (!this.backQueue.isEmpty() && (this.backQueue.last().getDestination() instanceof NavGraph)) {
            popEntryFromBackStack$default(this, this.backQueue.last(), false, (ArrayDeque) null, 6, (Object) null);
        }
        NavBackStackEntry lastBackStackEntry = this.backQueue.lastOrNull();
        if (lastBackStackEntry != null) {
            this.backStackEntriesToDispatch.add(lastBackStackEntry);
        }
        this.dispatchReentrantCount++;
        updateBackStackLifecycle$navigation_runtime_release();
        this.dispatchReentrantCount--;
        if (this.dispatchReentrantCount == 0) {
            List<NavBackStackEntry> dispatchList = CollectionsKt.toMutableList(this.backStackEntriesToDispatch);
            this.backStackEntriesToDispatch.clear();
            for (NavBackStackEntry backStackEntry : dispatchList) {
                Iterator<OnDestinationChangedListener> it = this.onDestinationChangedListeners.iterator();
                while (it.hasNext()) {
                    it.next().onDestinationChanged(this, backStackEntry.getDestination(), backStackEntry.getArguments());
                }
                this._currentBackStackEntryFlow.tryEmit(backStackEntry);
            }
            this._currentBackStack.tryEmit(CollectionsKt.toMutableList(this.backQueue));
            this._visibleEntries.tryEmit(populateVisibleEntries$navigation_runtime_release());
        }
        if (lastBackStackEntry != null) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0098, code lost:
        r10 = (r10 = r9.getTransitionsInProgress()).getValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void updateBackStackLifecycle$navigation_runtime_release() {
        /*
            r14 = this;
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r0 = r14.backQueue
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x000f
            return
        L_0x000f:
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r0)
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            androidx.navigation.NavDestination r1 = r1.getDestination()
            r2 = 0
            boolean r3 = r1 instanceof androidx.navigation.FloatingWindow
            if (r3 == 0) goto L_0x0043
            r3 = r0
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r3 = kotlin.collections.CollectionsKt.reversed(r3)
            java.util.Iterator r3 = r3.iterator()
        L_0x0029:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0043
            java.lang.Object r4 = r3.next()
            androidx.navigation.NavBackStackEntry r4 = (androidx.navigation.NavBackStackEntry) r4
            androidx.navigation.NavDestination r4 = r4.getDestination()
            boolean r5 = r4 instanceof androidx.navigation.NavGraph
            if (r5 != 0) goto L_0x0029
            boolean r5 = r4 instanceof androidx.navigation.FloatingWindow
            if (r5 != 0) goto L_0x0029
            r2 = r4
        L_0x0043:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r4 = r0
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r4 = kotlin.collections.CollectionsKt.reversed(r4)
            java.util.Iterator r4 = r4.iterator()
        L_0x0053:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0116
            java.lang.Object r5 = r4.next()
            androidx.navigation.NavBackStackEntry r5 = (androidx.navigation.NavBackStackEntry) r5
            androidx.lifecycle.Lifecycle$State r6 = r5.getMaxLifecycle()
            androidx.navigation.NavDestination r7 = r5.getDestination()
            if (r1 == 0) goto L_0x00e4
            int r8 = r7.getId()
            int r9 = r1.getId()
            if (r8 != r9) goto L_0x00e4
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.RESUMED
            if (r6 == r8) goto L_0x00db
            androidx.navigation.NavigatorProvider r8 = r14.getNavigatorProvider()
            androidx.navigation.NavDestination r9 = r5.getDestination()
            java.lang.String r9 = r9.getNavigatorName()
            androidx.navigation.Navigator r8 = r8.getNavigator((java.lang.String) r9)
            java.util.Map<androidx.navigation.Navigator<? extends androidx.navigation.NavDestination>, androidx.navigation.NavController$NavControllerNavigatorState> r9 = r14.navigatorState
            java.lang.Object r9 = r9.get(r8)
            androidx.navigation.NavController$NavControllerNavigatorState r9 = (androidx.navigation.NavController.NavControllerNavigatorState) r9
            if (r9 == 0) goto L_0x00a9
            kotlinx.coroutines.flow.StateFlow r10 = r9.getTransitionsInProgress()
            if (r10 == 0) goto L_0x00a9
            java.lang.Object r10 = r10.getValue()
            java.util.Set r10 = (java.util.Set) r10
            if (r10 == 0) goto L_0x00a9
            boolean r10 = r10.contains(r5)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            goto L_0x00aa
        L_0x00a9:
            r10 = 0
        L_0x00aa:
            r11 = 1
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r11)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r10, (java.lang.Object) r12)
            if (r12 != 0) goto L_0x00d3
            java.util.Map<androidx.navigation.NavBackStackEntry, java.util.concurrent.atomic.AtomicInteger> r12 = r14.parentToChildCount
            java.lang.Object r12 = r12.get(r5)
            java.util.concurrent.atomic.AtomicInteger r12 = (java.util.concurrent.atomic.AtomicInteger) r12
            r13 = 0
            if (r12 == 0) goto L_0x00c7
            int r12 = r12.get()
            if (r12 != 0) goto L_0x00c7
            goto L_0x00c8
        L_0x00c7:
            r11 = r13
        L_0x00c8:
            if (r11 != 0) goto L_0x00d3
            r11 = r3
            java.util.Map r11 = (java.util.Map) r11
            androidx.lifecycle.Lifecycle$State r12 = androidx.lifecycle.Lifecycle.State.RESUMED
            r11.put(r5, r12)
            goto L_0x00db
        L_0x00d3:
            r11 = r3
            java.util.Map r11 = (java.util.Map) r11
            androidx.lifecycle.Lifecycle$State r12 = androidx.lifecycle.Lifecycle.State.STARTED
            r11.put(r5, r12)
        L_0x00db:
            androidx.navigation.NavGraph r8 = r1.getParent()
            r1 = r8
            androidx.navigation.NavDestination r1 = (androidx.navigation.NavDestination) r1
            goto L_0x0053
        L_0x00e4:
            if (r2 == 0) goto L_0x010f
            int r8 = r7.getId()
            int r9 = r2.getId()
            if (r8 != r9) goto L_0x010f
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.RESUMED
            if (r6 != r8) goto L_0x00fa
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.STARTED
            r5.setMaxLifecycle(r8)
            goto L_0x0106
        L_0x00fa:
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.STARTED
            if (r6 == r8) goto L_0x0106
            r8 = r3
            java.util.Map r8 = (java.util.Map) r8
            androidx.lifecycle.Lifecycle$State r9 = androidx.lifecycle.Lifecycle.State.STARTED
            r8.put(r5, r9)
        L_0x0106:
            androidx.navigation.NavGraph r8 = r2.getParent()
            r2 = r8
            androidx.navigation.NavDestination r2 = (androidx.navigation.NavDestination) r2
            goto L_0x0053
        L_0x010f:
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.CREATED
            r5.setMaxLifecycle(r8)
            goto L_0x0053
        L_0x0116:
            java.util.Iterator r4 = r0.iterator()
        L_0x011a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0136
            java.lang.Object r5 = r4.next()
            androidx.navigation.NavBackStackEntry r5 = (androidx.navigation.NavBackStackEntry) r5
            java.lang.Object r6 = r3.get(r5)
            androidx.lifecycle.Lifecycle$State r6 = (androidx.lifecycle.Lifecycle.State) r6
            if (r6 == 0) goto L_0x0132
            r5.setMaxLifecycle(r6)
            goto L_0x011a
        L_0x0132:
            r5.updateState()
            goto L_0x011a
        L_0x0136:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.updateBackStackLifecycle$navigation_runtime_release():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0071 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<androidx.navigation.NavBackStackEntry> populateVisibleEntries$navigation_runtime_release() {
        /*
            r21 = this;
            r0 = r21
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            java.util.Map<androidx.navigation.Navigator<? extends androidx.navigation.NavDestination>, androidx.navigation.NavController$NavControllerNavigatorState> r2 = r0.navigatorState
            java.util.Collection r2 = r2.values()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = 0
            java.util.Iterator r4 = r2.iterator()
        L_0x0016:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0087
            java.lang.Object r5 = r4.next()
            r8 = r5
            androidx.navigation.NavController$NavControllerNavigatorState r8 = (androidx.navigation.NavController.NavControllerNavigatorState) r8
            r9 = 0
            r10 = r1
            java.util.Collection r10 = (java.util.Collection) r10
            kotlinx.coroutines.flow.StateFlow r11 = r8.getTransitionsInProgress()
            java.lang.Object r11 = r11.getValue()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            r12 = 0
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Collection r13 = (java.util.Collection) r13
            r14 = r11
            r15 = 0
            java.util.Iterator r16 = r14.iterator()
        L_0x003f:
            boolean r17 = r16.hasNext()
            if (r17 == 0) goto L_0x0076
            java.lang.Object r6 = r16.next()
            r7 = r6
            androidx.navigation.NavBackStackEntry r7 = (androidx.navigation.NavBackStackEntry) r7
            r18 = 0
            boolean r19 = r1.contains(r7)
            if (r19 != 0) goto L_0x0066
            r19 = r2
            androidx.lifecycle.Lifecycle$State r2 = r7.getMaxLifecycle()
            r20 = r3
            androidx.lifecycle.Lifecycle$State r3 = androidx.lifecycle.Lifecycle.State.STARTED
            boolean r2 = r2.isAtLeast(r3)
            if (r2 != 0) goto L_0x006a
            r2 = 1
            goto L_0x006b
        L_0x0066:
            r19 = r2
            r20 = r3
        L_0x006a:
            r2 = 0
        L_0x006b:
            if (r2 == 0) goto L_0x0071
            r13.add(r6)
        L_0x0071:
            r2 = r19
            r3 = r20
            goto L_0x003f
        L_0x0076:
            r19 = r2
            r20 = r3
            r2 = r13
            java.util.List r2 = (java.util.List) r2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            kotlin.collections.CollectionsKt.addAll(r10, r2)
            r2 = r19
            goto L_0x0016
        L_0x0087:
            r19 = r2
            r20 = r3
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r3 = r0.backQueue
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r4 = 0
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Collection r5 = (java.util.Collection) r5
            r6 = r3
            r7 = 0
            java.util.Iterator r8 = r6.iterator()
        L_0x00a0:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x00ca
            java.lang.Object r9 = r8.next()
            r10 = r9
            androidx.navigation.NavBackStackEntry r10 = (androidx.navigation.NavBackStackEntry) r10
            r11 = 0
            boolean r12 = r1.contains(r10)
            if (r12 != 0) goto L_0x00c2
            androidx.lifecycle.Lifecycle$State r12 = r10.getMaxLifecycle()
            androidx.lifecycle.Lifecycle$State r13 = androidx.lifecycle.Lifecycle.State.STARTED
            boolean r12 = r12.isAtLeast(r13)
            if (r12 == 0) goto L_0x00c2
            r12 = 1
            goto L_0x00c3
        L_0x00c2:
            r12 = 0
        L_0x00c3:
            if (r12 == 0) goto L_0x00a0
            r5.add(r9)
            goto L_0x00a0
        L_0x00ca:
            java.util.List r5 = (java.util.List) r5
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            kotlin.collections.CollectionsKt.addAll(r2, r5)
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = 0
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Collection r4 = (java.util.Collection) r4
            r5 = r2
            r6 = 0
            java.util.Iterator r7 = r5.iterator()
        L_0x00e4:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00fe
            java.lang.Object r8 = r7.next()
            r9 = r8
            androidx.navigation.NavBackStackEntry r9 = (androidx.navigation.NavBackStackEntry) r9
            r10 = 0
            androidx.navigation.NavDestination r11 = r9.getDestination()
            boolean r11 = r11 instanceof androidx.navigation.NavGraph
            if (r11 != 0) goto L_0x00e4
            r4.add(r8)
            goto L_0x00e4
        L_0x00fe:
            java.util.List r4 = (java.util.List) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.populateVisibleEntries$navigation_runtime_release():java.util.List");
    }

    public NavInflater getNavInflater() {
        return (NavInflater) this.navInflater$delegate.getValue();
    }

    public void setGraph(int graphResId) {
        setGraph(getNavInflater().inflate(graphResId), (Bundle) null);
    }

    public void setGraph(int graphResId, Bundle startDestinationArgs) {
        setGraph(getNavInflater().inflate(graphResId), startDestinationArgs);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: androidx.navigation.NavGraph} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setGraph(androidx.navigation.NavGraph r20, android.os.Bundle r21) {
        /*
            r19 = this;
            r0 = r19
            r6 = r20
            java.lang.String r1 = "graph"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            androidx.navigation.NavGraph r1 = r0._graph
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r1, (java.lang.Object) r6)
            if (r1 != 0) goto L_0x0060
            androidx.navigation.NavGraph r1 = r0._graph
            if (r1 == 0) goto L_0x0057
            r7 = r1
            r8 = 0
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Map<java.lang.Integer, java.lang.String> r2 = r0.backStackMap
            java.util.Set r2 = r2.keySet()
            java.util.Collection r2 = (java.util.Collection) r2
            r1.<init>(r2)
            r9 = r1
            r1 = r9
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 0
            java.util.Iterator r3 = r1.iterator()
        L_0x002d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x004a
            java.lang.Object r4 = r3.next()
            r5 = r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r10 = 0
            java.lang.String r11 = "id"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r11)
            int r11 = r5.intValue()
            r0.clearBackStackInternal((int) r11)
            goto L_0x002d
        L_0x004a:
            int r1 = r7.getId()
            r4 = 4
            r5 = 0
            r2 = 1
            r3 = 0
            popBackStackInternal$default(r0, r1, r2, r3, r4, r5)
        L_0x0057:
            r0._graph = r6
            r1 = r21
            r0.onGraphCreated(r1)
            goto L_0x0128
        L_0x0060:
            r1 = r21
            r2 = 0
            androidx.collection.SparseArrayCompat r3 = r6.getNodes()
            int r3 = r3.size()
        L_0x006b:
            if (r2 >= r3) goto L_0x0093
            androidx.collection.SparseArrayCompat r4 = r6.getNodes()
            java.lang.Object r4 = r4.valueAt(r2)
            androidx.navigation.NavDestination r4 = (androidx.navigation.NavDestination) r4
            androidx.navigation.NavGraph r5 = r0._graph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.collection.SparseArrayCompat r5 = r5.getNodes()
            int r5 = r5.keyAt(r2)
            androidx.navigation.NavGraph r7 = r0._graph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            androidx.collection.SparseArrayCompat r7 = r7.getNodes()
            r7.replace(r5, r4)
            int r2 = r2 + 1
            goto L_0x006b
        L_0x0093:
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r2 = r0.backQueue
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = 0
            java.util.Iterator r4 = r2.iterator()
        L_0x009c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0126
            java.lang.Object r5 = r4.next()
            r7 = r5
            androidx.navigation.NavBackStackEntry r7 = (androidx.navigation.NavBackStackEntry) r7
            r8 = 0
            androidx.navigation.NavDestination$Companion r9 = androidx.navigation.NavDestination.Companion
            androidx.navigation.NavDestination r10 = r7.getDestination()
            kotlin.sequences.Sequence r9 = r9.getHierarchy(r10)
            java.util.List r9 = kotlin.sequences.SequencesKt.toList(r9)
            java.util.List r9 = kotlin.collections.CollectionsKt.asReversed(r9)
            r10 = r9
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            androidx.navigation.NavGraph r11 = r0._graph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            r12 = 0
            r13 = r11
            java.util.Iterator r14 = r10.iterator()
        L_0x00ca:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L_0x0117
            java.lang.Object r15 = r14.next()
            r1 = r15
            androidx.navigation.NavDestination r1 = (androidx.navigation.NavDestination) r1
            r16 = r13
            androidx.navigation.NavDestination r16 = (androidx.navigation.NavDestination) r16
            r17 = r16
            r16 = 0
            r18 = r2
            androidx.navigation.NavGraph r2 = r0._graph
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r1, (java.lang.Object) r2)
            if (r2 == 0) goto L_0x00f4
            r2 = r17
            boolean r17 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r2, (java.lang.Object) r6)
            if (r17 == 0) goto L_0x00f6
            r17 = r1
            goto L_0x010d
        L_0x00f4:
            r2 = r17
        L_0x00f6:
            boolean r0 = r2 instanceof androidx.navigation.NavGraph
            if (r0 == 0) goto L_0x010b
            r0 = r2
            androidx.navigation.NavGraph r0 = (androidx.navigation.NavGraph) r0
            r17 = r1
            int r1 = r17.getId()
            androidx.navigation.NavDestination r0 = r0.findNode((int) r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L_0x010e
        L_0x010b:
            r17 = r1
        L_0x010d:
            r0 = r2
        L_0x010e:
            r13 = r0
            r0 = r19
            r1 = r21
            r2 = r18
            goto L_0x00ca
        L_0x0117:
            r18 = r2
            r0 = r13
            androidx.navigation.NavDestination r0 = (androidx.navigation.NavDestination) r0
            r7.setDestination(r0)
            r0 = r19
            r1 = r21
            goto L_0x009c
        L_0x0126:
            r18 = r2
        L_0x0128:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.setGraph(androidx.navigation.NavGraph, android.os.Bundle):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0185  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void onGraphCreated(android.os.Bundle r17) {
        /*
            r16 = this;
            r0 = r16
            android.os.Bundle r1 = r0.navigatorStateToRestore
            if (r1 == 0) goto L_0x0038
            r2 = 0
            java.lang.String r3 = "android-support-nav:controller:navigatorState:names"
            java.util.ArrayList r3 = r1.getStringArrayList(r3)
            if (r3 == 0) goto L_0x0036
            java.util.Iterator r4 = r3.iterator()
        L_0x0015:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0036
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            androidx.navigation.NavigatorProvider r6 = r0._navigatorProvider
            java.lang.String r7 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r7)
            androidx.navigation.Navigator r6 = r6.getNavigator((java.lang.String) r5)
            android.os.Bundle r7 = r1.getBundle(r5)
            if (r7 == 0) goto L_0x0015
            r6.onRestoreState(r7)
            goto L_0x0015
        L_0x0036:
        L_0x0038:
            android.os.Parcelable[] r1 = r0.backStackToRestore
            r3 = 0
            if (r1 == 0) goto L_0x00df
            r4 = 0
            int r5 = r1.length
            r6 = 0
        L_0x0040:
            if (r6 >= r5) goto L_0x00d8
            r7 = r1[r6]
            java.lang.String r8 = "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r8)
            r8 = r7
            androidx.navigation.NavBackStackEntryState r8 = (androidx.navigation.NavBackStackEntryState) r8
            int r9 = r8.getDestinationId()
            androidx.navigation.NavDestination r9 = r0.findDestination((int) r9)
            if (r9 == 0) goto L_0x00a5
            android.content.Context r10 = r0.context
            androidx.lifecycle.Lifecycle$State r11 = r0.getHostLifecycleState$navigation_runtime_release()
            androidx.navigation.NavControllerViewModel r12 = r0.viewModel
            androidx.navigation.NavBackStackEntry r10 = r8.instantiate(r10, r9, r11, r12)
            androidx.navigation.NavigatorProvider r11 = r0._navigatorProvider
            java.lang.String r12 = r9.getNavigatorName()
            androidx.navigation.Navigator r11 = r11.getNavigator((java.lang.String) r12)
            java.util.Map<androidx.navigation.Navigator<? extends androidx.navigation.NavDestination>, androidx.navigation.NavController$NavControllerNavigatorState> r12 = r0.navigatorState
            r13 = 0
            java.lang.Object r14 = r12.get(r11)
            if (r14 != 0) goto L_0x0081
            r15 = 0
            androidx.navigation.NavController$NavControllerNavigatorState r2 = new androidx.navigation.NavController$NavControllerNavigatorState
            r2.<init>(r0, r11)
            r12.put(r11, r2)
            goto L_0x0082
        L_0x0081:
            r2 = r14
        L_0x0082:
            androidx.navigation.NavController$NavControllerNavigatorState r2 = (androidx.navigation.NavController.NavControllerNavigatorState) r2
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r12 = r0.backQueue
            r12.add(r10)
            r2.addInternal(r10)
            androidx.navigation.NavDestination r12 = r10.getDestination()
            androidx.navigation.NavGraph r12 = r12.getParent()
            if (r12 == 0) goto L_0x00a2
            int r13 = r12.getId()
            androidx.navigation.NavBackStackEntry r13 = r0.getBackStackEntry((int) r13)
            r0.linkChildToParent(r10, r13)
        L_0x00a2:
            int r6 = r6 + 1
            goto L_0x0040
        L_0x00a5:
            androidx.navigation.NavDestination$Companion r2 = androidx.navigation.NavDestination.Companion
            android.content.Context r3 = r0.context
            int r5 = r8.getDestinationId()
            java.lang.String r2 = r2.getDisplayName(r3, r5)
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Restoring the Navigation back stack failed: destination "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r6 = " cannot be found from the current destination "
            java.lang.StringBuilder r5 = r5.append(r6)
            androidx.navigation.NavDestination r6 = r0.getCurrentDestination()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r3.<init>(r5)
            throw r3
        L_0x00d8:
            r0.updateOnBackPressedCallbackEnabled()
            r0.backStackToRestore = r3
        L_0x00df:
            androidx.navigation.NavigatorProvider r1 = r0._navigatorProvider
            java.util.Map r1 = r1.getNavigators()
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 0
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Collection r4 = (java.util.Collection) r4
            r5 = r1
            r6 = 0
            java.util.Iterator r7 = r5.iterator()
        L_0x00f9:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x0111
            java.lang.Object r8 = r7.next()
            r9 = r8
            androidx.navigation.Navigator r9 = (androidx.navigation.Navigator) r9
            r10 = 0
            boolean r9 = r9.isAttached()
            if (r9 != 0) goto L_0x00f9
            r4.add(r8)
            goto L_0x00f9
        L_0x0111:
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r1 = 0
            java.util.Iterator r2 = r4.iterator()
        L_0x011d:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x014e
            java.lang.Object r5 = r2.next()
            r6 = r5
            androidx.navigation.Navigator r6 = (androidx.navigation.Navigator) r6
            r7 = 0
            java.util.Map<androidx.navigation.Navigator<? extends androidx.navigation.NavDestination>, androidx.navigation.NavController$NavControllerNavigatorState> r8 = r0.navigatorState
            r9 = 0
            java.lang.Object r10 = r8.get(r6)
            if (r10 != 0) goto L_0x0140
            r11 = 0
            androidx.navigation.NavController$NavControllerNavigatorState r12 = new androidx.navigation.NavController$NavControllerNavigatorState
            r12.<init>(r0, r6)
            r8.put(r6, r12)
            goto L_0x0141
        L_0x0140:
            r12 = r10
        L_0x0141:
            r8 = r12
            androidx.navigation.NavController$NavControllerNavigatorState r8 = (androidx.navigation.NavController.NavControllerNavigatorState) r8
            r9 = r8
            androidx.navigation.NavigatorState r9 = (androidx.navigation.NavigatorState) r9
            r6.onAttach(r9)
            goto L_0x011d
        L_0x014e:
            androidx.navigation.NavGraph r1 = r0._graph
            if (r1 == 0) goto L_0x0188
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0188
            boolean r1 = r0.deepLinkHandled
            if (r1 != 0) goto L_0x0174
            android.app.Activity r1 = r0.activity
            if (r1 == 0) goto L_0x0174
            android.app.Activity r1 = r0.activity
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            android.content.Intent r1 = r1.getIntent()
            boolean r1 = r0.handleDeepLink(r1)
            if (r1 == 0) goto L_0x0174
            r2 = 1
            goto L_0x0175
        L_0x0174:
            r2 = 0
        L_0x0175:
            if (r2 != 0) goto L_0x0185
            androidx.navigation.NavGraph r1 = r0._graph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.navigation.NavDestination r1 = (androidx.navigation.NavDestination) r1
            r4 = r17
            r0.navigate((androidx.navigation.NavDestination) r1, (android.os.Bundle) r4, (androidx.navigation.NavOptions) r3, (androidx.navigation.Navigator.Extras) r3)
            goto L_0x018d
        L_0x0185:
            r4 = r17
            goto L_0x018d
        L_0x0188:
            r4 = r17
            r0.dispatchOnDestinationChanged()
        L_0x018d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.onGraphCreated(android.os.Bundle):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0061, code lost:
        if ((r0.length == 0) != false) goto L_0x0063;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean handleDeepLink(android.content.Intent r28) {
        /*
            r27 = this;
            r1 = r27
            r7 = r28
            r2 = 0
            if (r7 != 0) goto L_0x0008
            return r2
        L_0x0008:
            android.os.Bundle r8 = r7.getExtras()
            java.lang.String r3 = "NavController"
            r9 = 0
            if (r8 == 0) goto L_0x0036
            java.lang.String r0 = "android-support-nav:controller:deepLinkIds"
            int[] r0 = r8.getIntArray(r0)     // Catch:{ Exception -> 0x0019 }
            goto L_0x0037
        L_0x0019:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "handleDeepLink() could not extract deepLink from "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r4 = r4.toString()
            r5 = r0
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            android.util.Log.e(r3, r4, r5)
            r0 = r9
            goto L_0x0037
        L_0x0036:
            r0 = r9
        L_0x0037:
            if (r8 == 0) goto L_0x0041
            java.lang.String r4 = "android-support-nav:controller:deepLinkArgs"
            java.util.ArrayList r4 = r8.getParcelableArrayList(r4)
            goto L_0x0042
        L_0x0041:
            r4 = r9
        L_0x0042:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            r10 = r5
            if (r8 == 0) goto L_0x0051
            java.lang.String r5 = "android-support-nav:controller:deepLinkExtras"
            android.os.Bundle r5 = r8.getBundle(r5)
            goto L_0x0052
        L_0x0051:
            r5 = r9
        L_0x0052:
            r11 = r5
            if (r11 == 0) goto L_0x0058
            r10.putAll(r11)
        L_0x0058:
            r12 = 1
            if (r0 == 0) goto L_0x0063
            int r5 = r0.length
            if (r5 != 0) goto L_0x0060
            r5 = r12
            goto L_0x0061
        L_0x0060:
            r5 = r2
        L_0x0061:
            if (r5 == 0) goto L_0x0089
        L_0x0063:
            androidx.navigation.NavGraph r5 = r1._graph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.navigation.NavDeepLinkRequest r6 = new androidx.navigation.NavDeepLinkRequest
            r6.<init>(r7)
            androidx.navigation.NavDestination$DeepLinkMatch r5 = r5.matchDeepLink(r6)
            if (r5 == 0) goto L_0x0089
            androidx.navigation.NavDestination r6 = r5.getDestination()
            int[] r0 = androidx.navigation.NavDestination.buildDeepLinkIds$default(r6, r9, r12, r9)
            r4 = 0
            android.os.Bundle r13 = r5.getMatchingArgs()
            android.os.Bundle r13 = r6.addInDefaultArgs(r13)
            if (r13 == 0) goto L_0x0089
            r10.putAll(r13)
        L_0x0089:
            r13 = r4
            if (r0 == 0) goto L_0x0254
            int r4 = r0.length
            if (r4 != 0) goto L_0x0091
            r4 = r12
            goto L_0x0092
        L_0x0091:
            r4 = r2
        L_0x0092:
            if (r4 == 0) goto L_0x0098
            r17 = r0
            goto L_0x0256
        L_0x0098:
            java.lang.String r14 = r1.findInvalidDestinationDisplayNameInDeepLink(r0)
            if (r14 == 0) goto L_0x00c1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Could not find destination "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r14)
            java.lang.String r5 = " in the navigation graph, ignoring the deep link from "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r4 = r4.toString()
            android.util.Log.i(r3, r4)
            return r2
        L_0x00c1:
            java.lang.String r3 = "android-support-nav:controller:deepLinkIntent"
            r4 = r7
            android.os.Parcelable r4 = (android.os.Parcelable) r4
            r10.putParcelable(r3, r4)
            int r3 = r0.length
            android.os.Bundle[] r15 = new android.os.Bundle[r3]
            r3 = 0
            int r4 = r15.length
        L_0x00ce:
            if (r3 >= r4) goto L_0x00ea
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            r5.putAll(r10)
            if (r13 == 0) goto L_0x00e5
            java.lang.Object r6 = r13.get(r3)
            android.os.Bundle r6 = (android.os.Bundle) r6
            if (r6 == 0) goto L_0x00e5
            r5.putAll(r6)
        L_0x00e5:
            r15[r3] = r5
            int r3 = r3 + 1
            goto L_0x00ce
        L_0x00ea:
            int r16 = r7.getFlags()
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r4 = r16 & r3
            if (r4 == 0) goto L_0x011f
            r4 = 32768(0x8000, float:4.5918E-41)
            r5 = r16 & r4
            if (r5 != 0) goto L_0x011f
            r7.addFlags(r4)
            android.content.Context r3 = r1.context
            androidx.core.app.TaskStackBuilder r3 = androidx.core.app.TaskStackBuilder.create(r3)
            androidx.core.app.TaskStackBuilder r3 = r3.addNextIntentWithParentStack(r7)
            java.lang.String r4 = "create(context)\n        …ntWithParentStack(intent)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r3.startActivities()
            android.app.Activity r4 = r1.activity
            if (r4 == 0) goto L_0x011e
            r5 = 0
            r4.finish()
            r4.overridePendingTransition(r2, r2)
        L_0x011e:
            return r12
        L_0x011f:
            r3 = r16 & r3
            java.lang.String r4 = "Deep Linking failed: destination "
            if (r3 == 0) goto L_0x019a
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r2 = r1.backQueue
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x0144
            androidx.navigation.NavGraph r2 = r1._graph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r2 = r2.getId()
            r5 = 4
            r6 = 0
            r3 = 1
            r17 = r4
            r4 = 0
            r18 = r12
            r12 = r17
            popBackStackInternal$default(r1, r2, r3, r4, r5, r6)
            goto L_0x0147
        L_0x0144:
            r18 = r12
            r12 = r4
        L_0x0147:
            r2 = 0
        L_0x0148:
            int r3 = r0.length
            if (r2 >= r3) goto L_0x0199
            r3 = r0[r2]
            int r4 = r2 + 1
            r2 = r15[r2]
            androidx.navigation.NavDestination r5 = r1.findDestination((int) r3)
            if (r5 == 0) goto L_0x016a
            androidx.navigation.NavController$handleDeepLink$2 r6 = new androidx.navigation.NavController$handleDeepLink$2
            r6.<init>(r5, r1)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.navigation.NavOptions r6 = androidx.navigation.NavOptionsBuilderKt.navOptions(r6)
            r1.navigate((androidx.navigation.NavDestination) r5, (android.os.Bundle) r2, (androidx.navigation.NavOptions) r6, (androidx.navigation.Navigator.Extras) r9)
            r2 = r4
            goto L_0x0148
        L_0x016a:
            androidx.navigation.NavDestination$Companion r6 = androidx.navigation.NavDestination.Companion
            android.content.Context r9 = r1.context
            java.lang.String r6 = r6.getDisplayName(r9, r3)
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r17 = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r2 = r2.append(r12)
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r12 = " cannot be found from the current destination "
            java.lang.StringBuilder r2 = r2.append(r12)
            androidx.navigation.NavDestination r12 = r1.getCurrentDestination()
            java.lang.StringBuilder r2 = r2.append(r12)
            java.lang.String r2 = r2.toString()
            r9.<init>(r2)
            throw r9
        L_0x0199:
            return r18
        L_0x019a:
            r18 = r12
            r12 = r4
            androidx.navigation.NavGraph r3 = r1._graph
            r4 = 0
            int r5 = r0.length
        L_0x01a1:
            if (r4 >= r5) goto L_0x024d
            r6 = r0[r4]
            r9 = r15[r4]
            if (r4 != 0) goto L_0x01ae
            androidx.navigation.NavGraph r2 = r1._graph
            androidx.navigation.NavDestination r2 = (androidx.navigation.NavDestination) r2
            goto L_0x01b5
        L_0x01ae:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            androidx.navigation.NavDestination r2 = r3.findNode((int) r6)
        L_0x01b5:
            if (r2 == 0) goto L_0x0220
            r20 = r5
            int r5 = r0.length
            int r5 = r5 + -1
            if (r4 == r5) goto L_0x01e8
            boolean r5 = r2 instanceof androidx.navigation.NavGraph
            if (r5 == 0) goto L_0x01e4
            r3 = r2
            androidx.navigation.NavGraph r3 = (androidx.navigation.NavGraph) r3
        L_0x01c5:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r5 = r3.getStartDestinationId()
            androidx.navigation.NavDestination r5 = r3.findNode((int) r5)
            boolean r5 = r5 instanceof androidx.navigation.NavGraph
            if (r5 == 0) goto L_0x01e0
            int r5 = r3.getStartDestinationId()
            androidx.navigation.NavDestination r5 = r3.findNode((int) r5)
            r3 = r5
            androidx.navigation.NavGraph r3 = (androidx.navigation.NavGraph) r3
            goto L_0x01c5
        L_0x01e0:
            r21 = r4
            r5 = 0
            goto L_0x0219
        L_0x01e4:
            r21 = r4
            r5 = 0
            goto L_0x0219
        L_0x01e8:
            androidx.navigation.NavOptions$Builder r21 = new androidx.navigation.NavOptions$Builder
            r21.<init>()
            androidx.navigation.NavGraph r5 = r1._graph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r22 = r5.getId()
            r25 = 4
            r26 = 0
            r23 = 1
            r24 = 0
            androidx.navigation.NavOptions$Builder r5 = androidx.navigation.NavOptions.Builder.setPopUpTo$default((androidx.navigation.NavOptions.Builder) r21, (int) r22, (boolean) r23, (boolean) r24, (int) r25, (java.lang.Object) r26)
            r21 = r4
            r4 = 0
            androidx.navigation.NavOptions$Builder r5 = r5.setEnterAnim(r4)
            androidx.navigation.NavOptions$Builder r5 = r5.setExitAnim(r4)
            androidx.navigation.NavOptions r4 = r5.build()
            r5 = 0
            r1.navigate((androidx.navigation.NavDestination) r2, (android.os.Bundle) r9, (androidx.navigation.NavOptions) r4, (androidx.navigation.Navigator.Extras) r5)
        L_0x0219:
            int r4 = r21 + 1
            r9 = r5
            r5 = r20
            r2 = 0
            goto L_0x01a1
        L_0x0220:
            r21 = r4
            androidx.navigation.NavDestination$Companion r4 = androidx.navigation.NavDestination.Companion
            android.content.Context r5 = r1.context
            java.lang.String r4 = r4.getDisplayName(r5, r6)
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r17 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r12)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r12 = " cannot be found in graph "
            java.lang.StringBuilder r0 = r0.append(r12)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L_0x024d:
            r17 = r0
            r0 = r18
            r1.deepLinkHandled = r0
            return r0
        L_0x0254:
            r17 = r0
        L_0x0256:
            r19 = 0
            return r19
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.handleDeepLink(android.content.Intent):boolean");
    }

    private final String findInvalidDestinationDisplayNameInDeepLink(int[] deepLink) {
        NavDestination node;
        NavGraph graph = this._graph;
        int i = 0;
        int length = deepLink.length;
        while (true) {
            NavDestination navDestination = null;
            if (i >= length) {
                return null;
            }
            int destinationId = deepLink[i];
            if (i == 0) {
                NavGraph navGraph = this._graph;
                Intrinsics.checkNotNull(navGraph);
                if (navGraph.getId() == destinationId) {
                    navDestination = this._graph;
                }
                node = navDestination;
            } else {
                Intrinsics.checkNotNull(graph);
                node = graph.findNode(destinationId);
            }
            if (node == null) {
                return NavDestination.Companion.getDisplayName(this.context, destinationId);
            }
            if (i != deepLink.length - 1 && (node instanceof NavGraph)) {
                NavDestination navDestination2 = node;
                while (true) {
                    graph = (NavGraph) navDestination2;
                    Intrinsics.checkNotNull(graph);
                    if (!(graph.findNode(graph.getStartDestinationId()) instanceof NavGraph)) {
                        break;
                    }
                    navDestination2 = graph.findNode(graph.getStartDestinationId());
                }
            }
            i++;
        }
    }

    public NavDestination getCurrentDestination() {
        NavBackStackEntry currentBackStackEntry = getCurrentBackStackEntry();
        if (currentBackStackEntry != null) {
            return currentBackStackEntry.getDestination();
        }
        return null;
    }

    public final NavDestination findDestination(int destinationId) {
        NavDestination currentNode;
        if (this._graph == null) {
            return null;
        }
        NavGraph navGraph = this._graph;
        Intrinsics.checkNotNull(navGraph);
        if (navGraph.getId() == destinationId) {
            return this._graph;
        }
        NavBackStackEntry lastOrNull = this.backQueue.lastOrNull();
        if (lastOrNull == null || (currentNode = lastOrNull.getDestination()) == null) {
            NavGraph navGraph2 = this._graph;
            Intrinsics.checkNotNull(navGraph2);
            currentNode = navGraph2;
        }
        return findDestination(currentNode, destinationId);
    }

    private final NavDestination findDestination(NavDestination $this$findDestination, int destinationId) {
        NavGraph currentGraph;
        if ($this$findDestination.getId() == destinationId) {
            return $this$findDestination;
        }
        if ($this$findDestination instanceof NavGraph) {
            currentGraph = (NavGraph) $this$findDestination;
        } else {
            currentGraph = $this$findDestination.getParent();
            Intrinsics.checkNotNull(currentGraph);
        }
        return currentGraph.findNode(destinationId);
    }

    public final NavDestination findDestination(String route) {
        NavDestination currentNode;
        NavGraph currentGraph;
        Intrinsics.checkNotNullParameter(route, "route");
        if (this._graph == null) {
            return null;
        }
        NavGraph navGraph = this._graph;
        Intrinsics.checkNotNull(navGraph);
        if (!Intrinsics.areEqual((Object) navGraph.getRoute(), (Object) route)) {
            NavGraph navGraph2 = this._graph;
            Intrinsics.checkNotNull(navGraph2);
            if (navGraph2.matchDeepLink(route) == null) {
                NavBackStackEntry lastOrNull = this.backQueue.lastOrNull();
                if (lastOrNull == null || (currentNode = lastOrNull.getDestination()) == null) {
                    NavGraph navGraph3 = this._graph;
                    Intrinsics.checkNotNull(navGraph3);
                    currentNode = navGraph3;
                }
                if (currentNode instanceof NavGraph) {
                    currentGraph = (NavGraph) currentNode;
                } else {
                    currentGraph = currentNode.getParent();
                    Intrinsics.checkNotNull(currentGraph);
                }
                return currentGraph.findNode(route);
            }
        }
        return this._graph;
    }

    public void navigate(int resId) {
        navigate(resId, (Bundle) null);
    }

    public void navigate(int resId, Bundle args) {
        navigate(resId, args, (NavOptions) null);
    }

    public void navigate(int resId, Bundle args, NavOptions navOptions) {
        navigate(resId, args, navOptions, (Navigator.Extras) null);
    }

    public void navigate(int resId, Bundle args, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        NavDestination currentNode;
        NavOptions finalNavOptions = navOptions;
        if (this.backQueue.isEmpty()) {
            currentNode = this._graph;
        } else {
            currentNode = this.backQueue.last().getDestination();
        }
        if (currentNode != null) {
            int destId = resId;
            NavAction navAction = currentNode.getAction(resId);
            Bundle combinedArgs = null;
            if (navAction != null) {
                if (finalNavOptions == null) {
                    finalNavOptions = navAction.getNavOptions();
                }
                destId = navAction.getDestinationId();
                Bundle navActionArgs = navAction.getDefaultArguments();
                if (navActionArgs != null) {
                    combinedArgs = new Bundle();
                    combinedArgs.putAll(navActionArgs);
                }
            }
            if (args != null) {
                if (combinedArgs == null) {
                    combinedArgs = new Bundle();
                }
                combinedArgs.putAll(args);
            }
            if (destId != 0 || finalNavOptions == null || finalNavOptions.getPopUpToId() == -1) {
                boolean z = true;
                if (destId != 0) {
                    NavDestination node = findDestination(destId);
                    if (node == null) {
                        String dest = NavDestination.Companion.getDisplayName(this.context, destId);
                        if (navAction != null) {
                            z = false;
                        }
                        if (!z) {
                            throw new IllegalArgumentException(("Navigation destination " + dest + " referenced from action " + NavDestination.Companion.getDisplayName(this.context, resId) + " cannot be found from the current destination " + currentNode).toString());
                        }
                        throw new IllegalArgumentException("Navigation action/destination " + dest + " cannot be found from the current destination " + currentNode);
                    }
                    navigate(node, combinedArgs, finalNavOptions, navigatorExtras);
                    return;
                }
                Navigator.Extras extras = navigatorExtras;
                throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo".toString());
            }
            popBackStack(finalNavOptions.getPopUpToId(), finalNavOptions.isPopUpToInclusive());
            return;
        }
        Navigator.Extras extras2 = navigatorExtras;
        throw new IllegalStateException("no current navigation node");
    }

    public void navigate(Uri deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        navigate(new NavDeepLinkRequest(deepLink, (String) null, (String) null));
    }

    public void navigate(Uri deepLink, NavOptions navOptions) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        navigate(new NavDeepLinkRequest(deepLink, (String) null, (String) null), navOptions, (Navigator.Extras) null);
    }

    public void navigate(Uri deepLink, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        navigate(new NavDeepLinkRequest(deepLink, (String) null, (String) null), navOptions, navigatorExtras);
    }

    public void navigate(NavDeepLinkRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        navigate(request, (NavOptions) null);
    }

    public void navigate(NavDeepLinkRequest request, NavOptions navOptions) {
        Intrinsics.checkNotNullParameter(request, "request");
        navigate(request, navOptions, (Navigator.Extras) null);
    }

    public void navigate(NavDeepLinkRequest request, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        Intrinsics.checkNotNullParameter(request, "request");
        NavGraph navGraph = this._graph;
        Intrinsics.checkNotNull(navGraph);
        NavDestination.DeepLinkMatch deepLinkMatch = navGraph.matchDeepLink(request);
        if (deepLinkMatch != null) {
            Bundle args = deepLinkMatch.getDestination().addInDefaultArgs(deepLinkMatch.getMatchingArgs());
            if (args == null) {
                args = new Bundle();
            }
            NavDestination node = deepLinkMatch.getDestination();
            Intent intent = new Intent();
            Intent $this$navigate_u24lambda_u2433 = intent;
            $this$navigate_u24lambda_u2433.setDataAndType(request.getUri(), request.getMimeType());
            $this$navigate_u24lambda_u2433.setAction(request.getAction());
            args.putParcelable(KEY_DEEP_LINK_INTENT, intent);
            navigate(node, args, navOptions, navigatorExtras);
            return;
        }
        throw new IllegalArgumentException("Navigation destination that matches request " + request + " cannot be found in the navigation graph " + this._graph);
    }

    private final void navigate(NavDestination node, Bundle args, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        boolean launchSingleTop;
        boolean popped;
        boolean z;
        NavOptions navOptions2 = navOptions;
        Iterator it = this.navigatorState.values().iterator();
        while (true) {
            launchSingleTop = true;
            if (!it.hasNext()) {
                break;
            }
            ((NavControllerNavigatorState) it.next()).setNavigating(true);
        }
        boolean launchSingleTop2 = false;
        Ref.BooleanRef navigated = new Ref.BooleanRef();
        if (navOptions2 == null || navOptions2.getPopUpToId() == -1) {
            popped = false;
        } else {
            popped = popBackStackInternal(navOptions2.getPopUpToId(), navOptions2.isPopUpToInclusive(), navOptions2.shouldPopUpToSaveState());
        }
        Bundle finalArgs = node.addInDefaultArgs(args);
        if (!(navOptions2 != null && navOptions2.shouldRestoreState()) || !this.backStackMap.containsKey(Integer.valueOf(node.getId()))) {
            Navigator.Extras extras = navigatorExtras;
            if (!(navOptions2 != null && navOptions2.shouldLaunchSingleTop()) || !launchSingleTopInternal(node, args)) {
                launchSingleTop = false;
            }
            if (!launchSingleTop) {
                NavDestination navDestination = node;
                z = false;
                navigateInternal(this._navigatorProvider.getNavigator(node.getNavigatorName()), CollectionsKt.listOf(NavBackStackEntry.Companion.create$default(NavBackStackEntry.Companion, this.context, navDestination, finalArgs, getHostLifecycleState$navigation_runtime_release(), this.viewModel, (String) null, (Bundle) null, 96, (Object) null)), navOptions2, extras, new NavController$navigate$4(navigated, this, navDestination, finalArgs));
            } else {
                NavDestination navDestination2 = node;
                z = false;
            }
            launchSingleTop2 = launchSingleTop;
        } else {
            navigated.element = restoreStateInternal(node.getId(), finalArgs, navOptions2, navigatorExtras);
            NavDestination navDestination3 = node;
            z = false;
        }
        updateOnBackPressedCallbackEnabled();
        for (NavControllerNavigatorState state : this.navigatorState.values()) {
            state.setNavigating(z);
        }
        if (popped || navigated.element || launchSingleTop2) {
            dispatchOnDestinationChanged();
        } else {
            updateBackStackLifecycle$navigation_runtime_release();
        }
    }

    private final boolean launchSingleTopInternal(NavDestination node, Bundle args) {
        int nodeIndex;
        NavBackStackEntry it;
        NavDestination destination;
        NavBackStackEntry currentBackStackEntry = getCurrentBackStackEntry();
        if (!((currentBackStackEntry == null || (destination = currentBackStackEntry.getDestination()) == null || (node instanceof NavGraph ? NavGraph.Companion.findStartDestination((NavGraph) node).getId() : node.getId()) != destination.getId()) ? false : true)) {
            return false;
        }
        ArrayDeque<NavBackStackEntry> tempBackQueue = new ArrayDeque<>();
        List $this$indexOfLast$iv = this.backQueue;
        ListIterator iterator$iv = $this$indexOfLast$iv.listIterator($this$indexOfLast$iv.size());
        while (true) {
            if (!iterator$iv.hasPrevious()) {
                nodeIndex = -1;
                break;
            }
            if (((NavBackStackEntry) iterator$iv.previous()).getDestination() == node) {
                it = 1;
                continue;
            } else {
                it = null;
                continue;
            }
            if (it != null) {
                nodeIndex = iterator$iv.nextIndex();
                break;
            }
        }
        while (CollectionsKt.getLastIndex(this.backQueue) >= nodeIndex) {
            NavBackStackEntry oldEntry = this.backQueue.removeLast();
            unlinkChildFromParent$navigation_runtime_release(oldEntry);
            tempBackQueue.addFirst(new NavBackStackEntry(oldEntry, oldEntry.getDestination().addInDefaultArgs(args)));
        }
        for (NavBackStackEntry newEntry : tempBackQueue) {
            NavGraph parent = newEntry.getDestination().getParent();
            if (parent != null) {
                linkChildToParent(newEntry, getBackStackEntry(parent.getId()));
            }
            this.backQueue.add(newEntry);
        }
        for (NavBackStackEntry newEntry2 : tempBackQueue) {
            this._navigatorProvider.getNavigator(newEntry2.getDestination().getNavigatorName()).onLaunchSingleTop(newEntry2);
        }
        return true;
    }

    private final boolean restoreStateInternal(int id, Bundle args, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        if (!this.backStackMap.containsKey(Integer.valueOf(id))) {
            return false;
        }
        String backStackId = this.backStackMap.get(Integer.valueOf(id));
        CollectionsKt.removeAll(this.backStackMap.values(), new NavController$restoreStateInternal$1(backStackId));
        return executeRestoreState(instantiateBackStack((ArrayDeque) TypeIntrinsics.asMutableMap(this.backStackStates).remove(backStackId)), args, navOptions, navigatorExtras);
    }

    private final boolean restoreStateInternal(String route) {
        NavBackStackEntryState navBackStackEntryState;
        int id = NavDestination.Companion.createRoute(route).hashCode();
        if (this.backStackMap.containsKey(Integer.valueOf(id))) {
            return restoreStateInternal(id, (Bundle) null, (NavOptions) null, (Navigator.Extras) null);
        }
        NavDestination matchingDestination = findDestination(route);
        if (matchingDestination != null) {
            String backStackId = this.backStackMap.get(Integer.valueOf(matchingDestination.getId()));
            CollectionsKt.removeAll(this.backStackMap.values(), new NavController$restoreStateInternal$3(backStackId));
            ArrayDeque backStackState = (ArrayDeque) TypeIntrinsics.asMutableMap(this.backStackStates).remove(backStackId);
            NavDestination.DeepLinkMatch matchingDeepLink = matchingDestination.matchDeepLink(route);
            Intrinsics.checkNotNull(matchingDeepLink);
            if (!matchingDeepLink.hasMatchingArgs((backStackState == null || (navBackStackEntryState = (NavBackStackEntryState) backStackState.firstOrNull()) == null) ? null : navBackStackEntryState.getArgs())) {
                return false;
            }
            return executeRestoreState(instantiateBackStack(backStackState), (Bundle) null, (NavOptions) null, (Navigator.Extras) null);
        }
        throw new IllegalStateException(("Restore State failed: route " + route + " cannot be found from the current destination " + getCurrentDestination()).toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005c, code lost:
        r8 = (r8 = (androidx.navigation.NavBackStackEntry) kotlin.collections.CollectionsKt.last(r7)).getDestination();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean executeRestoreState(java.util.List<androidx.navigation.NavBackStackEntry> r13, android.os.Bundle r14, androidx.navigation.NavOptions r15, androidx.navigation.Navigator.Extras r16) {
        /*
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1 = r13
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 0
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Collection r3 = (java.util.Collection) r3
            r4 = r1
            r5 = 0
            java.util.Iterator r6 = r4.iterator()
        L_0x0018:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0032
            java.lang.Object r7 = r6.next()
            r8 = r7
            androidx.navigation.NavBackStackEntry r8 = (androidx.navigation.NavBackStackEntry) r8
            r9 = 0
            androidx.navigation.NavDestination r10 = r8.getDestination()
            boolean r8 = r10 instanceof androidx.navigation.NavGraph
            if (r8 != 0) goto L_0x0018
            r3.add(r7)
            goto L_0x0018
        L_0x0032:
            java.util.List r3 = (java.util.List) r3
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r1 = 0
            java.util.Iterator r2 = r3.iterator()
        L_0x003e:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0090
            java.lang.Object r4 = r2.next()
            r5 = r4
            androidx.navigation.NavBackStackEntry r5 = (androidx.navigation.NavBackStackEntry) r5
            r6 = 0
            java.lang.Object r7 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L_0x0067
            java.lang.Object r8 = kotlin.collections.CollectionsKt.last(r7)
            androidx.navigation.NavBackStackEntry r8 = (androidx.navigation.NavBackStackEntry) r8
            if (r8 == 0) goto L_0x0067
            androidx.navigation.NavDestination r8 = r8.getDestination()
            if (r8 == 0) goto L_0x0067
            java.lang.String r8 = r8.getNavigatorName()
            goto L_0x0068
        L_0x0067:
            r8 = 0
        L_0x0068:
            androidx.navigation.NavDestination r9 = r5.getDestination()
            java.lang.String r9 = r9.getNavigatorName()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r8, (java.lang.Object) r9)
            if (r9 == 0) goto L_0x007d
            r9 = r7
            java.util.Collection r9 = (java.util.Collection) r9
            r9.add(r5)
            goto L_0x008d
        L_0x007d:
            r9 = r0
            java.util.Collection r9 = (java.util.Collection) r9
            r10 = 1
            androidx.navigation.NavBackStackEntry[] r10 = new androidx.navigation.NavBackStackEntry[r10]
            r11 = 0
            r10[r11] = r5
            java.util.List r10 = kotlin.collections.CollectionsKt.mutableListOf(r10)
            r9.add(r10)
        L_0x008d:
            goto L_0x003e
        L_0x0090:
            kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef
            r1.<init>()
            r3 = r1
            java.util.Iterator r1 = r0.iterator()
        L_0x009b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00d8
            java.lang.Object r2 = r1.next()
            r8 = r2
            java.util.List r8 = (java.util.List) r8
            androidx.navigation.NavigatorProvider r2 = r12._navigatorProvider
            java.lang.Object r4 = kotlin.collections.CollectionsKt.first(r8)
            androidx.navigation.NavBackStackEntry r4 = (androidx.navigation.NavBackStackEntry) r4
            androidx.navigation.NavDestination r4 = r4.getDestination()
            java.lang.String r4 = r4.getNavigatorName()
            androidx.navigation.Navigator r9 = r2.getNavigator((java.lang.String) r4)
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            androidx.navigation.NavController$executeRestoreState$3 r2 = new androidx.navigation.NavController$executeRestoreState$3
            r6 = r12
            r4 = r13
            r7 = r14
            r2.<init>(r3, r4, r5, r6, r7)
            r4 = r2
            r2 = r5
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r7 = r15
            r6 = r8
            r5 = r9
            r8 = r16
            r9 = r4
            r4 = r12
            r4.navigateInternal(r5, r6, r7, r8, r9)
            goto L_0x009b
        L_0x00d8:
            boolean r1 = r3.element
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.executeRestoreState(java.util.List, android.os.Bundle, androidx.navigation.NavOptions, androidx.navigation.Navigator$Extras):boolean");
    }

    private final List<NavBackStackEntry> instantiateBackStack(ArrayDeque<NavBackStackEntryState> backStackState) {
        NavDestination navDestination;
        List<NavBackStackEntry> arrayList = new ArrayList<>();
        NavBackStackEntry lastOrNull = this.backQueue.lastOrNull();
        if (lastOrNull == null || (navDestination = lastOrNull.getDestination()) == null) {
            navDestination = getGraph();
        }
        if (backStackState != null) {
            for (NavBackStackEntryState state : backStackState) {
                NavDestination node = findDestination(navDestination, state.getDestinationId());
                if (node != null) {
                    arrayList.add(state.instantiate(this.context, node, getHostLifecycleState$navigation_runtime_release(), this.viewModel));
                    navDestination = node;
                } else {
                    throw new IllegalStateException(("Restore State failed: destination " + NavDestination.Companion.getDisplayName(this.context, state.getDestinationId()) + " cannot be found from the current destination " + navDestination).toString());
                }
            }
        }
        return arrayList;
    }

    static /* synthetic */ void addEntryToBackStack$default(NavController navController, NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List list, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                list = CollectionsKt.emptyList();
            }
            navController.addEntryToBackStack(navDestination, bundle, navBackStackEntry, list);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEntryToBackStack");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:2:0x000c A[LOOP:0: B:2:0x000c->B:7:0x003c, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void addEntryToBackStack(androidx.navigation.NavDestination r31, android.os.Bundle r32, androidx.navigation.NavBackStackEntry r33, java.util.List<androidx.navigation.NavBackStackEntry> r34) {
        /*
            r30 = this;
            r0 = r30
            r6 = r31
            androidx.navigation.NavDestination r7 = r33.getDestination()
            boolean r1 = r7 instanceof androidx.navigation.FloatingWindow
            if (r1 != 0) goto L_0x003e
        L_0x000c:
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x003e
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            java.lang.Object r1 = r1.last()
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            androidx.navigation.NavDestination r1 = r1.getDestination()
            boolean r1 = r1 instanceof androidx.navigation.FloatingWindow
            if (r1 == 0) goto L_0x003e
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            java.lang.Object r1 = r1.last()
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            androidx.navigation.NavDestination r1 = r1.getDestination()
            int r1 = r1.getId()
            r4 = 4
            r5 = 0
            r2 = 1
            r3 = 0
            boolean r1 = popBackStackInternal$default(r0, r1, r2, r3, r4, r5)
            if (r1 != 0) goto L_0x000c
        L_0x003e:
            kotlin.collections.ArrayDeque r1 = new kotlin.collections.ArrayDeque
            r1.<init>()
            r2 = r7
            boolean r3 = r6 instanceof androidx.navigation.NavGraph
            r17 = 0
            if (r3 == 0) goto L_0x00f3
            r18 = r2
        L_0x004c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r18)
            androidx.navigation.NavGraph r2 = r18.getParent()
            if (r2 == 0) goto L_0x00da
            r3 = r34
            r4 = 0
            int r5 = r3.size()
            java.util.ListIterator r5 = r3.listIterator(r5)
        L_0x0060:
            boolean r8 = r5.hasPrevious()
            if (r8 == 0) goto L_0x0079
            java.lang.Object r8 = r5.previous()
            r9 = r8
            androidx.navigation.NavBackStackEntry r9 = (androidx.navigation.NavBackStackEntry) r9
            r10 = 0
            androidx.navigation.NavDestination r11 = r9.getDestination()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r11, (java.lang.Object) r2)
            if (r9 == 0) goto L_0x0060
            goto L_0x007b
        L_0x0079:
            r8 = r17
        L_0x007b:
            androidx.navigation.NavBackStackEntry r8 = (androidx.navigation.NavBackStackEntry) r8
            if (r8 != 0) goto L_0x009f
            r3 = r7
            androidx.navigation.NavBackStackEntry$Companion r7 = androidx.navigation.NavBackStackEntry.Companion
            android.content.Context r8 = r0.context
            r9 = r2
            androidx.navigation.NavDestination r9 = (androidx.navigation.NavDestination) r9
            androidx.lifecycle.Lifecycle$State r11 = r0.getHostLifecycleState$navigation_runtime_release()
            androidx.navigation.NavControllerViewModel r4 = r0.viewModel
            r12 = r4
            androidx.navigation.NavViewModelStoreProvider r12 = (androidx.navigation.NavViewModelStoreProvider) r12
            r15 = 96
            r16 = 0
            r13 = 0
            r14 = 0
            r10 = r32
            r19 = r3
            androidx.navigation.NavBackStackEntry r8 = androidx.navigation.NavBackStackEntry.Companion.create$default(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L_0x00a3
        L_0x009f:
            r10 = r32
            r19 = r7
        L_0x00a3:
            r1.addFirst(r8)
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r3 = r0.backQueue
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x00d5
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r3 = r0.backQueue
            java.lang.Object r3 = r3.last()
            androidx.navigation.NavBackStackEntry r3 = (androidx.navigation.NavBackStackEntry) r3
            androidx.navigation.NavDestination r3 = r3.getDestination()
            if (r3 != r2) goto L_0x00d5
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r3 = r0.backQueue
            java.lang.Object r3 = r3.last()
            androidx.navigation.NavBackStackEntry r3 = (androidx.navigation.NavBackStackEntry) r3
            r4 = 6
            r5 = 0
            r7 = r2
            r2 = 0
            r9 = r1
            r1 = r3
            r3 = 0
            r11 = r7
            r7 = r33
            popEntryFromBackStack$default(r0, r1, r2, r3, r4, r5)
            goto L_0x00e2
        L_0x00d5:
            r7 = r33
            r9 = r1
            r11 = r2
            goto L_0x00e2
        L_0x00da:
            r10 = r32
            r9 = r1
            r11 = r2
            r19 = r7
            r7 = r33
        L_0x00e2:
            r1 = r11
            androidx.navigation.NavDestination r1 = (androidx.navigation.NavDestination) r1
            if (r1 == 0) goto L_0x00f1
            if (r1 != r6) goto L_0x00ea
            goto L_0x00f1
        L_0x00ea:
            r18 = r1
            r1 = r9
            r7 = r19
            goto L_0x004c
        L_0x00f1:
            r2 = r1
            goto L_0x00fa
        L_0x00f3:
            r10 = r32
            r9 = r1
            r19 = r7
            r7 = r33
        L_0x00fa:
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto L_0x0103
            r1 = r19
            goto L_0x010d
        L_0x0103:
            java.lang.Object r1 = r9.first()
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            androidx.navigation.NavDestination r1 = r1.getDestination()
        L_0x010d:
            r8 = r1
        L_0x010e:
            r11 = 0
            if (r8 == 0) goto L_0x0187
            int r1 = r8.getId()
            androidx.navigation.NavDestination r1 = r0.findDestination((int) r1)
            if (r1 == r8) goto L_0x0187
            androidx.navigation.NavGraph r1 = r8.getParent()
            if (r1 == 0) goto L_0x0183
            if (r10 == 0) goto L_0x012b
            boolean r2 = r10.isEmpty()
            r3 = 1
            if (r2 != r3) goto L_0x012b
            r11 = r3
        L_0x012b:
            if (r11 == 0) goto L_0x0130
            r2 = r17
            goto L_0x0131
        L_0x0130:
            r2 = r10
        L_0x0131:
            r3 = r34
            r4 = 0
            int r5 = r3.size()
            java.util.ListIterator r5 = r3.listIterator(r5)
        L_0x013c:
            boolean r11 = r5.hasPrevious()
            if (r11 == 0) goto L_0x0155
            java.lang.Object r11 = r5.previous()
            r12 = r11
            androidx.navigation.NavBackStackEntry r12 = (androidx.navigation.NavBackStackEntry) r12
            r13 = 0
            androidx.navigation.NavDestination r14 = r12.getDestination()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r14, (java.lang.Object) r1)
            if (r12 == 0) goto L_0x013c
            goto L_0x0157
        L_0x0155:
            r11 = r17
        L_0x0157:
            androidx.navigation.NavBackStackEntry r11 = (androidx.navigation.NavBackStackEntry) r11
            if (r11 != 0) goto L_0x017f
            androidx.navigation.NavBackStackEntry$Companion r20 = androidx.navigation.NavBackStackEntry.Companion
            android.content.Context r3 = r0.context
            r22 = r1
            androidx.navigation.NavDestination r22 = (androidx.navigation.NavDestination) r22
            android.os.Bundle r23 = r1.addInDefaultArgs(r2)
            androidx.lifecycle.Lifecycle$State r24 = r0.getHostLifecycleState$navigation_runtime_release()
            androidx.navigation.NavControllerViewModel r4 = r0.viewModel
            r25 = r4
            androidx.navigation.NavViewModelStoreProvider r25 = (androidx.navigation.NavViewModelStoreProvider) r25
            r28 = 96
            r29 = 0
            r26 = 0
            r27 = 0
            r21 = r3
            androidx.navigation.NavBackStackEntry r11 = androidx.navigation.NavBackStackEntry.Companion.create$default(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
        L_0x017f:
            r9.addFirst(r11)
        L_0x0183:
            r8 = r1
            androidx.navigation.NavDestination r8 = (androidx.navigation.NavDestination) r8
            goto L_0x010e
        L_0x0187:
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto L_0x0190
            r1 = r19
            goto L_0x019a
        L_0x0190:
            java.lang.Object r1 = r9.first()
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            androidx.navigation.NavDestination r1 = r1.getDestination()
        L_0x019a:
            r12 = r1
        L_0x019c:
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x01e1
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            java.lang.Object r1 = r1.last()
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            androidx.navigation.NavDestination r1 = r1.getDestination()
            boolean r1 = r1 instanceof androidx.navigation.NavGraph
            if (r1 == 0) goto L_0x01e1
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            java.lang.Object r1 = r1.last()
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            androidx.navigation.NavDestination r1 = r1.getDestination()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.navigation.NavGraph"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            androidx.navigation.NavGraph r1 = (androidx.navigation.NavGraph) r1
            int r2 = r12.getId()
            androidx.navigation.NavDestination r1 = r1.findNode((int) r2, (boolean) r11)
            if (r1 != 0) goto L_0x01e1
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            java.lang.Object r1 = r1.last()
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            popEntryFromBackStack$default(r0, r1, r2, r3, r4, r5)
            goto L_0x019c
        L_0x01e1:
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            java.lang.Object r1 = r1.firstOrNull()
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            if (r1 != 0) goto L_0x01f1
            java.lang.Object r1 = r9.firstOrNull()
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
        L_0x01f1:
            if (r1 == 0) goto L_0x01f8
            androidx.navigation.NavDestination r2 = r1.getDestination()
            goto L_0x01fa
        L_0x01f8:
            r2 = r17
        L_0x01fa:
            androidx.navigation.NavGraph r3 = r0._graph
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r2, (java.lang.Object) r3)
            if (r2 != 0) goto L_0x0265
            r2 = r34
            r3 = 0
            int r4 = r2.size()
            java.util.ListIterator r4 = r2.listIterator(r4)
        L_0x020d:
            boolean r5 = r4.hasPrevious()
            if (r5 == 0) goto L_0x022d
            java.lang.Object r5 = r4.previous()
            r11 = r5
            androidx.navigation.NavBackStackEntry r11 = (androidx.navigation.NavBackStackEntry) r11
            r13 = 0
            androidx.navigation.NavDestination r14 = r11.getDestination()
            androidx.navigation.NavGraph r15 = r0._graph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r15)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r14, (java.lang.Object) r15)
            if (r11 == 0) goto L_0x020d
            r17 = r5
            goto L_0x022e
        L_0x022d:
        L_0x022e:
            androidx.navigation.NavBackStackEntry r17 = (androidx.navigation.NavBackStackEntry) r17
            if (r17 != 0) goto L_0x0260
            androidx.navigation.NavBackStackEntry$Companion r20 = androidx.navigation.NavBackStackEntry.Companion
            android.content.Context r2 = r0.context
            androidx.navigation.NavGraph r3 = r0._graph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r22 = r3
            androidx.navigation.NavDestination r22 = (androidx.navigation.NavDestination) r22
            androidx.navigation.NavGraph r3 = r0._graph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            android.os.Bundle r23 = r3.addInDefaultArgs(r10)
            androidx.lifecycle.Lifecycle$State r24 = r0.getHostLifecycleState$navigation_runtime_release()
            androidx.navigation.NavControllerViewModel r3 = r0.viewModel
            r25 = r3
            androidx.navigation.NavViewModelStoreProvider r25 = (androidx.navigation.NavViewModelStoreProvider) r25
            r28 = 96
            r29 = 0
            r26 = 0
            r27 = 0
            r21 = r2
            androidx.navigation.NavBackStackEntry r17 = androidx.navigation.NavBackStackEntry.Companion.create$default(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
        L_0x0260:
            r2 = r17
            r9.addFirst(r2)
        L_0x0265:
            r2 = r9
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = 0
            java.util.Iterator r4 = r2.iterator()
        L_0x026d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x02c3
            java.lang.Object r5 = r4.next()
            r11 = r5
            androidx.navigation.NavBackStackEntry r11 = (androidx.navigation.NavBackStackEntry) r11
            r13 = 0
            androidx.navigation.NavigatorProvider r14 = r0._navigatorProvider
            androidx.navigation.NavDestination r15 = r11.getDestination()
            java.lang.String r15 = r15.getNavigatorName()
            androidx.navigation.Navigator r14 = r14.getNavigator((java.lang.String) r15)
            java.util.Map<androidx.navigation.Navigator<? extends androidx.navigation.NavDestination>, androidx.navigation.NavController$NavControllerNavigatorState> r15 = r0.navigatorState
            java.lang.Object r15 = r15.get(r14)
            if (r15 == 0) goto L_0x0299
            androidx.navigation.NavController$NavControllerNavigatorState r15 = (androidx.navigation.NavController.NavControllerNavigatorState) r15
            r15.addInternal(r11)
            goto L_0x026d
        L_0x0299:
            r4 = 0
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r16 = r1
            java.lang.String r1 = "NavigatorBackStack for "
            java.lang.StringBuilder r1 = r15.append(r1)
            java.lang.String r15 = r6.getNavigatorName()
            java.lang.StringBuilder r1 = r1.append(r15)
            java.lang.String r15 = " should already be created"
            java.lang.StringBuilder r1 = r1.append(r15)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r1 = r1.toString()
            r4.<init>(r1)
            throw r4
        L_0x02c3:
            r16 = r1
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            r1.addAll(r2)
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r1 = r0.backQueue
            r1.add(r7)
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.plus(r1, r7)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 0
            java.util.Iterator r3 = r1.iterator()
        L_0x02e0:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0306
            java.lang.Object r4 = r3.next()
            r5 = r4
            androidx.navigation.NavBackStackEntry r5 = (androidx.navigation.NavBackStackEntry) r5
            r11 = 0
            androidx.navigation.NavDestination r13 = r5.getDestination()
            androidx.navigation.NavGraph r13 = r13.getParent()
            if (r13 == 0) goto L_0x0303
            int r14 = r13.getId()
            androidx.navigation.NavBackStackEntry r14 = r0.getBackStackEntry((int) r14)
            r0.linkChildToParent(r5, r14)
        L_0x0303:
            goto L_0x02e0
        L_0x0306:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.addEntryToBackStack(androidx.navigation.NavDestination, android.os.Bundle, androidx.navigation.NavBackStackEntry, java.util.List):void");
    }

    public void navigate(NavDirections directions) {
        Intrinsics.checkNotNullParameter(directions, "directions");
        navigate(directions.getActionId(), directions.getArguments(), (NavOptions) null);
    }

    public void navigate(NavDirections directions, NavOptions navOptions) {
        Intrinsics.checkNotNullParameter(directions, "directions");
        navigate(directions.getActionId(), directions.getArguments(), navOptions);
    }

    public void navigate(NavDirections directions, Navigator.Extras navigatorExtras) {
        Intrinsics.checkNotNullParameter(directions, "directions");
        Intrinsics.checkNotNullParameter(navigatorExtras, "navigatorExtras");
        navigate(directions.getActionId(), directions.getArguments(), (NavOptions) null, navigatorExtras);
    }

    public final void navigate(String route, Function1<? super NavOptionsBuilder, Unit> builder) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(builder, "builder");
        navigate$default(this, route, NavOptionsBuilderKt.navOptions(builder), (Navigator.Extras) null, 4, (Object) null);
    }

    public static /* synthetic */ void navigate$default(NavController navController, String str, NavOptions navOptions, Navigator.Extras extras, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                navOptions = null;
            }
            if ((i & 4) != 0) {
                extras = null;
            }
            navController.navigate(str, navOptions, extras);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
    }

    public final void navigate(String route, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        Intrinsics.checkNotNullParameter(route, "route");
        NavDeepLinkRequest.Builder.Companion companion = NavDeepLinkRequest.Builder.Companion;
        Uri parse = Uri.parse(NavDestination.Companion.createRoute(route));
        Intrinsics.checkExpressionValueIsNotNull(parse, "Uri.parse(this)");
        navigate(companion.fromUri(parse).build(), navOptions, navigatorExtras);
    }

    public NavDeepLinkBuilder createDeepLink() {
        return new NavDeepLinkBuilder(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: androidx.navigation.NavBackStackEntryState} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.Bundle saveState() {
        /*
            r17 = this;
            r0 = r17
            r1 = 0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            androidx.navigation.NavigatorProvider r4 = r0._navigatorProvider
            java.util.Map r4 = r4.getNavigators()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x001b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0040
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r5.getValue()
            androidx.navigation.Navigator r5 = (androidx.navigation.Navigator) r5
            android.os.Bundle r7 = r5.onSaveState()
            if (r7 == 0) goto L_0x001b
            r2.add(r6)
            r3.putBundle(r6, r7)
            goto L_0x001b
        L_0x0040:
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x0059
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r1 = r4
            java.lang.String r4 = "android-support-nav:controller:navigatorState:names"
            r3.putStringArrayList(r4, r2)
            java.lang.String r4 = "android-support-nav:controller:navigatorState"
            r1.putBundle(r4, r3)
        L_0x0059:
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r4 = r0.backQueue
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x0096
            if (r1 != 0) goto L_0x006b
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r1 = r4
        L_0x006b:
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r4 = r0.backQueue
            int r4 = r4.size()
            android.os.Parcelable[] r4 = new android.os.Parcelable[r4]
            r5 = 0
            kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntry> r6 = r0.backQueue
            java.util.Iterator r6 = r6.iterator()
        L_0x007a:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0091
            java.lang.Object r7 = r6.next()
            androidx.navigation.NavBackStackEntry r7 = (androidx.navigation.NavBackStackEntry) r7
            int r8 = r5 + 1
            androidx.navigation.NavBackStackEntryState r9 = new androidx.navigation.NavBackStackEntryState
            r9.<init>((androidx.navigation.NavBackStackEntry) r7)
            r4[r5] = r9
            r5 = r8
            goto L_0x007a
        L_0x0091:
            java.lang.String r6 = "android-support-nav:controller:backStack"
            r1.putParcelableArray(r6, r4)
        L_0x0096:
            java.util.Map<java.lang.Integer, java.lang.String> r4 = r0.backStackMap
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x00f0
            if (r1 != 0) goto L_0x00a6
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r1 = r4
        L_0x00a6:
            java.util.Map<java.lang.Integer, java.lang.String> r4 = r0.backStackMap
            int r4 = r4.size()
            int[] r4 = new int[r4]
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            java.util.Map<java.lang.Integer, java.lang.String> r7 = r0.backStackMap
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x00be:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00e6
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getKey()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            java.lang.Object r8 = r8.getValue()
            java.lang.String r8 = (java.lang.String) r8
            int r10 = r6 + 1
            r4[r6] = r9
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            r6.add(r8)
            r6 = r10
            goto L_0x00be
        L_0x00e6:
            java.lang.String r7 = "android-support-nav:controller:backStackDestIds"
            r1.putIntArray(r7, r4)
            java.lang.String r7 = "android-support-nav:controller:backStackIds"
            r1.putStringArrayList(r7, r5)
        L_0x00f0:
            java.util.Map<java.lang.String, kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntryState>> r4 = r0.backStackStates
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x0174
            if (r1 != 0) goto L_0x0100
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r1 = r4
        L_0x0100:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Map<java.lang.String, kotlin.collections.ArrayDeque<androidx.navigation.NavBackStackEntryState>> r5 = r0.backStackStates
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x010f:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x016f
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r6.getValue()
            kotlin.collections.ArrayDeque r6 = (kotlin.collections.ArrayDeque) r6
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            r8.add(r7)
            int r8 = r6.size()
            android.os.Parcelable[] r8 = new android.os.Parcelable[r8]
            r9 = r6
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            r10 = 0
            r11 = 0
            java.util.Iterator r12 = r9.iterator()
        L_0x013c:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L_0x0157
            java.lang.Object r13 = r12.next()
            int r14 = r11 + 1
            if (r11 >= 0) goto L_0x014d
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L_0x014d:
            r15 = r13
            androidx.navigation.NavBackStackEntryState r15 = (androidx.navigation.NavBackStackEntryState) r15
            r16 = 0
            r8[r11] = r15
            r11 = r14
            goto L_0x013c
        L_0x0157:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "android-support-nav:controller:backStackStates:"
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.StringBuilder r9 = r9.append(r7)
            java.lang.String r9 = r9.toString()
            r1.putParcelableArray(r9, r8)
            goto L_0x010f
        L_0x016f:
            java.lang.String r5 = "android-support-nav:controller:backStackStates"
            r1.putStringArrayList(r5, r4)
        L_0x0174:
            boolean r4 = r0.deepLinkHandled
            if (r4 == 0) goto L_0x0187
            if (r1 != 0) goto L_0x0180
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r1 = r4
        L_0x0180:
            java.lang.String r4 = "android-support-nav:controller:deepLinkHandled"
            boolean r5 = r0.deepLinkHandled
            r1.putBoolean(r4, r5)
        L_0x0187:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.saveState():android.os.Bundle");
    }

    public void restoreState(Bundle navState) {
        int[] backStackDestIds;
        ArrayList backStackIds;
        Bundle bundle = navState;
        if (bundle != null) {
            bundle.setClassLoader(this.context.getClassLoader());
            this.navigatorStateToRestore = bundle.getBundle(KEY_NAVIGATOR_STATE);
            this.backStackToRestore = bundle.getParcelableArray(KEY_BACK_STACK);
            this.backStackStates.clear();
            int[] backStackDestIds2 = bundle.getIntArray(KEY_BACK_STACK_DEST_IDS);
            ArrayList backStackIds2 = bundle.getStringArrayList(KEY_BACK_STACK_IDS);
            if (!(backStackDestIds2 == null || backStackIds2 == null)) {
                int[] $this$forEachIndexed$iv = backStackDestIds2;
                int index$iv = 0;
                int length = $this$forEachIndexed$iv.length;
                int i = 0;
                while (i < length) {
                    this.backStackMap.put(Integer.valueOf($this$forEachIndexed$iv[i]), backStackIds2.get(index$iv));
                    i++;
                    index$iv++;
                }
            }
            ArrayList<String> backStackStateIds = bundle.getStringArrayList(KEY_BACK_STACK_STATES_IDS);
            if (backStackStateIds != null) {
                for (String id : backStackStateIds) {
                    Parcelable[] backStackState = bundle.getParcelableArray(KEY_BACK_STACK_STATES_PREFIX + id);
                    if (backStackState != null) {
                        Map<String, ArrayDeque<NavBackStackEntryState>> map = this.backStackStates;
                        Intrinsics.checkNotNullExpressionValue(id, "id");
                        ArrayDeque arrayDeque = new ArrayDeque(backStackState.length);
                        ArrayDeque $this$restoreState_u24lambda_u2454_u24lambda_u2453 = arrayDeque;
                        Iterator it = ArrayIteratorKt.iterator(backStackState);
                        while (it.hasNext()) {
                            int[] backStackDestIds3 = backStackDestIds2;
                            Parcelable parcelable = (Parcelable) it.next();
                            Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                            $this$restoreState_u24lambda_u2454_u24lambda_u2453.add((NavBackStackEntryState) parcelable);
                            backStackIds2 = backStackIds2;
                            backStackDestIds2 = backStackDestIds3;
                        }
                        backStackDestIds = backStackDestIds2;
                        backStackIds = backStackIds2;
                        map.put(id, arrayDeque);
                    } else {
                        backStackDestIds = backStackDestIds2;
                        backStackIds = backStackIds2;
                    }
                    backStackIds2 = backStackIds;
                    backStackDestIds2 = backStackDestIds;
                }
                ArrayList arrayList = backStackIds2;
            } else {
                ArrayList arrayList2 = backStackIds2;
            }
            this.deepLinkHandled = bundle.getBoolean(KEY_DEEP_LINK_HANDLED);
        }
    }

    public void setLifecycleOwner(LifecycleOwner owner) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (!Intrinsics.areEqual((Object) owner, (Object) this.lifecycleOwner)) {
            LifecycleOwner lifecycleOwner2 = this.lifecycleOwner;
            if (!(lifecycleOwner2 == null || (lifecycle = lifecycleOwner2.getLifecycle()) == null)) {
                lifecycle.removeObserver(this.lifecycleObserver);
            }
            this.lifecycleOwner = owner;
            owner.getLifecycle().addObserver(this.lifecycleObserver);
        }
    }

    public void setOnBackPressedDispatcher(OnBackPressedDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        if (!Intrinsics.areEqual((Object) dispatcher, (Object) this.onBackPressedDispatcher)) {
            LifecycleOwner lifecycleOwner2 = this.lifecycleOwner;
            if (lifecycleOwner2 != null) {
                this.onBackPressedCallback.remove();
                this.onBackPressedDispatcher = dispatcher;
                dispatcher.addCallback(lifecycleOwner2, this.onBackPressedCallback);
                Lifecycle $this$setOnBackPressedDispatcher_u24lambda_u2456 = lifecycleOwner2.getLifecycle();
                $this$setOnBackPressedDispatcher_u24lambda_u2456.removeObserver(this.lifecycleObserver);
                $this$setOnBackPressedDispatcher_u24lambda_u2456.addObserver(this.lifecycleObserver);
                return;
            }
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()".toString());
        }
    }

    public void enableOnBackPressed(boolean enabled) {
        this.enableOnBackPressedCallback = enabled;
        updateOnBackPressedCallbackEnabled();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
        if (getDestinationCountOnBackStack() > 1) goto L_0x000f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void updateOnBackPressedCallbackEnabled() {
        /*
            r3 = this;
            androidx.activity.OnBackPressedCallback r0 = r3.onBackPressedCallback
            boolean r1 = r3.enableOnBackPressedCallback
            if (r1 == 0) goto L_0x000e
            int r1 = r3.getDestinationCountOnBackStack()
            r2 = 1
            if (r1 <= r2) goto L_0x000e
            goto L_0x000f
        L_0x000e:
            r2 = 0
        L_0x000f:
            r0.setEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.updateOnBackPressedCallbackEnabled():void");
    }

    public void setViewModelStore(ViewModelStore viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        if (!Intrinsics.areEqual((Object) this.viewModel, (Object) NavControllerViewModel.Companion.getInstance(viewModelStore))) {
            if (this.backQueue.isEmpty()) {
                this.viewModel = NavControllerViewModel.Companion.getInstance(viewModelStore);
                return;
            }
            throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
        }
    }

    public ViewModelStoreOwner getViewModelStoreOwner(int navGraphId) {
        if (this.viewModel != null) {
            NavBackStackEntry lastFromBackStack = getBackStackEntry(navGraphId);
            if (lastFromBackStack.getDestination() instanceof NavGraph) {
                return lastFromBackStack;
            }
            throw new IllegalArgumentException(("No NavGraph with ID " + navGraphId + " is on the NavController's back stack").toString());
        }
        throw new IllegalStateException("You must call setViewModelStore() before calling getViewModelStoreOwner().".toString());
    }

    public NavBackStackEntry getBackStackEntry(int destinationId) {
        Object element$iv;
        boolean z;
        List $this$lastOrNull$iv = this.backQueue;
        ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
        while (true) {
            if (!iterator$iv.hasPrevious()) {
                element$iv = null;
                break;
            }
            element$iv = iterator$iv.previous();
            if (((NavBackStackEntry) element$iv).getDestination().getId() == destinationId) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        NavBackStackEntry lastFromBackStack = (NavBackStackEntry) element$iv;
        if (lastFromBackStack != null) {
            return lastFromBackStack;
        }
        throw new IllegalArgumentException(("No destination with ID " + destinationId + " is on the NavController's back stack. The current destination is " + getCurrentDestination()).toString());
    }

    public final NavBackStackEntry getBackStackEntry(String route) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(route, "route");
        List $this$lastOrNull$iv = this.backQueue;
        ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
        while (true) {
            if (!iterator$iv.hasPrevious()) {
                element$iv = null;
                break;
            }
            element$iv = iterator$iv.previous();
            NavBackStackEntry entry = (NavBackStackEntry) element$iv;
            if (entry.getDestination().hasRoute(route, entry.getArguments())) {
                break;
            }
        }
        NavBackStackEntry lastFromBackStack = (NavBackStackEntry) element$iv;
        if (lastFromBackStack != null) {
            return lastFromBackStack;
        }
        throw new IllegalArgumentException(("No destination with route " + route + " is on the NavController's back stack. The current destination is " + getCurrentDestination()).toString());
    }

    public NavBackStackEntry getCurrentBackStackEntry() {
        return this.backQueue.lastOrNull();
    }

    public final Flow<NavBackStackEntry> getCurrentBackStackEntryFlow() {
        return this.currentBackStackEntryFlow;
    }

    public NavBackStackEntry getPreviousBackStackEntry() {
        Object element$iv;
        Iterator iterator = CollectionsKt.reversed(this.backQueue).iterator();
        if (iterator.hasNext()) {
            iterator.next();
        }
        Iterator it = SequencesKt.asSequence(iterator).iterator();
        while (true) {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            if (!(((NavBackStackEntry) element$iv).getDestination() instanceof NavGraph)) {
                break;
            }
        }
        return (NavBackStackEntry) element$iv;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00048\u0006XT¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u00020\u00048\u0006XT¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0002R\u0010\u0010\f\u001a\u00020\u00048\u0006XT¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u00048\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/navigation/NavController$Companion;", "", "()V", "KEY_BACK_STACK", "", "KEY_BACK_STACK_DEST_IDS", "KEY_BACK_STACK_IDS", "KEY_BACK_STACK_STATES_IDS", "KEY_BACK_STACK_STATES_PREFIX", "KEY_DEEP_LINK_ARGS", "KEY_DEEP_LINK_EXTRAS", "getKEY_DEEP_LINK_EXTRAS$annotations", "KEY_DEEP_LINK_HANDLED", "KEY_DEEP_LINK_IDS", "KEY_DEEP_LINK_INTENT", "KEY_NAVIGATOR_STATE", "KEY_NAVIGATOR_STATE_NAMES", "TAG", "deepLinkSaveState", "", "enableDeepLinkSaveState", "", "saveState", "navigation-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: NavController.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getKEY_DEEP_LINK_EXTRAS$annotations() {
        }

        private Companion() {
        }

        @JvmStatic
        @NavDeepLinkSaveStateControl
        public final void enableDeepLinkSaveState(boolean saveState) {
            NavController.deepLinkSaveState = saveState;
        }
    }
}
