package com.android.camera.preferences;

import Ih.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import miuix.preference.CheckBoxPreference;

/* JADX INFO: loaded from: classes2.dex */
public class VerticalCheckBoxPreference extends CheckBoxPreference {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VerticalCheckBoxPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        setLayoutResource(R.layout.elp);
    }

    @Override // miuix.preference.CheckBoxPreference, miuix.preference.BaseCheckBoxPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        ((ViewGroup) preferenceViewHolder.findViewById(android.R.id.widget_frame)).setLayoutParams(((int) ((((float) a.e(getContext()).x) * 1.0f) / getContext().getResources().getDisplayMetrics().density)) > 410 ? new LinearLayout.LayoutParams(-2, -2) : new LinearLayout.LayoutParams(-1, -2));
    }

    public VerticalCheckBoxPreference(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, R.attr.op);
    }
}
