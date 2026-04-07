package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/example/myapplication/PreferencesManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "setSelectedMode", "", "mode", "", "getSelectedMode", "isHulaMode", "", "isZauberMode", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: PreferencesManager.kt */
public final class PreferencesManager {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String KEY_SELECTED_MODE = "selected_mode";
    public static final String MODE_HULA = "hula";
    public static final String MODE_ZAUBER = "zauber";
    private final SharedPreferences sharedPreferences;

    public PreferencesManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("app_preferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences2;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/example/myapplication/PreferencesManager$Companion;", "", "<init>", "()V", "KEY_SELECTED_MODE", "", "MODE_HULA", "MODE_ZAUBER", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    /* compiled from: PreferencesManager.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void setSelectedMode(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.sharedPreferences.edit().putString(KEY_SELECTED_MODE, mode).apply();
    }

    public final String getSelectedMode() {
        String string = this.sharedPreferences.getString(KEY_SELECTED_MODE, MODE_HULA);
        return string == null ? MODE_HULA : string;
    }

    public final boolean isHulaMode() {
        return Intrinsics.areEqual((Object) getSelectedMode(), (Object) MODE_HULA);
    }

    public final boolean isZauberMode() {
        return Intrinsics.areEqual((Object) getSelectedMode(), (Object) MODE_ZAUBER);
    }
}
