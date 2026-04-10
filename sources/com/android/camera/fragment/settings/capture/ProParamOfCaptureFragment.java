package com.android.camera.fragment.settings.capture;

import F3.f;
import P5.C0998h;
import Z.a;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class ProParamOfCaptureFragment extends BasePreferenceFragment {
    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gf3;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(@NonNull Preference preference) {
        return false;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        PreferenceCategory preferenceCategoryFb = Fb(-1, "pref_category_pro_parameter");
        this.f14557w.addPreference(preferenceCategoryFb);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.Z4()) {
            Ac(preferenceCategoryFb, "pref_camera_peak_photo_key", a.f().g("pref_camera_peak_key", false), R.string.g6b, R.string.gf4, R.drawable.preference_peaking_focus);
        }
        Ac(preferenceCategoryFb, "pref_camera_exposure_feedback_photo_key", a.f().g("pref_camera_exposure_feedback", false), R.string.g6a, R.string.gf0, R.drawable.preference_exposure_feedback);
        if (C0998h.X1(f.T().Y()) && c3593b.e.h4()) {
            ac(preferenceCategoryFb, "pref_camera_pro_video_histogram_photo_key", a.f().g("pref_camera_pro_video_histogram", true), R.string.g38, R.string.gf1);
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }
}
