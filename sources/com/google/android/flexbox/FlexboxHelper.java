package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.widget.CompoundButtonCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class FlexboxHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int INITIAL_CAPACITY = 10;
    private static final long MEASURE_SPEC_WIDTH_MASK = 4294967295L;
    private boolean[] mChildrenFrozen;
    private final FlexContainer mFlexContainer;
    int[] mIndexToFlexLine;
    long[] mMeasureSpecCache;
    private long[] mMeasuredSizeCache;

    FlexboxHelper(FlexContainer flexContainer) {
        this.mFlexContainer = flexContainer;
    }

    /* access modifiers changed from: package-private */
    public int[] createReorderedIndices(View viewBeforeAdded, int indexForViewBeforeAdded, ViewGroup.LayoutParams paramsForViewBeforeAdded, SparseIntArray orderCache) {
        int childCount = this.mFlexContainer.getFlexItemCount();
        List<Order> orders = createOrders(childCount);
        Order orderForViewToBeAdded = new Order();
        if (viewBeforeAdded == null || !(paramsForViewBeforeAdded instanceof FlexItem)) {
            orderForViewToBeAdded.order = 1;
        } else {
            orderForViewToBeAdded.order = ((FlexItem) paramsForViewBeforeAdded).getOrder();
        }
        if (indexForViewBeforeAdded == -1 || indexForViewBeforeAdded == childCount) {
            orderForViewToBeAdded.index = childCount;
        } else if (indexForViewBeforeAdded < this.mFlexContainer.getFlexItemCount()) {
            orderForViewToBeAdded.index = indexForViewBeforeAdded;
            for (int i = indexForViewBeforeAdded; i < childCount; i++) {
                orders.get(i).index++;
            }
        } else {
            orderForViewToBeAdded.index = childCount;
        }
        orders.add(orderForViewToBeAdded);
        return sortOrdersIntoReorderedIndices(childCount + 1, orders, orderCache);
    }

    /* access modifiers changed from: package-private */
    public int[] createReorderedIndices(SparseIntArray orderCache) {
        int childCount = this.mFlexContainer.getFlexItemCount();
        return sortOrdersIntoReorderedIndices(childCount, createOrders(childCount), orderCache);
    }

    private List<Order> createOrders(int childCount) {
        List<Order> orders = new ArrayList<>(childCount);
        for (int i = 0; i < childCount; i++) {
            Order order = new Order();
            order.order = ((FlexItem) this.mFlexContainer.getFlexItemAt(i).getLayoutParams()).getOrder();
            order.index = i;
            orders.add(order);
        }
        return orders;
    }

    /* access modifiers changed from: package-private */
    public boolean isOrderChangedFromLastMeasurement(SparseIntArray orderCache) {
        int childCount = this.mFlexContainer.getFlexItemCount();
        if (orderCache.size() != childCount) {
            return true;
        }
        for (int i = 0; i < childCount; i++) {
            View view = this.mFlexContainer.getFlexItemAt(i);
            if (view != null && ((FlexItem) view.getLayoutParams()).getOrder() != orderCache.get(i)) {
                return true;
            }
        }
        return false;
    }

    private int[] sortOrdersIntoReorderedIndices(int childCount, List<Order> orders, SparseIntArray orderCache) {
        Collections.sort(orders);
        orderCache.clear();
        int[] reorderedIndices = new int[childCount];
        int i = 0;
        for (Order order : orders) {
            reorderedIndices[i] = order.index;
            orderCache.append(order.index, order.order);
            i++;
        }
        return reorderedIndices;
    }

    /* access modifiers changed from: package-private */
    public void calculateHorizontalFlexLines(FlexLinesResult result, int widthMeasureSpec, int heightMeasureSpec) {
        calculateFlexLines(result, widthMeasureSpec, heightMeasureSpec, Integer.MAX_VALUE, 0, -1, (List<FlexLine>) null);
    }

    /* access modifiers changed from: package-private */
    public void calculateHorizontalFlexLines(FlexLinesResult result, int widthMeasureSpec, int heightMeasureSpec, int needsCalcAmount, int fromIndex, List<FlexLine> existingLines) {
        calculateFlexLines(result, widthMeasureSpec, heightMeasureSpec, needsCalcAmount, fromIndex, -1, existingLines);
    }

    /* access modifiers changed from: package-private */
    public void calculateHorizontalFlexLinesToIndex(FlexLinesResult result, int widthMeasureSpec, int heightMeasureSpec, int needsCalcAmount, int toIndex, List<FlexLine> existingLines) {
        calculateFlexLines(result, widthMeasureSpec, heightMeasureSpec, needsCalcAmount, 0, toIndex, existingLines);
    }

    /* access modifiers changed from: package-private */
    public void calculateVerticalFlexLines(FlexLinesResult result, int widthMeasureSpec, int heightMeasureSpec) {
        calculateFlexLines(result, heightMeasureSpec, widthMeasureSpec, Integer.MAX_VALUE, 0, -1, (List<FlexLine>) null);
    }

    /* access modifiers changed from: package-private */
    public void calculateVerticalFlexLines(FlexLinesResult result, int widthMeasureSpec, int heightMeasureSpec, int needsCalcAmount, int fromIndex, List<FlexLine> existingLines) {
        calculateFlexLines(result, heightMeasureSpec, widthMeasureSpec, needsCalcAmount, fromIndex, -1, existingLines);
    }

    /* access modifiers changed from: package-private */
    public void calculateVerticalFlexLinesToIndex(FlexLinesResult result, int widthMeasureSpec, int heightMeasureSpec, int needsCalcAmount, int toIndex, List<FlexLine> existingLines) {
        calculateFlexLines(result, heightMeasureSpec, widthMeasureSpec, needsCalcAmount, 0, toIndex, existingLines);
    }

    /* access modifiers changed from: package-private */
    public void calculateFlexLines(FlexLinesResult result, int mainMeasureSpec, int crossMeasureSpec, int needsCalcAmount, int fromIndex, int toIndex, List<FlexLine> existingLines) {
        List<FlexLine> flexLines;
        int i;
        int mainMode;
        int mainSize;
        int i2;
        int childCount;
        int i3;
        FlexLine flexLine;
        int indexInFlexLine;
        int childMainSize;
        int childCount2;
        int childMainMeasureSpec;
        boolean z;
        boolean reachedToIndex;
        int largestSizeInCross;
        FlexLinesResult flexLinesResult = result;
        int i4 = mainMeasureSpec;
        int i5 = crossMeasureSpec;
        int i6 = toIndex;
        boolean isMainHorizontal = this.mFlexContainer.isMainAxisDirectionHorizontal();
        int mainMode2 = View.MeasureSpec.getMode(i4);
        int mainSize2 = View.MeasureSpec.getSize(i4);
        int childState = 0;
        if (existingLines == null) {
            flexLines = new ArrayList<>();
        } else {
            flexLines = existingLines;
        }
        flexLinesResult.mFlexLines = flexLines;
        boolean reachedToIndex2 = i6 == -1;
        int mainPaddingStart = getPaddingStartMain(isMainHorizontal);
        int mainPaddingEnd = getPaddingEndMain(isMainHorizontal);
        int crossPaddingStart = getPaddingStartCross(isMainHorizontal);
        int crossPaddingEnd = getPaddingEndCross(isMainHorizontal);
        FlexLine flexLine2 = new FlexLine();
        flexLine2.mFirstIndex = fromIndex;
        int i7 = true;
        flexLine2.mMainSize = mainPaddingStart + mainPaddingEnd;
        int childCount3 = this.mFlexContainer.getFlexItemCount();
        boolean z2 = reachedToIndex2;
        FlexLine flexLine3 = flexLine2;
        int sumCrossSize = 0;
        int childCount4 = fromIndex;
        int largestSizeInCross2 = Integer.MIN_VALUE;
        int indexInFlexLine2 = 0;
        boolean reachedToIndex3 = z2;
        while (true) {
            if (childCount4 >= childCount3) {
                int i8 = needsCalcAmount;
                int i9 = mainMode2;
                int i10 = mainSize2;
                int i11 = sumCrossSize;
                FlexLine flexLine4 = flexLine3;
                int i12 = childCount4;
                int i13 = childCount3;
                FlexLine flexLine5 = flexLine4;
                break;
            }
            View child = this.mFlexContainer.getReorderedFlexItemAt(childCount4);
            if (child != null) {
                indexInFlexLine = indexInFlexLine2;
                if (child.getVisibility() != 8) {
                    if (child instanceof CompoundButton) {
                        evaluateMinimumSizeForCompoundButton((CompoundButton) child);
                    }
                    FlexItem flexItem = (FlexItem) child.getLayoutParams();
                    int sumCrossSize2 = sumCrossSize;
                    if (flexItem.getAlignSelf() == 4) {
                        flexLine3.mIndicesAlignSelfStretch.add(Integer.valueOf(childCount4));
                    }
                    int childMainSize2 = getFlexItemSizeMain(flexItem, isMainHorizontal);
                    if (flexItem.getFlexBasisPercent() == -1.0f || mainMode2 != 1073741824) {
                        childMainSize = childMainSize2;
                    } else {
                        childMainSize = Math.round(((float) mainSize2) * flexItem.getFlexBasisPercent());
                    }
                    if (isMainHorizontal) {
                        mainMode = mainMode2;
                        boolean z3 = i7;
                        int childMainMeasureSpec2 = this.mFlexContainer.getChildWidthMeasureSpec(i4, mainPaddingStart + mainPaddingEnd + getFlexItemMarginStartMain(flexItem, z3) + getFlexItemMarginEndMain(flexItem, z3), childMainSize);
                        mainSize = mainSize2;
                        childCount2 = childCount3;
                        int childCrossMeasureSpec = this.mFlexContainer.getChildHeightMeasureSpec(i5, crossPaddingStart + crossPaddingEnd + getFlexItemMarginStartCross(flexItem, true) + getFlexItemMarginEndCross(flexItem, true) + sumCrossSize2, getFlexItemSizeCross(flexItem, true));
                        child.measure(childMainMeasureSpec2, childCrossMeasureSpec);
                        updateMeasureCache(childCount4, childMainMeasureSpec2, childCrossMeasureSpec, child);
                        z = false;
                        childMainMeasureSpec = childMainMeasureSpec2;
                        int i14 = childCrossMeasureSpec;
                    } else {
                        mainMode = mainMode2;
                        mainSize = mainSize2;
                        childCount2 = childCount3;
                        int mainSize3 = i7;
                        z = false;
                        int childCrossMeasureSpec2 = this.mFlexContainer.getChildWidthMeasureSpec(i5, crossPaddingStart + crossPaddingEnd + getFlexItemMarginStartCross(flexItem, false) + getFlexItemMarginEndCross(flexItem, false) + sumCrossSize2, getFlexItemSizeCross(flexItem, false));
                        int childMainMeasureSpec3 = this.mFlexContainer.getChildHeightMeasureSpec(i4, mainPaddingStart + mainPaddingEnd + getFlexItemMarginStartMain(flexItem, false) + getFlexItemMarginEndMain(flexItem, false), childMainSize);
                        child.measure(childCrossMeasureSpec2, childMainMeasureSpec3);
                        updateMeasureCache(childCount4, childCrossMeasureSpec2, childMainMeasureSpec3, child);
                        childMainMeasureSpec = childMainMeasureSpec3;
                        int i15 = childCrossMeasureSpec2;
                    }
                    this.mFlexContainer.updateViewCache(childCount4, child);
                    checkSizeConstraints(child, childCount4);
                    int childState2 = View.combineMeasuredStates(childState, child.getMeasuredState());
                    int i16 = flexLine3.mMainSize;
                    FlexLine flexLine6 = flexLine3;
                    i3 = childCount4;
                    View view = child;
                    int viewMeasuredSizeMain = getViewMeasuredSizeMain(child, isMainHorizontal) + getFlexItemMarginStartMain(flexItem, isMainHorizontal) + getFlexItemMarginEndMain(flexItem, isMainHorizontal);
                    View child2 = view;
                    boolean z4 = z;
                    FlexItem flexItem2 = flexItem;
                    int i17 = childMainSize;
                    int indexInFlexLine3 = indexInFlexLine;
                    int sumCrossSize3 = sumCrossSize2;
                    FlexLine flexLine7 = flexLine6;
                    if (isWrapRequired(child2, mainMode, mainSize, i16, viewMeasuredSizeMain, flexItem2, i3, indexInFlexLine3, flexLines.size())) {
                        if (flexLine7.getItemCountNotGone() > 0) {
                            FlexLine flexLine8 = flexLine7;
                            addFlexLine(flexLines, flexLine8, i3 > 0 ? i3 - 1 : z4, sumCrossSize3);
                            sumCrossSize = sumCrossSize3 + flexLine8.mCrossSize;
                        } else {
                            sumCrossSize = sumCrossSize3;
                        }
                        if (isMainHorizontal) {
                            if (flexItem2.getHeight() == -1) {
                                int childCrossMeasureSpec3 = this.mFlexContainer.getChildHeightMeasureSpec(i5, this.mFlexContainer.getPaddingTop() + this.mFlexContainer.getPaddingBottom() + flexItem2.getMarginTop() + flexItem2.getMarginBottom() + sumCrossSize, flexItem2.getHeight());
                                child2.measure(childMainMeasureSpec, childCrossMeasureSpec3);
                                checkSizeConstraints(child2, i3);
                                int i18 = childCrossMeasureSpec3;
                            }
                        } else if (flexItem2.getWidth() == -1) {
                            int childCrossMeasureSpec4 = this.mFlexContainer.getChildWidthMeasureSpec(i5, this.mFlexContainer.getPaddingLeft() + this.mFlexContainer.getPaddingRight() + flexItem2.getMarginLeft() + flexItem2.getMarginRight() + sumCrossSize, flexItem2.getWidth());
                            child2.measure(childCrossMeasureSpec4, childMainMeasureSpec);
                            checkSizeConstraints(child2, i3);
                            int i19 = childCrossMeasureSpec4;
                        }
                        FlexLine flexLine9 = new FlexLine();
                        reachedToIndex = true;
                        flexLine9.mItemCount = 1;
                        flexLine9.mMainSize = mainPaddingStart + mainPaddingEnd;
                        flexLine9.mFirstIndex = i3;
                        indexInFlexLine2 = 0;
                        flexLine = flexLine9;
                        largestSizeInCross = Integer.MIN_VALUE;
                    } else {
                        flexLine = flexLine7;
                        reachedToIndex = true;
                        flexLine.mItemCount++;
                        indexInFlexLine2 = indexInFlexLine3 + 1;
                        sumCrossSize = sumCrossSize3;
                        largestSizeInCross = largestSizeInCross2;
                    }
                    flexLine.mAnyItemsHaveFlexGrow |= flexItem2.getFlexGrow() != 0.0f ? reachedToIndex : z4;
                    flexLine.mAnyItemsHaveFlexShrink |= flexItem2.getFlexShrink() != 0.0f ? reachedToIndex : z4;
                    if (this.mIndexToFlexLine != null) {
                        this.mIndexToFlexLine[i3] = flexLines.size();
                    }
                    flexLine.mMainSize += getViewMeasuredSizeMain(child2, isMainHorizontal) + getFlexItemMarginStartMain(flexItem2, isMainHorizontal) + getFlexItemMarginEndMain(flexItem2, isMainHorizontal);
                    flexLine.mTotalFlexGrow += flexItem2.getFlexGrow();
                    flexLine.mTotalFlexShrink += flexItem2.getFlexShrink();
                    this.mFlexContainer.onNewFlexItemAdded(child2, i3, indexInFlexLine2, flexLine);
                    int largestSizeInCross3 = Math.max(largestSizeInCross, getViewMeasuredSizeCross(child2, isMainHorizontal) + getFlexItemMarginStartCross(flexItem2, isMainHorizontal) + getFlexItemMarginEndCross(flexItem2, isMainHorizontal) + this.mFlexContainer.getDecorationLengthCrossAxis(child2));
                    flexLine.mCrossSize = Math.max(flexLine.mCrossSize, largestSizeInCross3);
                    if (isMainHorizontal) {
                        if (this.mFlexContainer.getFlexWrap() != 2) {
                            flexLine.mMaxBaseline = Math.max(flexLine.mMaxBaseline, child2.getBaseline() + flexItem2.getMarginTop());
                        } else {
                            flexLine.mMaxBaseline = Math.max(flexLine.mMaxBaseline, (child2.getMeasuredHeight() - child2.getBaseline()) + flexItem2.getMarginBottom());
                        }
                    }
                    childCount = childCount2;
                    if (isLastFlexItem(i3, childCount, flexLine)) {
                        addFlexLine(flexLines, flexLine, i3, sumCrossSize);
                        sumCrossSize += flexLine.mCrossSize;
                    }
                    i2 = toIndex;
                    if (i2 == -1) {
                        i = reachedToIndex;
                    } else if (flexLines.size() > 0) {
                        i = reachedToIndex;
                        if (flexLines.get(flexLines.size() - 1).mLastIndex >= i2 && i3 >= i2 && !reachedToIndex3) {
                            sumCrossSize = -flexLine.getCrossSize();
                            reachedToIndex3 = true;
                        }
                    } else {
                        i = reachedToIndex;
                    }
                    if (sumCrossSize > needsCalcAmount && reachedToIndex3) {
                        int i20 = largestSizeInCross3;
                        childState = childState2;
                        FlexLine flexLine10 = flexLine;
                        break;
                    }
                    largestSizeInCross2 = largestSizeInCross3;
                    childState = childState2;
                    int largestSizeInCross4 = i3 + 1;
                    i4 = mainMeasureSpec;
                    int i21 = fromIndex;
                    flexLine3 = flexLine;
                    childCount3 = childCount;
                    i6 = i2;
                    mainMode2 = mainMode;
                    i7 = i;
                    FlexLinesResult flexLinesResult2 = result;
                    childCount4 = largestSizeInCross4;
                    mainSize2 = mainSize;
                } else {
                    flexLine3.mGoneItemCount++;
                    flexLine3.mItemCount++;
                    if (isLastFlexItem(childCount4, childCount3, flexLine3)) {
                        addFlexLine(flexLines, flexLine3, childCount4, sumCrossSize);
                    }
                }
            } else if (isLastFlexItem(childCount4, childCount3, flexLine3)) {
                addFlexLine(flexLines, flexLine3, childCount4, sumCrossSize);
                indexInFlexLine = indexInFlexLine2;
            } else {
                indexInFlexLine = indexInFlexLine2;
            }
            int i22 = needsCalcAmount;
            mainMode = mainMode2;
            mainSize = mainSize2;
            flexLine = flexLine3;
            i3 = childCount4;
            i2 = i6;
            i = i7;
            indexInFlexLine2 = indexInFlexLine;
            childCount = childCount3;
            int largestSizeInCross42 = i3 + 1;
            i4 = mainMeasureSpec;
            int i212 = fromIndex;
            flexLine3 = flexLine;
            childCount3 = childCount;
            i6 = i2;
            mainMode2 = mainMode;
            i7 = i;
            FlexLinesResult flexLinesResult22 = result;
            childCount4 = largestSizeInCross42;
            mainSize2 = mainSize;
        }
        result.mChildState = childState;
    }

    private void evaluateMinimumSizeForCompoundButton(CompoundButton compoundButton) {
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int minWidth = flexItem.getMinWidth();
        int minHeight = flexItem.getMinHeight();
        Drawable drawable = CompoundButtonCompat.getButtonDrawable(compoundButton);
        int drawableMinHeight = 0;
        int drawableMinWidth = drawable == null ? 0 : drawable.getMinimumWidth();
        if (drawable != null) {
            drawableMinHeight = drawable.getMinimumHeight();
        }
        flexItem.setMinWidth(minWidth == -1 ? drawableMinWidth : minWidth);
        flexItem.setMinHeight(minHeight == -1 ? drawableMinHeight : minHeight);
    }

    private int getPaddingStartMain(boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return this.mFlexContainer.getPaddingStart();
        }
        return this.mFlexContainer.getPaddingTop();
    }

    private int getPaddingEndMain(boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return this.mFlexContainer.getPaddingEnd();
        }
        return this.mFlexContainer.getPaddingBottom();
    }

    private int getPaddingStartCross(boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return this.mFlexContainer.getPaddingTop();
        }
        return this.mFlexContainer.getPaddingStart();
    }

    private int getPaddingEndCross(boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return this.mFlexContainer.getPaddingBottom();
        }
        return this.mFlexContainer.getPaddingEnd();
    }

    private int getViewMeasuredSizeMain(View view, boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private int getViewMeasuredSizeCross(View view, boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int getFlexItemSizeMain(FlexItem flexItem, boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return flexItem.getWidth();
        }
        return flexItem.getHeight();
    }

    private int getFlexItemSizeCross(FlexItem flexItem, boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return flexItem.getHeight();
        }
        return flexItem.getWidth();
    }

    private int getFlexItemMarginStartMain(FlexItem flexItem, boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return flexItem.getMarginLeft();
        }
        return flexItem.getMarginTop();
    }

    private int getFlexItemMarginEndMain(FlexItem flexItem, boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return flexItem.getMarginRight();
        }
        return flexItem.getMarginBottom();
    }

    private int getFlexItemMarginStartCross(FlexItem flexItem, boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return flexItem.getMarginTop();
        }
        return flexItem.getMarginLeft();
    }

    private int getFlexItemMarginEndCross(FlexItem flexItem, boolean isMainHorizontal) {
        if (isMainHorizontal) {
            return flexItem.getMarginBottom();
        }
        return flexItem.getMarginRight();
    }

    private boolean isWrapRequired(View view, int mode, int maxSize, int currentLength, int childLength, FlexItem flexItem, int index, int indexInFlexLine, int flexLinesSize) {
        if (this.mFlexContainer.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.isWrapBefore()) {
            return true;
        }
        if (mode == 0) {
            return false;
        }
        int maxLine = this.mFlexContainer.getMaxLine();
        if (maxLine != -1 && maxLine <= flexLinesSize + 1) {
            return false;
        }
        int decorationLength = this.mFlexContainer.getDecorationLengthMainAxis(view, index, indexInFlexLine);
        if (decorationLength > 0) {
            childLength += decorationLength;
        }
        if (maxSize < currentLength + childLength) {
            return true;
        }
        return false;
    }

    private boolean isLastFlexItem(int childIndex, int childCount, FlexLine flexLine) {
        return childIndex == childCount + -1 && flexLine.getItemCountNotGone() != 0;
    }

    private void addFlexLine(List<FlexLine> flexLines, FlexLine flexLine, int viewIndex, int usedCrossSizeSoFar) {
        flexLine.mSumCrossSizeBefore = usedCrossSizeSoFar;
        this.mFlexContainer.onNewFlexLineAdded(flexLine);
        flexLine.mLastIndex = viewIndex;
        flexLines.add(flexLine);
    }

    private void checkSizeConstraints(View view, int index) {
        boolean needsMeasure = false;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int childWidth = view.getMeasuredWidth();
        int childHeight = view.getMeasuredHeight();
        if (childWidth < flexItem.getMinWidth()) {
            needsMeasure = true;
            childWidth = flexItem.getMinWidth();
        } else if (childWidth > flexItem.getMaxWidth()) {
            needsMeasure = true;
            childWidth = flexItem.getMaxWidth();
        }
        if (childHeight < flexItem.getMinHeight()) {
            needsMeasure = true;
            childHeight = flexItem.getMinHeight();
        } else if (childHeight > flexItem.getMaxHeight()) {
            needsMeasure = true;
            childHeight = flexItem.getMaxHeight();
        }
        if (needsMeasure) {
            int widthSpec = View.MeasureSpec.makeMeasureSpec(childWidth, BasicMeasure.EXACTLY);
            int heightSpec = View.MeasureSpec.makeMeasureSpec(childHeight, BasicMeasure.EXACTLY);
            view.measure(widthSpec, heightSpec);
            updateMeasureCache(index, widthSpec, heightSpec, view);
            this.mFlexContainer.updateViewCache(index, view);
        }
    }

    /* access modifiers changed from: package-private */
    public void determineMainSize(int widthMeasureSpec, int heightMeasureSpec) {
        determineMainSize(widthMeasureSpec, heightMeasureSpec, 0);
    }

    /* access modifiers changed from: package-private */
    public void determineMainSize(int widthMeasureSpec, int heightMeasureSpec, int fromIndex) {
        int paddingAlongMainAxis;
        int paddingAlongMainAxis2;
        int flexLineIndex;
        int mainSize;
        int mainSize2;
        int i = fromIndex;
        ensureChildrenFrozen(this.mFlexContainer.getFlexItemCount());
        if (i < this.mFlexContainer.getFlexItemCount()) {
            int flexDirection = this.mFlexContainer.getFlexDirection();
            switch (this.mFlexContainer.getFlexDirection()) {
                case 0:
                case 1:
                    int heightMode = View.MeasureSpec.getMode(widthMeasureSpec);
                    int widthSize = View.MeasureSpec.getSize(widthMeasureSpec);
                    int largestMainSize = this.mFlexContainer.getLargestMainSize();
                    if (heightMode == 1073741824) {
                        mainSize = widthSize;
                    } else {
                        mainSize = Math.min(largestMainSize, widthSize);
                    }
                    paddingAlongMainAxis = this.mFlexContainer.getPaddingLeft() + this.mFlexContainer.getPaddingRight();
                    paddingAlongMainAxis2 = mainSize;
                    break;
                case 2:
                case 3:
                    int heightMode2 = View.MeasureSpec.getMode(heightMeasureSpec);
                    int heightSize = View.MeasureSpec.getSize(heightMeasureSpec);
                    if (heightMode2 == 1073741824) {
                        mainSize2 = heightSize;
                    } else {
                        mainSize2 = this.mFlexContainer.getLargestMainSize();
                    }
                    paddingAlongMainAxis = this.mFlexContainer.getPaddingTop() + this.mFlexContainer.getPaddingBottom();
                    paddingAlongMainAxis2 = mainSize2;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            if (this.mIndexToFlexLine != null) {
                flexLineIndex = this.mIndexToFlexLine[i];
            } else {
                flexLineIndex = 0;
            }
            List<FlexLine> flexLines = this.mFlexContainer.getFlexLinesInternal();
            int size = flexLines.size();
            for (int i2 = flexLineIndex; i2 < size; i2++) {
                FlexLine flexLine = flexLines.get(i2);
                if (flexLine.mMainSize < paddingAlongMainAxis2 && flexLine.mAnyItemsHaveFlexGrow) {
                    expandFlexItems(widthMeasureSpec, heightMeasureSpec, flexLine, paddingAlongMainAxis2, paddingAlongMainAxis, false);
                } else if (flexLine.mMainSize > paddingAlongMainAxis2 && flexLine.mAnyItemsHaveFlexShrink) {
                    shrinkFlexItems(widthMeasureSpec, heightMeasureSpec, flexLine, paddingAlongMainAxis2, paddingAlongMainAxis, false);
                }
            }
        }
    }

    private void ensureChildrenFrozen(int size) {
        if (this.mChildrenFrozen == null) {
            this.mChildrenFrozen = new boolean[Math.max(size, 10)];
        } else if (this.mChildrenFrozen.length < size) {
            this.mChildrenFrozen = new boolean[Math.max(this.mChildrenFrozen.length * 2, size)];
        } else {
            Arrays.fill(this.mChildrenFrozen, false);
        }
    }

    private void expandFlexItems(int widthMeasureSpec, int heightMeasureSpec, FlexLine flexLine, int maxMainSize, int paddingAlongMainAxis, boolean calledRecursively) {
        int i;
        float f;
        float unitSpace;
        boolean needsReexpand;
        int i2;
        float unitSpace2;
        int largestCrossSize;
        double d;
        boolean z;
        boolean needsReexpand2;
        int flexDirection;
        int childWidthMeasureSpec;
        boolean needsReexpand3;
        float unitSpace3;
        double d2;
        int childMeasuredHeight;
        boolean needsReexpand4;
        int childMeasuredHeight2;
        int newHeight;
        float rawCalculatedHeight;
        FlexLine flexLine2 = flexLine;
        int i3 = maxMainSize;
        float f2 = 0.0f;
        if (flexLine2.mTotalFlexGrow > 0.0f && i3 >= flexLine2.mMainSize) {
            int sizeBeforeExpand = flexLine2.mMainSize;
            float unitSpace4 = ((float) (i3 - flexLine2.mMainSize)) / flexLine2.mTotalFlexGrow;
            flexLine2.mMainSize = paddingAlongMainAxis + flexLine2.mDividerLengthInMainSize;
            if (!calledRecursively) {
                flexLine2.mCrossSize = Integer.MIN_VALUE;
            }
            boolean needsReexpand5 = false;
            int i4 = 0;
            int largestCrossSize2 = 0;
            float accumulatedRoundError = 0.0f;
            while (i4 < flexLine2.mItemCount) {
                int index = flexLine2.mFirstIndex + i4;
                View child = this.mFlexContainer.getReorderedFlexItemAt(index);
                if (child == null) {
                    int i5 = widthMeasureSpec;
                    i2 = i4;
                    f = f2;
                    unitSpace2 = unitSpace4;
                    needsReexpand = needsReexpand5;
                } else if (child.getVisibility() == 8) {
                    int i6 = widthMeasureSpec;
                    i2 = i4;
                    f = f2;
                    unitSpace2 = unitSpace4;
                    needsReexpand = needsReexpand5;
                } else {
                    FlexItem flexItem = (FlexItem) child.getLayoutParams();
                    int flexDirection2 = this.mFlexContainer.getFlexDirection();
                    f = f2;
                    if (flexDirection2 == 0) {
                        int i7 = widthMeasureSpec;
                        z = true;
                        unitSpace3 = unitSpace4;
                        needsReexpand2 = needsReexpand5;
                        d = -1.0d;
                    } else if (flexDirection2 == 1) {
                        int i8 = widthMeasureSpec;
                        z = true;
                        unitSpace3 = unitSpace4;
                        needsReexpand2 = needsReexpand5;
                        d = -1.0d;
                    } else {
                        int childMeasuredHeight3 = child.getMeasuredHeight();
                        if (this.mMeasuredSizeCache != null) {
                            d2 = -1.0d;
                            childMeasuredHeight = extractHigherInt(this.mMeasuredSizeCache[index]);
                        } else {
                            d2 = -1.0d;
                            childMeasuredHeight = childMeasuredHeight3;
                        }
                        int childMeasuredWidth = child.getMeasuredWidth();
                        if (this.mMeasuredSizeCache != null) {
                            unitSpace = unitSpace4;
                            needsReexpand4 = needsReexpand5;
                            childMeasuredWidth = extractLowerInt(this.mMeasuredSizeCache[index]);
                        } else {
                            unitSpace = unitSpace4;
                            needsReexpand4 = needsReexpand5;
                        }
                        if (this.mChildrenFrozen[index] || flexItem.getFlexGrow() <= f) {
                            int i9 = widthMeasureSpec;
                            childMeasuredHeight2 = childMeasuredHeight;
                            needsReexpand5 = needsReexpand4;
                        } else {
                            float rawCalculatedHeight2 = ((float) childMeasuredHeight) + (flexItem.getFlexGrow() * unitSpace);
                            if (i4 == flexLine2.mItemCount - 1) {
                                rawCalculatedHeight2 += accumulatedRoundError;
                                accumulatedRoundError = 0.0f;
                            }
                            int newHeight2 = Math.round(rawCalculatedHeight2);
                            if (newHeight2 > flexItem.getMaxHeight()) {
                                newHeight = flexItem.getMaxHeight();
                                int i10 = childMeasuredHeight;
                                this.mChildrenFrozen[index] = true;
                                flexLine2.mTotalFlexGrow -= flexItem.getFlexGrow();
                                rawCalculatedHeight = rawCalculatedHeight2;
                                needsReexpand4 = true;
                            } else {
                                accumulatedRoundError += rawCalculatedHeight2 - ((float) newHeight2);
                                rawCalculatedHeight = rawCalculatedHeight2;
                                int newHeight3 = newHeight2;
                                if (((double) accumulatedRoundError) > 1.0d) {
                                    accumulatedRoundError = (float) (((double) accumulatedRoundError) - 1.0d);
                                    newHeight = newHeight3 + 1;
                                } else if (((double) accumulatedRoundError) < d2) {
                                    accumulatedRoundError = (float) (((double) accumulatedRoundError) + 1.0d);
                                    newHeight = newHeight3 - 1;
                                } else {
                                    newHeight = newHeight3;
                                }
                            }
                            int childWidthMeasureSpec2 = getChildWidthMeasureSpecInternal(widthMeasureSpec, flexItem, flexLine2.mSumCrossSizeBefore);
                            float f3 = rawCalculatedHeight;
                            int childHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(newHeight, BasicMeasure.EXACTLY);
                            child.measure(childWidthMeasureSpec2, childHeightMeasureSpec);
                            childMeasuredWidth = child.getMeasuredWidth();
                            int childMeasuredHeight4 = child.getMeasuredHeight();
                            updateMeasureCache(index, childWidthMeasureSpec2, childHeightMeasureSpec, child);
                            int i11 = childHeightMeasureSpec;
                            this.mFlexContainer.updateViewCache(index, child);
                            childMeasuredHeight2 = childMeasuredHeight4;
                            needsReexpand5 = needsReexpand4;
                        }
                        int childMeasuredHeight5 = childMeasuredHeight2;
                        largestCrossSize = Math.max(largestCrossSize2, flexItem.getMarginLeft() + childMeasuredWidth + flexItem.getMarginRight() + this.mFlexContainer.getDecorationLengthCrossAxis(child));
                        flexLine2.mMainSize += childMeasuredHeight5 + flexItem.getMarginTop() + flexItem.getMarginBottom();
                        i = i4;
                        int childMeasuredWidth2 = flexDirection2;
                        flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, largestCrossSize);
                        largestCrossSize2 = largestCrossSize;
                        i4 = i + 1;
                        unitSpace4 = unitSpace;
                        f2 = f;
                    }
                    int childMeasuredWidth3 = child.getMeasuredWidth();
                    if (this.mMeasuredSizeCache != null) {
                        flexDirection = flexDirection2;
                        childMeasuredWidth3 = extractLowerInt(this.mMeasuredSizeCache[index]);
                    } else {
                        flexDirection = flexDirection2;
                    }
                    int childMeasuredHeight6 = child.getMeasuredHeight();
                    if (this.mMeasuredSizeCache != null) {
                        int i12 = childMeasuredHeight6;
                        int i13 = flexDirection;
                        childMeasuredHeight6 = extractHigherInt(this.mMeasuredSizeCache[index]);
                    } else {
                        int i14 = childMeasuredHeight6;
                        int i15 = flexDirection;
                    }
                    if (this.mChildrenFrozen[index] || flexItem.getFlexGrow() <= f) {
                        i = i4;
                        childWidthMeasureSpec = childMeasuredWidth3;
                        needsReexpand3 = needsReexpand2;
                    } else {
                        float rawCalculatedWidth = ((float) childMeasuredWidth3) + (flexItem.getFlexGrow() * unitSpace);
                        if (i4 == flexLine2.mItemCount - 1) {
                            rawCalculatedWidth += accumulatedRoundError;
                            accumulatedRoundError = 0.0f;
                        }
                        int newWidth = Math.round(rawCalculatedWidth);
                        i = i4;
                        if (newWidth > flexItem.getMaxWidth()) {
                            newWidth = flexItem.getMaxWidth();
                            this.mChildrenFrozen[index] = z;
                            flexLine2.mTotalFlexGrow -= flexItem.getFlexGrow();
                            int i16 = childMeasuredWidth3;
                            needsReexpand2 = true;
                        } else {
                            accumulatedRoundError += rawCalculatedWidth - ((float) newWidth);
                            int i17 = childMeasuredWidth3;
                            if (((double) accumulatedRoundError) > 1.0d) {
                                newWidth++;
                                accumulatedRoundError = (float) (((double) accumulatedRoundError) - 1.0d);
                            } else if (((double) accumulatedRoundError) < d) {
                                newWidth--;
                                accumulatedRoundError = (float) (((double) accumulatedRoundError) + 1.0d);
                            }
                        }
                        int childHeightMeasureSpec2 = getChildHeightMeasureSpecInternal(heightMeasureSpec, flexItem, flexLine2.mSumCrossSizeBefore);
                        int childWidthMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(newWidth, BasicMeasure.EXACTLY);
                        child.measure(childWidthMeasureSpec3, childHeightMeasureSpec2);
                        int childMeasuredWidth4 = child.getMeasuredWidth();
                        childMeasuredHeight6 = child.getMeasuredHeight();
                        updateMeasureCache(index, childWidthMeasureSpec3, childHeightMeasureSpec2, child);
                        int i18 = childHeightMeasureSpec2;
                        this.mFlexContainer.updateViewCache(index, child);
                        childWidthMeasureSpec = childMeasuredWidth4;
                        needsReexpand3 = needsReexpand2;
                    }
                    int largestCrossSize3 = Math.max(largestCrossSize2, flexItem.getMarginTop() + childMeasuredHeight6 + flexItem.getMarginBottom() + this.mFlexContainer.getDecorationLengthCrossAxis(child));
                    flexLine2.mMainSize += flexItem.getMarginLeft() + childWidthMeasureSpec + flexItem.getMarginRight();
                    largestCrossSize = largestCrossSize3;
                    flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, largestCrossSize);
                    largestCrossSize2 = largestCrossSize;
                    i4 = i + 1;
                    unitSpace4 = unitSpace;
                    f2 = f;
                }
                needsReexpand5 = needsReexpand;
                i4 = i + 1;
                unitSpace4 = unitSpace;
                f2 = f;
            }
            int i19 = widthMeasureSpec;
            int i20 = i4;
            float f4 = unitSpace4;
            if (needsReexpand5 && sizeBeforeExpand != flexLine2.mMainSize) {
                expandFlexItems(i19, heightMeasureSpec, flexLine2, i3, paddingAlongMainAxis, true);
            }
        }
    }

    private void shrinkFlexItems(int widthMeasureSpec, int heightMeasureSpec, FlexLine flexLine, int maxMainSize, int paddingAlongMainAxis, boolean calledRecursively) {
        int i;
        float f;
        float unitShrink;
        boolean needsReshrink;
        float accumulatedRoundError;
        int i2;
        float unitShrink2;
        int largestCrossSize;
        double d;
        boolean z;
        boolean needsReshrink2;
        float accumulatedRoundError2;
        int childWidthMeasureSpec;
        boolean needsReshrink3;
        float unitShrink3;
        double d2;
        int childMeasuredHeight;
        boolean needsReshrink4;
        int childMeasuredHeight2;
        int newHeight;
        float rawCalculatedHeight;
        FlexLine flexLine2 = flexLine;
        int i3 = maxMainSize;
        int sizeBeforeShrink = flexLine2.mMainSize;
        float f2 = 0.0f;
        if (flexLine2.mTotalFlexShrink > 0.0f && i3 <= flexLine2.mMainSize) {
            float unitShrink4 = ((float) (flexLine2.mMainSize - i3)) / flexLine2.mTotalFlexShrink;
            flexLine2.mMainSize = paddingAlongMainAxis + flexLine2.mDividerLengthInMainSize;
            if (!calledRecursively) {
                flexLine2.mCrossSize = Integer.MIN_VALUE;
            }
            boolean needsReshrink5 = false;
            int i4 = 0;
            float accumulatedRoundError3 = 0.0f;
            int largestCrossSize2 = 0;
            while (i4 < flexLine2.mItemCount) {
                int index = flexLine2.mFirstIndex + i4;
                View child = this.mFlexContainer.getReorderedFlexItemAt(index);
                if (child == null) {
                    int i5 = widthMeasureSpec;
                    i2 = i4;
                    f = f2;
                    unitShrink2 = unitShrink4;
                    needsReshrink = needsReshrink5;
                    accumulatedRoundError = accumulatedRoundError3;
                } else if (child.getVisibility() == 8) {
                    int i6 = widthMeasureSpec;
                    i2 = i4;
                    f = f2;
                    unitShrink2 = unitShrink4;
                    needsReshrink = needsReshrink5;
                    accumulatedRoundError = accumulatedRoundError3;
                } else {
                    FlexItem flexItem = (FlexItem) child.getLayoutParams();
                    int flexDirection = this.mFlexContainer.getFlexDirection();
                    f = f2;
                    if (flexDirection == 0) {
                        int i7 = widthMeasureSpec;
                        z = true;
                        unitShrink3 = unitShrink4;
                        needsReshrink2 = needsReshrink5;
                        d = -1.0d;
                    } else if (flexDirection == 1) {
                        int i8 = widthMeasureSpec;
                        z = true;
                        unitShrink3 = unitShrink4;
                        needsReshrink2 = needsReshrink5;
                        d = -1.0d;
                    } else {
                        int childMeasuredHeight3 = child.getMeasuredHeight();
                        if (this.mMeasuredSizeCache != null) {
                            d2 = -1.0d;
                            childMeasuredHeight = extractHigherInt(this.mMeasuredSizeCache[index]);
                        } else {
                            d2 = -1.0d;
                            childMeasuredHeight = childMeasuredHeight3;
                        }
                        int childMeasuredWidth = child.getMeasuredWidth();
                        if (this.mMeasuredSizeCache != null) {
                            unitShrink = unitShrink4;
                            needsReshrink4 = needsReshrink5;
                            childMeasuredWidth = extractLowerInt(this.mMeasuredSizeCache[index]);
                        } else {
                            unitShrink = unitShrink4;
                            needsReshrink4 = needsReshrink5;
                        }
                        if (this.mChildrenFrozen[index] || flexItem.getFlexShrink() <= f) {
                            int i9 = widthMeasureSpec;
                            childMeasuredHeight2 = childMeasuredHeight;
                            needsReshrink5 = needsReshrink4;
                        } else {
                            float rawCalculatedHeight2 = ((float) childMeasuredHeight) - (flexItem.getFlexShrink() * unitShrink);
                            if (i4 == flexLine2.mItemCount - 1) {
                                rawCalculatedHeight2 += accumulatedRoundError3;
                                accumulatedRoundError3 = 0.0f;
                            }
                            int newHeight2 = Math.round(rawCalculatedHeight2);
                            if (newHeight2 < flexItem.getMinHeight()) {
                                newHeight = flexItem.getMinHeight();
                                int i10 = childMeasuredHeight;
                                this.mChildrenFrozen[index] = true;
                                flexLine2.mTotalFlexShrink -= flexItem.getFlexShrink();
                                rawCalculatedHeight = rawCalculatedHeight2;
                                needsReshrink4 = true;
                            } else {
                                accumulatedRoundError3 += rawCalculatedHeight2 - ((float) newHeight2);
                                rawCalculatedHeight = rawCalculatedHeight2;
                                int newHeight3 = newHeight2;
                                if (((double) accumulatedRoundError3) > 1.0d) {
                                    newHeight = newHeight3 + 1;
                                    accumulatedRoundError3 -= 1.0f;
                                } else if (((double) accumulatedRoundError3) < d2) {
                                    newHeight = newHeight3 - 1;
                                    accumulatedRoundError3 += 1.0f;
                                } else {
                                    newHeight = newHeight3;
                                }
                            }
                            int childWidthMeasureSpec2 = getChildWidthMeasureSpecInternal(widthMeasureSpec, flexItem, flexLine2.mSumCrossSizeBefore);
                            float f3 = rawCalculatedHeight;
                            int childHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(newHeight, BasicMeasure.EXACTLY);
                            child.measure(childWidthMeasureSpec2, childHeightMeasureSpec);
                            childMeasuredWidth = child.getMeasuredWidth();
                            int childMeasuredHeight4 = child.getMeasuredHeight();
                            updateMeasureCache(index, childWidthMeasureSpec2, childHeightMeasureSpec, child);
                            int i11 = childHeightMeasureSpec;
                            this.mFlexContainer.updateViewCache(index, child);
                            childMeasuredHeight2 = childMeasuredHeight4;
                            needsReshrink5 = needsReshrink4;
                        }
                        int childMeasuredHeight5 = childMeasuredHeight2;
                        largestCrossSize = Math.max(largestCrossSize2, flexItem.getMarginLeft() + childMeasuredWidth + flexItem.getMarginRight() + this.mFlexContainer.getDecorationLengthCrossAxis(child));
                        flexLine2.mMainSize += childMeasuredHeight5 + flexItem.getMarginTop() + flexItem.getMarginBottom();
                        i = i4;
                        flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, largestCrossSize);
                        largestCrossSize2 = largestCrossSize;
                        i4 = i + 1;
                        unitShrink4 = unitShrink;
                        f2 = f;
                    }
                    int childMeasuredWidth2 = child.getMeasuredWidth();
                    if (this.mMeasuredSizeCache != null) {
                        accumulatedRoundError2 = accumulatedRoundError3;
                        childMeasuredWidth2 = extractLowerInt(this.mMeasuredSizeCache[index]);
                    } else {
                        accumulatedRoundError2 = accumulatedRoundError3;
                    }
                    int childMeasuredHeight6 = child.getMeasuredHeight();
                    if (this.mMeasuredSizeCache != null) {
                        int i12 = childMeasuredHeight6;
                        childMeasuredHeight6 = extractHigherInt(this.mMeasuredSizeCache[index]);
                    } else {
                        int i13 = childMeasuredHeight6;
                    }
                    if (this.mChildrenFrozen[index] || flexItem.getFlexShrink() <= f) {
                        i = i4;
                        accumulatedRoundError3 = accumulatedRoundError2;
                        childWidthMeasureSpec = childMeasuredWidth2;
                        needsReshrink3 = needsReshrink2;
                    } else {
                        float rawCalculatedWidth = ((float) childMeasuredWidth2) - (flexItem.getFlexShrink() * unitShrink);
                        if (i4 == flexLine2.mItemCount - 1) {
                            rawCalculatedWidth += accumulatedRoundError2;
                            accumulatedRoundError3 = 0.0f;
                        } else {
                            accumulatedRoundError3 = accumulatedRoundError2;
                        }
                        int newWidth = Math.round(rawCalculatedWidth);
                        i = i4;
                        if (newWidth < flexItem.getMinWidth()) {
                            newWidth = flexItem.getMinWidth();
                            this.mChildrenFrozen[index] = z;
                            flexLine2.mTotalFlexShrink -= flexItem.getFlexShrink();
                            int i14 = childMeasuredWidth2;
                            needsReshrink2 = true;
                        } else {
                            accumulatedRoundError3 += rawCalculatedWidth - ((float) newWidth);
                            int i15 = childMeasuredWidth2;
                            if (((double) accumulatedRoundError3) > 1.0d) {
                                newWidth++;
                                accumulatedRoundError3 -= 1.0f;
                            } else if (((double) accumulatedRoundError3) < d) {
                                newWidth--;
                                accumulatedRoundError3 += 1.0f;
                            }
                        }
                        int childHeightMeasureSpec2 = getChildHeightMeasureSpecInternal(heightMeasureSpec, flexItem, flexLine2.mSumCrossSizeBefore);
                        int childWidthMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(newWidth, BasicMeasure.EXACTLY);
                        child.measure(childWidthMeasureSpec3, childHeightMeasureSpec2);
                        int childMeasuredWidth3 = child.getMeasuredWidth();
                        childMeasuredHeight6 = child.getMeasuredHeight();
                        updateMeasureCache(index, childWidthMeasureSpec3, childHeightMeasureSpec2, child);
                        int i16 = childHeightMeasureSpec2;
                        this.mFlexContainer.updateViewCache(index, child);
                        childWidthMeasureSpec = childMeasuredWidth3;
                        needsReshrink3 = needsReshrink2;
                    }
                    int largestCrossSize3 = Math.max(largestCrossSize2, flexItem.getMarginTop() + childMeasuredHeight6 + flexItem.getMarginBottom() + this.mFlexContainer.getDecorationLengthCrossAxis(child));
                    flexLine2.mMainSize += flexItem.getMarginLeft() + childWidthMeasureSpec + flexItem.getMarginRight();
                    largestCrossSize = largestCrossSize3;
                    flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, largestCrossSize);
                    largestCrossSize2 = largestCrossSize;
                    i4 = i + 1;
                    unitShrink4 = unitShrink;
                    f2 = f;
                }
                accumulatedRoundError3 = accumulatedRoundError;
                needsReshrink5 = needsReshrink;
                i4 = i + 1;
                unitShrink4 = unitShrink;
                f2 = f;
            }
            int i17 = widthMeasureSpec;
            int i18 = i4;
            float f4 = unitShrink4;
            float f5 = accumulatedRoundError3;
            if (needsReshrink5 && sizeBeforeShrink != flexLine2.mMainSize) {
                shrinkFlexItems(i17, heightMeasureSpec, flexLine2, i3, paddingAlongMainAxis, true);
            }
        }
    }

    private int getChildWidthMeasureSpecInternal(int widthMeasureSpec, FlexItem flexItem, int padding) {
        int childWidthMeasureSpec = this.mFlexContainer.getChildWidthMeasureSpec(widthMeasureSpec, this.mFlexContainer.getPaddingLeft() + this.mFlexContainer.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + padding, flexItem.getWidth());
        int childWidth = View.MeasureSpec.getSize(childWidthMeasureSpec);
        if (childWidth > flexItem.getMaxWidth()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        }
        if (childWidth < flexItem.getMinWidth()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        }
        return childWidthMeasureSpec;
    }

    private int getChildHeightMeasureSpecInternal(int heightMeasureSpec, FlexItem flexItem, int padding) {
        int childHeightMeasureSpec = this.mFlexContainer.getChildHeightMeasureSpec(heightMeasureSpec, this.mFlexContainer.getPaddingTop() + this.mFlexContainer.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + padding, flexItem.getHeight());
        int childHeight = View.MeasureSpec.getSize(childHeightMeasureSpec);
        if (childHeight > flexItem.getMaxHeight()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        }
        if (childHeight < flexItem.getMinHeight()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        }
        return childHeightMeasureSpec;
    }

    /* access modifiers changed from: package-private */
    public void determineCrossSize(int widthMeasureSpec, int heightMeasureSpec, int paddingAlongCrossAxis) {
        int size;
        int mode;
        float f;
        int flexDirection = this.mFlexContainer.getFlexDirection();
        switch (flexDirection) {
            case 0:
            case 1:
                mode = View.MeasureSpec.getMode(heightMeasureSpec);
                size = View.MeasureSpec.getSize(heightMeasureSpec);
                break;
            case 2:
            case 3:
                mode = View.MeasureSpec.getMode(widthMeasureSpec);
                size = View.MeasureSpec.getSize(widthMeasureSpec);
                break;
            default:
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
        }
        List<FlexLine> flexLines = this.mFlexContainer.getFlexLinesInternal();
        if (mode == 1073741824) {
            int totalCrossSize = this.mFlexContainer.getSumOfCrossSize() + paddingAlongCrossAxis;
            int i = 1;
            if (flexLines.size() == 1) {
                flexLines.get(0).mCrossSize = size - paddingAlongCrossAxis;
                return;
            }
            char c = 2;
            if (flexLines.size() >= 2) {
                float f2 = -1.0f;
                switch (this.mFlexContainer.getAlignContent()) {
                    case 1:
                        FlexLine dummySpaceFlexLine = new FlexLine();
                        dummySpaceFlexLine.mCrossSize = size - totalCrossSize;
                        flexLines.add(0, dummySpaceFlexLine);
                        return;
                    case 2:
                        this.mFlexContainer.setFlexLines(constructFlexLinesForAlignContentCenter(flexLines, size, totalCrossSize));
                        return;
                    case 3:
                        if (totalCrossSize < size) {
                            float spaceBetweenFlexLine = ((float) (size - totalCrossSize)) / ((float) (flexLines.size() - 1));
                            float accumulatedError = 0.0f;
                            List<FlexLine> newFlexLines = new ArrayList<>();
                            int i2 = 0;
                            int flexLineSize = flexLines.size();
                            while (i2 < flexLineSize) {
                                newFlexLines.add(flexLines.get(i2));
                                char c2 = c;
                                if (i2 != flexLines.size() - 1) {
                                    FlexLine dummySpaceFlexLine2 = new FlexLine();
                                    f = f2;
                                    if (i2 == flexLines.size() - 2) {
                                        dummySpaceFlexLine2.mCrossSize = Math.round(spaceBetweenFlexLine + accumulatedError);
                                        accumulatedError = 0.0f;
                                    } else {
                                        dummySpaceFlexLine2.mCrossSize = Math.round(spaceBetweenFlexLine);
                                    }
                                    accumulatedError += spaceBetweenFlexLine - ((float) dummySpaceFlexLine2.mCrossSize);
                                    if (accumulatedError > 1.0f) {
                                        dummySpaceFlexLine2.mCrossSize++;
                                        accumulatedError -= 1.0f;
                                    } else if (accumulatedError < f) {
                                        dummySpaceFlexLine2.mCrossSize--;
                                        accumulatedError += 1.0f;
                                    }
                                    newFlexLines.add(dummySpaceFlexLine2);
                                } else {
                                    f = f2;
                                }
                                i2++;
                                c = c2;
                                f2 = f;
                            }
                            this.mFlexContainer.setFlexLines(newFlexLines);
                            return;
                        }
                        return;
                    case 4:
                        if (totalCrossSize >= size) {
                            this.mFlexContainer.setFlexLines(constructFlexLinesForAlignContentCenter(flexLines, size, totalCrossSize));
                            return;
                        }
                        List<FlexLine> newFlexLines2 = new ArrayList<>();
                        FlexLine dummySpaceFlexLine3 = new FlexLine();
                        dummySpaceFlexLine3.mCrossSize = (size - totalCrossSize) / (flexLines.size() * 2);
                        for (FlexLine flexLine : flexLines) {
                            newFlexLines2.add(dummySpaceFlexLine3);
                            newFlexLines2.add(flexLine);
                            newFlexLines2.add(dummySpaceFlexLine3);
                        }
                        this.mFlexContainer.setFlexLines(newFlexLines2);
                        return;
                    case 5:
                        if (totalCrossSize < size) {
                            float freeSpaceUnit = ((float) (size - totalCrossSize)) / ((float) flexLines.size());
                            float accumulatedError2 = 0.0f;
                            int i3 = 0;
                            int flexLinesSize = flexLines.size();
                            while (i3 < flexLinesSize) {
                                FlexLine flexLine2 = flexLines.get(i3);
                                float newCrossSizeAsFloat = ((float) flexLine2.mCrossSize) + freeSpaceUnit;
                                if (i3 == flexLines.size() - i) {
                                    newCrossSizeAsFloat += accumulatedError2;
                                    accumulatedError2 = 0.0f;
                                }
                                int newCrossSize = Math.round(newCrossSizeAsFloat);
                                int i4 = i;
                                accumulatedError2 += newCrossSizeAsFloat - ((float) newCrossSize);
                                if (accumulatedError2 > 1.0f) {
                                    newCrossSize++;
                                    accumulatedError2 -= 1.0f;
                                } else if (accumulatedError2 < -1.0f) {
                                    newCrossSize--;
                                    accumulatedError2 += 1.0f;
                                }
                                flexLine2.mCrossSize = newCrossSize;
                                i3++;
                                i = i4;
                            }
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    private List<FlexLine> constructFlexLinesForAlignContentCenter(List<FlexLine> flexLines, int size, int totalCrossSize) {
        List<FlexLine> newFlexLines = new ArrayList<>();
        FlexLine dummySpaceFlexLine = new FlexLine();
        dummySpaceFlexLine.mCrossSize = (size - totalCrossSize) / 2;
        int flexLineSize = flexLines.size();
        for (int i = 0; i < flexLineSize; i++) {
            if (i == 0) {
                newFlexLines.add(dummySpaceFlexLine);
            }
            newFlexLines.add(flexLines.get(i));
            if (i == flexLines.size() - 1) {
                newFlexLines.add(dummySpaceFlexLine);
            }
        }
        return newFlexLines;
    }

    /* access modifiers changed from: package-private */
    public void stretchViews() {
        stretchViews(0);
    }

    /* access modifiers changed from: package-private */
    public void stretchViews(int fromIndex) {
        char c;
        int i = fromIndex;
        if (i < this.mFlexContainer.getFlexItemCount()) {
            int flexDirection = this.mFlexContainer.getFlexDirection();
            char c2 = 4;
            if (this.mFlexContainer.getAlignItems() == 4) {
                int flexLineIndex = 0;
                if (this.mIndexToFlexLine != null) {
                    flexLineIndex = this.mIndexToFlexLine[i];
                }
                List<FlexLine> flexLines = this.mFlexContainer.getFlexLinesInternal();
                int size = flexLines.size();
                for (int i2 = flexLineIndex; i2 < size; i2++) {
                    FlexLine flexLine = flexLines.get(i2);
                    int j = 0;
                    int itemCount = flexLine.mItemCount;
                    while (j < itemCount) {
                        int viewIndex = flexLine.mFirstIndex + j;
                        if (j >= this.mFlexContainer.getFlexItemCount()) {
                            c = c2;
                        } else {
                            View view = this.mFlexContainer.getReorderedFlexItemAt(viewIndex);
                            if (view == null) {
                                c = c2;
                            } else if (view.getVisibility() == 8) {
                                c = c2;
                            } else {
                                FlexItem flexItem = (FlexItem) view.getLayoutParams();
                                if (flexItem.getAlignSelf() != -1) {
                                    c = 4;
                                    if (flexItem.getAlignSelf() != 4) {
                                        continue;
                                    }
                                } else {
                                    c = 4;
                                }
                                switch (flexDirection) {
                                    case 0:
                                    case 1:
                                        stretchViewVertically(view, flexLine.mCrossSize, viewIndex);
                                        break;
                                    case 2:
                                    case 3:
                                        stretchViewHorizontally(view, flexLine.mCrossSize, viewIndex);
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                                }
                            }
                        }
                        j++;
                        c2 = c;
                    }
                    char c3 = c2;
                }
                return;
            }
            for (FlexLine flexLine2 : this.mFlexContainer.getFlexLinesInternal()) {
                Iterator<Integer> it = flexLine2.mIndicesAlignSelfStretch.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Integer index = it.next();
                        View view2 = this.mFlexContainer.getReorderedFlexItemAt(index.intValue());
                        switch (flexDirection) {
                            case 0:
                            case 1:
                                stretchViewVertically(view2, flexLine2.mCrossSize, index.intValue());
                                break;
                            case 2:
                            case 3:
                                stretchViewHorizontally(view2, flexLine2.mCrossSize, index.intValue());
                                break;
                            default:
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                    }
                }
            }
        }
    }

    private void stretchViewVertically(View view, int crossSize, int index) {
        int measuredWidth;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int newHeight = Math.min(Math.max(((crossSize - flexItem.getMarginTop()) - flexItem.getMarginBottom()) - this.mFlexContainer.getDecorationLengthCrossAxis(view), flexItem.getMinHeight()), flexItem.getMaxHeight());
        if (this.mMeasuredSizeCache != null) {
            measuredWidth = extractLowerInt(this.mMeasuredSizeCache[index]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int childWidthSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, BasicMeasure.EXACTLY);
        int childHeightSpec = View.MeasureSpec.makeMeasureSpec(newHeight, BasicMeasure.EXACTLY);
        view.measure(childWidthSpec, childHeightSpec);
        updateMeasureCache(index, childWidthSpec, childHeightSpec, view);
        this.mFlexContainer.updateViewCache(index, view);
    }

    private void stretchViewHorizontally(View view, int crossSize, int index) {
        int measuredHeight;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int newWidth = Math.min(Math.max(((crossSize - flexItem.getMarginLeft()) - flexItem.getMarginRight()) - this.mFlexContainer.getDecorationLengthCrossAxis(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        if (this.mMeasuredSizeCache != null) {
            measuredHeight = extractHigherInt(this.mMeasuredSizeCache[index]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int childHeightSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, BasicMeasure.EXACTLY);
        int childWidthSpec = View.MeasureSpec.makeMeasureSpec(newWidth, BasicMeasure.EXACTLY);
        view.measure(childWidthSpec, childHeightSpec);
        updateMeasureCache(index, childWidthSpec, childHeightSpec, view);
        this.mFlexContainer.updateViewCache(index, view);
    }

    /* access modifiers changed from: package-private */
    public void layoutSingleChildHorizontal(View view, FlexLine flexLine, int left, int top, int right, int bottom) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.mFlexContainer.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int crossSize = flexLine.mCrossSize;
        switch (alignItems) {
            case 0:
            case 4:
                if (this.mFlexContainer.getFlexWrap() != 2) {
                    view.layout(left, flexItem.getMarginTop() + top, right, flexItem.getMarginTop() + bottom);
                    return;
                } else {
                    view.layout(left, top - flexItem.getMarginBottom(), right, bottom - flexItem.getMarginBottom());
                    return;
                }
            case 1:
                if (this.mFlexContainer.getFlexWrap() != 2) {
                    view.layout(left, ((top + crossSize) - view.getMeasuredHeight()) - flexItem.getMarginBottom(), right, (top + crossSize) - flexItem.getMarginBottom());
                    return;
                } else {
                    view.layout(left, (top - crossSize) + view.getMeasuredHeight() + flexItem.getMarginTop(), right, (bottom - crossSize) + view.getMeasuredHeight() + flexItem.getMarginTop());
                    return;
                }
            case 2:
                int topFromCrossAxis = (((crossSize - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                if (this.mFlexContainer.getFlexWrap() != 2) {
                    view.layout(left, top + topFromCrossAxis, right, top + topFromCrossAxis + view.getMeasuredHeight());
                    return;
                } else {
                    view.layout(left, top - topFromCrossAxis, right, (top - topFromCrossAxis) + view.getMeasuredHeight());
                    return;
                }
            case 3:
                if (this.mFlexContainer.getFlexWrap() != 2) {
                    int marginTop = Math.max(flexLine.mMaxBaseline - view.getBaseline(), flexItem.getMarginTop());
                    view.layout(left, top + marginTop, right, bottom + marginTop);
                    return;
                }
                int marginBottom = Math.max((flexLine.mMaxBaseline - view.getMeasuredHeight()) + view.getBaseline(), flexItem.getMarginBottom());
                view.layout(left, top - marginBottom, right, bottom - marginBottom);
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: package-private */
    public void layoutSingleChildVertical(View view, FlexLine flexLine, boolean isRtl, int left, int top, int right, int bottom) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.mFlexContainer.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int crossSize = flexLine.mCrossSize;
        switch (alignItems) {
            case 0:
            case 3:
            case 4:
                if (!isRtl) {
                    view.layout(flexItem.getMarginLeft() + left, top, flexItem.getMarginLeft() + right, bottom);
                    return;
                } else {
                    view.layout(left - flexItem.getMarginRight(), top, right - flexItem.getMarginRight(), bottom);
                    return;
                }
            case 1:
                if (!isRtl) {
                    view.layout(((left + crossSize) - view.getMeasuredWidth()) - flexItem.getMarginRight(), top, ((right + crossSize) - view.getMeasuredWidth()) - flexItem.getMarginRight(), bottom);
                    return;
                } else {
                    view.layout((left - crossSize) + view.getMeasuredWidth() + flexItem.getMarginLeft(), top, (right - crossSize) + view.getMeasuredWidth() + flexItem.getMarginLeft(), bottom);
                    return;
                }
            case 2:
                ViewGroup.MarginLayoutParams lp = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int leftFromCrossAxis = (((crossSize - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(lp)) - MarginLayoutParamsCompat.getMarginEnd(lp)) / 2;
                if (!isRtl) {
                    view.layout(left + leftFromCrossAxis, top, right + leftFromCrossAxis, bottom);
                    return;
                } else {
                    view.layout(left - leftFromCrossAxis, top, right - leftFromCrossAxis, bottom);
                    return;
                }
            default:
                return;
        }
    }

    /* access modifiers changed from: package-private */
    public void ensureMeasuredSizeCache(int size) {
        if (this.mMeasuredSizeCache == null) {
            this.mMeasuredSizeCache = new long[Math.max(size, 10)];
        } else if (this.mMeasuredSizeCache.length < size) {
            this.mMeasuredSizeCache = Arrays.copyOf(this.mMeasuredSizeCache, Math.max(this.mMeasuredSizeCache.length * 2, size));
        }
    }

    /* access modifiers changed from: package-private */
    public void ensureMeasureSpecCache(int size) {
        if (this.mMeasureSpecCache == null) {
            this.mMeasureSpecCache = new long[Math.max(size, 10)];
        } else if (this.mMeasureSpecCache.length < size) {
            this.mMeasureSpecCache = Arrays.copyOf(this.mMeasureSpecCache, Math.max(this.mMeasureSpecCache.length * 2, size));
        }
    }

    /* access modifiers changed from: package-private */
    public int extractLowerInt(long longValue) {
        return (int) longValue;
    }

    /* access modifiers changed from: package-private */
    public int extractHigherInt(long longValue) {
        return (int) (longValue >> 32);
    }

    /* access modifiers changed from: package-private */
    public long makeCombinedLong(int widthMeasureSpec, int heightMeasureSpec) {
        return (((long) heightMeasureSpec) << 32) | (((long) widthMeasureSpec) & MEASURE_SPEC_WIDTH_MASK);
    }

    private void updateMeasureCache(int index, int widthMeasureSpec, int heightMeasureSpec, View view) {
        if (this.mMeasureSpecCache != null) {
            this.mMeasureSpecCache[index] = makeCombinedLong(widthMeasureSpec, heightMeasureSpec);
        }
        if (this.mMeasuredSizeCache != null) {
            this.mMeasuredSizeCache[index] = makeCombinedLong(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* access modifiers changed from: package-private */
    public void ensureIndexToFlexLine(int size) {
        if (this.mIndexToFlexLine == null) {
            this.mIndexToFlexLine = new int[Math.max(size, 10)];
        } else if (this.mIndexToFlexLine.length < size) {
            this.mIndexToFlexLine = Arrays.copyOf(this.mIndexToFlexLine, Math.max(this.mIndexToFlexLine.length * 2, size));
        }
    }

    /* access modifiers changed from: package-private */
    public void clearFlexLines(List<FlexLine> flexLines, int fromFlexItem) {
        if (this.mIndexToFlexLine == null) {
            throw new AssertionError();
        } else if (this.mMeasureSpecCache != null) {
            int fromFlexLine = this.mIndexToFlexLine[fromFlexItem];
            if (fromFlexLine == -1) {
                fromFlexLine = 0;
            }
            if (flexLines.size() > fromFlexLine) {
                flexLines.subList(fromFlexLine, flexLines.size()).clear();
            }
            int fillTo = this.mIndexToFlexLine.length - 1;
            if (fromFlexItem > fillTo) {
                Arrays.fill(this.mIndexToFlexLine, -1);
            } else {
                Arrays.fill(this.mIndexToFlexLine, fromFlexItem, fillTo, -1);
            }
            int fillTo2 = this.mMeasureSpecCache.length - 1;
            if (fromFlexItem > fillTo2) {
                Arrays.fill(this.mMeasureSpecCache, 0);
            } else {
                Arrays.fill(this.mMeasureSpecCache, fromFlexItem, fillTo2, 0);
            }
        } else {
            throw new AssertionError();
        }
    }

    private static class Order implements Comparable<Order> {
        int index;
        int order;

        private Order() {
        }

        public int compareTo(Order another) {
            if (this.order != another.order) {
                return this.order - another.order;
            }
            return this.index - another.index;
        }

        public String toString() {
            return "Order{order=" + this.order + ", index=" + this.index + '}';
        }
    }

    static class FlexLinesResult {
        int mChildState;
        List<FlexLine> mFlexLines;

        FlexLinesResult() {
        }

        /* access modifiers changed from: package-private */
        public void reset() {
            this.mFlexLines = null;
            this.mChildState = 0;
        }
    }
}
