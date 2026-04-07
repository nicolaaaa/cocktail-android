package com.example.myapplication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import com.example.myapplication.R;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.button.MaterialButton;
import com.skydoves.colorpickerview.ColorPickerView;

public final class NewRecipeBinding implements ViewBinding {
    public final ColorPickerView colorPickerView;
    public final View colorPreview;
    public final ImageView fruitOption1;
    public final ImageView fruitOption2;
    public final ImageView fruitOption3;
    public final ImageView fruitOption4;
    public final ImageView fruitOption5;
    public final ImageView fruitOption6;
    public final ImageView imageOption1;
    public final ImageView imageOption2;
    public final ImageView imageOption3;
    public final LinearLayout mainLinearLayout;
    public final CustomNumberPickerBinding numberPicker1;
    public final CustomNumberPickerBinding numberPicker2;
    public final CustomNumberPickerBinding numberPicker3;
    public final CustomNumberPickerBinding numberPicker4;
    public final CustomNumberPickerBinding numberPicker5;
    public final CustomNumberPickerBinding numberPicker6;
    public final EditText recipeNameInput;
    private final CoordinatorLayout rootView;
    public final MaterialButton saveRecipeButton;
    public final FlexboxLayout tagsContainer;

    private NewRecipeBinding(CoordinatorLayout rootView2, ColorPickerView colorPickerView2, View colorPreview2, ImageView fruitOption12, ImageView fruitOption22, ImageView fruitOption32, ImageView fruitOption42, ImageView fruitOption52, ImageView fruitOption62, ImageView imageOption12, ImageView imageOption22, ImageView imageOption32, LinearLayout mainLinearLayout2, CustomNumberPickerBinding numberPicker12, CustomNumberPickerBinding numberPicker22, CustomNumberPickerBinding numberPicker32, CustomNumberPickerBinding numberPicker42, CustomNumberPickerBinding numberPicker52, CustomNumberPickerBinding numberPicker62, EditText recipeNameInput2, MaterialButton saveRecipeButton2, FlexboxLayout tagsContainer2) {
        this.rootView = rootView2;
        this.colorPickerView = colorPickerView2;
        this.colorPreview = colorPreview2;
        this.fruitOption1 = fruitOption12;
        this.fruitOption2 = fruitOption22;
        this.fruitOption3 = fruitOption32;
        this.fruitOption4 = fruitOption42;
        this.fruitOption5 = fruitOption52;
        this.fruitOption6 = fruitOption62;
        this.imageOption1 = imageOption12;
        this.imageOption2 = imageOption22;
        this.imageOption3 = imageOption32;
        this.mainLinearLayout = mainLinearLayout2;
        this.numberPicker1 = numberPicker12;
        this.numberPicker2 = numberPicker22;
        this.numberPicker3 = numberPicker32;
        this.numberPicker4 = numberPicker42;
        this.numberPicker5 = numberPicker52;
        this.numberPicker6 = numberPicker62;
        this.recipeNameInput = recipeNameInput2;
        this.saveRecipeButton = saveRecipeButton2;
        this.tagsContainer = tagsContainer2;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static NewRecipeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static NewRecipeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.new_recipe, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r1 = com.example.myapplication.R.id.color_preview;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.example.myapplication.databinding.NewRecipeBinding bind(android.view.View r31) {
        /*
            r0 = r31
            int r1 = com.example.myapplication.R.id.colorPickerView
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r5 = r2
            com.skydoves.colorpickerview.ColorPickerView r5 = (com.skydoves.colorpickerview.ColorPickerView) r5
            if (r5 == 0) goto L_0x010a
            int r1 = com.example.myapplication.R.id.color_preview
            android.view.View r6 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r6 == 0) goto L_0x0109
            int r1 = com.example.myapplication.R.id.fruit_option_1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r7 = r2
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L_0x0108
            int r1 = com.example.myapplication.R.id.fruit_option_2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r8 = r2
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            if (r8 == 0) goto L_0x0107
            int r1 = com.example.myapplication.R.id.fruit_option_3
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r9 = r2
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L_0x0106
            int r1 = com.example.myapplication.R.id.fruit_option_4
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r10 = r2
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            if (r10 == 0) goto L_0x0105
            int r1 = com.example.myapplication.R.id.fruit_option_5
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r11 = r2
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            if (r11 == 0) goto L_0x0104
            int r1 = com.example.myapplication.R.id.fruit_option_6
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r12 = r2
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            if (r12 == 0) goto L_0x0103
            int r1 = com.example.myapplication.R.id.image_option_1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r13 = r2
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            if (r13 == 0) goto L_0x0102
            int r1 = com.example.myapplication.R.id.image_option_2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r14 = r2
            android.widget.ImageView r14 = (android.widget.ImageView) r14
            if (r14 == 0) goto L_0x0101
            int r1 = com.example.myapplication.R.id.image_option_3
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r15 = r2
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            if (r15 == 0) goto L_0x0100
            int r1 = com.example.myapplication.R.id.main_linear_layout
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r16 = r2
            android.widget.LinearLayout r16 = (android.widget.LinearLayout) r16
            int r1 = com.example.myapplication.R.id.number_picker_1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r2 == 0) goto L_0x00ff
            com.example.myapplication.databinding.CustomNumberPickerBinding r17 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r2)
            int r1 = com.example.myapplication.R.id.number_picker_2
            android.view.View r26 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r26 == 0) goto L_0x00fe
            com.example.myapplication.databinding.CustomNumberPickerBinding r18 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r26)
            int r1 = com.example.myapplication.R.id.number_picker_3
            android.view.View r27 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r27 == 0) goto L_0x00fd
            com.example.myapplication.databinding.CustomNumberPickerBinding r19 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r27)
            int r1 = com.example.myapplication.R.id.number_picker_4
            android.view.View r28 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r28 == 0) goto L_0x00fc
            com.example.myapplication.databinding.CustomNumberPickerBinding r20 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r28)
            int r1 = com.example.myapplication.R.id.number_picker_5
            android.view.View r29 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r29 == 0) goto L_0x00fb
            com.example.myapplication.databinding.CustomNumberPickerBinding r21 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r29)
            int r1 = com.example.myapplication.R.id.number_picker_6
            android.view.View r30 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r30 == 0) goto L_0x00fa
            com.example.myapplication.databinding.CustomNumberPickerBinding r22 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r30)
            int r1 = com.example.myapplication.R.id.recipe_name_input
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r23 = r3
            android.widget.EditText r23 = (android.widget.EditText) r23
            if (r23 == 0) goto L_0x00f9
            int r1 = com.example.myapplication.R.id.save_recipe_button
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r24 = r3
            com.google.android.material.button.MaterialButton r24 = (com.google.android.material.button.MaterialButton) r24
            if (r24 == 0) goto L_0x00f8
            int r1 = com.example.myapplication.R.id.tags_container
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r25 = r3
            com.google.android.flexbox.FlexboxLayout r25 = (com.google.android.flexbox.FlexboxLayout) r25
            if (r25 == 0) goto L_0x00f7
            com.example.myapplication.databinding.NewRecipeBinding r3 = new com.example.myapplication.databinding.NewRecipeBinding
            r4 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return r3
        L_0x00f7:
            goto L_0x010b
        L_0x00f8:
            goto L_0x010b
        L_0x00f9:
            goto L_0x010b
        L_0x00fa:
            goto L_0x010b
        L_0x00fb:
            goto L_0x010b
        L_0x00fc:
            goto L_0x010b
        L_0x00fd:
            goto L_0x010b
        L_0x00fe:
            goto L_0x010b
        L_0x00ff:
            goto L_0x010b
        L_0x0100:
            goto L_0x010b
        L_0x0101:
            goto L_0x010b
        L_0x0102:
            goto L_0x010b
        L_0x0103:
            goto L_0x010b
        L_0x0104:
            goto L_0x010b
        L_0x0105:
            goto L_0x010b
        L_0x0106:
            goto L_0x010b
        L_0x0107:
            goto L_0x010b
        L_0x0108:
            goto L_0x010b
        L_0x0109:
            goto L_0x010b
        L_0x010a:
        L_0x010b:
            android.content.res.Resources r2 = r0.getResources()
            java.lang.String r2 = r2.getResourceName(r1)
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "Missing required view with ID: "
            java.lang.String r4 = r4.concat(r2)
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.myapplication.databinding.NewRecipeBinding.bind(android.view.View):com.example.myapplication.databinding.NewRecipeBinding");
    }
}
