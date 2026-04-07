package com.skydoves.colorpickerview.listeners;

import com.skydoves.colorpickerview.ColorEnvelope;

public interface ColorEnvelopeListener extends ColorPickerViewListener {
    void onColorSelected(ColorEnvelope colorEnvelope, boolean z);
}
