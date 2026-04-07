package com.skydoves.colorpickerview;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertDialog;
import com.skydoves.colorpickerview.databinding.DialogColorpickerColorpickerviewSkydovesBinding;
import com.skydoves.colorpickerview.listeners.ColorEnvelopeListener;
import com.skydoves.colorpickerview.listeners.ColorListener;
import com.skydoves.colorpickerview.listeners.ColorPickerViewListener;
import com.skydoves.colorpickerview.preference.ColorPickerPreferenceManager;
import com.skydoves.colorpickerview.sliders.AlphaSlideBar;
import com.skydoves.colorpickerview.sliders.BrightnessSlideBar;

public class ColorPickerDialog extends AlertDialog {
    private ColorPickerView colorPickerView;

    public ColorPickerDialog(Context context) {
        super(context);
    }

    public static class Builder extends AlertDialog.Builder {
        private int bottomSpace = SizeUtils.dp2Px(getContext(), 10);
        private ColorPickerView colorPickerView;
        private DialogColorpickerColorpickerviewSkydovesBinding dialogBinding;
        private boolean shouldAttachAlphaSlideBar = true;
        private boolean shouldAttachBrightnessSlideBar = true;

        public Builder(Context context) {
            super(context);
            onCreate();
        }

        public Builder(Context context, int themeResId) {
            super(context, themeResId);
            onCreate();
        }

        private void onCreate() {
            this.dialogBinding = DialogColorpickerColorpickerviewSkydovesBinding.inflate(LayoutInflater.from(getContext()), (ViewGroup) null, false);
            this.colorPickerView = this.dialogBinding.colorPickerView;
            this.colorPickerView.attachAlphaSlider(this.dialogBinding.alphaSlideBar);
            this.colorPickerView.attachBrightnessSlider(this.dialogBinding.brightnessSlideBar);
            this.colorPickerView.setColorListener(new ColorEnvelopeListener() {
                public void onColorSelected(ColorEnvelope envelope, boolean fromUser) {
                }
            });
            super.setView((View) this.dialogBinding.getRoot());
        }

        public ColorPickerView getColorPickerView() {
            return this.colorPickerView;
        }

        public Builder setColorPickerView(ColorPickerView colorPickerView2) {
            this.dialogBinding.colorPickerViewFrame.removeAllViews();
            this.dialogBinding.colorPickerViewFrame.addView(colorPickerView2);
            return this;
        }

        public Builder attachAlphaSlideBar(boolean value) {
            this.shouldAttachAlphaSlideBar = value;
            return this;
        }

        public Builder attachBrightnessSlideBar(boolean value) {
            this.shouldAttachBrightnessSlideBar = value;
            return this;
        }

        public Builder setPreferenceName(String preferenceName) {
            if (getColorPickerView() != null) {
                getColorPickerView().setPreferenceName(preferenceName);
            }
            return this;
        }

        public Builder setBottomSpace(int bottomSpace2) {
            this.bottomSpace = SizeUtils.dp2Px(getContext(), bottomSpace2);
            return this;
        }

        public Builder setPositiveButton(int textId, ColorPickerViewListener colorListener) {
            super.setPositiveButton(textId, getOnClickListener(colorListener));
            return this;
        }

        public Builder setPositiveButton(CharSequence text, ColorPickerViewListener colorListener) {
            super.setPositiveButton(text, getOnClickListener(colorListener));
            return this;
        }

        public Builder setNegativeButton(int textId, DialogInterface.OnClickListener listener) {
            super.setNegativeButton(textId, listener);
            return this;
        }

        public Builder setNegativeButton(CharSequence text, DialogInterface.OnClickListener listener) {
            super.setNegativeButton(text, listener);
            return this;
        }

