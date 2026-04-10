package com.android.camera.preferences;

import H1.d;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoForceIgnore;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import miuix.visual.check.VisualCheckedTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ReferenceTypePreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VisualCheckBox f15852a;
    public VisualCheckBox b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VisualCheckBox f15853c;
    public VisualCheckedTextView d;
    public VisualCheckedTextView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public VisualCheckedTextView f15854f;

    @JacocoForceIgnore
    public ReferenceTypePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, R.attr.amj);
        setLayoutResource(R.layout.em0);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(@NonNull PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        VisualCheckGroup visualCheckGroup = (VisualCheckGroup) preferenceViewHolder.findViewById(R.id.preference_reference_group);
        this.f15853c = (VisualCheckBox) preferenceViewHolder.findViewById(R.id.preference_reference_off_check_box);
        this.f15852a = (VisualCheckBox) preferenceViewHolder.findViewById(R.id.preference_reference_nine_grid_check_box);
        this.b = (VisualCheckBox) preferenceViewHolder.findViewById(R.id.preference_reference_golden_section_check_box);
        this.f15854f = (VisualCheckedTextView) preferenceViewHolder.findViewById(R.id.preference_reference_off_title);
        this.d = (VisualCheckedTextView) preferenceViewHolder.findViewById(R.id.preference_reference_nine_grid_title);
        this.e = (VisualCheckedTextView) preferenceViewHolder.findViewById(R.id.preference_reference_golden_section_title);
        String strN = o.n();
        strN.getClass();
        if (strN.equals("golden_section")) {
            this.b.setChecked(true);
            this.e.setTextColor(getContext().getColor(R.color.more_mode_type_setting_text_color_checked));
        } else if (strN.equals("jiugongge")) {
            this.f15852a.setChecked(true);
            this.d.setTextColor(getContext().getColor(R.color.more_mode_type_setting_text_color_checked));
        } else {
            this.f15853c.setChecked(true);
            this.f15854f.setTextColor(getContext().getColor(R.color.more_mode_type_setting_text_color_checked));
        }
        visualCheckGroup.setOnCheckedChangeListener(new d(this, 2));
    }
}
