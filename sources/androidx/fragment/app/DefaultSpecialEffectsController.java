package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.fragment.app.FragmentAnim;
import androidx.fragment.app.SpecialEffectsController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0003*+,B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J(\u0010\t\u001a\u00020\u00062\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\u001e\u0010\u000f\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J$\u0010\u0014\u001a\u00020\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\u00162\u0006\u0010\u000e\u001a\u00020\fH\u0002J@\u0010\u0018\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001c2\u0006\u0010\u001d\u001a\u00020\u00132\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u001fH\u0002JL\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001c2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\bH\u0002J\u0016\u0010%\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0002J&\u0010&\u001a\u00020\u0006*\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170)H\u0002¨\u0006-"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController;", "Landroidx/fragment/app/SpecialEffectsController;", "container", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "applyContainerChanges", "", "operation", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "captureTransitioningViews", "transitioningViews", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "view", "executeOperations", "operations", "", "isPop", "", "findNamedViews", "namedViews", "", "", "startAnimations", "animationInfos", "Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "awaitingContainerChanges", "", "startedAnyTransition", "startedTransitions", "", "startTransitions", "transitionInfos", "Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;", "firstOut", "lastIn", "syncAnimations", "retainMatchingViews", "Landroidx/collection/ArrayMap;", "names", "", "AnimationInfo", "SpecialEffectsInfo", "TransitionInfo", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: DefaultSpecialEffectsController.kt */
public final class DefaultSpecialEffectsController extends SpecialEffectsController {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultSpecialEffectsController(ViewGroup container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public void executeOperations(List<? extends SpecialEffectsController.Operation> operations, boolean isPop) {
        Object element$iv;
        SpecialEffectsController.Operation operation;
        boolean z;
        boolean z2;
        List<? extends SpecialEffectsController.Operation> $this$firstOrNull$iv = operations;
        boolean z3 = isPop;
        Intrinsics.checkNotNullParameter($this$firstOrNull$iv, "operations");
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) element$iv;
            SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.Companion;
            View view = operation2.getFragment().mView;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            if (companion.asOperationState(view) != SpecialEffectsController.Operation.State.VISIBLE || operation2.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                z2 = false;
                continue;
            } else {
                z2 = true;
                continue;
            }
            if (z2) {
                break;
            }
        }
        SpecialEffectsController.Operation firstOut = (SpecialEffectsController.Operation) element$iv;
        List $this$lastOrNull$iv = operations;
        ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
        while (true) {
            if (!iterator$iv.hasPrevious()) {
                operation = null;
                break;
            }
            Object previous = iterator$iv.previous();
            SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) previous;
            SpecialEffectsController.Operation.State.Companion companion2 = SpecialEffectsController.Operation.State.Companion;
            View view2 = operation3.getFragment().mView;
            Intrinsics.checkNotNullExpressionValue(view2, "operation.fragment.mView");
            if (companion2.asOperationState(view2) == SpecialEffectsController.Operation.State.VISIBLE || operation3.getFinalState() != SpecialEffectsController.Operation.State.VISIBLE) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                operation = previous;
                break;
            }
        }
        SpecialEffectsController.Operation lastIn = operation;
        int i = 2;
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Executing operations from " + firstOut + " to " + lastIn);
        }
        List animations = new ArrayList();
        List transitions = new ArrayList();
        List<SpecialEffectsController.Operation> awaitingContainerChanges = CollectionsKt.toMutableList($this$firstOrNull$iv);
        syncAnimations(operations);
        for (SpecialEffectsController.Operation operation4 : $this$firstOrNull$iv) {
            CancellationSignal animCancellationSignal = new CancellationSignal();
            operation4.markStartedSpecialEffect(animCancellationSignal);
            int i2 = i;
            animations.add(new AnimationInfo(operation4, animCancellationSignal, z3));
            CancellationSignal transitionCancellationSignal = new CancellationSignal();
            operation4.markStartedSpecialEffect(transitionCancellationSignal);
            transitions.add(new TransitionInfo(operation4, transitionCancellationSignal, z3, !z3 ? operation4 == lastIn : operation4 == firstOut));
            operation4.addCompletionListener(new DefaultSpecialEffectsController$$ExternalSyntheticLambda2(awaitingContainerChanges, operation4, this));
            i = i2;
        }
        int i3 = i;
        Map startedTransitions = startTransitions(transitions, awaitingContainerChanges, z3, firstOut, lastIn);
        startAnimations(animations, awaitingContainerChanges, startedTransitions.containsValue(true), startedTransitions);
        for (SpecialEffectsController.Operation operation5 : awaitingContainerChanges) {
            applyContainerChanges(operation5);
        }
        awaitingContainerChanges.clear();
        if (FragmentManager.isLoggingEnabled(i3)) {
            Log.v(FragmentManager.TAG, "Completed executing operations from " + firstOut + " to " + lastIn);
        }
    }

    /* access modifiers changed from: private */
    public static final void executeOperations$lambda$2(List $awaitingContainerChanges, SpecialEffectsController.Operation $operation, DefaultSpecialEffectsController this$0) {
        Intrinsics.checkNotNullParameter($awaitingContainerChanges, "$awaitingContainerChanges");
        Intrinsics.checkNotNullParameter($operation, "$operation");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if ($awaitingContainerChanges.contains($operation)) {
            $awaitingContainerChanges.remove($operation);
            this$0.applyContainerChanges($operation);
        }
    }

    private final void syncAnimations(List<? extends SpecialEffectsController.Operation> operations) {
        Fragment lastOpFragment = ((SpecialEffectsController.Operation) CollectionsKt.last(operations)).getFragment();
        for (SpecialEffectsController.Operation operation : operations) {
            operation.getFragment().mAnimationInfo.mEnterAnim = lastOpFragment.mAnimationInfo.mEnterAnim;
            operation.getFragment().mAnimationInfo.mExitAnim = lastOpFragment.mAnimationInfo.mExitAnim;
            operation.getFragment().mAnimationInfo.mPopEnterAnim = lastOpFragment.mAnimationInfo.mPopEnterAnim;
            operation.getFragment().mAnimationInfo.mPopExitAnim = lastOpFragment.mAnimationInfo.mPopExitAnim;
        }
    }

    private final void startAnimations(List<AnimationInfo> animationInfos, List<SpecialEffectsController.Operation> awaitingContainerChanges, boolean startedAnyTransition, Map<SpecialEffectsController.Operation, Boolean> startedTransitions) {
        int i;
        boolean startedAnyAnimator;
        Context context = getContainer().getContext();
        List<AnimationInfo> animationsToRun = new ArrayList<>();
        boolean startedAnyAnimator2 = false;
        Iterator<AnimationInfo> it = animationInfos.iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            AnimationInfo animationInfo = it.next();
            if (animationInfo.isVisibilityUnchanged()) {
                animationInfo.completeSpecialEffect();
                Map<SpecialEffectsController.Operation, Boolean> map = startedTransitions;
            } else {
                Intrinsics.checkNotNullExpressionValue(context, "context");
                FragmentAnim.AnimationOrAnimator anim = animationInfo.getAnimation(context);
                if (anim == null) {
                    animationInfo.completeSpecialEffect();
                    Map<SpecialEffectsController.Operation, Boolean> map2 = startedTransitions;
                } else {
                    Animator animator = anim.animator;
                    if (animator == null) {
                        animationsToRun.add(animationInfo);
                        Map<SpecialEffectsController.Operation, Boolean> map3 = startedTransitions;
                    } else {
                        SpecialEffectsController.Operation operation = animationInfo.getOperation();
                        Fragment fragment = operation.getFragment();
                        boolean z = true;
                        if (Intrinsics.areEqual((Object) startedTransitions.get(operation), (Object) true)) {
                            if (FragmentManager.isLoggingEnabled(2)) {
                                Log.v(FragmentManager.TAG, "Ignoring Animator set on " + fragment + " as this Fragment was involved in a Transition.");
                            }
                            animationInfo.completeSpecialEffect();
                        } else {
                            if (operation.getFinalState() != SpecialEffectsController.Operation.State.GONE) {
                                z = false;
                            }
                            boolean isHideOperation = z;
                            if (isHideOperation) {
                                awaitingContainerChanges.remove(operation);
                            } else {
                                List<SpecialEffectsController.Operation> list = awaitingContainerChanges;
                            }
                            View viewToAnimate = fragment.mView;
                            getContainer().startViewTransition(viewToAnimate);
                            animator.addListener(new DefaultSpecialEffectsController$startAnimations$1(this, viewToAnimate, isHideOperation, operation, animationInfo));
                            animator.setTarget(viewToAnimate);
                            animator.start();
                            if (FragmentManager.isLoggingEnabled(2)) {
                                Log.v(FragmentManager.TAG, "Animator from operation " + operation + " has started.");
                            }
                            animationInfo.getSignal().setOnCancelListener(new DefaultSpecialEffectsController$$ExternalSyntheticLambda0(animator, operation));
                            startedAnyAnimator2 = true;
                        }
                    }
                }
            }
        }
        Map<SpecialEffectsController.Operation, Boolean> map4 = startedTransitions;
        for (AnimationInfo animationInfo2 : animationsToRun) {
            SpecialEffectsController.Operation operation2 = animationInfo2.getOperation();
            Fragment fragment2 = operation2.getFragment();
            if (startedAnyTransition) {
                if (FragmentManager.isLoggingEnabled(i)) {
                    Log.v(FragmentManager.TAG, "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Transitions.");
                }
                animationInfo2.completeSpecialEffect();
            } else if (startedAnyAnimator2) {
                if (FragmentManager.isLoggingEnabled(i)) {
                    Log.v(FragmentManager.TAG, "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Animators.");
                }
                animationInfo2.completeSpecialEffect();
            } else {
                View viewToAnimate2 = fragment2.mView;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                FragmentAnim.AnimationOrAnimator animation = animationInfo2.getAnimation(context);
                if (animation != null) {
                    Animation anim2 = animation.animation;
                    if (anim2 != null) {
                        int i2 = i;
                        if (operation2.getFinalState() != SpecialEffectsController.Operation.State.REMOVED) {
                            viewToAnimate2.startAnimation(anim2);
                            animationInfo2.completeSpecialEffect();
                            startedAnyAnimator = startedAnyAnimator2;
                        } else {
                            getContainer().startViewTransition(viewToAnimate2);
                            startedAnyAnimator = startedAnyAnimator2;
                            Animation animation2 = new FragmentAnim.EndViewTransitionAnimation(anim2, getContainer(), viewToAnimate2);
                            animation2.setAnimationListener(new DefaultSpecialEffectsController$startAnimations$3(operation2, this, viewToAnimate2, animationInfo2));
                            viewToAnimate2.startAnimation(animation2);
                            if (FragmentManager.isLoggingEnabled(i2)) {
                                Animation animation3 = animation2;
                                Log.v(FragmentManager.TAG, "Animation from operation " + operation2 + " has started.");
                            }
                        }
                        animationInfo2.getSignal().setOnCancelListener(new DefaultSpecialEffectsController$$ExternalSyntheticLambda1(viewToAnimate2, this, animationInfo2, operation2));
                        i = i2;
                        startedAnyAnimator2 = startedAnyAnimator;
                    } else {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                } else {
                    throw new IllegalStateException("Required value was null.".toString());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void startAnimations$lambda$3(Animator $animator, SpecialEffectsController.Operation $operation) {
        Intrinsics.checkNotNullParameter($operation, "$operation");
        $animator.end();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Animator from operation " + $operation + " has been canceled.");
        }
    }

    /* access modifiers changed from: private */
    public static final void startAnimations$lambda$4(View $viewToAnimate, DefaultSpecialEffectsController this$0, AnimationInfo $animationInfo, SpecialEffectsController.Operation $operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($animationInfo, "$animationInfo");
        Intrinsics.checkNotNullParameter($operation, "$operation");
        $viewToAnimate.clearAnimation();
        this$0.getContainer().endViewTransition($viewToAnimate);
        $animationInfo.completeSpecialEffect();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Animation from operation " + $operation + " has been cancelled.");
        }
    }

    private final Map<SpecialEffectsController.Operation, Boolean> startTransitions(List<TransitionInfo> transitionInfos, List<SpecialEffectsController.Operation> awaitingContainerChanges, boolean isPop, SpecialEffectsController.Operation firstOut, SpecialEffectsController.Operation lastIn) {
        String str;
        Rect lastInEpicenterRect;
        ArrayList enteringViews;
        String str2;
        ArrayMap sharedElementNameMapping;
        ArrayList sharedElementFirstOutViews;
        Iterator<TransitionInfo> it;
        View nonExistentView;
        ArrayList transitioningViews;
        View firstOutEpicenterView;
        Rect lastInEpicenterRect2;
        Pair pair;
        Object sharedElementTransition;
        View firstOutEpicenterView2;
        Rect lastInEpicenterRect3;
        int i;
        SharedElementCallback exitingCallback;
        int i2;
        DefaultSpecialEffectsController defaultSpecialEffectsController = this;
        boolean z = isPop;
        SpecialEffectsController.Operation operation = firstOut;
        SpecialEffectsController.Operation operation2 = lastIn;
        Map startedTransitions = new LinkedHashMap();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : transitionInfos) {
            if (!((TransitionInfo) element$iv$iv).isVisibilityUnchanged()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : (List) destination$iv$iv) {
            if (((TransitionInfo) element$iv$iv2).getHandlingImpl() != null) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        FragmentTransitionImpl transitionImpl = null;
        for (TransitionInfo transitionInfo : (List) destination$iv$iv2) {
            FragmentTransitionImpl chosenImpl = transitionImpl;
            FragmentTransitionImpl handlingImpl = transitionInfo.getHandlingImpl();
            if (chosenImpl == null || handlingImpl == chosenImpl) {
                transitionImpl = handlingImpl;
            } else {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + transitionInfo.getOperation().getFragment() + " returned Transition " + transitionInfo.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
        }
        int i3 = 0;
        if (transitionImpl == null) {
            for (TransitionInfo transitionInfo2 : transitionInfos) {
                startedTransitions.put(transitionInfo2.getOperation(), false);
                transitionInfo2.completeSpecialEffect();
            }
            return startedTransitions;
        }
        View nonExistentView2 = new View(defaultSpecialEffectsController.getContainer().getContext());
        Object sharedElementTransition2 = null;
        View firstOutEpicenterView3 = null;
        ArrayList exitingNames = null;
        Rect lastInEpicenterRect4 = new Rect();
        ArrayList sharedElementFirstOutViews2 = new ArrayList();
        ArrayList sharedElementLastInViews = new ArrayList();
        ArrayMap sharedElementNameMapping2 = new ArrayMap();
        Iterator<TransitionInfo> it2 = transitionInfos.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            str = FragmentManager.TAG;
            if (!hasNext) {
                break;
            }
            TransitionInfo transitionInfo3 = it2.next();
            if (!transitionInfo3.hasSharedElementTransition() || operation == null || operation2 == null) {
                lastInEpicenterRect4 = lastInEpicenterRect4;
                startedTransitions = startedTransitions;
                exitingNames = exitingNames;
                it2 = it2;
                firstOutEpicenterView3 = firstOutEpicenterView3;
                i3 = 0;
                nonExistentView2 = nonExistentView2;
                z = isPop;
            } else {
                ArrayList hasLastInEpicenter = exitingNames;
                Object sharedElementTransition3 = transitionImpl.wrapTransitionInSet(transitionImpl.cloneTransition(transitionInfo3.getSharedElementTransition()));
                ArrayList<String> sharedElementSourceNames = operation2.getFragment().getSharedElementSourceNames();
                Iterator<TransitionInfo> it3 = it2;
                Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                ArrayList<String> sharedElementSourceNames2 = operation.getFragment().getSharedElementSourceNames();
                View firstOutEpicenterView4 = firstOutEpicenterView3;
                Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                ArrayList<String> sharedElementTargetNames = operation.getFragment().getSharedElementTargetNames();
                Map startedTransitions2 = startedTransitions;
                Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                int size = sharedElementTargetNames.size();
                View nonExistentView3 = nonExistentView2;
                int index = 0;
                while (true) {
                    lastInEpicenterRect2 = lastInEpicenterRect4;
                    if (index >= size) {
                        break;
                    }
                    int nameIndex = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(index));
                    int i4 = size;
                    if (nameIndex != -1) {
                        sharedElementSourceNames.set(nameIndex, sharedElementSourceNames2.get(index));
                    }
                    index++;
                    size = i4;
                    lastInEpicenterRect4 = lastInEpicenterRect2;
                }
                ArrayList sharedElementTargetNames2 = operation2.getFragment().getSharedElementTargetNames();
                Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames2, "lastIn.fragment.sharedElementTargetNames");
                if (!z) {
                    pair = TuplesKt.to(operation.getFragment().getExitTransitionCallback(), operation2.getFragment().getEnterTransitionCallback());
                } else {
                    pair = TuplesKt.to(operation.getFragment().getEnterTransitionCallback(), operation2.getFragment().getExitTransitionCallback());
                }
                SharedElementCallback exitingCallback2 = (SharedElementCallback) pair.component1();
                SharedElementCallback enteringCallback = (SharedElementCallback) pair.component2();
                ArrayList<String> arrayList = sharedElementTargetNames;
                int numSharedElements = sharedElementSourceNames.size();
                ArrayList<String> arrayList2 = sharedElementSourceNames2;
                int i5 = 0;
                while (i5 < numSharedElements) {
                    sharedElementNameMapping2.put(sharedElementSourceNames.get(i5), sharedElementTargetNames2.get(i5));
                    i5++;
                    sharedElementLastInViews = sharedElementLastInViews;
                    numSharedElements = numSharedElements;
                }
                ArrayList sharedElementLastInViews2 = sharedElementLastInViews;
                int i6 = i5;
                if (FragmentManager.isLoggingEnabled(2) != 0) {
                    Log.v(str, ">>> entering view names <<<");
                    for (Iterator<String> it4 = sharedElementTargetNames2.iterator(); it4.hasNext(); it4 = it4) {
                        Log.v(str, "Name: " + it4.next());
                    }
                    Log.v(str, ">>> exiting view names <<<");
                    for (Iterator<String> it5 = sharedElementSourceNames.iterator(); it5.hasNext(); it5 = it5) {
                        Log.v(str, "Name: " + it5.next());
                    }
                }
                ArrayMap firstOutViews = new ArrayMap();
                View view = operation.getFragment().mView;
                Object sharedElementTransition4 = sharedElementTransition3;
                Intrinsics.checkNotNullExpressionValue(view, "firstOut.fragment.mView");
                defaultSpecialEffectsController.findNamedViews(firstOutViews, view);
                firstOutViews.retainAll(sharedElementSourceNames);
                if (exitingCallback2 != null) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(str, "Executing exit callback for operation " + operation);
                    }
                    exitingCallback2.onMapSharedElements(sharedElementSourceNames, firstOutViews);
                    int size2 = sharedElementSourceNames.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i7 = size2;
                            int i8 = size2 - 1;
                            String name = sharedElementSourceNames.get(i7);
                            View view2 = (View) firstOutViews.get(name);
                            if (view2 == null) {
                                sharedElementNameMapping2.remove(name);
                                i2 = i8;
                                exitingCallback = exitingCallback2;
                                int i9 = i7;
                            } else {
                                i2 = i8;
                                if (!Intrinsics.areEqual((Object) name, (Object) ViewCompat.getTransitionName(view2))) {
                                    exitingCallback = exitingCallback2;
                                    int i10 = i7;
                                    sharedElementNameMapping2.put(ViewCompat.getTransitionName(view2), (String) sharedElementNameMapping2.remove(name));
                                } else {
                                    exitingCallback = exitingCallback2;
                                    int i11 = i7;
                                }
                            }
                            if (i2 < 0) {
                                break;
                            }
                            size2 = i2;
                            exitingCallback2 = exitingCallback;
                        }
                    }
                } else {
                    sharedElementNameMapping2.retainAll(firstOutViews.keySet());
                }
                ArrayMap lastInViews = new ArrayMap();
                View view3 = operation2.getFragment().mView;
                Intrinsics.checkNotNullExpressionValue(view3, "lastIn.fragment.mView");
                defaultSpecialEffectsController.findNamedViews(lastInViews, view3);
                lastInViews.retainAll(sharedElementTargetNames2);
                lastInViews.retainAll(sharedElementNameMapping2.values());
                if (enteringCallback != null) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(str, "Executing enter callback for operation " + operation2);
                    }
                    enteringCallback.onMapSharedElements(sharedElementTargetNames2, lastInViews);
                    int size3 = sharedElementTargetNames2.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i12 = size3;
                            int i13 = size3 - 1;
                            String name2 = sharedElementTargetNames2.get(i12);
                            View view4 = (View) lastInViews.get(name2);
                            SharedElementCallback enteringCallback2 = enteringCallback;
                            if (view4 == null) {
                                Intrinsics.checkNotNullExpressionValue(name2, "name");
                                String key = FragmentTransition.findKeyForValue(sharedElementNameMapping2, name2);
                                if (key != null) {
                                    sharedElementNameMapping2.remove(key);
                                    i = i13;
                                    int i14 = i12;
                                } else {
                                    i = i13;
                                    int i15 = i12;
                                }
                            } else {
                                i = i13;
                                if (!Intrinsics.areEqual((Object) name2, (Object) ViewCompat.getTransitionName(view4))) {
                                    Intrinsics.checkNotNullExpressionValue(name2, "name");
                                    String key2 = FragmentTransition.findKeyForValue(sharedElementNameMapping2, name2);
                                    if (key2 != null) {
                                        int i16 = i12;
                                        sharedElementNameMapping2.put(key2, ViewCompat.getTransitionName(view4));
                                    }
                                }
                            }
                            if (i < 0) {
                                break;
                            }
                            size3 = i;
                            enteringCallback = enteringCallback2;
                        }
                    }
                } else {
                    FragmentTransition.retainValues(sharedElementNameMapping2, lastInViews);
                }
                Set keySet = sharedElementNameMapping2.keySet();
                Intrinsics.checkNotNullExpressionValue(keySet, "sharedElementNameMapping.keys");
                defaultSpecialEffectsController.retainMatchingViews(firstOutViews, keySet);
                Collection values = sharedElementNameMapping2.values();
                Intrinsics.checkNotNullExpressionValue(values, "sharedElementNameMapping.values");
                defaultSpecialEffectsController.retainMatchingViews(lastInViews, values);
                if (sharedElementNameMapping2.isEmpty()) {
                    sharedElementFirstOutViews2.clear();
                    sharedElementLastInViews2.clear();
                    sharedElementTransition2 = null;
                    sharedElementLastInViews = sharedElementLastInViews2;
                    exitingNames = hasLastInEpicenter;
                    it2 = it3;
                    firstOutEpicenterView3 = firstOutEpicenterView4;
                    startedTransitions = startedTransitions2;
                    nonExistentView2 = nonExistentView3;
                    lastInEpicenterRect4 = lastInEpicenterRect2;
                } else {
                    FragmentTransition.callSharedElementStartEnd(operation2.getFragment(), operation.getFragment(), z, firstOutViews, true);
                    OneShotPreDrawListener.add(defaultSpecialEffectsController.getContainer(), new DefaultSpecialEffectsController$$ExternalSyntheticLambda3(operation2, operation, z, lastInViews));
                    sharedElementFirstOutViews2.addAll(firstOutViews.values());
                    if (!sharedElementSourceNames.isEmpty()) {
                        firstOutEpicenterView2 = (View) firstOutViews.get(sharedElementSourceNames.get(i3));
                        sharedElementTransition = sharedElementTransition4;
                        transitionImpl.setEpicenter(sharedElementTransition, firstOutEpicenterView2);
                    } else {
                        sharedElementTransition = sharedElementTransition4;
                        firstOutEpicenterView2 = firstOutEpicenterView4;
                    }
                    sharedElementLastInViews = sharedElementLastInViews2;
                    sharedElementLastInViews.addAll(lastInViews.values());
                    if (!sharedElementTargetNames2.isEmpty()) {
                        String epicenterViewName = sharedElementTargetNames2.get(0);
                        View lastInEpicenterView = (View) lastInViews.get(epicenterViewName);
                        if (lastInEpicenterView != null) {
                            ArrayList<String> arrayList3 = sharedElementTargetNames2;
                            String str3 = epicenterViewName;
                            lastInEpicenterRect3 = lastInEpicenterRect2;
                            ArrayMap arrayMap = lastInViews;
                            OneShotPreDrawListener.add(defaultSpecialEffectsController.getContainer(), new DefaultSpecialEffectsController$$ExternalSyntheticLambda4(transitionImpl, lastInEpicenterView, lastInEpicenterRect3));
                            hasLastInEpicenter = 1;
                        } else {
                            ArrayList enteringNames = sharedElementTargetNames2;
                            String str4 = epicenterViewName;
                            lastInEpicenterRect3 = lastInEpicenterRect2;
                            ArrayMap arrayMap2 = lastInViews;
                        }
                    } else {
                        ArrayList enteringNames2 = sharedElementTargetNames2;
                        lastInEpicenterRect3 = lastInEpicenterRect2;
                        ArrayMap arrayMap3 = lastInViews;
                    }
                    View nonExistentView4 = nonExistentView3;
                    transitionImpl.setSharedElementTargets(sharedElementTransition, nonExistentView4, sharedElementFirstOutViews2);
                    Object sharedElementTransition5 = sharedElementTransition;
                    transitionImpl.scheduleRemoveTargets(sharedElementTransition5, (Object) null, (ArrayList<View>) null, (Object) null, (ArrayList<View>) null, sharedElementTransition, sharedElementLastInViews);
                    Map startedTransitions3 = startedTransitions2;
                    startedTransitions3.put(operation, true);
                    startedTransitions3.put(operation2, true);
                    firstOutEpicenterView3 = firstOutEpicenterView2;
                    startedTransitions = startedTransitions3;
                    sharedElementTransition2 = sharedElementTransition5;
                    exitingNames = hasLastInEpicenter;
                    it2 = it3;
                    i3 = 0;
                    lastInEpicenterRect4 = lastInEpicenterRect3;
                    nonExistentView2 = nonExistentView4;
                    z = isPop;
                }
            }
        }
        Map startedTransitions4 = startedTransitions;
        View nonExistentView5 = nonExistentView2;
        Object firstOutEpicenterView5 = firstOutEpicenterView3;
        ArrayList hasLastInEpicenter2 = exitingNames;
        Rect lastInEpicenterRect5 = lastInEpicenterRect4;
        ArrayList enteringViews2 = new ArrayList();
        Object mergedTransition = null;
        Object mergedNonOverlappingTransition = null;
        Iterator<TransitionInfo> it6 = transitionInfos.iterator();
        while (it6.hasNext()) {
            TransitionInfo transitionInfo4 = it6.next();
            if (transitionInfo4.isVisibilityUnchanged()) {
                it = it6;
                sharedElementFirstOutViews = sharedElementFirstOutViews2;
                startedTransitions4.put(transitionInfo4.getOperation(), false);
                transitionInfo4.completeSpecialEffect();
                sharedElementNameMapping = sharedElementNameMapping2;
            } else {
                it = it6;
                sharedElementFirstOutViews = sharedElementFirstOutViews2;
                Object transition = transitionImpl.cloneTransition(transitionInfo4.getTransition());
                SpecialEffectsController.Operation operation3 = transitionInfo4.getOperation();
                boolean involvedInSharedElementTransition = sharedElementTransition2 != null && (operation3 == operation || operation3 == operation2);
                if (transition != null) {
                    ArrayMap sharedElementNameMapping3 = sharedElementNameMapping2;
                    ArrayList transitioningViews2 = new ArrayList();
                    ArrayList sharedElementLastInViews3 = sharedElementLastInViews;
                    View view5 = operation3.getFragment().mView;
                    String str5 = str;
                    Intrinsics.checkNotNullExpressionValue(view5, "operation.fragment.mView");
                    defaultSpecialEffectsController.captureTransitioningViews(transitioningViews2, view5);
                    if (involvedInSharedElementTransition) {
                        if (operation3 == operation) {
                            transitioningViews2.removeAll(CollectionsKt.toSet(sharedElementFirstOutViews));
                        } else {
                            transitioningViews2.removeAll(CollectionsKt.toSet(sharedElementLastInViews3));
                        }
                    }
                    if (transitioningViews2.isEmpty()) {
                        transitionImpl.addTarget(transition, nonExistentView5);
                        List<SpecialEffectsController.Operation> list = awaitingContainerChanges;
                        nonExistentView = nonExistentView5;
                        transitioningViews = transitioningViews2;
                    } else {
                        transitionImpl.addTargets(transition, transitioningViews2);
                        ArrayList transitioningViews3 = transitioningViews2;
                        transitionImpl.scheduleRemoveTargets(transition, transition, transitioningViews3, (Object) null, (ArrayList<View>) null, (Object) null, (ArrayList<View>) null);
                        transitioningViews = transitioningViews3;
                        if (operation3.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                            awaitingContainerChanges.remove(operation3);
                            ArrayList transitioningViewsToHide = new ArrayList(transitioningViews);
                            transitioningViewsToHide.remove(operation3.getFragment().mView);
                            transitionImpl.scheduleHideFragmentView(transition, operation3.getFragment().mView, transitioningViewsToHide);
                            nonExistentView = nonExistentView5;
                            OneShotPreDrawListener.add(getContainer(), new DefaultSpecialEffectsController$$ExternalSyntheticLambda5(transitioningViews));
                        } else {
                            List<SpecialEffectsController.Operation> list2 = awaitingContainerChanges;
                            nonExistentView = nonExistentView5;
                        }
                    }
                    if (operation3.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                        enteringViews2.addAll(transitioningViews);
                        if (hasLastInEpicenter2 != null) {
                            transitionImpl.setEpicenter(transition, lastInEpicenterRect5);
                            firstOutEpicenterView = firstOutEpicenterView5;
                        } else {
                            firstOutEpicenterView = firstOutEpicenterView5;
                        }
                    } else {
                        firstOutEpicenterView = firstOutEpicenterView5;
                        transitionImpl.setEpicenter(transition, firstOutEpicenterView);
                    }
                    startedTransitions4.put(operation3, true);
                    if (transitionInfo4.isOverlapAllowed()) {
                        mergedTransition = transitionImpl.mergeTransitionsTogether(mergedTransition, transition, (Object) null);
                        firstOutEpicenterView5 = firstOutEpicenterView;
                        nonExistentView5 = nonExistentView;
                        it6 = it;
                        sharedElementFirstOutViews2 = sharedElementFirstOutViews;
                        sharedElementNameMapping2 = sharedElementNameMapping3;
                        sharedElementLastInViews = sharedElementLastInViews3;
                        str = str5;
                        defaultSpecialEffectsController = this;
                    } else {
                        mergedNonOverlappingTransition = transitionImpl.mergeTransitionsTogether(mergedNonOverlappingTransition, transition, (Object) null);
                        firstOutEpicenterView5 = firstOutEpicenterView;
                        nonExistentView5 = nonExistentView;
                        it6 = it;
                        sharedElementFirstOutViews2 = sharedElementFirstOutViews;
                        sharedElementNameMapping2 = sharedElementNameMapping3;
                        sharedElementLastInViews = sharedElementLastInViews3;
                        str = str5;
                        defaultSpecialEffectsController = this;
                    }
                } else if (!involvedInSharedElementTransition) {
                    sharedElementNameMapping = sharedElementNameMapping2;
                    startedTransitions4.put(operation3, false);
                    transitionInfo4.completeSpecialEffect();
                } else {
                    sharedElementNameMapping = sharedElementNameMapping2;
                }
            }
            it6 = it;
            sharedElementFirstOutViews2 = sharedElementFirstOutViews;
            sharedElementNameMapping2 = sharedElementNameMapping;
        }
        ArrayList sharedElementFirstOutViews3 = sharedElementFirstOutViews2;
        String str6 = str;
        ArrayList sharedElementLastInViews4 = sharedElementLastInViews;
        ArrayMap sharedElementNameMapping4 = sharedElementNameMapping2;
        Object element$iv$iv3 = firstOutEpicenterView5;
        List<SpecialEffectsController.Operation> list3 = awaitingContainerChanges;
        Object mergedTransition2 = transitionImpl.mergeTransitionsInSequence(mergedTransition, mergedNonOverlappingTransition, sharedElementTransition2);
        if (mergedTransition2 == null) {
            return startedTransitions4;
        }
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv4 : transitionInfos) {
            Object firstOutEpicenterView6 = element$iv$iv3;
            if (!((TransitionInfo) element$iv$iv4).isVisibilityUnchanged()) {
                destination$iv$iv3.add(element$iv$iv4);
            }
            element$iv$iv3 = firstOutEpicenterView6;
        }
        Object firstOutEpicenterView7 = element$iv$iv3;
        Iterable<TransitionInfo> $this$forEach$iv = (List) destination$iv$iv3;
        for (TransitionInfo transitionInfo5 : $this$forEach$iv) {
            Object transition2 = transitionInfo5.getTransition();
            Iterable $this$forEach$iv2 = $this$forEach$iv;
            SpecialEffectsController.Operation operation4 = transitionInfo5.getOperation();
            boolean involvedInSharedElementTransition2 = sharedElementTransition2 != null && (operation4 == operation || operation4 == operation2);
            if (transition2 == null && !involvedInSharedElementTransition2) {
                enteringViews = enteringViews2;
                lastInEpicenterRect = lastInEpicenterRect5;
                str2 = str6;
            } else if (!ViewCompat.isLaidOut(getContainer())) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    str2 = str6;
                    Log.v(str2, "SpecialEffectsController: Container " + getContainer() + " has not been laid out. Completing operation " + operation4);
                } else {
                    str2 = str6;
                }
                transitionInfo5.completeSpecialEffect();
                enteringViews = enteringViews2;
                lastInEpicenterRect = lastInEpicenterRect5;
            } else {
                str2 = str6;
                enteringViews = enteringViews2;
                lastInEpicenterRect = lastInEpicenterRect5;
                transitionImpl.setListenerForTransitionEnd(transitionInfo5.getOperation().getFragment(), mergedTransition2, transitionInfo5.getSignal(), new DefaultSpecialEffectsController$$ExternalSyntheticLambda6(transitionInfo5, operation4));
            }
            operation = firstOut;
            str6 = str2;
            $this$forEach$iv = $this$forEach$iv2;
            enteringViews2 = enteringViews;
            lastInEpicenterRect5 = lastInEpicenterRect;
            operation2 = lastIn;
        }
        ArrayList enteringViews3 = enteringViews2;
        Rect rect = lastInEpicenterRect5;
        String str7 = str6;
        if (!ViewCompat.isLaidOut(getContainer())) {
            return startedTransitions4;
        }
        FragmentTransition.setViewVisibility(enteringViews3, 4);
        ArrayList sharedElementLastInViews5 = sharedElementLastInViews4;
        ArrayList inNames = transitionImpl.prepareSetNameOverridesReordered(sharedElementLastInViews5);
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(str7, ">>>>> Beginning transition <<<<<");
            Log.v(str7, ">>>>> SharedElementFirstOutViews <<<<<");
            Iterator it7 = sharedElementFirstOutViews3.iterator();
            while (it7.hasNext()) {
                Object next = it7.next();
                Intrinsics.checkNotNullExpressionValue(next, "sharedElementFirstOutViews");
                View view6 = (View) next;
                Log.v(str7, "View: " + view6 + " Name: " + ViewCompat.getTransitionName(view6));
            }
            Log.v(str7, ">>>>> SharedElementLastInViews <<<<<");
            Iterator it8 = sharedElementLastInViews5.iterator();
            while (it8.hasNext()) {
                Object next2 = it8.next();
                Intrinsics.checkNotNullExpressionValue(next2, "sharedElementLastInViews");
                View view7 = (View) next2;
                Log.v(str7, "View: " + view7 + " Name: " + ViewCompat.getTransitionName(view7));
            }
        }
        transitionImpl.beginDelayedTransition(getContainer(), mergedTransition2);
        ArrayList sharedElementLastInViews6 = sharedElementLastInViews5;
        ArrayList sharedElementFirstOutViews4 = sharedElementFirstOutViews3;
        transitionImpl.setNameOverridesReordered(getContainer(), sharedElementFirstOutViews4, sharedElementLastInViews6, inNames, sharedElementNameMapping4);
        FragmentTransition.setViewVisibility(enteringViews3, 0);
        transitionImpl.swapSharedElementTargets(sharedElementTransition2, sharedElementFirstOutViews4, sharedElementLastInViews6);
        return startedTransitions4;
    }

    /* access modifiers changed from: private */
    public static final void startTransitions$lambda$9(SpecialEffectsController.Operation $lastIn, SpecialEffectsController.Operation $firstOut, boolean $isPop, ArrayMap $lastInViews) {
        Intrinsics.checkNotNullParameter($lastInViews, "$lastInViews");
        FragmentTransition.callSharedElementStartEnd($lastIn.getFragment(), $firstOut.getFragment(), $isPop, $lastInViews, false);
    }

    /* access modifiers changed from: private */
    public static final void startTransitions$lambda$10(FragmentTransitionImpl $impl, View $lastInEpicenterView, Rect $lastInEpicenterRect) {
        Intrinsics.checkNotNullParameter($impl, "$impl");
        Intrinsics.checkNotNullParameter($lastInEpicenterRect, "$lastInEpicenterRect");
        $impl.getBoundsOnScreen($lastInEpicenterView, $lastInEpicenterRect);
    }

    /* access modifiers changed from: private */
    public static final void startTransitions$lambda$11(ArrayList $transitioningViews) {
        Intrinsics.checkNotNullParameter($transitioningViews, "$transitioningViews");
        FragmentTransition.setViewVisibility($transitioningViews, 4);
    }

    /* access modifiers changed from: private */
    public static final void startTransitions$lambda$14$lambda$13(TransitionInfo $transitionInfo, SpecialEffectsController.Operation $operation) {
        Intrinsics.checkNotNullParameter($transitionInfo, "$transitionInfo");
        Intrinsics.checkNotNullParameter($operation, "$operation");
        $transitionInfo.completeSpecialEffect();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Transition for operation " + $operation + " has completed");
        }
    }

    private final void retainMatchingViews(ArrayMap<String, View> $this$retainMatchingViews, Collection<String> names) {
        Set<Map.Entry<String, View>> entrySet = $this$retainMatchingViews.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "entries");
        CollectionsKt.retainAll(entrySet, new DefaultSpecialEffectsController$retainMatchingViews$1(names));
    }

    private final void captureTransitioningViews(ArrayList<View> transitioningViews, View view) {
        if (view instanceof ViewGroup) {
            if (!ViewGroupCompat.isTransitionGroup((ViewGroup) view)) {
                int count = ((ViewGroup) view).getChildCount();
                for (int i = 0; i < count; i++) {
                    View child = ((ViewGroup) view).getChildAt(i);
                    if (child.getVisibility() == 0) {
                        Intrinsics.checkNotNullExpressionValue(child, "child");
                        captureTransitioningViews(transitioningViews, child);
                    }
                }
            } else if (!transitioningViews.contains(view)) {
                transitioningViews.add(view);
            }
        } else if (transitioningViews.contains(view) == 0) {
            transitioningViews.add(view);
        }
    }

    private final void findNamedViews(Map<String, View> namedViews, View view) {
        String transitionName = ViewCompat.getTransitionName(view);
        if (transitionName != null) {
            namedViews.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            int count = ((ViewGroup) view).getChildCount();
            for (int i = 0; i < count; i++) {
                View child = ((ViewGroup) view).getChildAt(i);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    findNamedViews(namedViews, child);
                }
            }
        }
    }

    private final void applyContainerChanges(SpecialEffectsController.Operation operation) {
        View view = operation.getFragment().mView;
        SpecialEffectsController.Operation.State finalState = operation.getFinalState();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        finalState.applyState(view);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "", "operation", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "signal", "Landroidx/core/os/CancellationSignal;", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/core/os/CancellationSignal;)V", "isVisibilityUnchanged", "", "()Z", "getOperation", "()Landroidx/fragment/app/SpecialEffectsController$Operation;", "getSignal", "()Landroidx/core/os/CancellationSignal;", "completeSpecialEffect", "", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: DefaultSpecialEffectsController.kt */
    private static class SpecialEffectsInfo {
        private final SpecialEffectsController.Operation operation;
        private final CancellationSignal signal;

        public SpecialEffectsInfo(SpecialEffectsController.Operation operation2, CancellationSignal signal2) {
            Intrinsics.checkNotNullParameter(operation2, "operation");
            Intrinsics.checkNotNullParameter(signal2, "signal");
            this.operation = operation2;
            this.signal = signal2;
        }

        public final SpecialEffectsController.Operation getOperation() {
            return this.operation;
        }

        public final CancellationSignal getSignal() {
            return this.signal;
        }

        public final boolean isVisibilityUnchanged() {
            SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.Companion;
            View view = this.operation.getFragment().mView;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            SpecialEffectsController.Operation.State currentState = companion.asOperationState(view);
            SpecialEffectsController.Operation.State finalState = this.operation.getFinalState();
            return currentState == finalState || !(currentState == SpecialEffectsController.Operation.State.VISIBLE || finalState == SpecialEffectsController.Operation.State.VISIBLE);
        }

        public final void completeSpecialEffect() {
            this.operation.completeSpecialEffect(this.signal);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "operation", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "signal", "Landroidx/core/os/CancellationSignal;", "isPop", "", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/core/os/CancellationSignal;Z)V", "animation", "Landroidx/fragment/app/FragmentAnim$AnimationOrAnimator;", "isAnimLoaded", "getAnimation", "context", "Landroid/content/Context;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: DefaultSpecialEffectsController.kt */
    private static final class AnimationInfo extends SpecialEffectsInfo {
        private FragmentAnim.AnimationOrAnimator animation;
        private boolean isAnimLoaded;
        private final boolean isPop;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public AnimationInfo(SpecialEffectsController.Operation operation, CancellationSignal signal, boolean isPop2) {
            super(operation, signal);
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(signal, "signal");
            this.isPop = isPop2;
        }

        public final FragmentAnim.AnimationOrAnimator getAnimation(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this.isAnimLoaded) {
                return this.animation;
            }
            FragmentAnim.AnimationOrAnimator it = FragmentAnim.loadAnimation(context, getOperation().getFragment(), getOperation().getFinalState() == SpecialEffectsController.Operation.State.VISIBLE, this.isPop);
            this.animation = it;
            this.isAnimLoaded = true;
            return it;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0014\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0002J\u0006\u0010\u0016\u001a\u00020\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;", "Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "operation", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "signal", "Landroidx/core/os/CancellationSignal;", "isPop", "", "providesSharedElementTransition", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/core/os/CancellationSignal;ZZ)V", "handlingImpl", "Landroidx/fragment/app/FragmentTransitionImpl;", "getHandlingImpl", "()Landroidx/fragment/app/FragmentTransitionImpl;", "isOverlapAllowed", "()Z", "sharedElementTransition", "", "getSharedElementTransition", "()Ljava/lang/Object;", "transition", "getTransition", "hasSharedElementTransition", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: DefaultSpecialEffectsController.kt */
    private static final class TransitionInfo extends SpecialEffectsInfo {
        private final boolean isOverlapAllowed;
        private final Object sharedElementTransition;
        private final Object transition;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public TransitionInfo(SpecialEffectsController.Operation operation, CancellationSignal signal, boolean isPop, boolean providesSharedElementTransition) {
            super(operation, signal);
            Object obj;
            boolean z;
            Object obj2;
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(signal, "signal");
            if (operation.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                Fragment fragment = operation.getFragment();
                obj = isPop ? fragment.getReenterTransition() : fragment.getEnterTransition();
            } else {
                Fragment fragment2 = operation.getFragment();
                obj = isPop ? fragment2.getReturnTransition() : fragment2.getExitTransition();
            }
            this.transition = obj;
            if (operation.getFinalState() != SpecialEffectsController.Operation.State.VISIBLE) {
                z = true;
            } else if (isPop) {
                z = operation.getFragment().getAllowReturnTransitionOverlap();
            } else {
                z = operation.getFragment().getAllowEnterTransitionOverlap();
            }
            this.isOverlapAllowed = z;
            if (!providesSharedElementTransition) {
                obj2 = null;
            } else if (isPop) {
                obj2 = operation.getFragment().getSharedElementReturnTransition();
            } else {
                obj2 = operation.getFragment().getSharedElementEnterTransition();
            }
            this.sharedElementTransition = obj2;
        }

        public final Object getTransition() {
            return this.transition;
        }

        public final boolean isOverlapAllowed() {
            return this.isOverlapAllowed;
        }

        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        public final boolean hasSharedElementTransition() {
            return this.sharedElementTransition != null;
        }

        public final FragmentTransitionImpl getHandlingImpl() {
            FragmentTransitionImpl transitionImpl = getHandlingImpl(this.transition);
            FragmentTransitionImpl sharedElementTransitionImpl = getHandlingImpl(this.sharedElementTransition);
            if (transitionImpl == null || sharedElementTransitionImpl == null || transitionImpl == sharedElementTransitionImpl) {
                return transitionImpl == null ? sharedElementTransitionImpl : transitionImpl;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + getOperation().getFragment() + " returned Transition " + this.transition + " which uses a different Transition  type than its shared element transition " + this.sharedElementTransition).toString());
        }

        private final FragmentTransitionImpl getHandlingImpl(Object transition2) {
            if (transition2 == null) {
                return null;
            }
            if (FragmentTransition.PLATFORM_IMPL != null && FragmentTransition.PLATFORM_IMPL.canHandle(transition2)) {
                return FragmentTransition.PLATFORM_IMPL;
            }
            if (FragmentTransition.SUPPORT_IMPL != null && FragmentTransition.SUPPORT_IMPL.canHandle(transition2)) {
                return FragmentTransition.SUPPORT_IMPL;
            }
            throw new IllegalArgumentException("Transition " + transition2 + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }
    }
}
