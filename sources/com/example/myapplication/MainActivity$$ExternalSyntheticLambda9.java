package com.example.myapplication;

import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* compiled from: D8$$SyntheticClass */
public final /* synthetic */ class MainActivity$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ Ref.IntRef f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ TextView f$2;
    public final /* synthetic */ long f$3;
    public final /* synthetic */ Function0 f$4;

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda9(Ref.IntRef intRef, String str, TextView textView, long j, Function0 function0) {
        this.f$0 = intRef;
        this.f$1 = str;
        this.f$2 = textView;
        this.f$3 = j;
        this.f$4 = function0;
    }

    public final void run() {
        MainActivity.typewriterAnimation$appendNextCharacter$lambda$10(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
