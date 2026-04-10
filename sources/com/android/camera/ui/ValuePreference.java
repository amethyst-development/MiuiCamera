package com.android.camera.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.jacoco.JacocoForceIgnore;
import miuix.preference.TextPreference;

/* JADX INFO: loaded from: classes2.dex */
public class ValuePreference extends TextPreference {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16764i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public ValuePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Sb.i.ValuePreference, 0, 0);
        this.f16763h = typedArrayObtainStyledAttributes.getInt(Sb.i.ValuePreference_maxEms, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // miuix.preference.TextPreference, miuix.preference.BasePreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        TextView textView = (TextView) view.findViewById(Sb.e.text_right);
        View viewFindViewById = view.findViewById(R.id.widget_frame);
        if (textView != null) {
            if (this.f16763h != -1) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setMaxEms(this.f16763h);
                textView.setSingleLine();
            }
            if (this.f16764i) {
                textView.setSingleLine();
            }
        }
        if (viewFindViewById != null) {
            TextPreference.a aVar = this.f26381g;
            viewFindViewById.setContentDescription(aVar != null ? aVar.a() : this.f26380f);
        }
    }

    public ValuePreference(FragmentActivity fragmentActivity) {
        super(fragmentActivity, null);
        this.f16763h = -1;
    }
}
