package com.skydoves.colorpickerview;

public class ColorEnvelope {
    private int[] argb;
    private int color;
    private String hexCode;

    public ColorEnvelope(int color2) {
        this.color = color2;
        this.hexCode = ColorUtils.getHexCode(color2);
        this.argb = ColorUtils.getColorARGB(color2);
    }

    public int getColor() {
        return this.color;
    }

    public String getHexCode() {
        return this.hexCode;
    }

    public int[] getArgb() {
        return this.argb;
    }
}
