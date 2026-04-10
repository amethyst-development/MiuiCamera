package com.android.camera.fragment.settings.common;

import A3.s2;
import F3.f;
import P5.C0996g;
import P5.C0998h;
import Z.a;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import b0.C1311m0;
import com.android.camera.R;
import com.android.camera.data.data.m;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.log.Log;
import defpackage.C0491;
import u2.e;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class RetainCameraStatusFragment extends BasePreferenceFragment {
    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gff;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        Log.d("RetainCameraStatusFragment", "onPreferenceClick() called with: preference = [" + preference + "]", new Object[0]);
        return false;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        PreferenceCategory preferenceCategoryFb = Fb(-1, "category_retain_camera_status");
        this.f14557w.addPreference(preferenceCategoryFb);
        ac(preferenceCategoryFb, "pref_retain_camera_mode_key", false, R.string.gfc, R.string.gfd);
        if (m.k()) {
            ac(preferenceCategoryFb, "pref_retain_portrait_zoom_key", true, R.string.gfl, R.string.gfm);
        }
        if (s2.p()) {
            ac(preferenceCategoryFb, "pref_retain_live_shot", !C3593b.C0436b.f29857a.e.Z1(), R.string.gfh, R.string.gfi);
        }
        C0996g c0996gO = f.T().O(1);
        ac(preferenceCategoryFb, "pref_retain_beauty_key", true, R.string.gf_, C0998h.A2(c0996gO) ? R.string.gfb : C0998h.h2(c0996gO) ? R.string.gfa : R.string.gfk);
        ac(preferenceCategoryFb, "pref_retain_filter_key", false, R.string.f44, R.string.gfg);
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.M2()) {
            ac(preferenceCategoryFb, "pref_retain_ai_scene_key", true, R.string.gf8, R.string.gf9);
        }
        this.f14558x.getClass();
        if (e.e()) {
            ac(preferenceCategoryFb, "pref_retain_camera_asd_night_key", true, R.string.gg5, R.string.gfq);
        }
        C0491 c0491 = c3593b.e;
        if (c0491.b6()) {
            ac(preferenceCategoryFb, "pref_retain_manually_ev_key", false, R.string.g35, R.string.gfj);
        }
        if (c0491.I6() || c3593b.D1()) {
            int i10 = !c3593b.r0() ? R.string.gfo : R.string.gfn;
            if (((C1311m0) a.a().v(C1311m0.class)).f21857d0) {
                i10 = R.string.gfp;
            }
            ac(preferenceCategoryFb, "pred_retain_pro_params_key", true, R.string.fkr, i10);
        }
        c3593b.W();
        c3593b.z();
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
        ah(this.f14557w, this);
    }
}
