package com.example.myapplication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.myapplication.R;
import com.google.android.material.button.MaterialButton;

public final class DesignBinding implements ViewBinding {
    public final MaterialButton btnHula;
    public final MaterialButton btnZauber;
    public final LinearLayout mainLinearLayout;
    public final LinearLayout menuContainer;
    private final CoordinatorLayout rootView;

    private DesignBinding(CoordinatorLayout rootView2, MaterialButton btnHula2, MaterialButton btnZauber2, LinearLayout mainLinearLayout2, LinearLayout menuContainer2) {
        this.rootView = rootView2;
        this.btnHula = btnHula2;
        this.btnZauber = btnZauber2;
        this.mainLinearLayout = mainLinearLayout2;
        this.menuContainer = menuContainer2;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static DesignBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static DesignBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.design, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static DesignBinding bind(View rootView2) {
        int id = R.id.btn_hula;
        MaterialButton btnHula2 = (MaterialButton) ViewBindings.findChildViewById(rootView2, id);
        if (btnHula2 != null) {
            id = R.id.btn_zauber;
            MaterialButton btnZauber2 = (MaterialButton) ViewBindings.findChildViewById(rootView2, id);
            if (btnZauber2 != null) {
                id = R.id.main_linear_layout;
                LinearLayout mainLinearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView2, id);
                if (mainLinearLayout2 != null) {
                    id = R.id.menu_container;
                    LinearLayout menuContainer2 = (LinearLayout) ViewBindings.findChildViewById(rootView2, id);
                    if (menuContainer2 != null) {
                        return new DesignBinding((CoordinatorLayout) rootView2, btnHula2, btnZauber2, mainLinearLayout2, menuContainer2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView2.getResources().getResourceName(id)));
    }
}
