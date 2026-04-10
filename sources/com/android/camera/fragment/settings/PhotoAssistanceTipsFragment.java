package com.android.camera.fragment.settings;

import androidx.preference.Preference;
import com.android.camera.R;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoAssistanceTipsFragment extends BasePreferenceFragment {
    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.g45;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        super.onPreferenceChange(preference, obj);
        return true;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        return false;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.u6()) {
            ac(this.f14557w, "pref_camera_lying_tip_switch_key", false, R.string.g_v, C3594c.f29859c ? R.string.g2n : R.string.g_u);
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }
}
