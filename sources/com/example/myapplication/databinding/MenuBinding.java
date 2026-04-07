package com.example.myapplication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.myapplication.R;

public final class MenuBinding implements ViewBinding {
    public final RecyclerView recipeList;
    private final CoordinatorLayout rootView;

    private MenuBinding(CoordinatorLayout rootView2, RecyclerView recipeList2) {
        this.rootView = rootView2;
        this.recipeList = recipeList2;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static MenuBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static MenuBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.menu, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static MenuBinding bind(View rootView2) {
        int id = R.id.recipe_list;
        RecyclerView recipeList2 = (RecyclerView) ViewBindings.findChildViewById(rootView2, id);
        if (recipeList2 != null) {
            return new MenuBinding((CoordinatorLayout) rootView2, recipeList2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView2.getResources().getResourceName(id)));
    }
}
