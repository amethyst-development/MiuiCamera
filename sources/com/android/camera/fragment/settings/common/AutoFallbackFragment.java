package com.android.camera.fragment.settings.common;

import F3.f;
import P5.C0998h;
import Z.a;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.fragment.settings.BasePreferenceFragment;

/* JADX INFO: loaded from: classes2.dex */
public class AutoFallbackFragment extends BasePreferenceFragment {
    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gll;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        return false;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_auto_fallback");
        this.f14557w.addPreference(preferenceCategoryFb);
        this.f14558x.getClass();
        if (C0998h.S3(f.T().U())) {
            ac(preferenceCategoryFb, "pref_camera_near_range_fallback_key", true, R.string.gln, R.string.glm);
        }
        this.f14558x.getClass();
        if (C0998h.U3(f.T().U())) {
            ac(preferenceCategoryFb, "pref_camera_tele_fallback_for_capture_key", a.f().g("pref_camera_tele_fallback_key", true), R.string.glp, R.string.glo);
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }
}
