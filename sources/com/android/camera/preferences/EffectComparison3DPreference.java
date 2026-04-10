package com.android.camera.preferences;

import G4.a;
import M.i;
import Xb.C1116f;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.EffectComparison3dDActivity;
import com.android.camera.R;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class EffectComparison3DPreference extends VerticalCheckBoxPreference implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FragmentActivity f15837g;

    public EffectComparison3DPreference(FragmentActivity fragmentActivity) {
        super(fragmentActivity, null);
        this.f15837g = fragmentActivity;
        setWidgetLayoutResource(R.layout.e8x);
    }

    @Override // com.android.camera.preferences.VerticalCheckBoxPreference, miuix.preference.CheckBoxPreference, miuix.preference.BaseCheckBoxPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        ViewGroup viewGroup = (ViewGroup) preferenceViewHolder.findViewById(R.id.layout_3d);
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.text_3d_title);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        textView.setText(C3593b.d0() ? R.string.ggc : R.string.gg_);
        viewGroup.setOnClickListener(this);
        i.i(viewGroup);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() != R.id.layout_3d) {
            return;
        }
        FragmentActivity fragmentActivity = this.f15837g;
        Intent intent = new Intent(fragmentActivity, (Class<?>) EffectComparison3dDActivity.class);
        if (C1116f.n(fragmentActivity.getIntent())) {
            C1116f.w(intent, true);
        }
        fragmentActivity.startActivity(intent);
        a.b(0, "attr_video_surround_sound_demo");
    }
}
