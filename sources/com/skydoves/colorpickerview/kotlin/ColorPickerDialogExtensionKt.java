package com.skydoves.colorpickerview.kotlin;

import android.content.Context;
import com.skydoves.colorpickerview.ColorPickerDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0007"}, d2 = {"colorPickerDialog", "Lcom/skydoves/colorpickerview/ColorPickerDialog$Builder;", "Landroid/content/Context;", "block", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "colorpickerview_release"}, k = 2, mv = {1, 4, 2})
/* compiled from: ColorPickerDialogExtension.kt */
public final class ColorPickerDialogExtensionKt {
    @ColorPickerDsl
    public static final /* synthetic */ ColorPickerDialog.Builder colorPickerDialog(Context $this$colorPickerDialog, Function1<? super ColorPickerDialog.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter($this$colorPickerDialog, "$this$colorPickerDialog");
        Intrinsics.checkNotNullParameter(block, "block");
        ColorPickerDialog.Builder builder = new ColorPickerDialog.Builder($this$colorPickerDialog);
        block.invoke(builder);
        return builder;
    }
}
