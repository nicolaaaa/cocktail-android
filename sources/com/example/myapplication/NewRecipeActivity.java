package com.example.myapplication;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.example.myapplication.data.AppDatabase;
import com.example.myapplication.data.Recipe;
import com.example.myapplication.databinding.NewRecipeBinding;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.button.MaterialButton;
import com.skydoves.colorpickerview.ColorPickerView;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J)\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0016\"\u00020\u0014H\u0002¢\u0006\u0002\u0010\u0017J)\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0016\"\u00020\u0014H\u0002¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/example/myapplication/NewRecipeActivity;", "Lcom/example/myapplication/BaseActivity;", "<init>", "()V", "db", "Lcom/example/myapplication/data/AppDatabase;", "binding", "Lcom/example/myapplication/databinding/NewRecipeBinding;", "selectedGlass", "", "selectedColorHex", "selectedFruit", "pumpValues", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "updateGlassSelection", "selected", "Landroid/view/View;", "others", "", "(Landroid/view/View;[Landroid/view/View;)V", "updateFruitSelection", "setupNumberPicker", "root", "Landroid/widget/LinearLayout;", "saveRecipe", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: NewRecipeActivity.kt */
public final class NewRecipeActivity extends BaseActivity {
    private NewRecipeBinding binding;
    /* access modifiers changed from: private */
    public AppDatabase db;
    private final int[] pumpValues = new int[6];
    private String selectedColorHex;
    private String selectedFruit;
    private String selectedGlass;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.new_recipe);
        this.binding = NewRecipeBinding.inflate(getLayoutInflater());
        NewRecipeBinding newRecipeBinding = this.binding;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        setContentView((View) newRecipeBinding.getRoot());
        View findViewById = findViewById(R.id.main_linear_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        LinearLayout rootLayout = (LinearLayout) findViewById;
        applyModeBackground(rootLayout);
        this.db = AppDatabase.Companion.getDatabase(this);
        View findViewById2 = findViewById(R.id.btn_back);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        View findViewById3 = findViewById(R.id.save_recipe_button);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        MaterialButton saveButton = (MaterialButton) findViewById3;
        ((MaterialButton) findViewById2).setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda0(this));
        ((TextView) findViewById(R.id.appbar_title)).setText("Neues Rezept");
        char c = 6;
        char c2 = 3;
        int i = 4;
        char c3 = 5;
        for (LinearLayout linearLayout : CollectionsKt.listOf(findViewById(R.id.number_picker_1), findViewById(R.id.number_picker_2), findViewById(R.id.number_picker_3), findViewById(R.id.number_picker_4), findViewById(R.id.number_picker_5), findViewById(R.id.number_picker_6))) {
            char c4 = c2;
            Intrinsics.checkNotNull(linearLayout);
            setupNumberPicker(linearLayout);
            c2 = c4;
        }
        char c5 = c2;
        LinearLayout[] linearLayoutArr = new LinearLayout[6];
        NewRecipeBinding newRecipeBinding2 = this.binding;
        if (newRecipeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding2 = null;
        }
        linearLayoutArr[0] = newRecipeBinding2.numberPicker1.getRoot();
        NewRecipeBinding newRecipeBinding3 = this.binding;
        if (newRecipeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding3 = null;
        }
        linearLayoutArr[1] = newRecipeBinding3.numberPicker2.getRoot();
        NewRecipeBinding newRecipeBinding4 = this.binding;
        if (newRecipeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding4 = null;
        }
        linearLayoutArr[2] = newRecipeBinding4.numberPicker3.getRoot();
        NewRecipeBinding newRecipeBinding5 = this.binding;
        if (newRecipeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding5 = null;
        }
        linearLayoutArr[c5] = newRecipeBinding5.numberPicker4.getRoot();
        NewRecipeBinding newRecipeBinding6 = this.binding;
        if (newRecipeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding6 = null;
        }
        linearLayoutArr[4] = newRecipeBinding6.numberPicker5.getRoot();
        NewRecipeBinding newRecipeBinding7 = this.binding;
        if (newRecipeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding7 = null;
        }
        linearLayoutArr[5] = newRecipeBinding7.numberPicker6.getRoot();
        int i2 = 0;
        for (Object next : CollectionsKt.listOf(linearLayoutArr)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            char c6 = c;
            char c7 = c3;
            int i4 = i;
            int[] iArr = this.pumpValues;
            Integer intOrNull = StringsKt.toIntOrNull(((TextView) ((LinearLayout) next).findViewById(R.id.tv_value)).getText().toString());
            iArr[i2] = intOrNull != null ? intOrNull.intValue() : 0;
            i2 = i3;
            c = c6;
            c3 = c7;
            i = i4;
        }
        char c8 = c;
        int i5 = i;
        char c9 = c3;
        ColorPickerView colorPickerView = (ColorPickerView) findViewById(R.id.colorPickerView);
        View colorPreview = findViewById(R.id.color_preview);
        Drawable[] drawableArr = new Drawable[2];
        drawableArr[0] = ResourcesCompat.getDrawable(getResources(), R.drawable.color_circle, (Resources.Theme) null);
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.color_circle, (Resources.Theme) null);
        drawableArr[1] = drawable != null ? drawable.mutate() : null;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        Drawable drawable2 = layerDrawable.getDrawable(0);
        if (drawable2 != null) {
            drawable2.setTint(ViewCompat.MEASURED_STATE_MASK);
        }
        Drawable drawable3 = layerDrawable.getDrawable(1);
        if (drawable3 != null) {
            drawable3.setTint(-16776961);
        }
        colorPreview.setBackground(layerDrawable);
        ColorPickerView colorPickerView2 = colorPickerView;
        colorPickerView2.setPaletteDrawable(ResourcesCompat.getDrawable(colorPickerView2.getResources(), R.drawable.palette, (Resources.Theme) null));
        MaterialButton saveButton2 = saveButton;
        colorPickerView2.setDebounceDuration(100);
        colorPickerView2.setInitialColor(-16776961);
        colorPickerView2.setColorListener(new NewRecipeActivity$$ExternalSyntheticLambda11(layerDrawable, this));
        colorPickerView.setOnTouchListener(new NewRecipeActivity$$ExternalSyntheticLambda12(colorPickerView));
        NewRecipeBinding newRecipeBinding8 = this.binding;
        if (newRecipeBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding8 = null;
        }
        newRecipeBinding8.imageOption1.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda13(this));
        NewRecipeBinding newRecipeBinding9 = this.binding;
        if (newRecipeBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding9 = null;
        }
        newRecipeBinding9.imageOption2.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda14(this));
        NewRecipeBinding newRecipeBinding10 = this.binding;
        if (newRecipeBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding10 = null;
        }
        newRecipeBinding10.imageOption3.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda15(this));
        NewRecipeBinding newRecipeBinding11 = this.binding;
        if (newRecipeBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding11 = null;
        }
        newRecipeBinding11.fruitOption1.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda1(this));
        NewRecipeBinding newRecipeBinding12 = this.binding;
        if (newRecipeBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding12 = null;
        }
        newRecipeBinding12.fruitOption2.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda2(this));
        NewRecipeBinding newRecipeBinding13 = this.binding;
        if (newRecipeBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding13 = null;
        }
        newRecipeBinding13.fruitOption3.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda3(this));
        NewRecipeBinding newRecipeBinding14 = this.binding;
        if (newRecipeBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding14 = null;
        }
        newRecipeBinding14.fruitOption4.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda4(this));
        NewRecipeBinding newRecipeBinding15 = this.binding;
        if (newRecipeBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding15 = null;
        }
        newRecipeBinding15.fruitOption5.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda7(this));
        NewRecipeBinding newRecipeBinding16 = this.binding;
        if (newRecipeBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding16 = null;
        }
        newRecipeBinding16.fruitOption6.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda8(this));
        saveButton2.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda9(this));
        String[] strArr = new String[15];
        strArr[0] = "Fruity";
        strArr[1] = "Sour";
        strArr[2] = "Sweet";
        strArr[c5] = "Bitter";
        strArr[i5] = "Spicy";
        strArr[c9] = "Creamy";
        strArr[c8] = "Tropical";
        strArr[7] = "Citrus";
        strArr[8] = "Herbal";
        strArr[9] = "Smooth";
        strArr[10] = "Strong";
        strArr[11] = "Refreshing";
        strArr[12] = "Classic";
        strArr[13] = "Modern";
        strArr[14] = "Exotic";
        List<String> tagsList = CollectionsKt.listOf(strArr);
        FlexboxLayout tagsContainer = (FlexboxLayout) findViewById(R.id.tags_container);
        Set selectedTags = new LinkedHashSet();
        for (String str : tagsList) {
            TextView textView = new TextView(this);
            TextView textView2 = textView;
            textView2.setText(str);
            textView2.setTextSize(12.0f);
            textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            textView2.setBackgroundResource(R.drawable.tag_chip_background);
            List tagsList2 = tagsList;
            textView2.setPadding(12, 8, 12, 8);
            textView2.setClickable(true);
            textView2.setFocusable(true);
            textView2.setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda10(selectedTags, str, textView2));
            FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(-2, -2);
            int i6 = i5;
            layoutParams.setMargins(i6, i6, i6, i6);
            tagsContainer.addView(textView, layoutParams);
            tagsList = tagsList2;
            rootLayout = rootLayout;
            i5 = 4;
        }
        System.out.println("Selected tags: " + selectedTags);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$0(NewRecipeActivity this$0, View it) {
        this$0.finish();
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$4$lambda$3(LayerDrawable $layerDrawable, NewRecipeActivity this$0, int color, boolean z) {
        Drawable drawable = $layerDrawable.getDrawable(1);
        Drawable innerLayer = drawable != null ? drawable.mutate() : null;
        if (color == -16777216) {
            if (innerLayer != null) {
                innerLayer.setTint(Color.parseColor("#BBE28F"));
            }
        } else if (innerLayer != null) {
            innerLayer.setTint(color);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(color)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        this$0.selectedColorHex = format;
    }

    /* access modifiers changed from: private */
    public static final boolean onCreate$lambda$5(ColorPickerView $colorPickerView, View view, MotionEvent event) {
        $colorPickerView.onTouchEvent(event);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$6(NewRecipeActivity this$0, View it) {
        this$0.selectedGlass = "drink";
        NewRecipeBinding newRecipeBinding = this$0.binding;
        NewRecipeBinding newRecipeBinding2 = null;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        ImageView imageView = newRecipeBinding.imageOption1;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageOption1");
        View view = imageView;
        View[] viewArr = new View[2];
        NewRecipeBinding newRecipeBinding3 = this$0.binding;
        if (newRecipeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding3 = null;
        }
        viewArr[0] = newRecipeBinding3.imageOption2;
        NewRecipeBinding newRecipeBinding4 = this$0.binding;
        if (newRecipeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            newRecipeBinding2 = newRecipeBinding4;
        }
        viewArr[1] = newRecipeBinding2.imageOption3;
        this$0.updateGlassSelection(view, viewArr);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$7(NewRecipeActivity this$0, View it) {
        this$0.selectedGlass = "cocktail";
        NewRecipeBinding newRecipeBinding = this$0.binding;
        NewRecipeBinding newRecipeBinding2 = null;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        ImageView imageView = newRecipeBinding.imageOption2;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageOption2");
        View view = imageView;
        View[] viewArr = new View[2];
        NewRecipeBinding newRecipeBinding3 = this$0.binding;
        if (newRecipeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding3 = null;
        }
        viewArr[0] = newRecipeBinding3.imageOption1;
        NewRecipeBinding newRecipeBinding4 = this$0.binding;
        if (newRecipeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            newRecipeBinding2 = newRecipeBinding4;
        }
        viewArr[1] = newRecipeBinding2.imageOption3;
        this$0.updateGlassSelection(view, viewArr);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$8(NewRecipeActivity this$0, View it) {
        this$0.selectedGlass = "spark";
        NewRecipeBinding newRecipeBinding = this$0.binding;
        NewRecipeBinding newRecipeBinding2 = null;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        ImageView imageView = newRecipeBinding.imageOption3;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageOption3");
        View view = imageView;
        View[] viewArr = new View[2];
        NewRecipeBinding newRecipeBinding3 = this$0.binding;
        if (newRecipeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding3 = null;
        }
        viewArr[0] = newRecipeBinding3.imageOption1;
        NewRecipeBinding newRecipeBinding4 = this$0.binding;
        if (newRecipeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            newRecipeBinding2 = newRecipeBinding4;
        }
        viewArr[1] = newRecipeBinding2.imageOption2;
        this$0.updateGlassSelection(view, viewArr);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$9(NewRecipeActivity this$0, View it) {
        this$0.selectedFruit = "mango";
        NewRecipeBinding newRecipeBinding = this$0.binding;
        NewRecipeBinding newRecipeBinding2 = null;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        ImageView imageView = newRecipeBinding.fruitOption1;
        Intrinsics.checkNotNullExpressionValue(imageView, "fruitOption1");
        View view = imageView;
        View[] viewArr = new View[5];
        NewRecipeBinding newRecipeBinding3 = this$0.binding;
        if (newRecipeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding3 = null;
        }
        viewArr[0] = newRecipeBinding3.fruitOption2;
        NewRecipeBinding newRecipeBinding4 = this$0.binding;
        if (newRecipeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding4 = null;
        }
        viewArr[1] = newRecipeBinding4.fruitOption3;
        NewRecipeBinding newRecipeBinding5 = this$0.binding;
        if (newRecipeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding5 = null;
        }
        viewArr[2] = newRecipeBinding5.fruitOption4;
        NewRecipeBinding newRecipeBinding6 = this$0.binding;
        if (newRecipeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding6 = null;
        }
        viewArr[3] = newRecipeBinding6.fruitOption5;
        NewRecipeBinding newRecipeBinding7 = this$0.binding;
        if (newRecipeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            newRecipeBinding2 = newRecipeBinding7;
        }
        viewArr[4] = newRecipeBinding2.fruitOption6;
        this$0.updateFruitSelection(view, viewArr);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$10(NewRecipeActivity this$0, View it) {
        this$0.selectedFruit = "orange";
        NewRecipeBinding newRecipeBinding = this$0.binding;
        NewRecipeBinding newRecipeBinding2 = null;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        ImageView imageView = newRecipeBinding.fruitOption2;
        Intrinsics.checkNotNullExpressionValue(imageView, "fruitOption2");
        View view = imageView;
        View[] viewArr = new View[5];
        NewRecipeBinding newRecipeBinding3 = this$0.binding;
        if (newRecipeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding3 = null;
        }
        viewArr[0] = newRecipeBinding3.fruitOption1;
        NewRecipeBinding newRecipeBinding4 = this$0.binding;
        if (newRecipeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding4 = null;
        }
        viewArr[1] = newRecipeBinding4.fruitOption3;
        NewRecipeBinding newRecipeBinding5 = this$0.binding;
        if (newRecipeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding5 = null;
        }
        viewArr[2] = newRecipeBinding5.fruitOption4;
        NewRecipeBinding newRecipeBinding6 = this$0.binding;
        if (newRecipeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding6 = null;
        }
        viewArr[3] = newRecipeBinding6.fruitOption5;
        NewRecipeBinding newRecipeBinding7 = this$0.binding;
        if (newRecipeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            newRecipeBinding2 = newRecipeBinding7;
        }
        viewArr[4] = newRecipeBinding2.fruitOption6;
        this$0.updateFruitSelection(view, viewArr);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$11(NewRecipeActivity this$0, View it) {
        this$0.selectedFruit = "marakuja";
        NewRecipeBinding newRecipeBinding = this$0.binding;
        NewRecipeBinding newRecipeBinding2 = null;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        ImageView imageView = newRecipeBinding.fruitOption3;
        Intrinsics.checkNotNullExpressionValue(imageView, "fruitOption3");
        View view = imageView;
        View[] viewArr = new View[5];
        NewRecipeBinding newRecipeBinding3 = this$0.binding;
        if (newRecipeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding3 = null;
        }
        viewArr[0] = newRecipeBinding3.fruitOption1;
        NewRecipeBinding newRecipeBinding4 = this$0.binding;
        if (newRecipeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding4 = null;
        }
        viewArr[1] = newRecipeBinding4.fruitOption2;
        NewRecipeBinding newRecipeBinding5 = this$0.binding;
        if (newRecipeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding5 = null;
        }
        viewArr[2] = newRecipeBinding5.fruitOption4;
        NewRecipeBinding newRecipeBinding6 = this$0.binding;
        if (newRecipeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding6 = null;
        }
        viewArr[3] = newRecipeBinding6.fruitOption5;
        NewRecipeBinding newRecipeBinding7 = this$0.binding;
        if (newRecipeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            newRecipeBinding2 = newRecipeBinding7;
        }
        viewArr[4] = newRecipeBinding2.fruitOption6;
        this$0.updateFruitSelection(view, viewArr);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$12(NewRecipeActivity this$0, View it) {
        this$0.selectedFruit = "pineapple";
        NewRecipeBinding newRecipeBinding = this$0.binding;
        NewRecipeBinding newRecipeBinding2 = null;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        ImageView imageView = newRecipeBinding.fruitOption4;
        Intrinsics.checkNotNullExpressionValue(imageView, "fruitOption4");
        View view = imageView;
        View[] viewArr = new View[5];
        NewRecipeBinding newRecipeBinding3 = this$0.binding;
        if (newRecipeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding3 = null;
        }
        viewArr[0] = newRecipeBinding3.fruitOption1;
        NewRecipeBinding newRecipeBinding4 = this$0.binding;
        if (newRecipeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding4 = null;
        }
        viewArr[1] = newRecipeBinding4.fruitOption2;
        NewRecipeBinding newRecipeBinding5 = this$0.binding;
        if (newRecipeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding5 = null;
        }
        viewArr[2] = newRecipeBinding5.fruitOption3;
        NewRecipeBinding newRecipeBinding6 = this$0.binding;
        if (newRecipeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding6 = null;
        }
        viewArr[3] = newRecipeBinding6.fruitOption5;
        NewRecipeBinding newRecipeBinding7 = this$0.binding;
        if (newRecipeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            newRecipeBinding2 = newRecipeBinding7;
        }
        viewArr[4] = newRecipeBinding2.fruitOption6;
        this$0.updateFruitSelection(view, viewArr);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$13(NewRecipeActivity this$0, View it) {
        this$0.selectedFruit = "mint";
        NewRecipeBinding newRecipeBinding = this$0.binding;
        NewRecipeBinding newRecipeBinding2 = null;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        ImageView imageView = newRecipeBinding.fruitOption5;
        Intrinsics.checkNotNullExpressionValue(imageView, "fruitOption5");
        View view = imageView;
        View[] viewArr = new View[5];
        NewRecipeBinding newRecipeBinding3 = this$0.binding;
        if (newRecipeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding3 = null;
        }
        viewArr[0] = newRecipeBinding3.fruitOption1;
        NewRecipeBinding newRecipeBinding4 = this$0.binding;
        if (newRecipeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding4 = null;
        }
        viewArr[1] = newRecipeBinding4.fruitOption2;
        NewRecipeBinding newRecipeBinding5 = this$0.binding;
        if (newRecipeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding5 = null;
        }
        viewArr[2] = newRecipeBinding5.fruitOption4;
        NewRecipeBinding newRecipeBinding6 = this$0.binding;
        if (newRecipeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding6 = null;
        }
        viewArr[3] = newRecipeBinding6.fruitOption6;
        NewRecipeBinding newRecipeBinding7 = this$0.binding;
        if (newRecipeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            newRecipeBinding2 = newRecipeBinding7;
        }
        viewArr[4] = newRecipeBinding2.fruitOption3;
        this$0.updateFruitSelection(view, viewArr);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$14(NewRecipeActivity this$0, View it) {
        this$0.selectedFruit = "lemon";
        NewRecipeBinding newRecipeBinding = this$0.binding;
        NewRecipeBinding newRecipeBinding2 = null;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        ImageView imageView = newRecipeBinding.fruitOption6;
        Intrinsics.checkNotNullExpressionValue(imageView, "fruitOption6");
        View view = imageView;
        View[] viewArr = new View[5];
        NewRecipeBinding newRecipeBinding3 = this$0.binding;
        if (newRecipeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding3 = null;
        }
        viewArr[0] = newRecipeBinding3.fruitOption1;
        NewRecipeBinding newRecipeBinding4 = this$0.binding;
        if (newRecipeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding4 = null;
        }
        viewArr[1] = newRecipeBinding4.fruitOption2;
        NewRecipeBinding newRecipeBinding5 = this$0.binding;
        if (newRecipeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding5 = null;
        }
        viewArr[2] = newRecipeBinding5.fruitOption3;
        NewRecipeBinding newRecipeBinding6 = this$0.binding;
        if (newRecipeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding6 = null;
        }
        viewArr[3] = newRecipeBinding6.fruitOption4;
        NewRecipeBinding newRecipeBinding7 = this$0.binding;
        if (newRecipeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            newRecipeBinding2 = newRecipeBinding7;
        }
        viewArr[4] = newRecipeBinding2.fruitOption5;
        this$0.updateFruitSelection(view, viewArr);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$15(NewRecipeActivity this$0, View it) {
        this$0.saveRecipe();
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$19$lambda$17$lambda$16(Set $selectedTags, String $tag, TextView $this_apply, View it) {
        if ($selectedTags.contains($tag)) {
            $selectedTags.remove($tag);
            $this_apply.setBackgroundResource(R.drawable.tag_chip_background);
            $this_apply.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            return;
        }
        $selectedTags.add($tag);
        $this_apply.setBackgroundResource(R.drawable.tag_chip_selected);
        $this_apply.setTextColor(-1);
    }

    private final void updateGlassSelection(View selected, View... others) {
        selected.setAlpha(1.0f);
        selected.setScaleX(1.1f);
        selected.setScaleY(1.1f);
        for (View view : others) {
            view.setAlpha(0.5f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    private final void updateFruitSelection(View selected, View... others) {
        selected.setAlpha(1.0f);
        selected.setScaleX(1.1f);
        selected.setScaleY(1.1f);
        for (View view : others) {
            view.setAlpha(0.5f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    public final void setupNumberPicker(LinearLayout root) {
        Intrinsics.checkNotNullParameter(root, "root");
        TextView tvValue = (TextView) root.findViewById(R.id.tv_value);
        ((Button) root.findViewById(R.id.btn_increase)).setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda5(tvValue));
        ((Button) root.findViewById(R.id.btn_decrease)).setOnClickListener(new NewRecipeActivity$$ExternalSyntheticLambda6(tvValue));
    }

    /* access modifiers changed from: private */
    public static final void setupNumberPicker$lambda$22(TextView $tvValue, View it) {
        $tvValue.setText(String.valueOf(Integer.parseInt($tvValue.getText().toString()) + 1));
    }

    /* access modifiers changed from: private */
    public static final void setupNumberPicker$lambda$23(TextView $tvValue, View it) {
        int current = Integer.parseInt($tvValue.getText().toString());
        if (current > 0) {
            $tvValue.setText(String.valueOf(current - 1));
        }
    }

    private final void saveRecipe() {
        String str;
        String str2;
        NewRecipeBinding newRecipeBinding = this.binding;
        if (newRecipeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            newRecipeBinding = null;
        }
        boolean z = true;
        int i = 0;
        if (newRecipeBinding.recipeNameInput.getText().toString().length() == 0) {
            Toast.makeText(this, "Bitte Rezeptnamen eingeben", 0).show();
        } else if (this.selectedGlass == null) {
            Toast.makeText(this, "Bitte ein Glas auswählen", 0).show();
        } else if (this.selectedColorHex == null) {
            Toast.makeText(this, "Bitte eine Farbe auswählen", 0).show();
        } else if (this.selectedFruit == null) {
            Toast.makeText(this, "Bitte eine Frucht auswählen", 0).show();
        } else {
            LinearLayout[] linearLayoutArr = new LinearLayout[6];
            NewRecipeBinding newRecipeBinding2 = this.binding;
            if (newRecipeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                newRecipeBinding2 = null;
            }
            linearLayoutArr[0] = newRecipeBinding2.numberPicker1.getRoot();
            NewRecipeBinding newRecipeBinding3 = this.binding;
            if (newRecipeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                newRecipeBinding3 = null;
            }
            linearLayoutArr[1] = newRecipeBinding3.numberPicker2.getRoot();
            NewRecipeBinding newRecipeBinding4 = this.binding;
            if (newRecipeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                newRecipeBinding4 = null;
            }
            char c = 2;
            linearLayoutArr[2] = newRecipeBinding4.numberPicker3.getRoot();
            NewRecipeBinding newRecipeBinding5 = this.binding;
            if (newRecipeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                newRecipeBinding5 = null;
            }
            linearLayoutArr[3] = newRecipeBinding5.numberPicker4.getRoot();
            NewRecipeBinding newRecipeBinding6 = this.binding;
            if (newRecipeBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                newRecipeBinding6 = null;
            }
            linearLayoutArr[4] = newRecipeBinding6.numberPicker5.getRoot();
            NewRecipeBinding newRecipeBinding7 = this.binding;
            if (newRecipeBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                newRecipeBinding7 = null;
            }
            linearLayoutArr[5] = newRecipeBinding7.numberPicker6.getRoot();
            int i2 = 0;
            for (Object next : CollectionsKt.listOf(linearLayoutArr)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                boolean z2 = z;
                int i4 = i;
                char c2 = c;
                int[] iArr = this.pumpValues;
                Integer intOrNull = StringsKt.toIntOrNull(((TextView) ((LinearLayout) next).findViewById(R.id.tv_value)).getText().toString());
                iArr[i2] = intOrNull != null ? intOrNull.intValue() : i4;
                i2 = i3;
                z = z2;
                i = i4;
                c = c2;
            }
            char c3 = z;
            int i5 = i;
            char c4 = c;
            NewRecipeBinding newRecipeBinding8 = this.binding;
            if (newRecipeBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                newRecipeBinding8 = null;
            }
            String obj = newRecipeBinding8.recipeNameInput.getText().toString();
            String str3 = this.selectedGlass;
            String str4 = str3 == null ? "" : str3;
            String str5 = this.selectedColorHex;
            if (str5 == null) {
                str = "";
            } else {
                str = str5;
            }
            String str6 = this.selectedFruit;
            if (str6 == null) {
                str2 = "";
            } else {
                str2 = str6;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new NewRecipeActivity$saveRecipe$2(this, new Recipe(0, obj, str4, str, str2, this.pumpValues[i5], this.pumpValues[c3], this.pumpValues[c4], this.pumpValues[3], this.pumpValues[4], this.pumpValues[5], 1, (DefaultConstructorMarker) null), (Continuation<? super NewRecipeActivity$saveRecipe$2>) null), 3, (Object) null);
        }
    }
}
