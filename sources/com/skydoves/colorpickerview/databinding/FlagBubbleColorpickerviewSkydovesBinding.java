package com.skydoves.colorpickerview.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.skydoves.colorpickerview.R;

public final class FlagBubbleColorpickerviewSkydovesBinding implements ViewBinding {
    public final AppCompatImageView bubble;
    public final FrameLayout layout;
    private final FrameLayout rootView;

    private FlagBubbleColorpickerviewSkydovesBinding(FrameLayout rootView2, AppCompatImageView bubble2, FrameLayout layout2) {
        this.rootView = rootView2;
        this.bubble = bubble2;
        this.layout = layout2;
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FlagBubbleColorpickerviewSkydovesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static FlagBubbleColorpickerviewSkydovesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.flag_bubble_colorpickerview_skydoves, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static FlagBubbleColorpickerviewSkydovesBinding bind(View rootView2) {
        int id = R.id.bubble;
        AppCompatImageView bubble2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView2, id);
        if (bubble2 != null) {
            return new FlagBubbleColorpickerviewSkydovesBinding((FrameLayout) rootView2, bubble2, (FrameLayout) rootView2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView2.getResources().getResourceName(id)));
    }
}