        private DialogInterface.OnClickListener getOnClickListener(final ColorPickerViewListener colorListener) {
            return new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (colorListener instanceof ColorListener) {
                        ((ColorListener) colorListener).onColorSelected(Builder.this.getColorPickerView().getColor(), true);
                    } else if (colorListener instanceof ColorEnvelopeListener) {
                        ((ColorEnvelopeListener) colorListener).onColorSelected(Builder.this.getColorPickerView().getColorEnvelope(), true);
                    }
                    if (Builder.this.getColorPickerView() != null) {
                        ColorPickerPreferenceManager.getInstance(Builder.this.getContext()).saveColorPickerData(Builder.this.getColorPickerView());
                    }
                }
            };
        }

        public AlertDialog create() {
            if (getColorPickerView() != null) {
                this.dialogBinding.colorPickerViewFrame.removeAllViews();
                this.dialogBinding.colorPickerViewFrame.addView(getColorPickerView());
                AlphaSlideBar alphaSlideBar = getColorPickerView().getAlphaSlideBar();
                if (this.shouldAttachAlphaSlideBar && alphaSlideBar != null) {
                    this.dialogBinding.alphaSlideBarFrame.removeAllViews();
                    this.dialogBinding.alphaSlideBarFrame.addView(alphaSlideBar);
                    getColorPickerView().attachAlphaSlider(alphaSlideBar);
                } else if (!this.shouldAttachAlphaSlideBar) {
                    this.dialogBinding.alphaSlideBarFrame.removeAllViews();
                }
                BrightnessSlideBar brightnessSlideBar = getColorPickerView().getBrightnessSlider();
                if (this.shouldAttachBrightnessSlideBar && brightnessSlideBar != null) {
                    this.dialogBinding.brightnessSlideBarFrame.removeAllViews();
                    this.dialogBinding.brightnessSlideBarFrame.addView(brightnessSlideBar);
                    getColorPickerView().attachBrightnessSlider(brightnessSlideBar);
                } else if (!this.shouldAttachBrightnessSlideBar) {
                    this.dialogBinding.brightnessSlideBarFrame.removeAllViews();
                }
                if (this.shouldAttachAlphaSlideBar || this.shouldAttachBrightnessSlideBar) {
                    this.dialogBinding.spaceBottom.setVisibility(0);
                    this.dialogBinding.spaceBottom.getLayoutParams().height = this.bottomSpace;
                } else {
                    this.dialogBinding.spaceBottom.setVisibility(8);
                }
            }
            super.setView((View) this.dialogBinding.getRoot());
            return super.create();
        }

        public Builder setTitle(int titleId) {
            super.setTitle(titleId);
            return this;
        }

        public Builder setTitle(CharSequence title) {
            super.setTitle(title);
            return this;
        }

        public Builder setCustomTitle(View customTitleView) {
            super.setCustomTitle(customTitleView);
            return this;
        }

        public Builder setMessage(int messageId) {
            super.setMessage((CharSequence) getContext().getString(messageId));
            return this;
        }

        public Builder setMessage(CharSequence message) {
            super.setMessage(message);
            return this;
        }

        public Builder setIcon(int iconId) {
            super.setIcon(iconId);
            return this;
        }

        public Builder setIcon(Drawable icon) {
            super.setIcon(icon);
            return this;
        }

        public Builder setIconAttribute(int attrId) {
            super.setIconAttribute(attrId);
            return this;
        }

        public Builder setCancelable(boolean cancelable) {
            super.setCancelable(cancelable);
            return this;
        }

        public Builder setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            super.setOnCancelListener(onCancelListener);
            return this;
        }

        public Builder setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            super.setOnDismissListener(onDismissListener);
            return this;
        }

        public Builder setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
            super.setOnKeyListener(onKeyListener);
            return this;
        }

        public Builder setPositiveButton(int textId, DialogInterface.OnClickListener listener) {
            super.setPositiveButton(textId, listener);
            return this;
        }

        public Builder setPositiveButton(CharSequence text, DialogInterface.OnClickListener listener) {
            super.setPositiveButton(text, listener);
            return this;
        }

        public Builder setNeutralButton(int textId, DialogInterface.OnClickListener listener) {
            super.setNeutralButton(textId, listener);
            return this;
        }

        public Builder setNeutralButton(CharSequence text, DialogInterface.OnClickListener listener) {
            super.setNeutralButton(text, listener);
            return this;
        }

        public Builder setItems(int itemsId, DialogInterface.OnClickListener listener) {
            super.setItems(itemsId, listener);
            return this;
        }

        public Builder setItems(CharSequence[] items, DialogInterface.OnClickListener listener) {
            super.setItems(items, listener);
            return this;
        }

        public Builder setAdapter(ListAdapter adapter, DialogInterface.OnClickListener listener) {
            super.setAdapter(adapter, listener);
            return this;
        }

        public Builder setCursor(Cursor cursor, DialogInterface.OnClickListener listener, String labelColumn) {
            super.setCursor(cursor, listener, labelColumn);
            return this;
        }

        public Builder setMultiChoiceItems(int itemsId, boolean[] checkedItems, DialogInterface.OnMultiChoiceClickListener listener) {
            super.setMultiChoiceItems(itemsId, checkedItems, listener);
            return this;
        }

        public Builder setMultiChoiceItems(CharSequence[] items, boolean[] checkedItems, DialogInterface.OnMultiChoiceClickListener listener) {
            super.setMultiChoiceItems(items, checkedItems, listener);
            return this;
        }

        public Builder setMultiChoiceItems(Cursor cursor, String isCheckedColumn, String labelColumn, DialogInterface.OnMultiChoiceClickListener listener) {
            super.setMultiChoiceItems(cursor, isCheckedColumn, labelColumn, listener);
            return this;
        }

        public Builder setSingleChoiceItems(int itemsId, int checkedItem, DialogInterface.OnClickListener listener) {
            super.setSingleChoiceItems(itemsId, checkedItem, listener);
            return this;
        }

        public Builder setSingleChoiceItems(Cursor cursor, int checkedItem, String labelColumn, DialogInterface.OnClickListener listener) {
            super.setSingleChoiceItems(cursor, checkedItem, labelColumn, listener);
            return this;
        }

        public Builder setSingleChoiceItems(CharSequence[] items, int checkedItem, DialogInterface.OnClickListener listener) {
            super.setSingleChoiceItems(items, checkedItem, listener);
            return this;
        }

        public Builder setSingleChoiceItems(ListAdapter adapter, int checkedItem, DialogInterface.OnClickListener listener) {
            super.setSingleChoiceItems(adapter, checkedItem, listener);
            return this;
        }

        public Builder setOnItemSelectedListener(AdapterView.OnItemSelectedListener listener) {
            super.setOnItemSelectedListener(listener);
            return this;
        }

        public Builder setView(int layoutResId) {
            super.setView(layoutResId);
            return this;
        }

        public Builder setView(View view) {
            super.setView(view);
            return this;
        }
    }
}
