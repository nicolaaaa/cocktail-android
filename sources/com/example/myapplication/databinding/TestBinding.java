package com.example.myapplication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import com.example.myapplication.R;
import com.google.android.material.button.MaterialButton;

public final class TestBinding implements ViewBinding {
    public final LinearLayout containerLinearLayout;
    public final LinearLayout mainLinearLayout;
    public final CustomNumberPickerBinding numberPicker1;
    public final CustomNumberPickerBinding numberPicker2;
    public final CustomNumberPickerBinding numberPicker3;
    public final CustomNumberPickerBinding numberPicker4;
    public final CustomNumberPickerBinding numberPicker5;
    public final CustomNumberPickerBinding numberPicker6;
    private final CoordinatorLayout rootView;
    public final MaterialButton sendButton1;
    public final MaterialButton sendButton2;
    public final MaterialButton sendButton3;
    public final MaterialButton sendButton4;
    public final MaterialButton sendButton5;
    public final MaterialButton sendButton6;

    private TestBinding(CoordinatorLayout rootView2, LinearLayout containerLinearLayout2, LinearLayout mainLinearLayout2, CustomNumberPickerBinding numberPicker12, CustomNumberPickerBinding numberPicker22, CustomNumberPickerBinding numberPicker32, CustomNumberPickerBinding numberPicker42, CustomNumberPickerBinding numberPicker52, CustomNumberPickerBinding numberPicker62, MaterialButton sendButton12, MaterialButton sendButton22, MaterialButton sendButton32, MaterialButton sendButton42, MaterialButton sendButton52, MaterialButton sendButton62) {
        this.rootView = rootView2;
        this.containerLinearLayout = containerLinearLayout2;
        this.mainLinearLayout = mainLinearLayout2;
        this.numberPicker1 = numberPicker12;
        this.numberPicker2 = numberPicker22;
        this.numberPicker3 = numberPicker32;
        this.numberPicker4 = numberPicker42;
        this.numberPicker5 = numberPicker52;
        this.numberPicker6 = numberPicker62;
        this.sendButton1 = sendButton12;
        this.sendButton2 = sendButton22;
        this.sendButton3 = sendButton32;
        this.sendButton4 = sendButton42;
        this.sendButton5 = sendButton52;
        this.sendButton6 = sendButton62;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static TestBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static TestBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.test, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0018, code lost:
        r1 = com.example.myapplication.R.id.number_picker_1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.example.myapplication.databinding.TestBinding bind(android.view.View r24) {
        /*
            r0 = r24
            int r1 = com.example.myapplication.R.id.container_linear_layout
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r5 = r2
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            if (r5 == 0) goto L_0x00bb
            int r1 = com.example.myapplication.R.id.main_linear_layout
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            if (r6 == 0) goto L_0x00ba
            int r1 = com.example.myapplication.R.id.number_picker_1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r2 == 0) goto L_0x00b9
            com.example.myapplication.databinding.CustomNumberPickerBinding r7 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r2)
            int r1 = com.example.myapplication.R.id.number_picker_2
            android.view.View r19 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r19 == 0) goto L_0x00b8
            com.example.myapplication.databinding.CustomNumberPickerBinding r8 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r19)
            int r1 = com.example.myapplication.R.id.number_picker_3
            android.view.View r20 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r20 == 0) goto L_0x00b7
            com.example.myapplication.databinding.CustomNumberPickerBinding r9 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r20)
            int r1 = com.example.myapplication.R.id.number_picker_4
            android.view.View r21 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r21 == 0) goto L_0x00b6
            com.example.myapplication.databinding.CustomNumberPickerBinding r10 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r21)
            int r1 = com.example.myapplication.R.id.number_picker_5
            android.view.View r22 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r22 == 0) goto L_0x00b5
            com.example.myapplication.databinding.CustomNumberPickerBinding r11 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r22)
            int r1 = com.example.myapplication.R.id.number_picker_6
            android.view.View r23 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            if (r23 == 0) goto L_0x00b4
            com.example.myapplication.databinding.CustomNumberPickerBinding r12 = com.example.myapplication.databinding.CustomNumberPickerBinding.bind(r23)
            int r1 = com.example.myapplication.R.id.send_button_1
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r13 = r3
            com.google.android.material.button.MaterialButton r13 = (com.google.android.material.button.MaterialButton) r13
            if (r13 == 0) goto L_0x00b3
            int r1 = com.example.myapplication.R.id.send_button_2
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r14 = r3
            com.google.android.material.button.MaterialButton r14 = (com.google.android.material.button.MaterialButton) r14
            if (r14 == 0) goto L_0x00b2
            int r1 = com.example.myapplication.R.id.send_button_3
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r15 = r3
            com.google.android.material.button.MaterialButton r15 = (com.google.android.material.button.MaterialButton) r15
            if (r15 == 0) goto L_0x00b1
            int r1 = com.example.myapplication.R.id.send_button_4
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r16 = r3
            com.google.android.material.button.MaterialButton r16 = (com.google.android.material.button.MaterialButton) r16
            if (r16 == 0) goto L_0x00b0
            int r1 = com.example.myapplication.R.id.send_button_5
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r17 = r3
            com.google.android.material.button.MaterialButton r17 = (com.google.android.material.button.MaterialButton) r17
            if (r17 == 0) goto L_0x00af
            int r1 = com.example.myapplication.R.id.send_button_6
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r0, r1)
            r18 = r3
            com.google.android.material.button.MaterialButton r18 = (com.google.android.material.button.MaterialButton) r18
            if (r18 == 0) goto L_0x00ae
            com.example.myapplication.databinding.TestBinding r3 = new com.example.myapplication.databinding.TestBinding
            r4 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r3
        L_0x00ae:
            goto L_0x00bc
        L_0x00af:
            goto L_0x00bc
        L_0x00b0:
            goto L_0x00bc
        L_0x00b1:
            goto L_0x00bc
        L_0x00b2:
            goto L_0x00bc
        L_0x00b3:
            goto L_0x00bc
        L_0x00b4:
            goto L_0x00bc
        L_0x00b5:
            goto L_0x00bc
        L_0x00b6:
            goto L_0x00bc
        L_0x00b7:
            goto L_0x00bc
        L_0x00b8:
            goto L_0x00bc
        L_0x00b9:
            goto L_0x00bc
        L_0x00ba:
            goto L_0x00bc
        L_0x00bb:
        L_0x00bc:
            android.content.res.Resources r2 = r0.getResources()
            java.lang.String r2 = r2.getResourceName(r1)
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "Missing required view with ID: "
            java.lang.String r4 = r4.concat(r2)
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.myapplication.databinding.TestBinding.bind(android.view.View):com.example.myapplication.databinding.TestBinding");
    }
}
