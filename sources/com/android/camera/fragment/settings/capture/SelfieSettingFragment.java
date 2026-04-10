package com.android.camera.fragment.settings.capture;

import F3.f;
import P5.C0998h;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import u2.e;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class SelfieSettingFragment extends BasePreferenceFragment {
    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.glj;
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
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_selfie_settings");
        this.f14557w.addPreference(preferenceCategoryFb);
        this.f14558x.getClass();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.d5()) {
            Zb(preferenceCategoryFb, "pref_front_mirror_boolean_key", true, R.string.gdv);
        }
        this.f14558x.getClass();
        if (C0998h.i2(f.T().P())) {
            ac(preferenceCategoryFb, "pref_beautify_makeup_male_switch", true, R.string.g5h, R.string.g5g);
        }
        this.f14558x.getClass();
        if (C0998h.n2(f.T().P())) {
            ac(preferenceCategoryFb, "pref_beautify_nevus_wipe_switch", false, R.string.g5j, R.string.g5i);
        }
        this.f14558x.getClass();
        if (e.d()) {
            ac(preferenceCategoryFb, "pref_ai_aperture_key", true, R.string.g59, R.string.g58);
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }
}
