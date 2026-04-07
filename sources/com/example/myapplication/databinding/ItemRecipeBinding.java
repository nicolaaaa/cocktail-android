package com.example.myapplication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.myapplication.R;

public final class ItemRecipeBinding implements ViewBinding {
    public final Button btnDeleteRecipe;
    public final GridLayout gridPumps;
    public final ImageView ivFruit;
    public final ImageView ivGlass;
    public final ImageView ivGlassOutline;
    public final FrameLayout leftFrame;
    public final LinearLayout recipeItem;
    public final LinearLayout rightContainer;
    private final LinearLayout rootView;
    public final TextView tvPump1;
    public final TextView tvPump2;
    public final TextView tvPump3;
    public final TextView tvPump4;
    public final TextView tvPump5;
    public final TextView tvPump6;
    public final TextView tvRecipeId;
    public final TextView tvRecipeName;

    private ItemRecipeBinding(LinearLayout rootView2, Button btnDeleteRecipe2, GridLayout gridPumps2, ImageView ivFruit2, ImageView ivGlass2, ImageView ivGlassOutline2, FrameLayout leftFrame2, LinearLayout recipeItem2, LinearLayout rightContainer2, TextView tvPump12, TextView tvPump22, TextView tvPump32, TextView tvPump42, TextView tvPump52, TextView tvPump62, TextView tvRecipeId2, TextView tvRecipeName2) {
        this.rootView = rootView2;
        this.btnDeleteRecipe = btnDeleteRecipe2;
        this.gridPumps = gridPumps2;
        this.ivFruit = ivFruit2;
        this.ivGlass = ivGlass2;
        this.ivGlassOutline = ivGlassOutline2;
        this.leftFrame = leftFrame2;
        this.recipeItem = recipeItem2;
        this.rightContainer = rightContainer2;
        this.tvPump1 = tvPump12;
        this.tvPump2 = tvPump22;
        this.tvPump3 = tvPump32;
        this.tvPump4 = tvPump42;
        this.tvPump5 = tvPump52;
        this.tvPump6 = tvPump62;
        this.tvRecipeId = tvRecipeId2;
        this.tvRecipeName = tvRecipeName2;
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemRecipeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static ItemRecipeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.item_recipe, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static ItemRecipeBinding bind(View rootView2) {
        View view = rootView2;
        int id = R.id.btn_delete_recipe;
        Button btnDeleteRecipe2 = (Button) ViewBindings.findChildViewById(view, id);
        if (btnDeleteRecipe2 != null) {
            id = R.id.grid_pumps;
            GridLayout gridPumps2 = (GridLayout) ViewBindings.findChildViewById(view, id);
            if (gridPumps2 != null) {
                id = R.id.iv_fruit;
                ImageView ivFruit2 = (ImageView) ViewBindings.findChildViewById(view, id);
                if (ivFruit2 != null) {
                    id = R.id.iv_glass;
                    ImageView ivGlass2 = (ImageView) ViewBindings.findChildViewById(view, id);
                    if (ivGlass2 != null) {
                        id = R.id.iv_glass_outline;
                        ImageView ivGlassOutline2 = (ImageView) ViewBindings.findChildViewById(view, id);
                        if (ivGlassOutline2 != null) {
                            id = R.id.left_frame;
                            FrameLayout leftFrame2 = (FrameLayout) ViewBindings.findChildViewById(view, id);
                            if (leftFrame2 != null) {
                                LinearLayout recipeItem2 = (LinearLayout) view;
                                id = R.id.right_container;
                                LinearLayout rightContainer2 = (LinearLayout) ViewBindings.findChildViewById(view, id);
                                if (rightContainer2 != null) {
                                    id = R.id.tv_pump1;
                                    TextView tvPump12 = (TextView) ViewBindings.findChildViewById(view, id);
                                    if (tvPump12 != null) {
                                        id = R.id.tv_pump2;
                                        TextView tvPump22 = (TextView) ViewBindings.findChildViewById(view, id);
                                        if (tvPump22 != null) {
                                            id = R.id.tv_pump3;
                                            TextView tvPump32 = (TextView) ViewBindings.findChildViewById(view, id);
                                            if (tvPump32 != null) {
                                                id = R.id.tv_pump4;
                                                TextView tvPump42 = (TextView) ViewBindings.findChildViewById(view, id);
                                                if (tvPump42 != null) {
                                                    id = R.id.tv_pump5;
                                                    TextView tvPump52 = (TextView) ViewBindings.findChildViewById(view, id);
                                                    if (tvPump52 != null) {
                                                        id = R.id.tv_pump6;
                                                        TextView tvPump62 = (TextView) ViewBindings.findChildViewById(view, id);
                                                        if (tvPump62 != null) {
                                                            id = R.id.tv_recipe_id;
                                                            TextView tvRecipeId2 = (TextView) ViewBindings.findChildViewById(view, id);
                                                            if (tvRecipeId2 != null) {
                                                                id = R.id.tv_recipe_name;
                                                                TextView tvRecipeName2 = (TextView) ViewBindings.findChildViewById(view, id);
                                                                if (tvRecipeName2 != null) {
                                                                    return new ItemRecipeBinding((LinearLayout) view, btnDeleteRecipe2, gridPumps2, ivFruit2, ivGlass2, ivGlassOutline2, leftFrame2, recipeItem2, rightContainer2, tvPump12, tvPump22, tvPump32, tvPump42, tvPump52, tvPump62, tvRecipeId2, tvRecipeName2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(id)));
    }
}
