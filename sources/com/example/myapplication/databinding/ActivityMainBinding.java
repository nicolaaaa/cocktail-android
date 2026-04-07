package com.example.myapplication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.myapplication.R;
import com.google.android.material.button.MaterialButton;

public final class ActivityMainBinding implements ViewBinding {
    public final LinearLayout bottomSection;
    public final Button btnAdminSettings;
    public final MaterialButton btnBrowseRecipes;
    public final MaterialButton btnNum0;
    public final MaterialButton btnNum1;
    public final MaterialButton btnNum2;
    public final MaterialButton btnNum3;
    public final MaterialButton btnNum4;
    public final MaterialButton btnNum5;
    public final MaterialButton btnNum6;
    public final MaterialButton btnNum7;
    public final MaterialButton btnNum8;
    public final MaterialButton btnNum9;
    public final MaterialButton btnNumDelete;
    public final MaterialButton btnRandom;
    public final MaterialButton btnSend;
    public final ImageView ivFruitDisplay;
    public final ImageView ivGlassDisplay;
    public final ImageView ivGlassOutline;
    public final ImageView ivPlaceholder;
    public final LinearLayout ivPlaceholderContainer;
    public final TextView ivPlaceholderText;
    public final LinearLayout mainContent;
    public final FrameLayout middleSection;
    public final LinearLayout recipeDisplayContainer;
    private final ConstraintLayout rootView;
    public final LinearLayout topButtons;
    public final TextView tvRecipeDisplayName;
    public final TextView txtInputDisplay;

