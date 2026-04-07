package com.example.myapplication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.myapplication.R;

public final class CustomNumberPickerBinding implements ViewBinding {
    public final Button btnDecrease;
    public final Button btnIncrease;
    public final LinearLayout numberPickerRoot;
    private final LinearLayout rootView;
    public final TextView tvValue;

    private CustomNumberPickerBinding(LinearLayout rootView2, Button btnDecrease2, Button btnIncrease2, LinearLayout numberPickerRoot2, TextView tvValue2) {
        this.rootView = rootView2;
        this.btnDecrease = btnDecrease2;
        this.btnIncrease = btnIncrease2;
        this.numberPickerRoot = numberPickerRoot2;
        this.tvValue = tvValue2;
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static CustomNumberPickerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static CustomNumberPickerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.custom_number_picker, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static CustomNumberPickerBinding bind(View rootView2) {
        int id = R.id.btn_decrease;
        Button btnDecrease2 = (Button) ViewBindings.findChildViewById(rootView2, id);
        if (btnDecrease2 != null) {
            id = R.id.btn_increase;
            Button btnIncrease2 = (Button) ViewBindings.findChildViewById(rootView2, id);
            if (btnIncrease2 != null) {
                LinearLayout numberPickerRoot2 = (LinearLayout) rootView2;
                id = R.id.tv_value;
                TextView tvValue2 = (TextView) ViewBindings.findChildViewById(rootView2, id);
                if (tvValue2 != null) {
                    return new CustomNumberPickerBinding((LinearLayout) rootView2, btnDecrease2, btnIncrease2, numberPickerRoot2, tvValue2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView2.getResources().getResourceName(id)));
    }
}
