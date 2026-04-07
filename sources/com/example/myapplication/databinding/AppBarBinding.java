package com.example.myapplication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.myapplication.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.button.MaterialButton;

public final class AppBarBinding implements ViewBinding {
    public final TextView appbarTitle;
    public final MaterialButton btnBack;
    private final AppBarLayout rootView;

    private AppBarBinding(AppBarLayout rootView2, TextView appbarTitle2, MaterialButton btnBack2) {
        this.rootView = rootView2;
        this.appbarTitle = appbarTitle2;
        this.btnBack = btnBack2;
    }

    public AppBarLayout getRoot() {
        return this.rootView;
    }

    public static AppBarBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static AppBarBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.app_bar, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static AppBarBinding bind(View rootView2) {
        int id = R.id.appbar_title;
        TextView appbarTitle2 = (TextView) ViewBindings.findChildViewById(rootView2, id);
        if (appbarTitle2 != null) {
            id = R.id.btn_back;
            MaterialButton btnBack2 = (MaterialButton) ViewBindings.findChildViewById(rootView2, id);
            if (btnBack2 != null) {
                return new AppBarBinding((AppBarLayout) rootView2, appbarTitle2, btnBack2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView2.getResources().getResourceName(id)));
    }
}