    private ActivityMainBinding(ConstraintLayout rootView2, LinearLayout bottomSection2, Button btnAdminSettings2, MaterialButton btnBrowseRecipes2, MaterialButton btnNum02, MaterialButton btnNum12, MaterialButton btnNum22, MaterialButton btnNum32, MaterialButton btnNum42, MaterialButton btnNum52, MaterialButton btnNum62, MaterialButton btnNum72, MaterialButton btnNum82, MaterialButton btnNum92, MaterialButton btnNumDelete2, MaterialButton btnRandom2, MaterialButton btnSend2, ImageView ivFruitDisplay2, ImageView ivGlassDisplay2, ImageView ivGlassOutline2, ImageView ivPlaceholder2, LinearLayout ivPlaceholderContainer2, TextView ivPlaceholderText2, LinearLayout mainContent2, FrameLayout middleSection2, LinearLayout recipeDisplayContainer2, LinearLayout topButtons2, TextView tvRecipeDisplayName2, TextView txtInputDisplay2) {
        this.rootView = rootView2;
        this.bottomSection = bottomSection2;
        this.btnAdminSettings = btnAdminSettings2;
        this.btnBrowseRecipes = btnBrowseRecipes2;
        this.btnNum0 = btnNum02;
        this.btnNum1 = btnNum12;
        this.btnNum2 = btnNum22;
        this.btnNum3 = btnNum32;
        this.btnNum4 = btnNum42;
        this.btnNum5 = btnNum52;
        this.btnNum6 = btnNum62;
        this.btnNum7 = btnNum72;
        this.btnNum8 = btnNum82;
        this.btnNum9 = btnNum92;
        this.btnNumDelete = btnNumDelete2;
        this.btnRandom = btnRandom2;
        this.btnSend = btnSend2;
        this.ivFruitDisplay = ivFruitDisplay2;
        this.ivGlassDisplay = ivGlassDisplay2;
        this.ivGlassOutline = ivGlassOutline2;
        this.ivPlaceholder = ivPlaceholder2;
        this.ivPlaceholderContainer = ivPlaceholderContainer2;
        this.ivPlaceholderText = ivPlaceholderText2;
        this.mainContent = mainContent2;
        this.middleSection = middleSection2;
        this.recipeDisplayContainer = recipeDisplayContainer2;
        this.topButtons = topButtons2;
        this.tvRecipeDisplayName = tvRecipeDisplayName2;
        this.txtInputDisplay = txtInputDisplay2;
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityMainBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, (ViewGroup) null, false);
    }

    public static ActivityMainBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.activity_main, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static ActivityMainBinding bind(View rootView2) {
        View view = rootView2;
        int id = R.id.bottom_section;
        LinearLayout bottomSection2 = (LinearLayout) ViewBindings.findChildViewById(view, id);
        if (bottomSection2 != null) {
            id = R.id.btn_admin_settings;
            Button btnAdminSettings2 = (Button) ViewBindings.findChildViewById(view, id);
            if (btnAdminSettings2 != null) {
                id = R.id.btn_browse_recipes;
                MaterialButton btnBrowseRecipes2 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                if (btnBrowseRecipes2 != null) {
                    id = R.id.btn_num_0;
                    MaterialButton btnNum02 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                    if (btnNum02 != null) {
                        id = R.id.btn_num_1;
                        MaterialButton btnNum12 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                        if (btnNum12 != null) {
                            id = R.id.btn_num_2;
                            MaterialButton btnNum22 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                            if (btnNum22 != null) {
                                id = R.id.btn_num_3;
                                MaterialButton btnNum32 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                                if (btnNum32 != null) {
                                    id = R.id.btn_num_4;
                                    MaterialButton btnNum42 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                                    if (btnNum42 != null) {
                                        id = R.id.btn_num_5;
                                        MaterialButton btnNum52 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                                        if (btnNum52 != null) {
                                            id = R.id.btn_num_6;
                                            MaterialButton btnNum62 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                                            if (btnNum62 != null) {
                                                id = R.id.btn_num_7;
                                                MaterialButton btnNum72 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                                                if (btnNum72 != null) {
                                                    id = R.id.btn_num_8;
                                                    MaterialButton btnNum82 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                                                    if (btnNum82 != null) {
                                                        id = R.id.btn_num_9;
                                                        MaterialButton btnNum92 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                                                        if (btnNum92 != null) {
                                                            id = R.id.btn_num_delete;
                                                            MaterialButton btnNumDelete2 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                                                            if (btnNumDelete2 != null) {
                                                                id = R.id.btn_random;
                                                                MaterialButton btnRandom2 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                                                                if (btnRandom2 != null) {
                                                                    id = R.id.btn_send;
                                                                    MaterialButton btnSend2 = (MaterialButton) ViewBindings.findChildViewById(view, id);
                                                                    if (btnSend2 != null) {
                                                                        id = R.id.iv_fruit_display;
                                                                        ImageView ivFruitDisplay2 = (ImageView) ViewBindings.findChildViewById(view, id);
                                                                        if (ivFruitDisplay2 != null) {
                                                                            id = R.id.iv_glass_display;
                                                                            ImageView ivGlassDisplay2 = (ImageView) ViewBindings.findChildViewById(view, id);
                                                                            if (ivGlassDisplay2 != null) {
                                                                                id = R.id.iv_glass_outline;
                                                                                ImageView ivGlassOutline2 = (ImageView) ViewBindings.findChildViewById(view, id);
                                                                                if (ivGlassOutline2 != null) {
                                                                                    id = R.id.iv_placeholder;
                                                                                    ImageView ivPlaceholder2 = (ImageView) ViewBindings.findChildViewById(view, id);
                                                                                    if (ivPlaceholder2 != null) {
                                                                                        id = R.id.iv_placeholder_container;
                                                                                        LinearLayout ivPlaceholderContainer2 = (LinearLayout) ViewBindings.findChildViewById(view, id);
                                                                                        if (ivPlaceholderContainer2 != null) {
                                                                                            id = R.id.iv_placeholder_text;
                                                                                            TextView ivPlaceholderText2 = (TextView) ViewBindings.findChildViewById(view, id);
                                                                                            if (ivPlaceholderText2 != null) {
                                                                                                LinearLayout mainContent2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.main_content);
                                                                                                id = R.id.middle_section;
                                                                                                FrameLayout middleSection2 = (FrameLayout) ViewBindings.findChildViewById(view, id);
                                                                                                if (middleSection2 != null) {
                                                                                                    id = R.id.recipe_display_container;
                                                                                                    LinearLayout recipeDisplayContainer2 = (LinearLayout) ViewBindings.findChildViewById(view, id);
                                                                                                    if (recipeDisplayContainer2 != null) {
                                                                                                        id = R.id.top_buttons;
                                                                                                        LinearLayout topButtons2 = (LinearLayout) ViewBindings.findChildViewById(view, id);
                                                                                                        if (topButtons2 != null) {
                                                                                                            id = R.id.tv_recipe_display_name;
                                                                                                            TextView tvRecipeDisplayName2 = (TextView) ViewBindings.findChildViewById(view, id);
                                                                                                            if (tvRecipeDisplayName2 != null) {
                                                                                                                id = R.id.txt_input_display;
                                                                                                                TextView txtInputDisplay2 = (TextView) ViewBindings.findChildViewById(view, id);
                                                                                                                if (txtInputDisplay2 != null) {
                                                                                                                    return new ActivityMainBinding((ConstraintLayout) view, bottomSection2, btnAdminSettings2, btnBrowseRecipes2, btnNum02, btnNum12, btnNum22, btnNum32, btnNum42, btnNum52, btnNum62, btnNum72, btnNum82, btnNum92, btnNumDelete2, btnRandom2, btnSend2, ivFruitDisplay2, ivGlassDisplay2, ivGlassOutline2, ivPlaceholder2, ivPlaceholderContainer2, ivPlaceholderText2, mainContent2, middleSection2, recipeDisplayContainer2, topButtons2, tvRecipeDisplayName2, txtInputDisplay2);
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
