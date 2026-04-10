package com.android.camera.fragment.settings.camcorder;

import F3.f;
import P5.C0998h;
import Z.a;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import c0.C1409a;
import com.android.camera.R;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.log.LogU;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class ProParamsOfCamcorderFragment extends BasePreferenceFragment {
    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gf2;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        String key = preference.getKey();
        if (TextUtils.isEmpty(key)) {
            return true;
        }
        LogU.i("ProParamsOfCamcorderFragment", "onPreferenceChange: key=" + key + ", newValue=" + obj);
        key.getClass();
        switch (key) {
            case "pref_camera_pro_video_waveform_graph":
            case "pref_camera_pro_video_histogram_video_key":
            case "pref_camera_peak_video_key":
            case "pref_camera_exposure_feedback_video_key":
                if (this.f14558x.a().f92a) {
                    ((C1409a) a.a().v(C1409a.class)).r(false);
                    ((C1409a) BasePreferenceFragment.ke().v(C1409a.class)).r(false);
                    break;
                }
                break;
        }
        Zh(obj, preference.getKey());
        return true;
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
            Ac(preferenceCategoryFb, "pref_camera_peak_video_key", a.f().g("pref_camera_peak_key", false), R.string.g6b, R.string.gf4, R.drawable.preference_peaking_focus);
        }
        Ac(preferenceCategoryFb, "pref_camera_exposure_feedback_video_key", a.f().g("pref_camera_exposure_feedback", false), R.string.g6a, R.string.gf0, R.drawable.preference_exposure_feedback);
        boolean zX1 = C0998h.X1(f.T().Y());
        if (zX1) {
            ac(preferenceCategoryFb, "pref_camera_pro_video_histogram_video_key", a.f().g("pref_camera_pro_video_histogram", true), R.string.g38, R.string.gf1);
        }
        if ((c3593b.E1() || c3593b.D1()) && zX1) {
            ac(preferenceCategoryFb, "pref_camera_pro_video_waveform_graph", true, R.string.g3o, R.string.gf6);
        }
        if ((c3593b.E1() || c3593b.D1()) && c3593b.e.O2()) {
            ac(preferenceCategoryFb, "pref_audio_map_key", true, R.string.gf5, R.string.gez);
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }
}
