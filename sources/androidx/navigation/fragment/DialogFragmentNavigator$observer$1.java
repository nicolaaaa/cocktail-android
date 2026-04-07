package androidx.navigation.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"androidx/navigation/fragment/DialogFragmentNavigator$observer$1", "Landroidx/lifecycle/LifecycleEventObserver;", "onStateChanged", "", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "navigation-fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: DialogFragmentNavigator.kt */
public final class DialogFragmentNavigator$observer$1 implements LifecycleEventObserver {
    final /* synthetic */ DialogFragmentNavigator this$0;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* compiled from: DialogFragmentNavigator.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    DialogFragmentNavigator$observer$1(DialogFragmentNavigator $receiver) {
        this.this$0 = $receiver;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v15, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onStateChanged(androidx.lifecycle.LifecycleOwner r12, androidx.lifecycle.Lifecycle.Event r13) {
        /*
            r11 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            int[] r0 = androidx.navigation.fragment.DialogFragmentNavigator$observer$1.WhenMappings.$EnumSwitchMapping$0
            int r1 = r13.ordinal()
            r0 = r0[r1]
            r1 = 0
            switch(r0) {
                case 1: goto L_0x0139;
                case 2: goto L_0x00ef;
                case 3: goto L_0x006d;
                case 4: goto L_0x0019;
                default: goto L_0x0017;
            }
        L_0x0017:
            goto L_0x0184
        L_0x0019:
            r0 = r12
            androidx.fragment.app.DialogFragment r0 = (androidx.fragment.app.DialogFragment) r0
            androidx.navigation.fragment.DialogFragmentNavigator r1 = r11.this$0
            androidx.navigation.NavigatorState r1 = r1.getState()
            kotlinx.coroutines.flow.StateFlow r1 = r1.getTransitionsInProgress()
            java.lang.Object r1 = r1.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 0
            r3 = 0
            java.util.Iterator r4 = r1.iterator()
        L_0x0032:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0050
            java.lang.Object r5 = r4.next()
            r6 = r5
            androidx.navigation.NavBackStackEntry r6 = (androidx.navigation.NavBackStackEntry) r6
            r7 = 0
            java.lang.String r8 = r6.getId()
            java.lang.String r9 = r0.getTag()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r8, (java.lang.Object) r9)
            if (r6 == 0) goto L_0x0032
            r3 = r5
            goto L_0x0032
        L_0x0050:
            r1 = r3
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            if (r1 == 0) goto L_0x0061
            androidx.navigation.fragment.DialogFragmentNavigator r2 = r11.this$0
            r3 = r1
            r4 = 0
            androidx.navigation.NavigatorState r2 = r2.getState()
            r2.markTransitionComplete(r3)
        L_0x0061:
            androidx.lifecycle.Lifecycle r2 = r0.getLifecycle()
            r3 = r11
            androidx.lifecycle.LifecycleObserver r3 = (androidx.lifecycle.LifecycleObserver) r3
            r2.removeObserver(r3)
            goto L_0x0184
        L_0x006d:
            r0 = r12
            androidx.fragment.app.DialogFragment r0 = (androidx.fragment.app.DialogFragment) r0
            android.app.Dialog r2 = r0.requireDialog()
            boolean r2 = r2.isShowing()
            if (r2 != 0) goto L_0x0184
            androidx.navigation.fragment.DialogFragmentNavigator r2 = r11.this$0
            androidx.navigation.NavigatorState r2 = r2.getState()
            kotlinx.coroutines.flow.StateFlow r2 = r2.getBackStack()
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            r3 = r2
            r4 = 0
            int r5 = r3.size()
            java.util.ListIterator r5 = r3.listIterator(r5)
        L_0x0094:
            boolean r6 = r5.hasPrevious()
            if (r6 == 0) goto L_0x00b1
            java.lang.Object r6 = r5.previous()
            r7 = r6
            androidx.navigation.NavBackStackEntry r7 = (androidx.navigation.NavBackStackEntry) r7
            r8 = 0
            java.lang.String r9 = r7.getId()
            java.lang.String r10 = r0.getTag()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r9, (java.lang.Object) r10)
            if (r7 == 0) goto L_0x0094
            goto L_0x00b2
        L_0x00b1:
            r6 = 0
        L_0x00b2:
            r3 = r6
            androidx.navigation.NavBackStackEntry r3 = (androidx.navigation.NavBackStackEntry) r3
            java.lang.Object r4 = kotlin.collections.CollectionsKt.lastOrNull(r2)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r4, (java.lang.Object) r3)
            if (r4 != 0) goto L_0x00de
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Dialog "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r5 = " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "DialogFragmentNavigator"
            android.util.Log.i(r5, r4)
        L_0x00de:
            if (r3 == 0) goto L_0x00ed
            androidx.navigation.fragment.DialogFragmentNavigator r4 = r11.this$0
            r5 = r3
            r6 = 0
            androidx.navigation.NavigatorState r4 = r4.getState()
            r4.popWithTransition(r5, r1)
            goto L_0x0184
        L_0x00ed:
            goto L_0x0184
        L_0x00ef:
            r0 = r12
            androidx.fragment.app.DialogFragment r0 = (androidx.fragment.app.DialogFragment) r0
            androidx.navigation.fragment.DialogFragmentNavigator r1 = r11.this$0
            androidx.navigation.NavigatorState r1 = r1.getState()
            kotlinx.coroutines.flow.StateFlow r1 = r1.getTransitionsInProgress()
            java.lang.Object r1 = r1.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 0
            r3 = 0
            java.util.Iterator r4 = r1.iterator()
        L_0x0108:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0126
            java.lang.Object r5 = r4.next()
            r6 = r5
            androidx.navigation.NavBackStackEntry r6 = (androidx.navigation.NavBackStackEntry) r6
            r7 = 0
            java.lang.String r8 = r6.getId()
            java.lang.String r9 = r0.getTag()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r8, (java.lang.Object) r9)
            if (r6 == 0) goto L_0x0108
            r3 = r5
            goto L_0x0108
        L_0x0126:
            r1 = r3
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            if (r1 == 0) goto L_0x0138
            androidx.navigation.fragment.DialogFragmentNavigator r2 = r11.this$0
            r3 = r1
            r4 = 0
            androidx.navigation.NavigatorState r2 = r2.getState()
            r2.markTransitionComplete(r3)
            goto L_0x0184
        L_0x0138:
            goto L_0x0184
        L_0x0139:
            r0 = r12
            androidx.fragment.app.DialogFragment r0 = (androidx.fragment.app.DialogFragment) r0
            androidx.navigation.fragment.DialogFragmentNavigator r2 = r11.this$0
            androidx.navigation.NavigatorState r2 = r2.getState()
            kotlinx.coroutines.flow.StateFlow r2 = r2.getBackStack()
            java.lang.Object r2 = r2.getValue()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = 0
            boolean r4 = r2 instanceof java.util.Collection
            if (r4 == 0) goto L_0x015b
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x015b
            goto L_0x017e
        L_0x015b:
            java.util.Iterator r4 = r2.iterator()
        L_0x015f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x017d
            java.lang.Object r5 = r4.next()
            r6 = r5
            androidx.navigation.NavBackStackEntry r6 = (androidx.navigation.NavBackStackEntry) r6
            r7 = 0
            java.lang.String r8 = r6.getId()
            java.lang.String r9 = r0.getTag()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r8, (java.lang.Object) r9)
            if (r6 == 0) goto L_0x015f
            r1 = 1
            goto L_0x017e
        L_0x017d:
        L_0x017e:
            if (r1 != 0) goto L_0x0184
            r0.dismiss()
        L_0x0184:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.fragment.DialogFragmentNavigator$observer$1.onStateChanged(androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event):void");
    }
}
