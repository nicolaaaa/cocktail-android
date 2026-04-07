package com.example.myapplication;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.example.myapplication.data.AppDatabase;
import com.example.myapplication.data.Recipe;
import com.example.myapplication.databinding.ActivityMainBinding;
import com.google.android.material.button.MaterialButton;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0011H\u0014J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\rH\u0002J2\u0010\u001c\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010!R\u000e\u0010\u0004\u001a\u00020\u0005X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rXD¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/example/myapplication/MainActivity;", "Lcom/example/myapplication/BaseActivity;", "<init>", "()V", "db", "Lcom/example/myapplication/data/AppDatabase;", "binding", "Lcom/example/myapplication/databinding/ActivityMainBinding;", "textView", "Landroid/widget/TextView;", "isFirstLaunch", "", "greeting", "", "fullText", "next", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "displayRecipe", "recipe", "Lcom/example/myapplication/data/Recipe;", "clearRecipeDisplay", "getDrawableId", "", "name", "typewriterAnimation", "text", "durationMs", "", "onComplete", "Lkotlin/Function0;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: MainActivity.kt */
public final class MainActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public ActivityMainBinding binding;
    /* access modifiers changed from: private */
    public AppDatabase db;
    private final String fullText = "Wähle eine Cocktail Nummer oder\n\n -> Spinne Glücksrad für zufälligen Cocktail (To Do)\n -> Cocktail Vorschlag basierend auf Tag (To Do)";
    private final String greeting = "Hello...";
    private boolean isFirstLaunch = true;
    private final String next = "Was möchtest du als nächstes tun?\n\n -> Zufälligen Cocktail (To Do)\n -> Cocktail Vorschlag (To Do)";
    private TextView textView;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = ActivityMainBinding.inflate(getLayoutInflater());
        ActivityMainBinding activityMainBinding = this.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        setContentView((View) activityMainBinding.getRoot());
        ActivityMainBinding activityMainBinding2 = this.binding;
        if (activityMainBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding2 = null;
        }
        ConstraintLayout rootLayout = activityMainBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(rootLayout, "getRoot(...)");
        applyModeBackground(rootLayout);
        this.db = AppDatabase.Companion.getDatabase(this);
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        this.textView = activityMainBinding3.ivPlaceholderText;
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        activityMainBinding4.btnBrowseRecipes.setOnClickListener(new MainActivity$$ExternalSyntheticLambda4(this));
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        activityMainBinding5.btnAdminSettings.setOnClickListener(new MainActivity$$ExternalSyntheticLambda5(this));
        MaterialButton[] materialButtonArr = new MaterialButton[10];
        ActivityMainBinding activityMainBinding6 = this.binding;
        if (activityMainBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding6 = null;
        }
        materialButtonArr[0] = activityMainBinding6.btnNum0;
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding7 = null;
        }
        materialButtonArr[1] = activityMainBinding7.btnNum1;
        ActivityMainBinding activityMainBinding8 = this.binding;
        if (activityMainBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding8 = null;
        }
        materialButtonArr[2] = activityMainBinding8.btnNum2;
        ActivityMainBinding activityMainBinding9 = this.binding;
        if (activityMainBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding9 = null;
        }
        materialButtonArr[3] = activityMainBinding9.btnNum3;
        ActivityMainBinding activityMainBinding10 = this.binding;
        if (activityMainBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding10 = null;
        }
        materialButtonArr[4] = activityMainBinding10.btnNum4;
        ActivityMainBinding activityMainBinding11 = this.binding;
        if (activityMainBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding11 = null;
        }
        materialButtonArr[5] = activityMainBinding11.btnNum5;
        ActivityMainBinding activityMainBinding12 = this.binding;
        if (activityMainBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding12 = null;
        }
        materialButtonArr[6] = activityMainBinding12.btnNum6;
        ActivityMainBinding activityMainBinding13 = this.binding;
        if (activityMainBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding13 = null;
        }
        materialButtonArr[7] = activityMainBinding13.btnNum7;
        ActivityMainBinding activityMainBinding14 = this.binding;
        if (activityMainBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding14 = null;
        }
        materialButtonArr[8] = activityMainBinding14.btnNum8;
        ActivityMainBinding activityMainBinding15 = this.binding;
        if (activityMainBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding15 = null;
        }
        materialButtonArr[9] = activityMainBinding15.btnNum9;
        for (Object next2 : CollectionsKt.listOf(materialButtonArr)) {
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            MaterialButton button = (MaterialButton) next2;
            button.setOnClickListener(new MainActivity$$ExternalSyntheticLambda6(this, button));
        }
        ActivityMainBinding activityMainBinding16 = this.binding;
        if (activityMainBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding16 = null;
        }
        activityMainBinding16.btnNumDelete.setOnClickListener(new MainActivity$$ExternalSyntheticLambda7(this));
        PreferencesManager preferencesManager = new PreferencesManager(this);
        if (preferencesManager.isHulaMode()) {
            ActivityMainBinding activityMainBinding17 = this.binding;
            if (activityMainBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding17 = null;
            }
            activityMainBinding17.ivPlaceholder.setImageResource(R.drawable.hawaii);
        } else {
            ActivityMainBinding activityMainBinding18 = this.binding;
            if (activityMainBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding18 = null;
            }
            activityMainBinding18.ivPlaceholder.setImageResource(R.drawable.wizard);
        }
        ActivityMainBinding activityMainBinding19 = this.binding;
        if (activityMainBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding19 = null;
        }
        activityMainBinding19.btnSend.setOnClickListener(new MainActivity$$ExternalSyntheticLambda8(this, preferencesManager));
        ActivityMainBinding activityMainBinding20 = this.binding;
        if (activityMainBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding20 = null;
        }
        activityMainBinding20.txtInputDisplay.addTextChangedListener(new MainActivity$onCreate$6(this));
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new MainActivity$onCreate$7(this, (Continuation<? super MainActivity$onCreate$7>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$0(MainActivity this$0, View it) {
        this$0.startActivity(new Intent(this$0, MenuActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$1(MainActivity this$0, View it) {
        this$0.startActivity(new Intent(this$0, AdminActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$2(MainActivity this$0, MaterialButton $button, View it) {
        ActivityMainBinding activityMainBinding = this$0.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.txtInputDisplay.append($button.getText());
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$3(MainActivity this$0, View it) {
        ActivityMainBinding activityMainBinding = this$0.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        String currentText = activityMainBinding.txtInputDisplay.getText().toString();
        if (currentText.length() > 0) {
            ActivityMainBinding activityMainBinding3 = this$0.binding;
            if (activityMainBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding2 = activityMainBinding3;
            }
            activityMainBinding2.txtInputDisplay.setText(StringsKt.dropLast(currentText, 1));
        }
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$6(MainActivity this$0, PreferencesManager $preferencesManager, View it) {
        MainActivity mainActivity = this$0;
        ActivityMainBinding activityMainBinding = mainActivity.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        String inputText = activityMainBinding.txtInputDisplay.getText().toString();
        if (inputText.length() > 0) {
            Integer recipeId = StringsKt.toIntOrNull(inputText);
            if (recipeId != null) {
                if ($preferencesManager.isZauberMode()) {
                    new LoadingDialog(mainActivity, new LoadingColors(Color.parseColor("#121212"), Color.parseColor("#EBD6FF"), Color.parseColor("#47136E"), Color.parseColor("#B980FF"), 0, 16, (DefaultConstructorMarker) null), R.drawable.wizard1, R.drawable.wizard2).showForDuration(10000, new MainActivity$$ExternalSyntheticLambda0(mainActivity));
                } else {
                    new LoadingDialog(mainActivity, new LoadingColors(Color.parseColor("#121212"), Color.parseColor("#D6FCFF"), Color.parseColor("#2E7AB8"), Color.parseColor("#80FFF0"), 0, 16, (DefaultConstructorMarker) null), R.drawable.dance2, R.drawable.dance3).showForDuration(10000, new MainActivity$$ExternalSyntheticLambda2(mainActivity));
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mainActivity), (CoroutineContext) null, (CoroutineStart) null, new MainActivity$onCreate$5$3(mainActivity, recipeId, (Continuation<? super MainActivity$onCreate$5$3>) null), 3, (Object) null);
                return;
            }
            Toast.makeText(mainActivity, "Invalid ID", 0).show();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit onCreate$lambda$6$lambda$4(MainActivity this$0) {
        ActivityMainBinding activityMainBinding = this$0.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.txtInputDisplay.setText("");
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit onCreate$lambda$6$lambda$5(MainActivity this$0) {
        ActivityMainBinding activityMainBinding = this$0.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.txtInputDisplay.setText("");
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (this.isFirstLaunch) {
            this.isFirstLaunch = false;
            TextView textView2 = this.textView;
            Intrinsics.checkNotNull(textView2);
            typewriterAnimation(textView2, this.greeting, 1000, new MainActivity$$ExternalSyntheticLambda1(this));
            return;
        }
        TextView textView3 = this.textView;
        if (textView3 != null) {
            textView3.setText("");
        }
        TextView textView4 = this.textView;
        Intrinsics.checkNotNull(textView4);
        typewriterAnimation$default(this, textView4, this.next, 5000, (Function0) null, 8, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit onResume$lambda$8(MainActivity this$0) {
        TextView textView2 = this$0.textView;
        if (textView2 != null) {
            textView2.postDelayed(new MainActivity$$ExternalSyntheticLambda3(this$0), 2000);
        }
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final void onResume$lambda$8$lambda$7(MainActivity this$0) {
        TextView textView2 = this$0.textView;
        if (textView2 != null) {
            textView2.setText("");
        }
        TextView textView3 = this$0.textView;
        Intrinsics.checkNotNull(textView3);
        typewriterAnimation$default(this$0, textView3, this$0.fullText, 8000, (Function0) null, 8, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void displayRecipe(Recipe recipe) {
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.recipeDisplayContainer.setVisibility(0);
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        activityMainBinding3.ivPlaceholderContainer.setVisibility(8);
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        activityMainBinding4.tvRecipeDisplayName.setText(recipe.getName());
        String glassImageName = recipe.getGlassImage();
        if (glassImageName == null) {
            glassImageName = "drink";
        }
        int glassInsideId = getDrawableId(glassImageName + "_inside");
        int glassOutlineId = getDrawableId(glassImageName + "_outline");
        Drawable drawable = ResourcesCompat.getDrawable(getApplication().getBaseContext().getResources(), glassInsideId, (Resources.Theme) null);
        Drawable glassInsideDrawable = drawable != null ? drawable.mutate() : null;
        if (glassInsideDrawable != null) {
            String color = recipe.getColor();
            if (color == null) {
                color = "#FFFFFF";
            }
            DrawableCompat.setTint(glassInsideDrawable, Color.parseColor(color));
            ActivityMainBinding activityMainBinding5 = this.binding;
            if (activityMainBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding5 = null;
            }
            activityMainBinding5.ivGlassDisplay.setImageDrawable(glassInsideDrawable);
        } else {
            ActivityMainBinding activityMainBinding6 = this.binding;
            if (activityMainBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding6 = null;
            }
            activityMainBinding6.ivGlassDisplay.setImageResource(glassInsideId);
        }
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding7 = null;
        }
        activityMainBinding7.ivGlassOutline.setImageResource(glassOutlineId);
        String fruitImage = recipe.getFruitImage();
        if (fruitImage == null) {
            fruitImage = "mango";
        }
        int fruitDrawableId = getDrawableId(fruitImage);
        ActivityMainBinding activityMainBinding8 = this.binding;
        if (activityMainBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding8 = null;
        }
        activityMainBinding8.ivFruitDisplay.setImageResource(fruitDrawableId);
        ActivityMainBinding activityMainBinding9 = this.binding;
        if (activityMainBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding9;
        }
        activityMainBinding2.ivGlassDisplay.post(new MainActivity$$ExternalSyntheticLambda10(this));
    }

    /* access modifiers changed from: private */
    public static final void displayRecipe$lambda$9(MainActivity this$0) {
        ActivityMainBinding activityMainBinding = this$0.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        int glassWidth = activityMainBinding.ivGlassDisplay.getWidth();
        ActivityMainBinding activityMainBinding3 = this$0.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        int fruitSize = activityMainBinding3.ivGlassDisplay.getHeight() / 2;
        ActivityMainBinding activityMainBinding4 = this$0.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        ViewGroup.LayoutParams layoutParams = activityMainBinding4.ivFruitDisplay.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) layoutParams;
        params.width = fruitSize;
        params.height = fruitSize;
        params.leftMargin = glassWidth / 2;
        params.bottomMargin = 0;
        params.gravity = 8388693;
        ActivityMainBinding activityMainBinding5 = this$0.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding5;
        }
        activityMainBinding2.ivFruitDisplay.setLayoutParams(params);
    }

    /* access modifiers changed from: private */
    public final void clearRecipeDisplay() {
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.recipeDisplayContainer.setVisibility(8);
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding3;
        }
        activityMainBinding2.ivPlaceholderContainer.setVisibility(0);
        TextView textView2 = this.textView;
        if (textView2 != null) {
            textView2.setText("");
        }
        TextView textView3 = this.textView;
        Intrinsics.checkNotNull(textView3);
        typewriterAnimation$default(this, textView3, this.next, 5000, (Function0) null, 8, (Object) null);
    }

    private final int getDrawableId(String name) {
        Resources resources = getResources();
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return resources.getIdentifier(lowerCase, "drawable", getPackageName());
    }

    public static /* synthetic */ void typewriterAnimation$default(MainActivity mainActivity, TextView textView2, String str, long j, Function0 function0, int i, Object obj) {
        long j2;
        Function0 function02;
        if ((i & 4) != 0) {
            j2 = 2000;
        } else {
            j2 = j;
        }
        if ((i & 8) != 0) {
            function02 = null;
        } else {
            function02 = function0;
        }
        mainActivity.typewriterAnimation(textView2, str, j2, function02);
    }

    public final void typewriterAnimation(TextView textView2, String text, long durationMs, Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(textView2, "textView");
        Intrinsics.checkNotNullParameter(text, "text");
        String text2 = text;
        typewriterAnimation$appendNextCharacter(new Ref.IntRef(), text2, textView2, durationMs / ((long) text.length()), onComplete);
    }

    private static final void typewriterAnimation$appendNextCharacter(Ref.IntRef index, String $text, TextView $textView, long characterDelay, Function0<Unit> $onComplete) {
        String displayText;
        if (index.element < $text.length()) {
            char currentChar = $text.charAt(index.element);
            if (currentChar == 'n' && index.element > 0 && $text.charAt(index.element - 1) == '\\') {
                displayText = StringsKt.dropLast($textView.getText().toString(), 2) + "\n";
            } else {
                displayText = new StringBuilder().append($textView.getText()).append(currentChar).toString();
            }
            $textView.setText(displayText);
            index.element++;
            TextView $textView2 = $textView;
            long characterDelay2 = characterDelay;
            $textView2.postDelayed(new MainActivity$$ExternalSyntheticLambda9(index, $text, $textView2, characterDelay2, $onComplete), characterDelay2);
            return;
        }
        String str = $text;
        TextView textView2 = $textView;
        long j = characterDelay;
        Function0 $onComplete2 = $onComplete;
        if ($onComplete2 != null) {
            $onComplete2.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void typewriterAnimation$appendNextCharacter$lambda$10(Ref.IntRef $index, String $text, TextView $textView, long $characterDelay, Function0 $onComplete) {
        typewriterAnimation$appendNextCharacter($index, $text, $textView, $characterDelay, $onComplete);
    }
}
