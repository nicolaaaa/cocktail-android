package com.example.myapplication;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/example/myapplication/LoadingColors;", "", "background", "", "mainCloud", "secondaryCloud", "accent", "textColor", "<init>", "(IIIII)V", "getBackground", "()I", "getMainCloud", "getSecondaryCloud", "getAccent", "getTextColor", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: loadingDialog.kt */
public final class LoadingColors {
    private final int accent;
    private final int background;
    private final int mainCloud;
    private final int secondaryCloud;
    private final int textColor;

    public LoadingColors() {
        this(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LoadingColors copy$default(LoadingColors loadingColors, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = loadingColors.background;
        }
        if ((i6 & 2) != 0) {
            i2 = loadingColors.mainCloud;
        }
        if ((i6 & 4) != 0) {
            i3 = loadingColors.secondaryCloud;
        }
        if ((i6 & 8) != 0) {
            i4 = loadingColors.accent;
        }
        if ((i6 & 16) != 0) {
            i5 = loadingColors.textColor;
        }
        int i7 = i4;
        int i8 = i5;
        return loadingColors.copy(i, i2, i3, i7, i8);
    }

    public final int component1() {
        return this.background;
    }

    public final int component2() {
        return this.mainCloud;
    }

    public final int component3() {
        return this.secondaryCloud;
    }

    public final int component4() {
        return this.accent;
    }

    public final int component5() {
        return this.textColor;
    }

    public final LoadingColors copy(int i, int i2, int i3, int i4, int i5) {
        return new LoadingColors(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadingColors)) {
            return false;
        }
        LoadingColors loadingColors = (LoadingColors) obj;
        return this.background == loadingColors.background && this.mainCloud == loadingColors.mainCloud && this.secondaryCloud == loadingColors.secondaryCloud && this.accent == loadingColors.accent && this.textColor == loadingColors.textColor;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.background) * 31) + Integer.hashCode(this.mainCloud)) * 31) + Integer.hashCode(this.secondaryCloud)) * 31) + Integer.hashCode(this.accent)) * 31) + Integer.hashCode(this.textColor);
    }

    public String toString() {
        int i = this.background;
        int i2 = this.mainCloud;
        int i3 = this.secondaryCloud;
        int i4 = this.accent;
        return "LoadingColors(background=" + i + ", mainCloud=" + i2 + ", secondaryCloud=" + i3 + ", accent=" + i4 + ", textColor=" + this.textColor + ")";
    }

    public LoadingColors(int background2, int mainCloud2, int secondaryCloud2, int accent2, int textColor2) {
        this.background = background2;
        this.mainCloud = mainCloud2;
        this.secondaryCloud = secondaryCloud2;
        this.accent = accent2;
        this.textColor = textColor2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LoadingColors(int r1, int r2, int r3, int r4, int r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
        /*
            r0 = this;
            r7 = r6 & 1
            if (r7 == 0) goto L_0x0006
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L_0x0006:
            r7 = r6 & 2
            if (r7 == 0) goto L_0x0010
            java.lang.String r2 = "#E8F5FF"
            int r2 = android.graphics.Color.parseColor(r2)
        L_0x0010:
            r7 = r6 & 4
            if (r7 == 0) goto L_0x001a
            java.lang.String r3 = "#B3E5FF"
            int r3 = android.graphics.Color.parseColor(r3)
        L_0x001a:
            r7 = r6 & 8
            if (r7 == 0) goto L_0x0024
            java.lang.String r4 = "#81D4FA"
            int r4 = android.graphics.Color.parseColor(r4)
        L_0x0024:
            r6 = r6 & 16
            if (r6 == 0) goto L_0x002b
            r5 = -1
            r7 = r5
            goto L_0x002c
        L_0x002b:
            r7 = r5
        L_0x002c:
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.myapplication.LoadingColors.<init>(int, int, int, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final int getBackground() {
        return this.background;
    }

    public final int getMainCloud() {
        return this.mainCloud;
    }

    public final int getSecondaryCloud() {
        return this.secondaryCloud;
    }

    public final int getAccent() {
        return this.accent;
    }

    public final int getTextColor() {
        return this.textColor;
    }
}
