package com.android.camera.fragment.settings;

import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.data.data.m;
import defpackage.C0491;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CameraAdvancePreferenceFragment extends CameraPreferenceFragment {
    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void wc() {
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_advance_setting");
        this.f14557w.addPreference(preferenceCategoryFb);
        Zb(preferenceCategoryFb, "pref_video_capture_repeating", false, R.string.ggf);
        Zb(preferenceCategoryFb, "pref_video_dump_ndd", false, R.string.ggi);
        Zb(preferenceCategoryFb, "pref_camera_facedetection_key", true, R.string.g8n);
        Zb(preferenceCategoryFb, "pref_camera_facedetection_auto_hidden_key", true, R.string.g8m);
        Zb(preferenceCategoryFb, "pref_camera_video_show_faceview", false, R.string.gbz);
        Zb(preferenceCategoryFb, "pref_camera_track_eye_preferred_key", true, R.string.gbp);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        if (c0491.S4() || m.l()) {
            Zb(preferenceCategoryFb, "pref_camera_portrait_with_facebeauty_key", true, R.string.ga8);
        }
        boolean zA1 = c3593b.a1();
        C0491 c04912 = c3593b.e;
        if (!zA1) {
            c04912.getClass();
            if (c04912.S4()) {
                Zb(preferenceCategoryFb, "pref_camera_dual_enable_key", true, R.string.g6l);
            }
        }
        if (c3593b.a1()) {
            Zb(preferenceCategoryFb, "pref_camera_dual_sat_enable_key", true, R.string.g6m);
        }
        Zb(preferenceCategoryFb, "pref_camera_mfnr_sat_enable_key", true, R.string.g_x);
        Zb(preferenceCategoryFb, "pref_camera_sr_enable_key", true, R.string.gbb);
        if (c04912.P5()) {
            Zb(preferenceCategoryFb, "pref_camera_parallel_process_enable_key", true, R.string.ga0);
        }
        Zb(preferenceCategoryFb, "pref_camera_quick_shot_anim_enable_key", true, R.string.gap);
        if (c3593b.M1()) {
            Zb(preferenceCategoryFb, "pref_camera_video_sat_enable_key", true, R.string.gby);
        }
        Zb(preferenceCategoryFb, "pref_camera_touch_focus_delay_key", false, R.string.gbo);
        if (C3593b.F()) {
            Zb(preferenceCategoryFb, "pref_camera_quick_shot_enable_key", true, R.string.gaq);
        }
        ud(preferenceCategoryFb, "pref_camera_autoexposure_key", R.string.g63, R.string.g67, R.array.dh, R.array.di);
        ud(preferenceCategoryFb, "pref_video_autoexposure_key", R.string.g63, R.string.g67, R.array.dh, R.array.di);
    }

    @Override // com.android.camera.fragment.settings.CameraPreferenceFragment, com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        super.yh();
        Preference preferenceFindPreference = this.f14557w.findPreference("pref_camera_facedetection_key");
        if (preferenceFindPreference != null) {
            preferenceFindPreference.setOnPreferenceClickListener(this);
        }
    }
}
