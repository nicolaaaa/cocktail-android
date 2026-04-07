package com.skydoves.colorpickerview.flag;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.skydoves.colorpickerview.ColorEnvelope;
import com.skydoves.colorpickerview.FadeUtils;

public abstract class FlagView extends RelativeLayout {
    private FlagMode flagMode = FlagMode.ALWAYS;
    private boolean flipAble = true;

    public abstract void onRefresh(ColorEnvelope colorEnvelope);

    public FlagView(Context context, int layout) {
        super(context);
        initializeLayout(layout);
    }

    public void receiveOnTouchEvent(MotionEvent event) {
        switch (event.getActionMasked()) {
            case 0:
                if (getFlagMode() == FlagMode.LAST) {
                    gone();
                    return;
                } else if (getFlagMode() == FlagMode.FADE) {
                    FadeUtils.fadeIn(this);
                    return;
                } else {
                    return;
                }
            case 1:
                if (getFlagMode() != FlagMode.LAST) {
                    if (getFlagMode() == FlagMode.FADE) {
                        FadeUtils.fadeOut(this);
                        break;
                    }
                } else {
                    visible();
                    break;
                }
                break;
            case 2:
                if (getFlagMode() == FlagMode.LAST) {
                    gone();
                    return;
                }
                return;
        }
        visible();
    }

    private void initializeLayout(int layout) {
        View inflated = LayoutInflater.from(getContext()).inflate(layout, this);
        inflated.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        inflated.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        inflated.layout(0, 0, inflated.getMeasuredWidth(), inflated.getMeasuredHeight());
    }

    public void visible() {
        setVisibility(0);
    }

    public void gone() {
        setVisibility(8);
    }

    public FlagMode getFlagMode() {
        return this.flagMode;
    }

    public void setFlagMode(FlagMode flagMode2) {
        this.flagMode = flagMode2;
    }

    public boolean isFlipAble() {
        return this.flipAble;
    }

    public void setFlipAble(boolean flipAble2) {
        this.flipAble = flipAble2;
    }
}
