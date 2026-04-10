package com.android.camera.fragment.settings.common;

import android.os.Bundle;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.preferences.MoreModeTypePreference;
import com.xiaomi.camera.basic.Global;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class MoreModeFragment extends BasePreferenceFragment {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public MoreModeTypePreference f14598a0;

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final int mf() {
        return R.string.gej;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, miuix.preference.PreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if ((C3290b.U() || C3290b.N() || C3290b.P()) && getActivity() != null) {
            getActivity().finish();
        }
        this.f14598a0 = (MoreModeTypePreference) this.f14557w.findPreference("pref_open_more_mode_type");
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        MoreModeTypePreference moreModeTypePreference = this.f14598a0;
        if (moreModeTypePreference != null) {
            moreModeTypePreference.getClass();
            Log.d("MoreModeStylePreference", "onPause", new Object[0]);
            View view = moreModeTypePreference.e;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = moreModeTypePreference.f15850f;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    @JacocoForceIgnore
    public final boolean onPreferenceClick(Preference preference) {
        return false;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        MoreModeTypePreference moreModeTypePreference = this.f14598a0;
        if (moreModeTypePreference != null) {
            moreModeTypePreference.getClass();
            Log.d("MoreModeStylePreference", "onResume", new Object[0]);
            if (moreModeTypePreference.f15848a == null || moreModeTypePreference.b == null) {
                return;
            }
            moreModeTypePreference.k();
            int i10 = moreModeTypePreference.f15851g;
            if (i10 == 0) {
                moreModeTypePreference.f15848a.start();
            } else if (1 == i10) {
                moreModeTypePreference.b.start();
            }
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void wc() {
        MoreModeTypePreference moreModeTypePreference = new MoreModeTypePreference(Global.getApplication(), null);
        moreModeTypePreference.setKey("pref_open_more_mode_type");
        moreModeTypePreference.setPersistent(false);
        PreferenceCategory preferenceCategoryFb = Fb(R.string.g05, "");
        this.f14557w.addPreference(preferenceCategoryFb);
        preferenceCategoryFb.addPreference(moreModeTypePreference);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceFragment
    public final void yh() {
    }
}
