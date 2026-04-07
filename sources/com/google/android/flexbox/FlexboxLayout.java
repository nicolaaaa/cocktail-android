package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.view.ViewCompat;
import com.google.android.flexbox.FlexboxHelper;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public class FlexboxLayout extends ViewGroup implements FlexContainer {
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    private int mAlignContent;
    private int mAlignItems;
    private Drawable mDividerDrawableHorizontal;
    private Drawable mDividerDrawableVertical;
    private int mDividerHorizontalHeight;
    private int mDividerVerticalWidth;
    private int mFlexDirection;
    private List<FlexLine> mFlexLines;
    private FlexboxHelper.FlexLinesResult mFlexLinesResult;
    private int mFlexWrap;
    private FlexboxHelper mFlexboxHelper;
    private int mJustifyContent;
    private int mMaxLine;
    private SparseIntArray mOrderCache;
    private int[] mReorderedIndices;
    private int mShowDividerHorizontal;
    private int mShowDividerVertical;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DividerMode {
    }

    public FlexboxLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public FlexboxLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FlexboxLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mMaxLine = -1;
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mFlexLines = new ArrayList();
        this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.FlexboxLayout, defStyleAttr, 0);
        this.mFlexDirection = a.getInt(R.styleable.FlexboxLayout_flexDirection, 0);
        this.mFlexWrap = a.getInt(R.styleable.FlexboxLayout_flexWrap, 0);
        this.mJustifyContent = a.getInt(R.styleable.FlexboxLayout_justifyContent, 0);
        this.mAlignItems = a.getInt(R.styleable.FlexboxLayout_alignItems, 0);
        this.mAlignContent = a.getInt(R.styleable.FlexboxLayout_alignContent, 0);
        this.mMaxLine = a.getInt(R.styleable.FlexboxLayout_maxLine, -1);
        Drawable drawable = a.getDrawable(R.styleable.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawableHorizontal = a.getDrawable(R.styleable.FlexboxLayout_dividerDrawableHorizontal);
        if (drawableHorizontal != null) {
            setDividerDrawableHorizontal(drawableHorizontal);
        }
        Drawable drawableVertical = a.getDrawable(R.styleable.FlexboxLayout_dividerDrawableVertical);
        if (drawableVertical != null) {
            setDividerDrawableVertical(drawableVertical);
        }
        int dividerMode = a.getInt(R.styleable.FlexboxLayout_showDivider, 0);
        if (dividerMode != 0) {
            this.mShowDividerVertical = dividerMode;
            this.mShowDividerHorizontal = dividerMode;
        }
        int dividerModeVertical = a.getInt(R.styleable.FlexboxLayout_showDividerVertical, 0);
        if (dividerModeVertical != 0) {
            this.mShowDividerVertical = dividerModeVertical;
        }
        int dividerModeHorizontal = a.getInt(R.styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (dividerModeHorizontal != 0) {
            this.mShowDividerHorizontal = dividerModeHorizontal;
        }
        a.recycle();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.mOrderCache == null) {
            this.mOrderCache = new SparseIntArray(getChildCount());
        }
        if (this.mFlexboxHelper.isOrderChangedFromLastMeasurement(this.mOrderCache)) {
            this.mReorderedIndices = this.mFlexboxHelper.createReorderedIndices(this.mOrderCache);
        }
        switch (this.mFlexDirection) {
            case 0:
            case 1:
                measureHorizontal(widthMeasureSpec, heightMeasureSpec);
                return;
            case 2:
            case 3:
                measureVertical(widthMeasureSpec, heightMeasureSpec);
                return;
            default:
                throw new IllegalStateException("Invalid value for the flex direction is set: " + this.mFlexDirection);
        }
    }

    public int getFlexItemCount() {
        return getChildCount();
    }

    public View getFlexItemAt(int index) {
        return getChildAt(index);
    }

    public View getReorderedChildAt(int index) {
        if (index < 0 || index >= this.mReorderedIndices.length) {
            return null;
        }
        return getChildAt(this.mReorderedIndices[index]);
    }

    public View getReorderedFlexItemAt(int index) {
        return getReorderedChildAt(index);
    }

    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if (this.mOrderCache == null) {
            this.mOrderCache = new SparseIntArray(getChildCount());
        }
        this.mReorderedIndices = this.mFlexboxHelper.createReorderedIndices(child, index, params, this.mOrderCache);
        super.addView(child, index, params);
    }

    private void measureHorizontal(int widthMeasureSpec, int heightMeasureSpec) {
        this.mFlexLines.clear();
        this.mFlexLinesResult.reset();
        this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, widthMeasureSpec, heightMeasureSpec);
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(widthMeasureSpec, heightMeasureSpec);
        if (this.mAlignItems == 3) {
            for (FlexLine flexLine : this.mFlexLines) {
                int largestHeightInLine = Integer.MIN_VALUE;
                for (int i = 0; i < flexLine.mItemCount; i++) {
                    View child = getReorderedChildAt(flexLine.mFirstIndex + i);
                    if (!(child == null || child.getVisibility() == 8)) {
                        LayoutParams lp = (LayoutParams) child.getLayoutParams();
                        if (this.mFlexWrap != 2) {
                            largestHeightInLine = Math.max(largestHeightInLine, child.getMeasuredHeight() + Math.max(flexLine.mMaxBaseline - child.getBaseline(), lp.topMargin) + lp.bottomMargin);
                        } else {
                            largestHeightInLine = Math.max(largestHeightInLine, child.getMeasuredHeight() + lp.topMargin + Math.max((flexLine.mMaxBaseline - child.getMeasuredHeight()) + child.getBaseline(), lp.bottomMargin));
                        }
                    }
                }
                flexLine.mCrossSize = largestHeightInLine;
            }
        }
        this.mFlexboxHelper.determineCrossSize(widthMeasureSpec, heightMeasureSpec, getPaddingTop() + getPaddingBottom());
        this.mFlexboxHelper.stretchViews();
        setMeasuredDimensionForFlex(this.mFlexDirection, widthMeasureSpec, heightMeasureSpec, this.mFlexLinesResult.mChildState);
    }

    private void measureVertical(int widthMeasureSpec, int heightMeasureSpec) {
        this.mFlexLines.clear();
        this.mFlexLinesResult.reset();
        this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, widthMeasureSpec, heightMeasureSpec);
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(widthMeasureSpec, heightMeasureSpec);
        this.mFlexboxHelper.determineCrossSize(widthMeasureSpec, heightMeasureSpec, getPaddingLeft() + getPaddingRight());
        this.mFlexboxHelper.stretchViews();
        setMeasuredDimensionForFlex(this.mFlexDirection, widthMeasureSpec, heightMeasureSpec, this.mFlexLinesResult.mChildState);
    }

    private void setMeasuredDimensionForFlex(int flexDirection, int widthMeasureSpec, int heightMeasureSpec, int childState) {
        int calculatedMaxWidth;
        int calculatedMaxHeight;
        int widthSizeAndState;
        int heightSizeAndState;
        int widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
        int widthSize = View.MeasureSpec.getSize(widthMeasureSpec);
        int heightMode = View.MeasureSpec.getMode(heightMeasureSpec);
        int heightSize = View.MeasureSpec.getSize(heightMeasureSpec);
        switch (flexDirection) {
            case 0:
            case 1:
                calculatedMaxHeight = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
                calculatedMaxWidth = getLargestMainSize();
                break;
            case 2:
            case 3:
                calculatedMaxHeight = getLargestMainSize();
                calculatedMaxWidth = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
                break;
            default:
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
        }
        switch (widthMode) {
            case Integer.MIN_VALUE:
                if (widthSize < calculatedMaxWidth) {
                    childState = View.combineMeasuredStates(childState, 16777216);
                } else {
                    widthSize = calculatedMaxWidth;
                }
                widthSizeAndState = View.resolveSizeAndState(widthSize, widthMeasureSpec, childState);
                break;
            case 0:
                widthSizeAndState = View.resolveSizeAndState(calculatedMaxWidth, widthMeasureSpec, childState);
                break;
            case BasicMeasure.EXACTLY:
                if (widthSize < calculatedMaxWidth) {
                    childState = View.combineMeasuredStates(childState, 16777216);
                }
                widthSizeAndState = View.resolveSizeAndState(widthSize, widthMeasureSpec, childState);
                break;
            default:
                throw new IllegalStateException("Unknown width mode is set: " + widthMode);
        }
        switch (heightMode) {
            case Integer.MIN_VALUE:
                if (heightSize < calculatedMaxHeight) {
                    childState = View.combineMeasuredStates(childState, 256);
                } else {
                    heightSize = calculatedMaxHeight;
                }
                heightSizeAndState = View.resolveSizeAndState(heightSize, heightMeasureSpec, childState);
                break;
            case 0:
                heightSizeAndState = View.resolveSizeAndState(calculatedMaxHeight, heightMeasureSpec, childState);
                break;
            case BasicMeasure.EXACTLY:
                if (heightSize < calculatedMaxHeight) {
                    childState = View.combineMeasuredStates(childState, 256);
                }
                heightSizeAndState = View.resolveSizeAndState(heightSize, heightMeasureSpec, childState);
                break;
            default:
                throw new IllegalStateException("Unknown height mode is set: " + heightMode);
        }
        setMeasuredDimension(widthSizeAndState, heightSizeAndState);
    }

    public int getLargestMainSize() {
        int largestSize = Integer.MIN_VALUE;
        for (FlexLine flexLine : this.mFlexLines) {
            largestSize = Math.max(largestSize, flexLine.mMainSize);
        }
        return largestSize;
    }

    public int getSumOfCrossSize() {
        int sum = 0;
        int size = this.mFlexLines.size();
        for (int i = 0; i < size; i++) {
            FlexLine flexLine = this.mFlexLines.get(i);
            if (hasDividerBeforeFlexLine(i)) {
                if (isMainAxisDirectionHorizontal()) {
                    sum += this.mDividerHorizontalHeight;
                } else {
                    sum += this.mDividerVerticalWidth;
                }
            }
            if (hasEndDividerAfterFlexLine(i)) {
                if (isMainAxisDirectionHorizontal()) {
                    sum += this.mDividerHorizontalHeight;
                } else {
                    sum += this.mDividerVerticalWidth;
                }
            }
            sum += flexLine.mCrossSize;
        }
        return sum;
    }

    public boolean isMainAxisDirectionHorizontal() {
        return this.mFlexDirection == 0 || this.mFlexDirection == 1;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        boolean z = false;
        switch (this.mFlexDirection) {
            case 0:
                layoutHorizontal(layoutDirection == 1, left, top, right, bottom);
                return;
            case 1:
                layoutHorizontal(layoutDirection != 1, left, top, right, bottom);
                return;
            case 2:
                boolean isRtl = layoutDirection == 1;
                if (this.mFlexWrap == 2) {
                    if (!isRtl) {
                        z = true;
                    }
                    isRtl = z;
                }
                layoutVertical(isRtl, false, left, top, right, bottom);
                return;
            case 3:
                boolean isRtl2 = layoutDirection == 1;
                if (this.mFlexWrap == 2) {
                    if (!isRtl2) {
                        z = true;
                    }
                    isRtl2 = z;
                }
                layoutVertical(isRtl2, true, left, top, right, bottom);
                return;
            default:
                throw new IllegalStateException("Invalid flex direction is set: " + this.mFlexDirection);
        }
    }

    private void layoutHorizontal(boolean isRtl, int left, int top, int right, int bottom) {
        int childBottom;
        float childRight;
        float childLeft;
        int childBottom2;
        int paddingRight;
        int paddingLeft;
        boolean z;
        int beforeDividerLength;
        float childRight2;
        float childLeft2;
        int paddingLeft2 = getPaddingLeft();
        int paddingRight2 = getPaddingRight();
        int width = right - left;
        int childBottom3 = (bottom - top) - getPaddingBottom();
        int childTop = getPaddingTop();
        int i = 0;
        int size = this.mFlexLines.size();
        while (i < size) {
            FlexLine flexLine = this.mFlexLines.get(i);
            if (hasDividerBeforeFlexLine(i)) {
                int childBottom4 = childBottom3 - this.mDividerHorizontalHeight;
                childTop += this.mDividerHorizontalHeight;
                childBottom = childBottom4;
            } else {
                childBottom = childBottom3;
            }
            float spaceBetweenItem = 0.0f;
            boolean z2 = true;
            switch (this.mJustifyContent) {
                case 0:
                    childLeft = (float) paddingLeft2;
                    childRight = (float) (width - paddingRight2);
                    break;
                case 1:
                    childLeft = (float) ((width - flexLine.mMainSize) + paddingRight2);
                    childRight = (float) (flexLine.mMainSize - paddingLeft2);
                    break;
                case 2:
                    float childLeft3 = ((float) paddingLeft2) + (((float) (width - flexLine.mMainSize)) / 2.0f);
                    childRight = ((float) (width - paddingRight2)) - (((float) (width - flexLine.mMainSize)) / 2.0f);
                    childLeft = childLeft3;
                    break;
                case 3:
                    childLeft = (float) paddingLeft2;
                    int visibleCount = flexLine.getItemCountNotGone();
                    spaceBetweenItem = ((float) (width - flexLine.mMainSize)) / (visibleCount != 1 ? (float) (visibleCount - 1) : 1.0f);
                    childRight = (float) (width - paddingRight2);
                    break;
                case 4:
                    int visibleCount2 = flexLine.getItemCountNotGone();
                    if (visibleCount2 != 0) {
                        spaceBetweenItem = ((float) (width - flexLine.mMainSize)) / ((float) visibleCount2);
                    }
                    childRight = ((float) (width - paddingRight2)) - (spaceBetweenItem / 2.0f);
                    childLeft = ((float) paddingLeft2) + (spaceBetweenItem / 2.0f);
                    break;
                case 5:
                    int visibleCount3 = flexLine.getItemCountNotGone();
                    if (visibleCount3 != 0) {
                        spaceBetweenItem = ((float) (width - flexLine.mMainSize)) / ((float) (visibleCount3 + 1));
                    }
                    childLeft = ((float) paddingLeft2) + spaceBetweenItem;
                    childRight = ((float) (width - paddingRight2)) - spaceBetweenItem;
                    break;
                default:
                    int i2 = paddingLeft2;
                    int i3 = paddingRight2;
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.mJustifyContent);
            }
            float spaceBetweenItem2 = Math.max(spaceBetweenItem, 0.0f);
            int j = 0;
            while (j < flexLine.mItemCount) {
                int index = flexLine.mFirstIndex + j;
                boolean z3 = z2;
                View child = getReorderedChildAt(index);
                if (child != null) {
                    z = z3;
                    paddingLeft = paddingLeft2;
                    if (child.getVisibility() == 8) {
                        paddingRight = paddingRight2;
                        childBottom2 = childBottom;
                    } else {
                        LayoutParams lp = (LayoutParams) child.getLayoutParams();
                        float childLeft4 = childLeft + ((float) lp.leftMargin);
                        float childRight3 = childRight - ((float) lp.rightMargin);
                        int endDividerLength = 0;
                        if (hasDividerBeforeChildAtAlongMainAxis(index, j)) {
                            int beforeDividerLength2 = this.mDividerVerticalWidth;
                            paddingRight = paddingRight2;
                            childLeft2 = childLeft4 + ((float) beforeDividerLength2);
                            childRight2 = childRight3 - ((float) beforeDividerLength2);
                            beforeDividerLength = beforeDividerLength2;
                        } else {
                            paddingRight = paddingRight2;
                            childLeft2 = childLeft4;
                            childRight2 = childRight3;
                            beforeDividerLength = 0;
                        }
                        if (j == flexLine.mItemCount - 1 && (this.mShowDividerVertical & 4) > 0) {
                            endDividerLength = this.mDividerVerticalWidth;
                        }
                        if (this.mFlexWrap != 2) {
                            childBottom2 = childBottom;
                            if (isRtl) {
                                this.mFlexboxHelper.layoutSingleChildHorizontal(child, flexLine, Math.round(childRight2) - child.getMeasuredWidth(), childTop, Math.round(childRight2), childTop + child.getMeasuredHeight());
                            } else {
                                int childTop2 = childTop;
                                this.mFlexboxHelper.layoutSingleChildHorizontal(child, flexLine, Math.round(childLeft2), childTop2, child.getMeasuredWidth() + Math.round(childLeft2), childTop2 + child.getMeasuredHeight());
                                childTop = childTop2;
                            }
                        } else if (isRtl) {
                            int i4 = index;
                            this.mFlexboxHelper.layoutSingleChildHorizontal(child, flexLine, Math.round(childRight2) - child.getMeasuredWidth(), childBottom - child.getMeasuredHeight(), Math.round(childRight2), childBottom);
                            childBottom2 = childBottom;
                        } else {
                            this.mFlexboxHelper.layoutSingleChildHorizontal(child, flexLine, Math.round(childLeft2), childBottom - child.getMeasuredHeight(), Math.round(childLeft2) + child.getMeasuredWidth(), childBottom);
                            childBottom2 = childBottom;
                        }
                        float childLeft5 = childLeft2 + ((float) child.getMeasuredWidth()) + spaceBetweenItem2 + ((float) lp.rightMargin);
                        float childRight4 = childRight2 - ((((float) child.getMeasuredWidth()) + spaceBetweenItem2) + ((float) lp.leftMargin));
                        if (isRtl) {
                            FlexLine flexLine2 = flexLine;
                            int endDividerLength2 = endDividerLength;
                            flexLine2.updatePositionFromView(child, endDividerLength2, 0, beforeDividerLength, 0);
                            int i5 = endDividerLength2;
                            flexLine = flexLine2;
                            int i6 = i5;
                        } else {
                            int beforeDividerLength3 = beforeDividerLength;
                            int endDividerLength3 = endDividerLength;
                            FlexLine flexLine3 = flexLine;
                            flexLine3.updatePositionFromView(child, beforeDividerLength3, 0, endDividerLength3, 0);
                            flexLine = flexLine3;
                            int i7 = endDividerLength3;
                            int endDividerLength4 = beforeDividerLength3;
                        }
                        childLeft = childLeft5;
                        childRight = childRight4;
                    }
                } else {
                    paddingLeft = paddingLeft2;
                    paddingRight = paddingRight2;
                    int i8 = index;
                    z = z3;
                    childBottom2 = childBottom;
                }
                j++;
                z2 = z;
                paddingLeft2 = paddingLeft;
                paddingRight2 = paddingRight;
                childBottom = childBottom2;
            }
            int i9 = paddingRight2;
            childTop += flexLine.mCrossSize;
            childBottom3 = childBottom - flexLine.mCrossSize;
            i++;
            paddingLeft2 = paddingLeft2;
        }
    }

    private void layoutVertical(boolean isRtl, boolean fromBottomToTop, int left, int top, int right, int bottom) {
        int childRight;
        float childBottom;
        float childTop;
        int childRight2;
        boolean z;
        int paddingRight;
        int paddingBottom;
        int paddingTop;
        float childBottom2;
        float childTop2;
        int endDividerLength;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        int paddingRight2 = getPaddingRight();
        int childLeft = getPaddingLeft();
        int height = bottom - top;
        int childRight3 = (right - left) - paddingRight2;
        int i = 0;
        int size = this.mFlexLines.size();
        while (i < size) {
            FlexLine flexLine = this.mFlexLines.get(i);
            if (hasDividerBeforeFlexLine(i)) {
                childLeft += this.mDividerVerticalWidth;
                childRight = childRight3 - this.mDividerVerticalWidth;
            } else {
                childRight = childRight3;
            }
            float spaceBetweenItem = 0.0f;
            boolean z2 = true;
            switch (this.mJustifyContent) {
                case 0:
                    childTop = (float) paddingTop2;
                    childBottom = (float) (height - paddingBottom2);
                    break;
                case 1:
                    childTop = (float) ((height - flexLine.mMainSize) + paddingBottom2);
                    childBottom = (float) (flexLine.mMainSize - paddingTop2);
                    break;
                case 2:
                    float childTop3 = ((float) paddingTop2) + (((float) (height - flexLine.mMainSize)) / 2.0f);
                    childBottom = ((float) (height - paddingBottom2)) - (((float) (height - flexLine.mMainSize)) / 2.0f);
                    childTop = childTop3;
                    break;
                case 3:
                    childTop = (float) paddingTop2;
                    int visibleCount = flexLine.getItemCountNotGone();
                    spaceBetweenItem = ((float) (height - flexLine.mMainSize)) / (visibleCount != 1 ? (float) (visibleCount - 1) : 1.0f);
                    childBottom = (float) (height - paddingBottom2);
                    break;
                case 4:
                    int visibleCount2 = flexLine.getItemCountNotGone();
                    if (visibleCount2 != 0) {
                        spaceBetweenItem = ((float) (height - flexLine.mMainSize)) / ((float) visibleCount2);
                    }
                    childBottom = ((float) (height - paddingBottom2)) - (spaceBetweenItem / 2.0f);
                    childTop = ((float) paddingTop2) + (spaceBetweenItem / 2.0f);
                    break;
                case 5:
                    int visibleCount3 = flexLine.getItemCountNotGone();
                    if (visibleCount3 != 0) {
                        spaceBetweenItem = ((float) (height - flexLine.mMainSize)) / ((float) (visibleCount3 + 1));
                    }
                    childTop = ((float) paddingTop2) + spaceBetweenItem;
                    childBottom = ((float) (height - paddingBottom2)) - spaceBetweenItem;
                    break;
                default:
                    int i2 = paddingTop2;
                    int i3 = paddingBottom2;
                    int i4 = paddingRight2;
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.mJustifyContent);
            }
            float spaceBetweenItem2 = Math.max(spaceBetweenItem, 0.0f);
            int j = 0;
            while (j < flexLine.mItemCount) {
                int index = flexLine.mFirstIndex + j;
                boolean z3 = z2;
                View child = getReorderedChildAt(index);
                if (child != null) {
                    paddingTop = paddingTop2;
                    paddingBottom = paddingBottom2;
                    if (child.getVisibility() == 8) {
                        paddingRight = paddingRight2;
                        z = z3;
                        childRight2 = childRight;
                    } else {
                        LayoutParams lp = (LayoutParams) child.getLayoutParams();
                        float childTop4 = childTop + ((float) lp.topMargin);
                        float childBottom3 = childBottom - ((float) lp.bottomMargin);
                        int beforeDividerLength = 0;
                        if (hasDividerBeforeChildAtAlongMainAxis(index, j)) {
                            beforeDividerLength = this.mDividerHorizontalHeight;
                            paddingRight = paddingRight2;
                            childTop2 = childTop4 + ((float) beforeDividerLength);
                            childBottom2 = childBottom3 - ((float) beforeDividerLength);
                        } else {
                            paddingRight = paddingRight2;
                            childTop2 = childTop4;
                            childBottom2 = childBottom3;
                        }
                        if (j != flexLine.mItemCount - 1 || (this.mShowDividerHorizontal & 4) <= 0) {
                            endDividerLength = 0;
                        } else {
                            endDividerLength = this.mDividerHorizontalHeight;
                        }
                        if (!isRtl) {
                            z = z3;
                            childRight2 = childRight;
                            if (fromBottomToTop) {
                                this.mFlexboxHelper.layoutSingleChildVertical(child, flexLine, false, childLeft, Math.round(childBottom2) - child.getMeasuredHeight(), childLeft + child.getMeasuredWidth(), Math.round(childBottom2));
                            } else {
                                int childLeft2 = childLeft;
                                this.mFlexboxHelper.layoutSingleChildVertical(child, flexLine, false, childLeft2, Math.round(childTop2), childLeft2 + child.getMeasuredWidth(), Math.round(childTop2) + child.getMeasuredHeight());
                                childLeft = childLeft2;
                            }
                        } else if (fromBottomToTop) {
                            z = z3;
                            int i5 = index;
                            this.mFlexboxHelper.layoutSingleChildVertical(child, flexLine, true, childRight - child.getMeasuredWidth(), Math.round(childBottom2) - child.getMeasuredHeight(), childRight, Math.round(childBottom2));
                            childRight2 = childRight;
                        } else {
                            z = z3;
                            this.mFlexboxHelper.layoutSingleChildVertical(child, flexLine, true, childRight - child.getMeasuredWidth(), Math.round(childTop2), childRight, Math.round(childTop2) + child.getMeasuredHeight());
                            childRight2 = childRight;
                        }
                        float childTop5 = childTop2 + ((float) child.getMeasuredHeight()) + spaceBetweenItem2 + ((float) lp.bottomMargin);
                        float childBottom4 = childBottom2 - ((((float) child.getMeasuredHeight()) + spaceBetweenItem2) + ((float) lp.topMargin));
                        if (fromBottomToTop) {
                            FlexLine flexLine2 = flexLine;
                            int beforeDividerLength2 = beforeDividerLength;
                            int endDividerLength2 = endDividerLength;
                            flexLine2.updatePositionFromView(child, 0, endDividerLength2, 0, beforeDividerLength2);
                            int i6 = beforeDividerLength2;
                            int beforeDividerLength3 = endDividerLength2;
                            int endDividerLength3 = i6;
                            flexLine = flexLine2;
                        } else {
                            FlexLine flexLine3 = flexLine;
                            flexLine3.updatePositionFromView(child, 0, beforeDividerLength, 0, endDividerLength);
                            flexLine = flexLine3;
                        }
                        childTop = childTop5;
                        childBottom = childBottom4;
                    }
                } else {
                    paddingTop = paddingTop2;
                    paddingBottom = paddingBottom2;
                    paddingRight = paddingRight2;
                    int i7 = index;
                    z = z3;
                    childRight2 = childRight;
                }
                j++;
                paddingTop2 = paddingTop;
                paddingBottom2 = paddingBottom;
                paddingRight2 = paddingRight;
                z2 = z;
                childRight = childRight2;
            }
            int i8 = paddingBottom2;
            int i9 = paddingRight2;
            childLeft += flexLine.mCrossSize;
            childRight3 = childRight - flexLine.mCrossSize;
            i++;
            paddingTop2 = paddingTop2;
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        if (this.mDividerDrawableVertical != null || this.mDividerDrawableHorizontal != null) {
            if (this.mShowDividerHorizontal != 0 || this.mShowDividerVertical != 0) {
                int layoutDirection = ViewCompat.getLayoutDirection(this);
                boolean fromBottomToTop = false;
                boolean isRtl = false;
                boolean z = true;
                switch (this.mFlexDirection) {
                    case 0:
                        if (layoutDirection == 1) {
                            isRtl = true;
                        }
                        if (this.mFlexWrap == 2) {
                            fromBottomToTop = true;
                        }
                        drawDividersHorizontal(canvas, isRtl, fromBottomToTop);
                        return;
                    case 1:
                        if (layoutDirection != 1) {
                            isRtl = true;
                        }
                        if (this.mFlexWrap == 2) {
                            fromBottomToTop = true;
                        }
                        drawDividersHorizontal(canvas, isRtl, fromBottomToTop);
                        return;
                    case 2:
                        boolean isRtl2 = layoutDirection == 1;
                        if (this.mFlexWrap == 2) {
                            if (isRtl2) {
                                z = false;
                            }
                            isRtl2 = z;
                        }
                        drawDividersVertical(canvas, isRtl2, false);
                        return;
                    case 3:
                        boolean isRtl3 = layoutDirection == 1;
                        if (this.mFlexWrap == 2) {
                            if (!isRtl3) {
                                isRtl = true;
                            }
                            isRtl3 = isRtl;
                        }
                        drawDividersVertical(canvas, isRtl3, true);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    private void drawDividersHorizontal(Canvas canvas, boolean isRtl, boolean fromBottomToTop) {
        int horizontalDividerTop;
        int horizontalDividerTop2;
        int dividerLeft;
        int dividerLeft2;
        int paddingLeft = getPaddingLeft();
        int horizontalDividerLength = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.mFlexLines.size();
        for (int i = 0; i < size; i++) {
            FlexLine flexLine = this.mFlexLines.get(i);
            for (int j = 0; j < flexLine.mItemCount; j++) {
                int viewIndex = flexLine.mFirstIndex + j;
                View view = getReorderedChildAt(viewIndex);
                if (!(view == null || view.getVisibility() == 8)) {
                    LayoutParams lp = (LayoutParams) view.getLayoutParams();
                    if (hasDividerBeforeChildAtAlongMainAxis(viewIndex, j)) {
                        if (isRtl) {
                            dividerLeft2 = view.getRight() + lp.rightMargin;
                        } else {
                            dividerLeft2 = (view.getLeft() - lp.leftMargin) - this.mDividerVerticalWidth;
                        }
                        drawVerticalDivider(canvas, dividerLeft2, flexLine.mTop, flexLine.mCrossSize);
                    }
                    if (j == flexLine.mItemCount - 1 && (this.mShowDividerVertical & 4) > 0) {
                        if (isRtl) {
                            dividerLeft = (view.getLeft() - lp.leftMargin) - this.mDividerVerticalWidth;
                        } else {
                            dividerLeft = view.getRight() + lp.rightMargin;
                        }
                        drawVerticalDivider(canvas, dividerLeft, flexLine.mTop, flexLine.mCrossSize);
                    }
                }
            }
            if (hasDividerBeforeFlexLine(i) != 0) {
                if (fromBottomToTop) {
                    horizontalDividerTop2 = flexLine.mBottom;
                } else {
                    horizontalDividerTop2 = flexLine.mTop - this.mDividerHorizontalHeight;
                }
                drawHorizontalDivider(canvas, paddingLeft, horizontalDividerTop2, horizontalDividerLength);
            }
            if (hasEndDividerAfterFlexLine(i) != 0 && (this.mShowDividerHorizontal & 4) > 0) {
                if (fromBottomToTop) {
                    horizontalDividerTop = flexLine.mTop - this.mDividerHorizontalHeight;
                } else {
                    horizontalDividerTop = flexLine.mBottom;
                }
                drawHorizontalDivider(canvas, paddingLeft, horizontalDividerTop, horizontalDividerLength);
            }
        }
    }

    private void drawDividersVertical(Canvas canvas, boolean isRtl, boolean fromBottomToTop) {
        int verticalDividerLeft;
        int verticalDividerLeft2;
        int dividerTop;
        int dividerTop2;
        int paddingTop = getPaddingTop();
        int verticalDividerLength = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.mFlexLines.size();
        for (int i = 0; i < size; i++) {
            FlexLine flexLine = this.mFlexLines.get(i);
            for (int j = 0; j < flexLine.mItemCount; j++) {
                int viewIndex = flexLine.mFirstIndex + j;
                View view = getReorderedChildAt(viewIndex);
                if (!(view == null || view.getVisibility() == 8)) {
                    LayoutParams lp = (LayoutParams) view.getLayoutParams();
                    if (hasDividerBeforeChildAtAlongMainAxis(viewIndex, j)) {
                        if (fromBottomToTop) {
                            dividerTop2 = view.getBottom() + lp.bottomMargin;
                        } else {
                            dividerTop2 = (view.getTop() - lp.topMargin) - this.mDividerHorizontalHeight;
                        }
                        drawHorizontalDivider(canvas, flexLine.mLeft, dividerTop2, flexLine.mCrossSize);
                    }
                    if (j == flexLine.mItemCount - 1 && (this.mShowDividerHorizontal & 4) > 0) {
                        if (fromBottomToTop) {
                            dividerTop = (view.getTop() - lp.topMargin) - this.mDividerHorizontalHeight;
                        } else {
                            dividerTop = view.getBottom() + lp.bottomMargin;
                        }
                        drawHorizontalDivider(canvas, flexLine.mLeft, dividerTop, flexLine.mCrossSize);
                    }
                }
            }
            if (hasDividerBeforeFlexLine(i) != 0) {
                if (isRtl) {
                    verticalDividerLeft2 = flexLine.mRight;
                } else {
                    verticalDividerLeft2 = flexLine.mLeft - this.mDividerVerticalWidth;
                }
                drawVerticalDivider(canvas, verticalDividerLeft2, paddingTop, verticalDividerLength);
            }
            if (hasEndDividerAfterFlexLine(i) != 0 && (this.mShowDividerVertical & 4) > 0) {
                if (isRtl) {
                    verticalDividerLeft = flexLine.mLeft - this.mDividerVerticalWidth;
                } else {
                    verticalDividerLeft = flexLine.mRight;
                }
                drawVerticalDivider(canvas, verticalDividerLeft, paddingTop, verticalDividerLength);
            }
        }
    }

    private void drawVerticalDivider(Canvas canvas, int left, int top, int length) {
        if (this.mDividerDrawableVertical != null) {
            this.mDividerDrawableVertical.setBounds(left, top, this.mDividerVerticalWidth + left, top + length);
            this.mDividerDrawableVertical.draw(canvas);
        }
    }

    private void drawHorizontalDivider(Canvas canvas, int left, int top, int length) {
        if (this.mDividerDrawableHorizontal != null) {
            this.mDividerDrawableHorizontal.setBounds(left, top, left + length, this.mDividerHorizontalHeight + top);
            this.mDividerDrawableHorizontal.draw(canvas);
        }
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        return p instanceof LayoutParams;
    }

    public LayoutParams generateLayoutParams(AttributeSet attrs) {
        return new LayoutParams(getContext(), attrs);
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams lp) {
        if (lp instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) lp);
        }
        if (lp instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) lp);
        }
        return new LayoutParams(lp);
    }

    public int getFlexDirection() {
        return this.mFlexDirection;
    }

    public void setFlexDirection(int flexDirection) {
        if (this.mFlexDirection != flexDirection) {
            this.mFlexDirection = flexDirection;
            requestLayout();
        }
    }

    public int getFlexWrap() {
        return this.mFlexWrap;
    }

    public void setFlexWrap(int flexWrap) {
        if (this.mFlexWrap != flexWrap) {
            this.mFlexWrap = flexWrap;
            requestLayout();
        }
    }

    public int getJustifyContent() {
        return this.mJustifyContent;
    }

    public void setJustifyContent(int justifyContent) {
        if (this.mJustifyContent != justifyContent) {
            this.mJustifyContent = justifyContent;
            requestLayout();
        }
    }

    public int getAlignItems() {
        return this.mAlignItems;
    }

    public void setAlignItems(int alignItems) {
        if (this.mAlignItems != alignItems) {
            this.mAlignItems = alignItems;
            requestLayout();
        }
    }

    public int getAlignContent() {
        return this.mAlignContent;
    }

    public void setAlignContent(int alignContent) {
        if (this.mAlignContent != alignContent) {
            this.mAlignContent = alignContent;
            requestLayout();
        }
    }

    public int getMaxLine() {
        return this.mMaxLine;
    }

    public void setMaxLine(int maxLine) {
        if (this.mMaxLine != maxLine) {
            this.mMaxLine = maxLine;
            requestLayout();
        }
    }

    public List<FlexLine> getFlexLines() {
        List<FlexLine> result = new ArrayList<>(this.mFlexLines.size());
        for (FlexLine flexLine : this.mFlexLines) {
            if (flexLine.getItemCountNotGone() != 0) {
                result.add(flexLine);
            }
        }
        return result;
    }

    public int getDecorationLengthMainAxis(View view, int index, int indexInFlexLine) {
        int decorationLength = 0;
        if (isMainAxisDirectionHorizontal()) {
            if (hasDividerBeforeChildAtAlongMainAxis(index, indexInFlexLine)) {
                decorationLength = 0 + this.mDividerVerticalWidth;
            }
            if ((this.mShowDividerVertical & 4) > 0) {
                return decorationLength + this.mDividerVerticalWidth;
            }
            return decorationLength;
        }
        if (hasDividerBeforeChildAtAlongMainAxis(index, indexInFlexLine)) {
            decorationLength = 0 + this.mDividerHorizontalHeight;
        }
        if ((this.mShowDividerHorizontal & 4) > 0) {
            return decorationLength + this.mDividerHorizontalHeight;
        }
        return decorationLength;
    }

    public int getDecorationLengthCrossAxis(View view) {
        return 0;
    }

    public void onNewFlexLineAdded(FlexLine flexLine) {
        if (isMainAxisDirectionHorizontal()) {
            if ((this.mShowDividerVertical & 4) > 0) {
                flexLine.mMainSize += this.mDividerVerticalWidth;
                flexLine.mDividerLengthInMainSize += this.mDividerVerticalWidth;
            }
        } else if ((this.mShowDividerHorizontal & 4) > 0) {
            flexLine.mMainSize += this.mDividerHorizontalHeight;
            flexLine.mDividerLengthInMainSize += this.mDividerHorizontalHeight;
        }
    }

    public int getChildWidthMeasureSpec(int widthSpec, int padding, int childDimension) {
        return getChildMeasureSpec(widthSpec, padding, childDimension);
    }

    public int getChildHeightMeasureSpec(int heightSpec, int padding, int childDimension) {
        return getChildMeasureSpec(heightSpec, padding, childDimension);
    }

    public void onNewFlexItemAdded(View view, int index, int indexInFlexLine, FlexLine flexLine) {
        if (!hasDividerBeforeChildAtAlongMainAxis(index, indexInFlexLine)) {
            return;
        }
        if (isMainAxisDirectionHorizontal()) {
            flexLine.mMainSize += this.mDividerVerticalWidth;
            flexLine.mDividerLengthInMainSize += this.mDividerVerticalWidth;
            return;
        }
        flexLine.mMainSize += this.mDividerHorizontalHeight;
        flexLine.mDividerLengthInMainSize += this.mDividerHorizontalHeight;
    }

    public void setFlexLines(List<FlexLine> flexLines) {
        this.mFlexLines = flexLines;
    }

    public List<FlexLine> getFlexLinesInternal() {
        return this.mFlexLines;
    }

    public void updateViewCache(int position, View view) {
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.mDividerDrawableHorizontal;
    }

    public Drawable getDividerDrawableVertical() {
        return this.mDividerDrawableVertical;
    }

    public void setDividerDrawable(Drawable divider) {
        setDividerDrawableHorizontal(divider);
        setDividerDrawableVertical(divider);
    }

    public void setDividerDrawableHorizontal(Drawable divider) {
        if (divider != this.mDividerDrawableHorizontal) {
            this.mDividerDrawableHorizontal = divider;
            if (divider != null) {
                this.mDividerHorizontalHeight = divider.getIntrinsicHeight();
            } else {
                this.mDividerHorizontalHeight = 0;
            }
            setWillNotDrawFlag();
            requestLayout();
        }
    }

    public void setDividerDrawableVertical(Drawable divider) {
        if (divider != this.mDividerDrawableVertical) {
            this.mDividerDrawableVertical = divider;
            if (divider != null) {
                this.mDividerVerticalWidth = divider.getIntrinsicWidth();
            } else {
                this.mDividerVerticalWidth = 0;
            }
            setWillNotDrawFlag();
            requestLayout();
        }
    }

    public int getShowDividerVertical() {
        return this.mShowDividerVertical;
    }

    public int getShowDividerHorizontal() {
        return this.mShowDividerHorizontal;
    }

    public void setShowDivider(int dividerMode) {
        setShowDividerVertical(dividerMode);
        setShowDividerHorizontal(dividerMode);
    }

    public void setShowDividerVertical(int dividerMode) {
        if (dividerMode != this.mShowDividerVertical) {
            this.mShowDividerVertical = dividerMode;
            requestLayout();
        }
    }

    public void setShowDividerHorizontal(int dividerMode) {
        if (dividerMode != this.mShowDividerHorizontal) {
            this.mShowDividerHorizontal = dividerMode;
            requestLayout();
        }
    }

    private void setWillNotDrawFlag() {
        if (this.mDividerDrawableHorizontal == null && this.mDividerDrawableVertical == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    private boolean hasDividerBeforeChildAtAlongMainAxis(int index, int indexInFlexLine) {
        if (allViewsAreGoneBefore(index, indexInFlexLine)) {
            if (isMainAxisDirectionHorizontal()) {
                if ((this.mShowDividerVertical & 1) != 0) {
                    return true;
                }
                return false;
            } else if ((this.mShowDividerHorizontal & 1) != 0) {
                return true;
            } else {
                return false;
            }
        } else if (isMainAxisDirectionHorizontal()) {
            if ((this.mShowDividerVertical & 2) != 0) {
                return true;
            }
            return false;
        } else if ((this.mShowDividerHorizontal & 2) != 0) {
            return true;
        } else {
            return false;
        }
    }

    private boolean allViewsAreGoneBefore(int index, int indexInFlexLine) {
        for (int i = 1; i <= indexInFlexLine; i++) {
            View view = getReorderedChildAt(index - i);
            if (view != null && view.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private boolean hasDividerBeforeFlexLine(int flexLineIndex) {
        if (flexLineIndex < 0 || flexLineIndex >= this.mFlexLines.size()) {
            return false;
        }
        if (allFlexLinesAreDummyBefore(flexLineIndex)) {
            if (isMainAxisDirectionHorizontal()) {
                if ((this.mShowDividerHorizontal & 1) != 0) {
                    return true;
                }
                return false;
            } else if ((this.mShowDividerVertical & 1) != 0) {
                return true;
            } else {
                return false;
            }
        } else if (isMainAxisDirectionHorizontal()) {
            if ((this.mShowDividerHorizontal & 2) != 0) {
                return true;
            }
            return false;
        } else if ((this.mShowDividerVertical & 2) != 0) {
            return true;
        } else {
            return false;
        }
    }

    private boolean allFlexLinesAreDummyBefore(int flexLineIndex) {
        for (int i = 0; i < flexLineIndex; i++) {
            if (this.mFlexLines.get(i).getItemCountNotGone() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean hasEndDividerAfterFlexLine(int flexLineIndex) {
        if (flexLineIndex < 0 || flexLineIndex >= this.mFlexLines.size()) {
            return false;
        }
        for (int i = flexLineIndex + 1; i < this.mFlexLines.size(); i++) {
            if (this.mFlexLines.get(i).getItemCountNotGone() > 0) {
                return false;
            }
        }
        if (isMainAxisDirectionHorizontal() != 0) {
            if ((this.mShowDividerHorizontal & 4) != 0) {
                return true;
            }
            return false;
        } else if ((this.mShowDividerVertical & 4) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() {
            public LayoutParams createFromParcel(Parcel source) {
                return new LayoutParams(source);
            }

            public LayoutParams[] newArray(int size) {
                return new LayoutParams[size];
            }
        };
        private int mAlignSelf = -1;
        private float mFlexBasisPercent = -1.0f;
        private float mFlexGrow = 0.0f;
        private float mFlexShrink = 1.0f;
        private int mMaxHeight = 16777215;
        private int mMaxWidth = 16777215;
        private int mMinHeight = -1;
        private int mMinWidth = -1;
        private int mOrder = 1;
        private boolean mWrapBefore;

        public LayoutParams(Context context, AttributeSet attrs) {
            super(context, attrs);
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.FlexboxLayout_Layout);
            this.mOrder = a.getInt(R.styleable.FlexboxLayout_Layout_layout_order, 1);
            this.mFlexGrow = a.getFloat(R.styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.mFlexShrink = a.getFloat(R.styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.mAlignSelf = a.getInt(R.styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.mFlexBasisPercent = a.getFraction(R.styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.mMinWidth = a.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_minWidth, -1);
            this.mMinHeight = a.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_minHeight, -1);
            this.mMaxWidth = a.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_maxWidth, 16777215);
            this.mMaxHeight = a.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_maxHeight, 16777215);
            this.mWrapBefore = a.getBoolean(R.styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            a.recycle();
        }

        public LayoutParams(LayoutParams source) {
            super(source);
            this.mOrder = source.mOrder;
            this.mFlexGrow = source.mFlexGrow;
            this.mFlexShrink = source.mFlexShrink;
            this.mAlignSelf = source.mAlignSelf;
            this.mFlexBasisPercent = source.mFlexBasisPercent;
            this.mMinWidth = source.mMinWidth;
            this.mMinHeight = source.mMinHeight;
            this.mMaxWidth = source.mMaxWidth;
            this.mMaxHeight = source.mMaxHeight;
            this.mWrapBefore = source.mWrapBefore;
        }

        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
        }

        public LayoutParams(int width, int height) {
            super(new ViewGroup.LayoutParams(width, height));
        }

        public LayoutParams(ViewGroup.MarginLayoutParams source) {
            super(source);
        }

        public int getWidth() {
            return this.width;
        }

        public void setWidth(int width) {
            this.width = width;
        }

        public int getHeight() {
            return this.height;
        }

        public void setHeight(int height) {
            this.height = height;
        }

        public int getOrder() {
            return this.mOrder;
        }

        public void setOrder(int order) {
            this.mOrder = order;
        }

        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        public void setFlexGrow(float flexGrow) {
            this.mFlexGrow = flexGrow;
        }

        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        public void setFlexShrink(float flexShrink) {
            this.mFlexShrink = flexShrink;
        }

        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        public void setAlignSelf(int alignSelf) {
            this.mAlignSelf = alignSelf;
        }

        public int getMinWidth() {
            return this.mMinWidth;
        }

        public void setMinWidth(int minWidth) {
            this.mMinWidth = minWidth;
        }

        public int getMinHeight() {
            return this.mMinHeight;
        }

        public void setMinHeight(int minHeight) {
            this.mMinHeight = minHeight;
        }

        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        public void setMaxWidth(int maxWidth) {
            this.mMaxWidth = maxWidth;
        }

        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        public void setMaxHeight(int maxHeight) {
            this.mMaxHeight = maxHeight;
        }

        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        public void setWrapBefore(boolean wrapBefore) {
            this.mWrapBefore = wrapBefore;
        }

        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        public void setFlexBasisPercent(float flexBasisPercent) {
            this.mFlexBasisPercent = flexBasisPercent;
        }

        public int getMarginLeft() {
            return this.leftMargin;
        }

        public int getMarginTop() {
            return this.topMargin;
        }

        public int getMarginRight() {
            return this.rightMargin;
        }

        public int getMarginBottom() {
            return this.bottomMargin;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mOrder);
            dest.writeFloat(this.mFlexGrow);
            dest.writeFloat(this.mFlexShrink);
            dest.writeInt(this.mAlignSelf);
            dest.writeFloat(this.mFlexBasisPercent);
            dest.writeInt(this.mMinWidth);
            dest.writeInt(this.mMinHeight);
            dest.writeInt(this.mMaxWidth);
            dest.writeInt(this.mMaxHeight);
            dest.writeByte(this.mWrapBefore ? (byte) 1 : 0);
            dest.writeInt(this.bottomMargin);
            dest.writeInt(this.leftMargin);
            dest.writeInt(this.rightMargin);
            dest.writeInt(this.topMargin);
            dest.writeInt(this.height);
            dest.writeInt(this.width);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        protected LayoutParams(Parcel in) {
            super(0, 0);
            boolean z = false;
            this.mOrder = in.readInt();
            this.mFlexGrow = in.readFloat();
            this.mFlexShrink = in.readFloat();
            this.mAlignSelf = in.readInt();
            this.mFlexBasisPercent = in.readFloat();
            this.mMinWidth = in.readInt();
            this.mMinHeight = in.readInt();
            this.mMaxWidth = in.readInt();
            this.mMaxHeight = in.readInt();
            this.mWrapBefore = in.readByte() != 0 ? true : z;
            this.bottomMargin = in.readInt();
            this.leftMargin = in.readInt();
            this.rightMargin = in.readInt();
            this.topMargin = in.readInt();
            this.height = in.readInt();
            this.width = in.readInt();
        }
    }
}
