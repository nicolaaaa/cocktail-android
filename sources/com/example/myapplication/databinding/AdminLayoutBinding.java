package com.example.myapplication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.myapplication.R;
import com.google.android.material.button.MaterialButton;

public final class AdminLayoutBinding implements ViewBinding {
    public final MaterialButton btnLayout;
    public final MaterialButton btnNewRecipe;
    public final MaterialButton btnSettings;
    public final MaterialButton btnTesting;
    public final MaterialButton btnUserMode;
    public final LinearLayout menuContainer;
    private final ConstraintLayout rootView;

    private AdminLayoutBinding(ConstraintLayout rootView2, MaterialButton btnLayout2, MaterialButton btnNewRecipe2, MaterialButton btnSettings2, MaterialButton btnTesting2, MaterialButton btnUserMode2, LinearLayout menuContainer2) {
        this.rootView = rootView2;
        this.btnLayout = btnLayout2;
        this.btnNewRecipe = btnNewRecipe2;
        this.btnSettings = btnSettings2;
        this.btnTesting = btnTesting2;
        this.btnUserMode = btnUserMode2;
        this.menuContainer = menuContainer2;
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static AdminLayoutBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static AdminLayoutBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.admin_layout, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static AdminLayoutBinding bind(View rootView2) {
        int id = R.id.btn_layout;
        MaterialButton btnLayout2 = (MaterialButton) ViewBindings.findChildViewById(rootView2, id);
        if (btnLayout2 != null) {
            id = R.id.btn_new_recipe;
            MaterialButton btnNewRecipe2 = (MaterialButton) ViewBindings.findChildViewById(rootView2, id);
            if (btnNewRecipe2 != null) {
                id = R.id.btn_settings;
                MaterialButton btnSettings2 = (MaterialButton) ViewBindings.findChildViewById(rootView2, id);
                if (btnSettings2 != null) {
                    id = R.id.btn_testing;
                    MaterialButton btnTesting2 = (MaterialButton) ViewBindings.findChildViewById(rootView2, id);
                    if (btnTesting2 != null) {
                        id = R.id.btn_user_mode;
                        MaterialButton btnUserMode2 = (MaterialButton) ViewBindings.findChildViewById(rootView2, id);
                        if (btnUserMode2 != null) {
                            id = R.id.menu_container;
                            LinearLayout menuContainer2 = (LinearLayout) ViewBindings.findChildViewById(rootView2, id);
                            if (menuContainer2 != null) {
                                return new AdminLayoutBinding((ConstraintLayout) rootView2, btnLayout2, btnNewRecipe2, btnSettings2, btnTesting2, btnUserMode2, menuContainer2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView2.getResources().getResourceName(id)));
    }
}
