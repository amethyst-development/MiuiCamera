package com.android.camera.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.android.camera.jacoco.JacocoForceIgnore;
import miuix.preference.DropDownPreference;

/* JADX INFO: loaded from: classes2.dex */
public class PreviewListPreference extends DropDownPreference {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f16491w;

    public PreviewListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // miuix.preference.DropDownPreference, androidx.preference.Preference
    @JacocoForceIgnore
    public final Object onGetDefaultValue(TypedArray typedArray, int i10) {
        String string = typedArray.getString(i10);
        this.f16491w = string;
        return string;
    }
}
