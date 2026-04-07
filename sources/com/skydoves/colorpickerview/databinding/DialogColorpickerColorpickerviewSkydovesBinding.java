package com.skydoves.colorpickerview.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.Space;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.skydoves.colorpickerview.ColorPickerView;
import com.skydoves.colorpickerview.R;
import com.skydoves.colorpickerview.sliders.AlphaSlideBar;
import com.skydoves.colorpickerview.sliders.BrightnessSlideBar;

public final class DialogColorpickerColorpickerviewSkydovesBinding implements ViewBinding {
    public final AlphaSlideBar alphaSlideBar;
    public final FrameLayout alphaSlideBarFrame;
    public final BrightnessSlideBar brightnessSlideBar;
    public final FrameLayout brightnessSlideBarFrame;
    public final ColorPickerView colorPickerView;
    public final FrameLayout colorPickerViewFrame;
    private final ScrollView rootView;
    public final Space spaceBottom;

    private DialogColorpickerColorpickerviewSkydovesBinding(ScrollView rootView2, AlphaSlideBar alphaSlideBar2, FrameLayout alphaSlideBarFrame2, BrightnessSlideBar brightnessSlideBar2, FrameLayout brightnessSlideBarFrame2, ColorPickerView colorPickerView2, FrameLayout colorPickerViewFrame2, Space spaceBottom2) {
        this.rootView = rootView2;
        this.alphaSlideBar = alphaSlideBar2;
        this.alphaSlideBarFrame = alphaSlideBarFrame2;
        this.brightnessSlideBar = brightnessSlideBar2;
        this.brightnessSlideBarFrame = brightnessSlideBarFrame2;
        this.colorPickerView = colorPickerView2;
        this.colorPickerViewFrame = colorPickerViewFrame2;
        this.spaceBottom = spaceBottom2;
    }

    public ScrollView getRoot() {
        return this.rootView;
    }

    public static DialogColorpickerColorpickerviewSkydovesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static DialogColorpickerColorpickerviewSkydovesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.dialog_colorpicker_colorpickerview_skydoves, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static DialogColorpickerColorpickerviewSkydovesBinding bind(View rootView2) {
        int id = R.id.alphaSlideBar;
        AlphaSlideBar alphaSlideBar2 = (AlphaSlideBar) ViewBindings.findChildViewById(rootView2, id);
        if (alphaSlideBar2 != null) {
            id = R.id.alphaSlideBarFrame;
            FrameLayout alphaSlideBarFrame2 = (FrameLayout) ViewBindings.findChildViewById(rootView2, id);
            if (alphaSlideBarFrame2 != null) {
                id = R.id.brightnessSlideBar;
                BrightnessSlideBar brightnessSlideBar2 = (BrightnessSlideBar) ViewBindings.findChildViewById(rootView2, id);
                if (brightnessSlideBar2 != null) {
                    id = R.id.brightnessSlideBarFrame;
                    FrameLayout brightnessSlideBarFrame2 = (FrameLayout) ViewBindings.findChildViewById(rootView2, id);
                    if (brightnessSlideBarFrame2 != null) {
                        id = R.id.colorPickerView;
                        ColorPickerView colorPickerView2 = (ColorPickerView) ViewBindings.findChildViewById(rootView2, id);
                        if (colorPickerView2 != null) {
                            id = R.id.colorPickerViewFrame;
                            FrameLayout colorPickerViewFrame2 = (FrameLayout) ViewBindings.findChildViewById(rootView2, id);
                            if (colorPickerViewFrame2 != null) {
                                id = R.id.space_bottom;
                                Space spaceBottom2 = (Space) ViewBindings.findChildViewById(rootView2, id);
                                if (spaceBottom2 != null) {
                                    return new DialogColorpickerColorpickerviewSkydovesBinding((ScrollView) rootView2, alphaSlideBar2, alphaSlideBarFrame2, brightnessSlideBar2, brightnessSlideBarFrame2, colorPickerView2, colorPickerViewFrame2, spaceBottom2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView2.getResources().getResourceName(id)));
    }
}
